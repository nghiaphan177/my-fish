# GAME DESIGN DOCUMENT: BỘ TÀI LIỆU ĐẶC TẢ HỆ THỐNG AQUARIUM
**Module:** Nông trại Cá (Aquarium Core)
**Version:** 1.0.0
**Status:** Draft / Technical Blueprint

---

## I. HỆ THỐNG TÀI NGUYÊN (ECONOMY & CURRENCIES)
Game vận hành dựa trên 3 luồng tài nguyên chính, Backend cần thiết kế bảng `user_wallets` để lưu trữ riêng biệt nhằm chống lạm phát.

| Loại Tiền Tệ | Phân Loại | Nguồn Gốc (Faucet) | Điểm Tiêu Hao (Sink) |
| :--- | :--- | :--- | :--- |
| **Vàng (Gold)** | Soft Currency | Thu hoạch từ cá, Bán cá rác, Nhiệm vụ ngày. | Mua Thức ăn thường, Mua Decor thường, Phí lai tạo. |
| **Kim Cương (Gem)** | Hard Currency | Nạp thẻ (IAP), Thành tựu (Achievements). | Mua Thuốc tăng trưởng, Mở rộng Slot bể ngay lập tức, Mua Decor Premium. |
| **Tim (Heart)** | Social Currency | Sang nhà bạn bè dọn rác, cho cá bạn ăn, Tặng quà. | Đổi vé Gacha Cửa hàng Tình bạn, Mua background bể cá. |
| **Ngọc Trai (Pearl)** | Upgrade Material | Rớt từ cá Tier 3+, Hoàn thành chuỗi Nhiệm vụ. | Chế tạo thuốc đột biến, Nâng cấp cấp độ Bể. |

---

## II. HỆ THỐNG NHÂN VẬT (NPCs & LORE TƯƠNG TÁC)
Không để màn hình chỉ có cá bơi lội, cần các NPC để dẫn dắt cốt truyện và tạo các sự kiện ngẫu nhiên (Dynamic Events).

### 1. Trưởng Lão Rùa (Tutorial & Quest Master)
*   **Vị trí:** Xuất hiện ở góc trái bể khi có nhiệm vụ mới.
*   **Chức năng:** Hướng dẫn tân thủ (NPE - New Player Experience). Cung cấp hệ thống Nhiệm vụ Cốt truyện (Milestone Quests).
*   **Tính cách:** Chậm chạp, thông thái. Các text hội thoại (Dialogue) luôn có hint ẩn về cách lai tạo cá xịn.

### 2. Thương Nhân Mực (Daily Shop)
*   **Vị trí:** Bơi lơ lửng ở khu vực giao diện Shop.
*   **Chức năng:** Bán Thức ăn, Thuốc chữa bệnh, và các mảnh Decor cơ bản. 
*   **Refresh Logic (BE):** Cửa hàng tự động làm mới lúc 00:00 (Daily Reset) và 12:00. Có nút bấm "Làm mới ngay" tốn 20 Kim Cương.

### 3. Hải Tặc Cua (Black Market / Ngẫu nhiên)
*   **Vị trí:** Bò ngang qua đáy bể ngẫu nhiên từ 1-2 lần/ngày, tồn tại trong 30 phút.
*   **Chức năng:** Bán các "Trứng cá bí ẩn" hoặc "Đá đột biến" với giá Vàng cực đắt (Sink Vàng) hoặc Kim Cương giảm giá. Cần thiết kế Redis pub/sub để đẩy event xuất hiện Hải Tặc xuống các sessions đang online.

---

## III. GIẢI PHẪU THỰC THỂ CÁ (FISH ENTITIES IN-DEPTH)

Cá không chỉ có Tier. Để có hàng vạn ngoại hình khác nhau, chúng ta sử dụng hệ thống **Module Gen Di Truyền (DNA System)**.

