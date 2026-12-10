Markdown

# StarCue
지역별 별 관측 포인트 및 기상, 광공해 조건 안내 웹/앱 프로젝트

## 개발 환경
- DB Server : 노트북 MySQL ('starcue_dev')
- Dev Tools : VS Code, Git/GitHub, DBeaver Community, Bruno

## 환경 변수 ('.env')
'.env.example'을 복사해 '.env'를 생성하고 아래 키 값을 설정합니다.

'''env
APP_ENV=development
APP_HOST=0.0.0.0
APP_PORT=8000

DB_HOST=192.168.19.123
DB_PORT=3306
DB_NAME=starcue_dev
DB_USER=starcue_user
DB_PASSWORD=your_password