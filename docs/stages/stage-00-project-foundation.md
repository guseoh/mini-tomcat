# Stage 0 - 프로젝트 기반

## 해결하려던 문제

초기 repository는 IntelliJ IDEA가 만든 기본 Java 프로젝트에 가까웠다. Gradle build, test runner, dependency 관리, 실행 entry point가 repository 수준에서 재현되지 않았다. Stage 0의 목표는 이후 server 구현을 올릴 수 있는 최소 기반을 먼저 고정하는 것이다.

## 기존 구조

기존 구조는 `src/Main.java`, `.idea/`, `mini-tomcat.iml`, `.gitignore` 중심이었다. `src/Main.java`는 기본 예제 출력 코드였고, `.idea/`와 `.iml` 파일은 특정 IDE가 만든 project metadata였다.

## Gradle 표준 구조로 변경한 이유

Gradle을 사용하면 Java version, application entry point, test dependency, test runner를 repository 안에서 명시할 수 있다. Gradle Wrapper를 함께 관리하면 로컬에 설치된 Gradle version과 관계없이 같은 wrapper version으로 build를 실행할 수 있다.

## 구현 전 실행 흐름

```text
Main.main()
-> IntelliJ 기본 예제 메시지 출력
-> 반복문으로 숫자 출력
-> process 종료
```

이 흐름은 Mini Tomcat의 구성이나 lifecycle을 표현하지 않았다.

## 구현 후 실행 흐름

```text
MiniTomcatApplication.main()
-> ServerConfiguration.defaults()
-> LifecycleManager.start()
-> Stage 0 초기화 메시지 출력
-> LifecycleManager.stop()
-> process 종료
```

## 핵심 Class와 책임

- `MiniTomcatApplication`: Stage 0 실행 진입점이다. 기본 설정을 만들고 lifecycle을 시작한 뒤 바로 종료한다.
- `ServerConfiguration`: 이후 server가 사용할 최소 설정이다. 현재는 port만 가진다.
- `LifecycleState`: process 내부 초기화와 종료 순서를 나타내는 상태 enum이다.
- `LifecycleManager`: `NEW`, `STARTING`, `RUNNING`, `STOPPING`, `TERMINATED` 상태 전이를 담당한다.

## ServerConfiguration 설계

`ServerConfiguration`은 Java 17 `record`로 작성했다. 현재 설정 값이 port 하나뿐이고, 생성 후 변경되지 않아야 하므로 record가 목적에 맞다. 기본 port는 `8080`이고, 허용 범위는 `1`부터 `65535`까지다. 범위를 벗어난 값은 생성 시점에 `IllegalArgumentException`으로 거부한다.

현재 Stage에서는 환경 변수, system property, command line argument, 설정 파일을 읽지 않는다.

## Lifecycle 상태와 전이 정책

생성 직후 상태는 `NEW`다. `start()`는 `NEW -> STARTING -> RUNNING`으로 전이한다. `stop()`은 `RUNNING -> STOPPING -> TERMINATED`로 전이한다.

오류 정책은 다음과 같다.

- 시작 전 `stop()`은 거부한다.
- 중복 `start()`는 거부한다.
- 종료 후 `start()`는 거부한다.
- 종료 후 중복 `stop()`은 안전하게 무시한다.

현재 Stage에는 동시 접근이 없으므로 lock, `synchronized`, `AtomicReference`, listener, callback을 추가하지 않았다.

## 작성한 Test

- `ServerConfigurationTest`: 기본 port, 허용 port 경계값, 잘못된 port 거부를 검증한다.
- `LifecycleManagerTest`: 초기 상태, 시작, 종료, 잘못된 전이, 중복 종료 정책을 검증한다.
- `MiniTomcatApplicationTest`: main entry point가 예외 없이 실행되고 즉시 반환되며 Stage 0 메시지를 남기는지 검증한다.
- `LifecycleTestFixture`: 시작된 lifecycle이 필요한 테스트에서 재사용한다.

## 실행한 명령과 결과

검증 명령과 실제 결과는 작업 완료 보고에 기록한다. Stage 문서는 구현 의도를 남기는 원자료이며, 실행하지 않은 결과를 성공처럼 기록하지 않는다.

## 실제 Tomcat Lifecycle과 다른 점

현재 lifecycle은 process 내부 초기화와 종료 순서만 표현한다. 실제 Tomcat의 component tree, connector, protocol handler, servlet container, listener, event 구조는 구현하지 않는다.

## 현재 제한

아래 흐름은 아직 구현되지 않았다.

```text
Client
-> TCP Connection
-> HTTP Protocol
-> Worker
-> Servlet Container
```

또한 `ServerSocket`, `Socket`, thread pool, HTTP parser, HTTP response writer, servlet mapping, filter, session은 존재하지 않는다.

## Stage 1에서 추가할 내용

Stage 1에서는 `ServerSocket` 기반 단일 thread server를 추가한다. 실제 port binding, connection accept, 아주 작은 HTTP response 작성이 그때의 학습 대상이다.
