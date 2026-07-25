<#
.SYNOPSIS
  문제 폴더의 README.md 아래에 풀이노트 틀(핵심 아이디어/접근 방법/시간복잡도/사용된 Java 문법/배운 점)을 추가합니다.

.EXAMPLE
  .\New-Note.ps1 -Path "백준\Bronze\Bronze 5\1000. A+B"
#>
param(
    [Parameter(Mandatory = $true)]
    [string]$Path
)

if (-not (Test-Path $Path)) {
    Write-Error "폴더를 찾을 수 없습니다: $Path"
    exit 1
}

$readmePath = Join-Path $Path "README.md"

if (-not (Test-Path $readmePath)) {
    New-Item -ItemType File -Path $readmePath | Out-Null
}

$existing = Get-Content -Path $readmePath -Raw -Encoding UTF8 -ErrorAction SilentlyContinue
if ($existing -match "## 핵심 아이디어") {
    Write-Host "이미 풀이노트 틀이 존재합니다: $readmePath"
    exit 0
}

$template = @"

---

## 핵심 아이디어


## 접근 방법


## 시간복잡도

<!-- 개념 자체 설명은 반복하지 말고 ../../../개념정리/시간복잡도.md 링크로 대체 -->

## 사용된 Java 문법/기능

<!-- 새로운 문법/개념이면 ../../../개념정리/ 에 파일로 추가하고 여기서는 링크만 -->

## 배운 점

"@

Add-Content -Path $readmePath -Value $template -Encoding utf8
Write-Host "풀이노트 틀을 추가했습니다: $readmePath"
