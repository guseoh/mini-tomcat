# Mini Tomcat

Mini Tomcat은 Java 표준 라이브러리만으로 HTTP server와 servlet container의 동작을 단계적으로 학습하기 위한 프로젝트다. 실제 Apache Tomcat을 대체하는 서버가 아니라, 서버가 어떤 책임을 어떤 순서로 갖게 되는지 작게 구현하며 이해하는 학습용 코드다.

## Current Stage

현재 진행 단계는 Stage 0 - 프로젝트 기반이다.

이 단계에서 구현한 범위는 다음과 같다.

- Gradle Application 프로젝트 구조
- Java 17 toolchain 설정
- JUnit Jupiter와 AssertJ 기반 테스트 환경
- 기본 server port를 담는 `ServerConfiguration`
- process 내부 시작/종료 순서를 표현하는 `LifecycleManager`
- Stage별 학습 기록 문서 구조

아직 구현하지 않은 범위는 다음과 같다.

- 실제 port binding
- socket 연결 수락
- HTTP request parsing
- HTTP response writing
- thread pool
- servlet container
- filter, session, front controller
- Docker, Nginx, Prometheus, Grafana, Kubernetes 같은 인프라 설정

## Requirements

- Java 17 JDK
- Gradle Wrapper 사용

로컬에 Gradle이 설치되어 있지 않아도 repository에 포함된 Gradle Wrapper로 build, test, run을 실행할 수 있다.

## Build

Windows:

```bat
gradlew.bat build
```

Git Bash 또는 Unix 계열:

```bash
./gradlew build
```

## Test

Windows:

```bat
gradlew.bat clean test
```

Git Bash 또는 Unix 계열:

```bash
./gradlew clean test
```

## Run

Windows:

```bat
gradlew.bat run
```

Git Bash 또는 Unix 계열:

```bash
./gradlew run
```

현재 실행 결과는 Stage 0 초기화 메시지를 출력한 뒤 즉시 종료된다. `ServerConfiguration`에는 port 값이 있지만 실제 HTTP server를 시작하거나 port를 열지 않는다.

Stage 1에서는 `ServerSocket` 기반의 단일 thread server를 추가해 첫 TCP connection 흐름을 학습할 예정이다.
