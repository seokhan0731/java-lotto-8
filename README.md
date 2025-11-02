# java-lotto-precourse
---

# #0. 프로젝트 소개

---
해당 프로젝트는 우아한 테크코스 8기 프리코스 3주차 과제입니다.

사용자로부터 로또 구입 금액을 입력받아 로또를 발급하고, 당첨 번호와 보너스 번호를 비교하여 당첨 결과 및 수익률을 계산하는 콘솔 기반의 프로젝트입니다.

---

# #1. 구현 기능 목록

- [x] 사용자로부터 구입금액을 입력받습니다.
- [x] 사용자로부터 쉼표를 기준으로 당첨 번호를 입력받습니다.
- [x] 사용자로부터 보너스 번호를 입력받습니다.
- [x] 발행한 로또 당 추첨된 번호를 포맷에 맞추어 출력합니다.
- [x] 당첨 결과를 포맷에 맞추어 출력합니다.
- [x] 수익률을 포맷에 맞추어 출력합니다.
- [x] 구입 금액에 해당하는 만큼 로또를 발행합니다.
- [x] 당첨 결과를 계산합니다.
- [x] 수익률을 계산합니다.

---

# #2. 예외 처리

- [x] 구입 금액의 입력이 숫자로만 구성된 것이 아닌 경우, IllegalArgumentException을 발생시킵니다.
- [x] 구입 금액이 1.000원으로 나누어 떨어지지 않는 경우, IllegalArgumentException을 발생시킵니다.
- [x] 구입 금액이 양수가 아닌 경우, IllegalArgumentException을 발생시킵니다.
- [x] 당첨 번호의 입력이 숫자와 쉼표로만 구성된 것이 아닌 경우, IllegalArgumentException을 발생시킵니다.
- [x] 당첨 번호의 입력이 1~45 사이의 숫자가 아닌 경우, IllegalArgumentException을 발생시킵니다.
- [x] 당첨 번호의 입력이 쉼표로 구분되지 않은 경우, IllegalArgumentException을 발생시킵니다.
- [x] 당첨 번호의 입력이 6개 이상인 경우, IllegalArgumentException을 발생시킵니다.
- [x] 당첨 번호의 입력이 중복되는 경우, IllegalArgumentException을 발생시킵니다.
- [x] 보너스 번호의 입력이 숫자로만 구성된 것이 아닌 경우, IllegalArgumentException을 발생시킵니다.
- [x] 보너스 번호의 입력이 1~45 사이의 숫자가 아닌 경우, IllegalArgumentException을 발생시킵니다.
- [x] 보너스 번호의 입력이 당첨 번호와 중복되는 경우, IllegalArgumentException을 발생시킵니다.