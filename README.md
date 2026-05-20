# Lab 15 — Git Workflow + GitHub Actions CI/CD

**Хичээл:** F.CSM311 Программ хангамжийн бүтээлт  
**Оюутан:** `<Б. Аззаяа>`  
**Оюутны дугаар:** `<B242270803>`

---

## Төслийн бүтэц

```
lab15-starter/
├── pom.xml                          # Maven тохиргоо + JaCoCo plugin
├── README.md
├── .github/
│   ├── dependabot.yml               # Бонус: автомат хамаарал шинэчлэлт
│   └── workflows/
│       ├── ci.yml                   # Үндсэн CI (matrix Java 17 + 21)
│       ├── commitlint.yml           # Бонус: Conventional Commits шалгалт
│       └── release.yml              # Бонус: tag-ийн Release workflow
└── src/
    ├── main/java/lab/
    │   ├── Calculator.java          # Нэмэх, хасах, үржүүлэх, хуваах
    │   └── StringUtils.java         # reverse, isBlank, capitalize
    └── test/java/lab/
        ├── CalculatorTest.java      # 6 тест
        └── StringUtilsTest.java     # 13 тест (reverse-д 7 тест орсон)
```

---

## Локал build ажиллуулах

```bash
# Бүх тест + JaCoCo coverage тайлан
mvn -B clean verify

# Тайлан харах (browser-д нээх)
open target/site/jacoco/index.html   # macOS
xdg-open target/site/jacoco/index.html  # Linux
```

---

## CI Pipeline

| Job | Тайлбар |
|-----|---------|
| `build-test (17)` | Java 17 дээр `mvn verify` ажиллуулна |
| `build-test (21)` | Java 21 дээр `mvn verify` ажиллуулна |

Coverage ≥ 70% байх ёстой — эс тэгвэл CI fail болно.

---

## Branch Protection (main)

- PR шаардагдана (шууд push хориотой)
- 1 approve шаардагдана
- `build-test (17)` ба `build-test (21)` ногоон байх ёстой
- Linear history (squash merge)

---

## Хэрхэн оруулах

```bash
# Feature branch үүсгэх
git checkout -b feature/my-feature

# Ажил хийх...
git add .
git commit -m "feat: add my feature"
git push -u origin feature/my-feature

# GitHub-д PR нээх
```

---

## Release гаргах (Бонус)

```bash
git tag v1.0.0
git push origin v1.0.0
# → Release workflow автоматаар ажиллана
```
 
## Reverse String Feature 
