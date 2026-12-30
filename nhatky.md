# NHẬT KÝ PHÁT TRIỂN DỰ ÁN: HANYUCARD RPG

> **Ứng dụng học từ vựng tiếng Trung HSK cơ bản hoàn toàn offline, kết hợp cơ chế RPG (nhập vai – cày cấp) cùng linh vật gấu trúc Bào Bào.**

---

## 1. Thông Tin Chung Về Dự Án

* **Tên ứng dụng:** HanyuCard RPG
* **Nền tảng:** Android (minSdk hỗ trợ thiết bị phổ thông và giả lập LDPlayer)
* **Ngôn ngữ lập trình:** Kotlin
* **Giao diện (UI):** Jetpack Compose & Material Design 3
* **Kiến trúc phần mềm:** MVVM (Model – View – ViewModel)
* **Công cụ phát triển:** Android Studio, Gradle Kotlin DSL (`build.gradle.kts`), Java 17
* **Môi trường kiểm thử:** Máy ảo LDPlayer Emulator (cả chế độ xoay ngang & xoay dọc)
* **Repository GitHub:** [https://github.com/renyeong572005-cpu/HanyuCard-Android](https://github.com/renyeong572005-cpu/HanyuCard-Android)

---

## 2. Mục Tiêu & Các Tính Năng Cốt Lõi

HanyuCard RPG được xây dựng nhằm giải quyết khó khăn của người mới bắt đầu học tiếng Trung (nhanh quên mặt chữ Hán, khó phân biệt thanh điệu Pinyin và dễ nản khi học thuộc lòng truyền thống):

1. **Hoạt động hoàn toàn Offline:** Không cần kết nối Internet, toàn bộ dữ liệu từ vựng, tiến độ học tập và hình ảnh đều được lưu cục bộ trên thiết bị.
2. **Thẻ Flashcard 3D Flip trực quan:**
   * Hiệu ứng lật thẻ 3D mượt mà bằng `animateFloatAsState` và `graphicsLayer`.
   * **Mặt trước:** Hiển thị ảnh minh họa chủ đề gấu trúc **Bào Bào**, chữ Hán cỡ lớn, nút ẩn/hiện Pinyin và hệ thống **4 thanh điệu Pinyin tô màu** (*1 Đỏ, 2 Lá, 3 Dương, 4 Tím*).
   * **Mặt sau:** Hiển thị nghĩa tiếng Việt, Pinyin màu, câu ví dụ ngữ cảnh (chữ Hán + Pinyin + nghĩa tiếng Việt).
3. **Phát âm kép TTS Offline (Dual-Speed):**
   * Tích hợp hai tốc độ đọc: **🐢 0.75x (Chậm – luyện nghe rõ từng thanh điệu)** và **🚀 1.0x (Chuẩn – phản xạ giao tiếp)**.
4. **Cơ chế RPG & Linh vật đồng hành Bào Bào:**
   * Người học nhận **+2 EXP** khi lật thẻ và **+10 EXP** khi đánh dấu *Đã thuộc*.
   * Hệ thống thăng cấp rõ ràng: *Tân thủ HSK1 🌱* → *Học viên HSK2 ⚔️* (150 EXP) → *Cao thủ HSK3 🐉* (400 EXP).
   * Dải thông báo linh vật Bào Bào thay đổi biểu cảm (`SLEEPY`, `NEUTRAL`, `HAPPY`, `CHEERING`) cùng bộ câu thoại hài hước `FunnyQuotes` khi trả lời đúng/sai.
5. **Quản lý học tập thông minh:** Phân loại theo 6 chủ đề riêng biệt, học gộp *Tất cả từ vựng*, danh sách *Từ vựng yêu thích*, và *Ôn tập từ chưa thuộc*.

---

## 3. Cấu Trúc Thư Mục Mã Nguồn

Dự án tuân thủ chặt chẽ mô hình **MVVM**, giúp mã nguồn dễ đọc, dễ mở rộng và bảo trì:

```text
app/src/main/
├── java/com/example/hanyucard/
│   ├── data/
│   │   ├── DefaultVocabulary.kt      # Dữ liệu từ vựng mặc định
│   │   └── ProgressRepository.kt     # Lưu trữ tiến độ học offline
│   ├── model/
│   │   └── VocabModels.kt            # Enum TopicId, MascotMood, VocabWord, StudySource, AppProgressState
│   ├── ui/
│   │   ├── components/               # BaoBaoMascot, ToneColoredPinyin
│   │   ├── screens/
│   │   │   ├── HomeScreen.kt         # Màn hình Trang chủ chọn chủ đề & thống kê
│   │   │   ├── FlashcardScreen.kt    # Màn hình học thẻ Flashcard 3D
│   │   │   └── GamesScreen.kt        # Màn hình Đấu Trường mini-game
│   │   ├── theme/                    # Bảng màu Material 3 (Light / Dark Mode)
│   │   ├── HanyuCardViewModel.kt     # Quản lý trạng thái (State) và logic RPG
│   │   └── TopicImages.kt            # Hàm map TopicId -> R.drawable.*
│   ├── util/
│   │   ├── FunnyQuotes.kt            # Kho câu thoại hài hước của Bào Bào
│   │   ├── PinyinTones.kt            # Thuật toán tách và tô màu 4 thanh điệu
│   │   └── TtsManager.kt             # Quản lý phát âm TTS tiếng Trung
│   └── MainActivity.kt               # Điểm khởi chạy ứng dụng
└── res/
    └── drawable/                     # 6 ảnh minh họa chủ đề gấu trúc Bào Bào
        ├── topic_greeting.png
        ├── topic_numbers.png
        ├── topic_shopping.png
        ├── topic_food.png
        ├── topic_family.png
        └── topic_travel.png
```
![Thiết lập dự án 2](images/02-cau-truc-thu-muc.png)
![Thiết lập dự án 2](images/02-cau-truc-thu-muc1.png)


---

## 4. Nhật Ký Chi Tiết Quá Trình Phát Triển & Nâng Cấp

### Giai đoạn 1: Khởi tạo dự án & Xây dựng nền tảng MVVM
* Thiết lập cấu hình `build.gradle.kts` với `compose = true`, `sourceCompatibility` và `targetCompatibility` ở `JavaVersion.VERSION_17`.
* Định nghĩa các mô hình dữ liệu cốt lõi trong `VocabModels.kt`, nổi bật là `enum class TopicId` với 6 chủ đề giao tiếp cơ bản, mỗi chủ đề có tên tiếng Việt, chữ Hán phụ đề, mô tả và mã màu nhấn riêng (`accentHex`).
* Hoàn thiện logic cộng điểm `computeLevel(xp)` và hệ số nhân chuỗi đúng `getComboMultiplier(combo)`.

#### Minh chứng quá trình thiết lập & cấu trúc dự án:


![Prompt yêu cầu kỹ thuật HanyuCard RPG - Phần 1](images/01a-y-tuong-prompt-phan-1.png)
![Prompt yêu cầu kỹ thuật HanyuCard RPG - Phần 2](images/01b-y-tuong-prompt-phan-2.png)
---

### Giai đoạn 2: Thiết kế & Tích hợp bộ 6 ảnh minh họa chủ đề Bào Bào
Để tăng tính thẩm mỹ và giúp não bộ ghi nhớ từ vựng theo hình ảnh trực quan, 6 tài nguyên PNG phong cách 2D dễ thương đã được chuẩn hóa tên (chữ thường, không dấu, dùng dấu gạch dưới `_` theo đúng quy chuẩn Android) và đưa vào `app/src/main/res/drawable/`:

| `TopicId` (Enum) | Tên chủ đề (Tiếng Việt) | Chữ Hán | File ảnh trong `res/drawable/` | Xem trước ảnh |
| :--- | :--- | :---: | :--- | :---: |
| `TopicId.GREETINGS` | Chào hỏi | 问候 | `topic_greeting.png` | <img src="app/src/main/res/drawable/topic_greeting.png" width="90" alt="Chào hỏi"/> |
| `TopicId.NUMBERS` | Số đếm | 数字 | `topic_numbers.png` | <img src="app/src/main/res/drawable/topic_numbers.png" width="90" alt="Số đếm"/> |
| `TopicId.SHOPPING` | Mua sắm | 购物 | `topic_shopping.png` | <img src="app/src/main/res/drawable/topic_shopping.png" width="90" alt="Mua sắm"/> |
| `TopicId.DINING` | Ăn uống | 饮食 | `topic_food.png` | <img src="app/src/main/res/drawable/topic_food.png" width="90" alt="Ăn uống"/> |
| `TopicId.DAILY_LIFE` | Sinh hoạt | 日常 | `topic_family.png` | <img src="app/src/main/res/drawable/topic_family.png" width="90" alt="Sinh hoạt"/> |
| `TopicId.TRAVEL` | Du lịch & Giao thông | 出行 | `topic_travel.png` | <img src="app/src/main/res/drawable/topic_travel.png" width="90" alt="Du lịch"/> |

Sau đó, tạo file helper `ui/TopicImages.kt` để ánh xạ an toàn bằng `when (topicId)`:

```kotlin
package com.example.hanyucard.ui

import com.example.hanyucard.R
import com.example.hanyucard.model.TopicId

fun getTopicImage(topicId: TopicId): Int = when (topicId) {
    TopicId.GREETINGS -> R.drawable.topic_greeting
    TopicId.NUMBERS -> R.drawable.topic_numbers
    TopicId.SHOPPING -> R.drawable.topic_shopping
    TopicId.DINING -> R.drawable.topic_food
    TopicId.DAILY_LIFE -> R.drawable.topic_family
    TopicId.TRAVEL -> R.drawable.topic_travel
}
```

#### Minh chứng viết code & quản lý tài nguyên trong Android Studio:
![Cấu trúc dự án và file TopicImages.kt trong Android Studio](images/04a-android-studio-code.png)
![6 tài nguyên ảnh topic_*.png và Build thành công trong Android Studio](images/04b-android-studio-build-thanh-cong.png)
---

### Giai đoạn 3: Kiểm thử trên LDPlayer & Nhật ký sửa lỗi (Debug Log)

Trong quá trình chạy thực tế trên giả lập LDPlayer, dự án đã gặp và giải quyết triệt để **4 lỗi kỹ thuật quan trọng**:

#### Lỗi 1: Sai vị trí câu lệnh `package` trong `FlashcardScreen.kt`
* **Hiện tượng:** Khi thêm các dòng `import` cho `Image`, `ContentScale`, `painterResource`, chúng bị đặt phía trên dòng `package com.example.hanyucard.ui.screens` khiến trình biên dịch Kotlin báo lỗi cú pháp.
* **Cách khắc phục:** Di chuyển toàn bộ các câu lệnh `import` xuống dưới dòng `package` theo đúng quy chuẩn của Kotlin.

#### Lỗi 2: Ảnh gấu trúc bị cắt đầu và chữ Hán bị che trên màn hình ngang LDPlayer
* **Hiện tượng:** Khi chạy LDPlayer ở chế độ màn hình ngang, thẻ Flashcard có chiều cao hạn chế. Thuộc tính `.height(145.dp)` kết hợp `ContentScale.Crop` làm ảnh chiếm quá nhiều không gian dọc, cắt mất phần tai/đầu nhân vật và đẩy chữ Hán `你好` tràn ra ngoài khung.
* **Cách khắc phục:**
  * Thay `.height(145.dp)` bằng **`.weight(1f)`** để ảnh tự động co giãn theo phần không gian trống thực tế bên trong thẻ.
  * Đổi `ContentScale.Crop` sang **`ContentScale.Fit`** để luôn hiển thị trọn vẹn chú gấu trúc Bào Bào mà không bị méo hay cắt xén.
  * Giảm nhẹ cỡ chữ Hán xuống `50.sp` và tối ưu `padding` trên mặt trước thẻ giúp giao diện cân đối trên cả màn hình dọc lẫn ngang.

#### Lỗi 3: Mọi từ vựng đều hiện chung ảnh "Chào hỏi" khi học mục "Tất cả từ vựng"
* **Hiện tượng:** Khi người dùng mở chế độ **Tất cả từ vựng** (ví dụ thẻ `一 / yī`, `千 / qiān` thuộc chủ đề *Số đếm*), ứng dụng vẫn hiển thị ảnh `topic_greeting.png`.
* **Nguyên nhân:** `FlashcardScreen.kt` ban đầu gọi `getTopicImage(source.label())`. Do `source.label()` trả về chuỗi `"Tất cả từ vựng"`, hàm dò từ khóa không khớp nên tự động rơi vào nhánh mặc định `else -> R.drawable.topic_greeting`.
* **Cách khắc phục:** Đổi sang truyền trực tiếp chủ đề của **từng từ vựng đang hiển thị** (`current.topicId`) thay vì nguồn danh sách (`source.label()`).

#### Lỗi 4: Xung đột kiểu dữ liệu `Argument type mismatch`
* **Hiện tượng:** Khi truyền `current.topicId` vào hàm `getTopicImage(category: String)` và `contentDescription`, trình biên dịch báo lỗi `Argument type mismatch` (dòng 260–261) vì `topicId` thực chất có kiểu **`enum class TopicId`**, không phải `String`.
* **Cách khắc phục:** Nâng cấp chữ ký hàm `getTopicImage(topicId: TopicId)` trong `TopicImages.kt` dùng `when (topicId)` trực tiếp (loại bỏ hoàn toàn rủi ro gõ sai từ khóa tiếng Việt/tiếng Anh), đồng thời đặt `contentDescription = current.topicId.titleVi`.

#### Minh chứng quá trình Build APK thành công:
![Build APK thành công](images/04b-android-studio-build-thanh-cong.png)

---

### Giai đoạn 4: Đóng gói APK, Kiểm thử tổng thể & Đẩy lên GitHub
* Thực hiện **Build → Generate App Bundles or APKs → Generate APKs** trên Android Studio, thu được kết quả **`BUILD SUCCESSFUL`** (không còn lỗi biên dịch).
* Kéo thả file `app-debug.apk` mới từ `app/build/outputs/apk/debug/` vào **LDPlayer** để cài đè phiên bản cũ.
* Kiểm thử toàn bộ các luồng người dùng:
  * ✅ Lật thẻ 3D mượt mà, cộng đúng **+2 EXP**.
  * ✅ Đánh dấu *Đã thuộc* cộng đúng **+10 EXP**, cập nhật câu thoại Bào Bào.
  * ✅ Chế độ **Tất cả từ vựng** tự động đổi đúng 6 ảnh minh họa tương ứng với từng `TopicId`.
  * ✅ Ảnh và chữ Hán hiển thị đầy đủ, sắc nét, không bị cắt ở cả màn hình ngang lẫn dọc.
* Lưu ảnh chụp màn hình hoàn chỉnh và đẩy toàn bộ mã nguồn lên GitHub repository `HanyuCard-Android`.

#### Minh chứng ứng dụng HanyuCard RPG chạy thực tế trên giả lập LDPlayer:
#### App chạy giả lập như điện thoại

![Giao diện HanyuCard RPG chạy thực tế](images/05-app-chay-tren-dien-thoai.png)
 





#### Giao diện app

![Icon ứng dụng HanyuCard trên màn hình LDPlayer](images/05a-ldplayer-icon-app.png)
![Giao diện Trang chủ lúc mới bắt đầu - Tân thủ HSK1](images/05b-trang-chu-tan-thu-hsk1.png)
![Giao diện Trang chủ sau khi học xong 42/42 từ - Cao thủ HSK3](images/05c-trang-chu-cao-thu-hsk3.png)
![Giao diện Đấu Trường Phản Xạ - Trắc nghiệm & Ghép cặp](images/05d-dau-truong-phan-xa.png)


---

## 5. Hướng Dẫn Cài Đặt & Chạy Thử

1. **Tải mã nguồn từ GitHub:**
   ```bash
   git clone https://github.com/renyeong572005-cpu/HanyuCard-Android.git
   ```
2. **Mở bằng Android Studio:** Chọn **Open** → trỏ vào thư mục `HanyuCard`, chờ quá trình **Gradle Sync** hoàn tất.
3. **Biên dịch file APK:** Vào menu **Build → Generate App Bundles or APKs → Generate APKs**.
4. **Cài đặt và trải nghiệm:** Mở thư mục `app/build/outputs/apk/debug/`, kéo thả file `app-debug.apk` vào **LDPlayer** (hoặc copy sang điện thoại Android để cài đặt trực tiếp).