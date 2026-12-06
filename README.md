# spring-overview-reference

17기 Spring 교안의 자습용 참고 자료("객체지향 설계 원칙 준수", "테스트 주도 개발(TDD) 지원")에 나오는 예제 코드 전체입니다. 교안에는 코드의 일부만 실려 있으므로, 전체 파일과 폴더 구조는 이 저장소에서 확인합니다.

- Spring Boot 4.1.2, Java 21, Gradle
- 데이터베이스는 사용하지 않습니다.

## 폴더 구조

```txt
src/main/java/com/codeit/reference
├── ReferenceApplication.java        메인 클래스
├── member                           예제에서 함께 쓰는 클래스
│   ├── Member.java
│   ├── MemberDto.java
│   └── MemberRepository.java        List에 저장하는 저장소
├── dry                              DRY 원칙 (교안 2절)
│   ├── before/OrderService.java     로그 코드가 메서드마다 반복됨
│   └── after
│       ├── LoggingAspect.java       로그 코드를 한 곳으로 모음
│       └── OrderService.java        핵심 로직만 남음
├── srp                              단일 책임 원칙 (교안 3절)
│   ├── before/MemberController.java Controller가 모든 일을 처리
│   └── after
│       ├── MemberController.java    요청과 응답만 처리
│       └── MemberService.java       비즈니스 로직 처리
└── soc                              관심사의 분리 (교안 4절)
    ├── User.java
    ├── before/PaymentService.java   권한 확인, 트랜잭션, 결제가 섞여 있음
    └── after
        ├── SecurityAspect.java      권한 확인을 분리
        └── PaymentService.java      결제 처리만 남음

src/test/java/com/codeit/reference
├── ReferenceApplicationTests.java   컨테이너가 시작되는지 확인 (통합 테스트)
├── AspectTests.java                 Aspect가 적용되는지 확인 (통합 테스트)
├── CalcTests.java                   처음 작성해 보는 테스트
└── srp/MemberServiceTest.java       Mock을 사용한 단위 테스트
```

## 실행 방법

```shell
# 테스트 전체 실행
./gradlew test

# 애플리케이션 실행 (종료: Ctrl + C)
./gradlew bootRun
```

IntelliJ에서는 `AspectTests`를 열고 `loggingAspectRunsBeforeOrderService()`를 실행해 보세요. 콘솔에 아래처럼 로그가 핵심 로직보다 먼저 출력됩니다. `OrderService`에는 로그를 출력하는 코드가 없습니다.

```txt
[LOG] createOrder called
주문을 생성합니다.
[LOG] cancelOrder called
주문을 취소합니다.
```

## 교안과 다른 점

- `soc/after/PaymentService`에는 교안의 `@Transactional`을 붙이지 않았습니다. 데이터베이스를 연결한 뒤에 사용하는 애너테이션이기 때문입니다.
- before와 after의 클래스 이름이 같아서 패키지로 구분했습니다. `srp/before/MemberController`의 주소는 `/before/members`입니다.