### 1. Hệ thống Gen (DNA Strings)
Một con cá được cấu tạo từ 4 bộ phận, mỗi bộ phận là 1 chuỗi mã gen (vd: `HEAD_01-BODY_12-TAIL_04-COLOR_09`).
*   **Đầu (Head):** Quyết định Tốc độ ăn mồi.
*   **Thân (Body):** Quyết định Sản lượng Vàng/Giờ.
*   **Đuôi (Tail):** Quyết định Tốc độ bơi (Tránh bệnh tật).
*   **Màu sắc (Pattern/Color):** Chỉ mang tính thẩm mỹ, nhưng nếu sưu tầm đủ Bộ Màu (Collection) sẽ được thưởng Kim Cương.

### 2. Vòng Đời & Trạng Thái Tâm Lý
Cá sống và cảm nhận môi trường xung quanh. Backend cần lưu trữ các Biến trạng thái (State Variables).

#### A. Cấp độ Trưởng thành (Growth Phases)
1.  **Trứng (Egg):** Nằm im dưới đáy. Thời gian nở: 10 phút -> 24h (Tùy Tier). Bấm vào trứng hiện thanh countdown.
2.  **Cá Bột (Fry):** Rất dễ chết. Nếu Đói quá 2 giờ sẽ chết. Chưa sinh ra Vàng.
3.  **Cá Nhi Đồng (Juvenile):** Bắt đầu sinh Vàng (50% công suất).
4.  **Trưởng Thành (Adult):** 100% công suất sinh Vàng. Đủ điều kiện để mang đi Lai tạo (Breeding).
5.  **Lão Làng (Elder):** Xảy ra khi cá đạt max Level. Ngừng sinh Vàng, nhưng thỉnh thoảng rớt ra "Ngọc Trai".

#### B. Trạng thái Tâm lý (Mood)
*   **Hạnh phúc (Happy):** Bể sạch, ăn no. Sản lượng x1.2. Có biểu tượng mặt cười.
*   **Bình thường (Normal):** Mặc định.
*   **Căng thẳng (Stressed):** Xảy ra khi bể quá đông (Vượt Capacity), hoặc bể bẩn (Độ bẩn > 70%). Giảm 50% sản lượng, cá bơi loạn xạ, ngừng tăng EXP.
*   **Bệnh (Sick):** Bơi ngửa, nổi bong bóng xanh. Sản lượng = 0. Phải mua "Thuốc kháng sinh" từ Shop Mực để chữa.

---

## IV. QUẢN LÝ MÔI TRƯỜNG BỂ (AQUARIUM ENVIRONMENT)

Đây là không gian tương tác (Interactive Space). Thiết kế theo dạng Lưới (Grid-based 2.5D Isometric) để dễ quản lý tọa độ.

### 1. Chỉ số Bể cá
*   **Độ Sạch (Cleanliness):** Thang điểm 0 - 100.
    *   Mỗi 1 giờ, Độ sạch giảm 2 điểm. Mỗi con cá ị ra rác làm giảm thêm 0.5 điểm/giờ.
    *   Khi Độ sạch < 30: Kính bể mờ đi (UI Effect), rêu xanh mọc lên, cá chuyển trạng thái Stressed.
    *   **Thao tác:** User phải cầm công cụ "Bọt biển" chà lên màn hình để dọn dẹp, hồi lại Độ sạch = 100 (nhận chút Vàng và EXP).
*   **Điểm Trang Trí (Deco Score):** 
    *   Mỗi món Decor đặt vào bể cộng điểm Deco. Điểm này quyết định giới hạn Level tối đa của Bể.

### 2. Phân loại Vật phẩm Trang trí (Decor)
*   **Nền (Background):** Ảnh nền tĩnh hoặc động. 
    *   *VD: Nền Rạn San Hô (Buff 5% tỉ lệ lai ra cá Đỏ).*
*   **Cảnh vật (Scenery):** Đá, Tàu đắm, Rương báu. Đặt trên lưới đáy bể (Floor Grid). Cá có thể bơi lẩn trốn vào (Cần AI Pathfinding nhẹ trên FE).
*   **Thực vật (Plants):** Rong biển. Sinh ra các bóng khí oxy (Oxygen bubbles) ngẫu nhiên, user click vào bóng khí được cộng Vàng lẻ.

---

## V. HỆ THỐNG NHIỆM VỤ & THÀNH TỰU (QUESTS & ACHIEVEMENTS)

