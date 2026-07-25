# Coding Test 연습

Java로 백준(BOJ) / 프로그래머스 문제를 풀며 연습하는 저장소입니다.

## 구조

문제 풀이는 [BaekjoonHub](https://chromewebstore.google.com/detail/baekjoonhub/ccnbcgikkjijjblpfaggghhpgikcinal) 크롬 확장을 통해 자동으로 커밋됩니다.
문제를 맞히면 확장이 사이트/난이도 기준 폴더 구조를 자동 생성하고, 소스코드와 원본 문제 설명을 이 저장소에 커밋합니다.

```
백준/
  <난이도>/
    <난이도 세부>/
      <문제번호>. <문제이름>/
        <문제번호>.java   # 내 풀이
        README.md         # 원본 문제 설명 (자동 생성)
프로그래머스/
  <레벨>/
    ...
```

## 풀이노트

문제를 풀고 나면 각 문제 폴더의 `README.md`(BaekjoonHub가 자동 생성한 문제 설명 파일) 아래에
풀이노트 섹션을 추가합니다. 형식은 아래와 같습니다.

```
## 핵심 아이디어
## 접근 방법
## 시간복잡도
## 사용된 Java 문법/기능
## 배운 점
```

틀만 자동으로 넣고 싶으면 아래 스크립트를 사용합니다.

```powershell
scripts\New-Note.ps1 -Path "백준\Bronze\Bronze 5\1000. A+B"
```

내용은 직접 채우거나, Claude에게 "이 폴더 풀이노트 초안 써줘"라고 요청해 코드 분석 기반 초안을 받은 뒤 검토/수정합니다.

## BaekjoonHub 설정

1. 크롬 웹스토어에서 BaekjoonHub 설치
2. 확장에서 GitHub 로그인 후 이 저장소(`coding-test`)를 대상 저장소로 지정
3. 백준/프로그래머스에서 문제를 풀면 자동으로 이 저장소에 커밋됨
4. 로컬 폴더에도 반영하려면 `git pull`
