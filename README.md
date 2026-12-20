# Лаб 15 — Git workflow, PR review, CI

## Оюутны мэдээлэл

- Нэр: B.Anar
- Оюутны код: B170910823

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

## Орчны хувилбар

`results/baseline-verify.txt`-д хадгалсан бодит гаралт:

```text
openjdk version "17.0.21.0.2" 2026-10-22 LTS
Apache Maven 3.9.16 (2bdd9fddda4b155ebf8000e807eb73fd829a51d5)
Java version: 17.0.21.0.2, vendor: Microsoft
OS name: "windows 11", version: "10.0", arch: "amd64"
```

Энэ Maven төсөл нь `Calculator`-ийн дөрвөн арифметик үйлдэл болон CI-ийн гурван хаалгыг агуулна.

## Хамгаалагдсан `main`

`main` руу PR-ээр л нэгтгэхээр хамгаалсан: `build` status check заавал ногоон, branch шинэ байх шаардлагатай, approval-ийн тоо 0 (solo workflow), force-push болон branch устгал хаалттай, bypass эрх олгоогүй. Администраторуудад ч хамгаалалт үйлчилнэ. Шууд push-ийн бодит татгалзсан гаралт [`results/protected-main-push.txt`](results/protected-main-push.txt)-д байна: “Changes must be made through a pull request” болон “Required status check `build` is expected.”

## PR-ууд ба шалгалтын үр дүн

| PR | Өөрчлөлт | Түүх ба үр дүн |
|---|---|---|
| [#1 — Add tested multiply and divide operations](https://github.com/aruuneg/lab15-sqat/pull/1) | `multiply`, `divide` болон эерэг, тэг, сөрөг, тэг хуваагчийн тестүүд. | 12 тест, Checkstyle 0 зөрчил, JaCoCo босго хангагдсан; CI ногоон. Self-review-ийн хоёр саналд сөрөг баруун operand болон сөрөг divisor-ийн тест нэмээд хоёр thread-ийг хариулж шийдвэрлэсэн. |
| [#2 — Add percent operation through CI gates](https://github.com/aruuneg/lab15-sqat/pull/2) | `percentOf` ба хоёр тест. | Тусдаа commit-уудаар эхний Checkstyle улаан, style-only засварын дараах JaCoCo улаан, дараа нь 14 тесттэй ногоон build-ийг хадгалсан. Эцсийн CI ногоон. |

### Review-ийн олдвор ба хариу

| Олдвор | Хариу |
|---|---|
| `multiply`-ийн тестэд зөвхөн зүүн operand сөрөг байсан. | `multiplyNegativeSecondOperand` нэмсэн; `multiply(3, -4) == -12`. |
| `divide`-ийн тестэд зөвхөн dividend сөрөг байсан. | `divideNegativeDivisorTruncatesTowardZero` нэмсэн; `divide(10, -3) == -3`. |

Бүрэн checklist болон review-ийн үнэн зөв цагийн тэмдэглэл [`review-ai.md`](review-ai.md)-д байна. Review PR нээгдсэнээс 29 минут 16 секундын дараа эхэлсэн тул handout-ийн нэг цагийн SOLO завсарлага хангагдаагүй; оюутан энэ зөрүүг багшид хэлэхээ мэдэгдсэн.

## CI-ийн гурван хаалга ба бодит улаан гаралт

`mvn -B verify` Maven-ийн `validate` үеэр Checkstyle, `test` үеэр Surefire, `verify` үеэр JaCoCo report/check ажиллуулна. `mvn -B clean verify` эхлээд өмнөх `target/`-ийг цэвэрлээд эдгээр үе шатыг дахин ажиллуулна.

1. **Checkstyle-ийн эхний улаан:** зориудын `Percent_Of`, хаалтгүй `if`, операторын зай дутуугээс 6 зөрчил. Бодит log: [`results/pr2-checkstyle-red.txt`](results/pr2-checkstyle-red.txt); PR CI: [`results/pr2-ci-checkstyle-red.txt`](results/pr2-ci-checkstyle-red.txt). Товч алдаа: `Name 'Percent_Of' must match pattern`, `'if' construct must use '{}'s`, мөн `'*'` ба `'/'` операторын өмнө/дараа зай дутуу.
2. **Style-only засварын дараах JaCoCo улаан:** Checkstyle 0 зөрчил, 12 тест ногоон боловч `lines covered ratio is 0.70, but expected minimum is 0.80`. Бодит log: [`results/pr2-coverage-red.txt`](results/pr2-coverage-red.txt); PR CI: [`results/pr2-ci-coverage-red.txt`](results/pr2-ci-coverage-red.txt).
3. **Эцсийн ногоон:** хоёр percent тест нэмснээр `mvn -B clean verify` 14 тесттэй амжилттай дуусаж, JaCoCo босго хангагдсан. Бодит log: [`results/pr2-verify-green.txt`](results/pr2-verify-green.txt); PR CI: [`results/pr2-final-ci.txt`](results/pr2-final-ci.txt). Илгээхийн өмнө GitHub-оос цоо шинэ clone хийж ижил 14 тесттэй `mvn -B clean verify`-ийг давтаж амжилттай шалгасан: [`results/clean-clone-verify.txt`](results/clean-clone-verify.txt).

## Үр дүнгийн файлууд

`results/`-д baseline ба feature-ийн local build, PR CI, protected-main-ийн татгалзсан push, Checkstyle/JaCoCo-ийн улаан гаралт, эцсийн ногоон build болон clean-clone-ийн текстэн нотолгоо бий. Одоогийн log файлуудад орчны хувийн замыг `<redacted-maven-agent>` болон `<workspace>` гэж халхалсан. Эхний PR commit-ийн өмнөх хувилбар дахь зам public Git history-д хэвээр үлдсэн; no-force-push шаардлагыг зөрчихгүйн тулд history-г rewrite хийгээгүй.

## Дүгнэлт

Starter-ийн ногоон дөрвөн тест зөвхөн бэлэн `add` болон `subtract` үйлдлийг шалгаж байсан тул шинэ үйлдлийн алдааг олох боломжгүй байв. Шинэ үйлдлүүдэд тест бичихэд тэг хуваагч болон сөрөг бүхэл хуваалтын зан төлөв ил тод шалгагдсан. Checkstyle-ийн улаан үр дүн нь буруу нэршил, хаалт, whitespace-ийг `validate` шатанд барьсан. Зөвхөн style засахад JaCoCo 70% гарсан нь хэв маяг зөв байх нь тестийн хамралт хангалттай гэсэн үг бишийг харуулсан. Хоёр percent тест нэмсний дараа бүх 14 тест ногоон болж, хамралтын хаалга давсан. Inline review саналуудаар хоёр сөрөг operand байрлалыг нэмж шалгаад хэлэлцүүлгийг шийдвэрлэсэн. Branch protection, PR-ийн улаанаас ногоон түүх, текстэн нотолгоо нь ижил workflow-г бодит багийн өөрчлөлтөд хэрэглэх дадал боллоо.