Kiến trúc Event-Driven cực kỳ phù hợp ở đây. Mọi thao tác (Cho ăn, Lai tạo, Thu hoạch) đều sinh event để đập vào Kafka, sau đó Service Nhiệm vụ sẽ hứng để cộng tiến độ.

### 1. Nhiệm vụ Hàng Ngày (Daily Quests)
Reset lúc 00:00. Khuyến khích vòng lặp Core Loop.
*   *Nông Dân Chăm Chỉ:* Cho cá ăn 10 lần. (Thưởng: 500 Vàng, 1 Thức ăn cao cấp).
*   *Bàn Tay Vàng:* Dọn dẹp bể 2 lần. (Thưởng: 200 Vàng, 10 Tim).
*   *Nhà Lai Tạo:* Thực hiện 1 lần lai tạo thành công. (Thưởng: 1 Đá Xúc Tác).
*   *Hoàn thành 3/3 Nhiệm vụ:* Thưởng Rương Daily (Chứa 10 Kim Cương).

### 2. Nhiệm vụ Cốt Truyện (Milestone / Story Quests)
Không reset. Là kim chỉ nam cho sự phát triển của user.
*   *VD 1:* Đạt Level Bể cá cấp 10.
*   *VD 2:* Sở hữu 5 con Cá Tier 3.
*   *VD 3:* Mở khóa toàn bộ Bách Khoa Toàn Thư (Fish Index) của hệ Thủy.

### 3. Sổ Tay Lai Tạo (Bách Khoa Toàn Thư - Fish Index)
Một tính năng Collection (Sưu tầm). Mỗi khi lai ra một chủng cá mới (Dựa trên ID Chuỗi Gen hoặc Template ID), tự động thắp sáng bóng của con cá đó trong Sổ Tay. Thu thập đủ một Bộ sưu tập (VD: Bộ Cá Biển Sâu) sẽ được thưởng Gem lớn.

---

## VI. TƯƠNG TÁC XÃ HỘI (SOCIAL & FRIEND SYSTEM)
Cơ chế Viral và lôi kéo người chơi quay lại game.

### 1. Hệ thống Bạn bè (Friend List)
*   **Giới hạn:** Tối đa 50 bạn bè.
*   **Feed Board:** Lưu lịch sử (VD: "Người chơi A vừa lai tạo thành công Cá Rồng 5★" - Kích thích sự ghen tị và động lực).

### 2. Hành động Sang Nhà (Visit Interactions)
*   **Dọn dẹp hộ:** Nếu bể của bạn bè đang bẩn (< 50 Độ Sạch), user có thể chà kính hộ. Bạn bè nhận thông báo, user nhận "Tim".
*   **Cứu đói:** Bơm 1 lần thức ăn nếu cá bạn đang ngắc ngoải (Nhận được rất nhiều Tim).
*   **Ăn trộm (Steal):** 
    *   Chỉ trộm được số Vàng *đã sinh ra nhưng chưa được thu hoạch* nằm trên đầu con cá. 
    *   Tỉ lệ thành công 70%. Nếu thất bại (Bị Chó biển cắn), user sẽ bị rớt lại một số Vàng đền bù cho chủ nhà.

---

## VII. MINI-GAMES / DYNAMIC EVENTS LÚC AFK
Để tránh việc user cho ăn xong rồi thoát game ngay (Phiên chơi quá ngắn), cần giữ chân họ trên màn hình.

*   **Bong Bóng Trôi Nổi (Tap Bubble):** Ngẫu nhiên 15-30 phút sẽ có bong bóng chứa Vàng hoặc Ngọc trai nổi lên từ đáy. Phải tap nhanh trước khi nó vỡ trên mặt nước.
*   **Bạch Tuộc Tấn Công:** Màn hình rung lắc, một con bạch tuộc thò xúc tu vào định bắt cá. User phải click liên tục 20 lần vào xúc tu để đuổi nó đi. Thành công nhận thưởng, thất bại cá bị chuyển sang trạng thái Stressed.

---

