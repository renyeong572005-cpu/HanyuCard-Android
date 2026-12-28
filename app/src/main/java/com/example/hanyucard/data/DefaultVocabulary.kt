package com.example.hanyucard.data

import com.example.hanyucard.model.TopicId
import com.example.hanyucard.model.VocabWord

object DefaultVocabulary {
    val items: List<VocabWord> = listOf(
        // 1. Chào hỏi (7 từ)
        VocabWord("g1", TopicId.GREETINGS, "你好", "nǐ hǎo", "Xin chào", "你好，很高兴认识你！", "Nǐ hǎo, hěn gāoxìng rènshi nǐ!", "Xin chào, rất vui được làm quen với bạn!"),
        VocabWord("g2", TopicId.GREETINGS, "谢谢", "xièxie", "Cảm ơn", "谢谢你的帮助。", "Xièxie nǐ de bāngzhù.", "Cảm ơn sự giúp đỡ của bạn."),
        VocabWord("g3", TopicId.GREETINGS, "不客气", "bú kèqi", "Đừng khách sáo", "不客气，这是我应该做的。", "Bú kèqi, zhè shì wǒ yīnggāi zuò de.", "Đừng khách sáo, đây là việc tôi nên làm."),
        VocabWord("g4", TopicId.GREETINGS, "对不起", "duìbuqǐ", "Xin lỗi", "对不起，我来晚了。", "Duìbuqǐ, wǒ lái wǎn le.", "Xin lỗi, tôi đến muộn rồi."),
        VocabWord("g5", TopicId.GREETINGS, "没关系", "méi guānxi", "Không sao đâu", "没关系，我们刚开始。", "Méi guānxi, wǒmen gāng kāishǐ.", "Không sao đâu, chúng ta mới bắt đầu thôi."),
        VocabWord("g6", TopicId.GREETINGS, "再见", "zàijiàn", "Tạm biệt", "明天见，再见！", "Míngtiān jiàn, zàijiàn!", "Hẹn gặp ngày mai, tạm biệt!"),
        VocabWord("g7", TopicId.GREETINGS, "请问", "qǐngwèn", "Xin hỏi", "请问，洗手间在哪里？", "Qǐngwèn, xǐshǒujiān zài nǎlǐ?", "Xin hỏi, nhà vệ sinh ở đâu ạ?"),

        // 2. Số đếm (7 từ)
        VocabWord("n1", TopicId.NUMBERS, "一", "yī", "Một (1)", "我要一杯水。", "Wǒ yào yì bēi shuǐ.", "Tôi muốn một cốc nước."),
        VocabWord("n2", TopicId.NUMBERS, "二", "èr", "Hai (2)", "我有二十分钟。", "Wǒ yǒu èrshí fēnzhōng.", "Tôi có hai mươi phút."),
        VocabWord("n3", TopicId.NUMBERS, "三", "sān", "Ba (3)", "我家有三口人。", "Wǒ jiā yǒu sān kǒu rén.", "Nhà tôi có ba người."),
        VocabWord("n4", TopicId.NUMBERS, "五", "wǔ", "Năm (5)", "现在是五点半。", "Xiànzài shì wǔ diǎn bàn.", "Bây giờ là năm giờ rưỡi."),
        VocabWord("n5", TopicId.NUMBERS, "十", "shí", "Mười (10)", "这里有十本书。", "Zhèlǐ yǒu shí běn shū.", "Ở đây có mười quyển sách."),
        VocabWord("n6", TopicId.NUMBERS, "百", "bǎi", "Một trăm (100)", "这件衣服两百块。", "Zhè jiàn yīfu liǎng bǎi kuài.", "Chiếc áo này giá hai trăm tệ."),
        VocabWord("n7", TopicId.NUMBERS, "千", "qiān", "Một nghìn (1.000)", "学校有一千多名学生。", "Xuéxiào yǒu yìqiān duō míng xuésheng.", "Trường học có hơn một nghìn học sinh."),

        // 3. Mua sắm (7 từ)
        VocabWord("s1", TopicId.SHOPPING, "多少钱", "duōshao qián", "Bao nhiêu tiền", "这个苹果多少钱？", "Zhège píngguǒ duōshao qián?", "Quả táo này bao nhiêu tiền?"),
        VocabWord("s2", TopicId.SHOPPING, "便宜", "piányi", "Rẻ", "这家商店的东西很便宜。", "Zhè jiā shāngdiàn de dōngxi hěn piányi.", "Đồ ở cửa hàng này rất rẻ."),
        VocabWord("s3", TopicId.SHOPPING, "太贵了", "tài guì le", "Đắt quá rồi", "太贵了，能便宜一点吗？", "Tài guì le, néng piányi yìdiǎn ma?", "Đắt quá rồi, có thể giảm chút không?"),
        VocabWord("s4", TopicId.SHOPPING, "买单", "mǎidān", "Tính tiền", "服务员，请买单！", "Fúwùyuán, qǐng mǎidān!", "Nhân viên ơi, cho tính tiền ạ!"),
        VocabWord("s5", TopicId.SHOPPING, "商店", "shāngdiàn", "Cửa hàng", "我去商店买牛奶。", "Wǒ qù shāngdiàn mǎi niúnǎi.", "Tôi đi cửa hàng mua sữa."),
        VocabWord("s6", TopicId.SHOPPING, "衣服", "yīfu", "Quần áo", "她买了一件新衣服。", "Tā mǎi le yí jiàn xīn yīfu.", "Cô ấy đã mua một bộ quần áo mới."),
        VocabWord("s7", TopicId.SHOPPING, "刷卡", "shuākǎ", "Quẹt thẻ", "请问可以刷卡吗？", "Qǐngwèn kěyǐ shuākǎ ma?", "Xin hỏi có thể quẹt thẻ không?"),

        // 4. Ăn uống (7 từ)
        VocabWord("d1", TopicId.DINING, "米饭", "mǐfàn", "Cơm trắng", "我想吃一碗米饭。", "Wǒ xiǎng chī yì wǎn mǐfàn.", "Tôi muốn ăn một bát cơm."),
        VocabWord("d2", TopicId.DINING, "面条", "miàntiáo", "Mì sợi", "这碗牛肉面条真香。", "Zhè wǎn niúròu miàntiáo zhēn xiāng.", "Bát mì bò này thơm thật."),
        VocabWord("d3", TopicId.DINING, "好吃", "hǎochī", "Ngon", "中国菜非常好吃！", "Zhōngguó cài fēicháng hǎochī!", "Món ăn Trung Quốc rất ngon!"),
        VocabWord("d4", TopicId.DINING, "茶", "chá", "Trà", "爸爸喜欢喝绿茶。", "Bàba xǐhuan hē lǜchá.", "Bố thích uống trà xanh."),
        VocabWord("d5", TopicId.DINING, "菜单", "càidān", "Thực đơn", "请给我看一下菜单。", "Qǐng gěi wǒ kàn yíxià càidān.", "Vui lòng cho tôi xem thực đơn."),
        VocabWord("d6", TopicId.DINING, "水", "shuǐ", "Nước uống", "每天要多喝水。", "Měitiān yào duō hē shuǐ.", "Mỗi ngày nên uống nhiều nước."),
        VocabWord("d7", TopicId.DINING, "咖啡", "kāfēi", "Cà phê", "早上我喝一杯咖啡。", "Zǎoshang wǒ hē yì bēi kāfēi.", "Buổi sáng tôi uống một ly cà phê."),

        // 5. Sinh hoạt (7 từ)
        VocabWord("l1", TopicId.DAILY_LIFE, "起床", "qǐchuáng", "Thức dậy", "我每天六点半起床。", "Wǒ měitiān liù diǎn bàn qǐchuáng.", "Mỗi ngày tôi thức dậy lúc sáu giờ rưỡi."),
        VocabWord("l2", TopicId.DAILY_LIFE, "睡觉", "shuìjiào", "Đi ngủ", "晚安，我该睡觉了。", "Wǎn’ān, wǒ gāi shuìjiào le.", "Chúc ngủ ngon, tôi phải đi ngủ rồi."),
        VocabWord("l3", TopicId.DAILY_LIFE, "学习", "xuéxí", "Học tập", "我正在学习中文。", "Wǒ zhèngzài xuéxí Zhōngwén.", "Tôi đang học tiếng Trung."),
        VocabWord("l4", TopicId.DAILY_LIFE, "工作", "gōngzuò", "Làm việc", "他明天要去公司工作。", "Tā míngtiān yào qù gōngsī gōngzuò.", "Ngày mai anh ấy phải đến công ty làm việc."),
        VocabWord("l5", TopicId.DAILY_LIFE, "时间", "shíjiān", "Thời gian", "今天你有没有时间？", "Jīntiān nǐ yǒu méiyǒu shíjiān?", "Hôm nay bạn có thời gian không?"),
        VocabWord("l6", TopicId.DAILY_LIFE, "朋友", "péngyou", "Bạn bè", "他是我的好朋友。", "Tā shì wǒ de hǎo péngyou.", "Anh ấy là bạn thân của tôi."),
        VocabWord("l7", TopicId.DAILY_LIFE, "天气", "tiānqì", "Thời tiết", "今天天气真好！", "Jīntiān tiānqì zhēn hǎo!", "Hôm nay thời tiết thật đẹp!"),

        // 6. Du lịch & Giao thông (7 từ)
        VocabWord("t1", TopicId.TRAVEL, "机场", "jīchǎng", "Sân bay", "我们坐出租车去机场。", "Wǒmen zuò chūzūchē qù jīchǎng.", "Chúng tôi đi taxi ra sân bay."),
        VocabWord("t2", TopicId.TRAVEL, "火车站", "huǒchēzhàn", "Ga tàu hỏa", "火车站离这里很近。", "Huǒchēzhàn lí zhèlǐ hěn jìn.", "Ga tàu hỏa cách đây rất gần."),
        VocabWord("t3", TopicId.TRAVEL, "地铁", "dìtiě", "Tàu điện ngầm", "坐地铁去市中心很快。", "Zuò dìtiě qù shì zhōngxīn hěn kuài.", "Đi tàu điện ngầm vào trung tâm rất nhanh."),
        VocabWord("t4", TopicId.TRAVEL, "酒店", "jiǔdiàn", "Khách sạn", "这家酒店非常干净。", "Zhè jiā jiǔdiàn fēicháng gānjìng.", "Khách sạn này rất sạch sẽ."),
        VocabWord("t5", TopicId.TRAVEL, "地图", "dìtú", "Bản đồ", "我需要看手机地图。", "Wǒ xūyào kàn shǒujī dìtú.", "Tôi cần xem bản đồ trên điện thoại."),
        VocabWord("t6", TopicId.TRAVEL, "票", "piào", "Vé", "请出示您的车票。", "Qǐng chūshì nín de chēpiào.", "Vui lòng xuất trình vé xe của quý khách."),
        VocabWord("t7", TopicId.TRAVEL, "左边", "zuǒbiān", "Bên trái", "银行在书店的左边。", "Yínháng zài shūdiàn de zuǒbiān.", "Ngân hàng ở bên trái hiệu sách.")
    )
}