# PHẦN 1: THUẬT TOÁN GEN DI TRUYỀN & ĐỘT BIẾN (DNA BREEDING ALGORITHM)
Thuật toán này mô phỏng phép lai chéo (Crossover) và đột biến (Mutation) trong Genetic Algorithm, được tinh chỉnh để áp dụng cho game gacha.

### 1. Cấu trúc DNA của Cá (Java POJO)
Mỗi con cá lưu trữ DNA dưới dạng một chuỗi hoặc Object (sẽ map thành JSONB dưới DB).

```java
public class FishDNA {
    private String head;   // VD: "H_SHARK_T3" (Đầu cá mập, Tier 3)
    private String body;   // VD: "B_GOLD_T2"
    private String tail;   // VD: "T_SWORD_T4"
    private String color;  // VD: "C_RED_T1"
    
    // Thuộc tính ẩn quyết định Tỉ lệ sinh ra Cá Chiến 6★
    private double heroGenePotential; 
}
```

### 2. Logic Lai Tạo (Breeding Engine)
Khi server nhận request lai tạo `breed(fishA, fishB, aquariumLevel, catalystItem)`, luồng xử lý diễn ra như sau:

```java
public FishEntity breedFish(FishEntity dad, FishEntity mom, int aquaLevel, double itemBuff) {
    FishDNA childDNA = new FishDNA();
    double baseMutationRate = calculateMutationRate(dad.getLevel(), mom.getLevel(), aquaLevel) + itemBuff;

    // Bước 1: Lai ghép từng bộ phận (50/50 từ Bố hoặc Mẹ)
    childDNA.setHead(roll5050() ? dad.getDna().getHead() : mom.getDna().getHead());
    childDNA.setBody(roll5050() ? dad.getDna().getBody() : mom.getDna().getBody());
    childDNA.setTail(roll5050() ? dad.getDna().getTail() : mom.getDna().getTail());
    
    // Màu sắc có tỉ lệ trộn màu (VD: Đỏ + Xanh = Tím)
    childDNA.setColor(blendColors(dad.getDna().getColor(), mom.getDna().getColor()));

    // Bước 2: Roll Đột Biến cho TỪNG bộ phận
    applyMutation(childDNA, baseMutationRate);

    // Bước 3: Tính toán Tier tổng của con cá sinh ra
    int childTier = calculateFinalTier(childDNA);

    // Bước 4: Roll Siêu Đột Biến (Sinh ra Cá Chiến 6★)
    if (rollHeroJackpot(childTier, baseMutationRate)) {
        return generateHeroFish(childDNA); // Chuyển hóa thành Cá Chiến
    }

    return createStandardFish(childDNA, childTier);
}

private void applyMutation(FishDNA dna, double mutationRate) {
    // Nếu trúng RNG đột biến, bộ phận đó sẽ được upgrade lên 1 Tier
    if (Math.random() < mutationRate) dna.setHead(upgradePartTier(dna.getHead()));
    if (Math.random() < mutationRate) dna.setBody(upgradePartTier(dna.getBody()));
    // Tương tự cho Tail...
}
```
Điểm mấu chốt của thuật toán: Bằng cách tách nhỏ việc lai tạo ra từng bộ phận, FE sẽ render được những con cá cực kỳ dị (Đầu cá mập, thân cá vàng) khiến user thích thú sưu tầm, thay vì chỉ random ra 1 nguyên mẫu cá cố định.

---

# PHẦN 2: THIẾT KẾ DATABASE SCHEMA (POSTGRESQL)
Tận dụng sức mạnh của JSONB trong PostgreSQL để dẹp bỏ việc phải tạo quá nhiều bảng join, tối ưu cho tốc độ query.

### 1. Hệ thống Thực thể Cá (Fish Entities)
Bảng này lưu trữ trạng thái sống của từng con cá trong bể.

| Column Name | Data Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `id` | UUID | PK | ID định danh cá. |
| `user_id` | UUID | FK, Index | Thuộc về user nào. |
| `tier` | INT | Check (1-6) | Độ hiếm (Tier 6 là Cá Chiến). |
| `dna_sequence` | JSONB | | Lưu trữ object FishDNA ở trên. |
| `current_level` | INT | Default 1 | Cấp độ hiện tại của cá. |
| `current_exp` | INT | Default 0 | Kinh nghiệm hiện tại. |
| `hunger_points`| INT | Default 100 | Điểm đói (0-100). |
| `fed_count` | INT | Default 0 | Số lần đã ăn (để tính Phase lớn). |
| `breed_count` | INT | Default 0 | Số lần đã đẻ (Max 3). |
| `last_fed_at` | TIMESTAMPTZ | | Mốc thời gian lần cuối cho ăn. |
| `last_harvest` | TIMESTAMPTZ | | Mốc thời gian lần cuối thu Vàng. |
| `status` | VARCHAR(20)| Index | NORMAL, HUNGRY, SICK, DEAD, IN_DOJO (Đem đi huấn luyện). |

### 2. Hệ thống Kho Đồ (Inventory & Decor)
Không lưu Cá ở đây. Bảng này chỉ lưu Thức ăn, Đá đột biến, Thuốc, và Đồ trang trí.

| Column Name | Data Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `id` | UUID | PK | ID dòng. |
| `user_id` | UUID | FK, Index | ID người dùng. |
| `item_template_id`| VARCHAR(50)| FK | ID gốc của item (VD: FOOD_PREMIUM_01). |
| `category` | VARCHAR(20)| Index | CONSUMABLE, DECOR, MATERIAL. |
| `quantity` | INT | >= 0 | Số lượng đang có. |
| `is_bound` | BOOLEAN | Default TRUE | Khóa (Không cho giao dịch qua Chợ). |
| `decor_state` | JSONB | Nullable | Chỉ dùng cho đồ Decor (Lưu tọa độ [x, y] nếu đang đặt trong bể, null nếu cất trong kho). |

**Lưu ý (Anti-Duping):** Bắt buộc phải đánh UNIQUE INDEX `(user_id, item_template_id, is_bound)` khi `category != DECOR`. Nếu user nhặt thêm đồ, dùng `INSERT ... ON CONFLICT DO UPDATE SET quantity = quantity + EXCLUDED.quantity`.

### 3. Hệ thống Nhiệm vụ Event-Driven (Quests)
Phân tách rõ Bảng cấu hình (Master Data) và Bảng tiến độ (User Data).

**Table (Master Data): quest_templates**
| Column Name | Data Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `id` | VARCHAR(50)| PK | VD: DAILY_FEED_10. |
| `quest_type` | VARCHAR(20)| Index | DAILY, STORY, ACHIEVEMENT. |
| `action_type` | VARCHAR(50)| | Kafka Event Topic map (VD: EVENT_FISH_FED). |
| `target_value` | INT | | Số lượng cần đạt (VD: 10 lần). |
| `rewards` | JSONB | | Định dạng mảng quà: `[{"type": "GOLD", "val": 500}]`. |

**Table (User Data): user_quests**
| Column Name | Data Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `id` | UUID | PK | |
| `user_id` | UUID | FK, Index | |
| `quest_id` | VARCHAR(50)| FK | Link tới quest_templates. |
| `progress` | INT | Default 0 | Số lượng đã thực hiện. |
| `status` | VARCHAR(20)| Index | IN_PROGRESS, READY_TO_CLAIM, COMPLETED. |
| `reset_at` | TIMESTAMPTZ| Nullable | Mốc thời gian reset (Cho daily quest). |

**Luồng Kafka update Quest:**
1. User ném mồi -> API `feedFish()` chạy, cộng độ no vào bảng `user_fishes`.
2. Trong cùng Transaction, BE đẩy message `{"action": "EVENT_FISH_FED", "userId": "...", "amount": 1}` vào Kafka Topic `user-actions`.
3. Worker (Quest Service) đọc message, câu query thực thi sẽ là:
```sql
UPDATE user_quests 
SET progress = progress + 1, 
    status = CASE WHEN progress + 1 >= target_value THEN 'READY_TO_CLAIM' ELSE status END
WHERE user_id = ? AND action_type = 'EVENT_FISH_FED' AND status = 'IN_PROGRESS';
```
