package com.yy.im.module.room.sticker;

import com.live.party.R;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.Sticker;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.StickerPack;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    public static StickerPack a() {
        StickerPack r0 = new StickerPack();
        r0.androidPlayStoreLink = "https://play.google.com/store/apps/details?id=com.live.party";
        r0.identifier = "hago1";
        r0.name = "AngpaoDonk";
        r0.publisher = "HagoIndonesia";
        r0.trayImageFile = "ic_launcher.png";
        r0.trayImageUrl = "https://o-static.ihago.net/ikxd/2d544268918549e3aefd54cbf9dcef30/WechatIMG7.png";
        r0.licenseAgreementWebsite = "";
        r0.publisherEmail = "";
        r0.publisherWebsite = "";
        r0.privacyPolicyWebsite = "";
        ArrayList r1 = new ArrayList(16);
        r0.stickers = r1;
        r1.add(new Sticker("1day02.webp", "https://o-static.ihago.net/ikxd/84c3834f157277667e483dcd20a2b70b/1day02.webp"));
        r0.stickers.add(new Sticker("1invite01.webp", "https://o-static.ihago.net/ikxd/530c59e59882369fb400da78f0f8affe/1invite01.webp"));
        r0.stickers.add(new Sticker("1invite02.webp", "https://o-static.ihago.net/ikxd/06ecaa05f23a0e02793a260639afe0c8/1invite02.webp"));
        r0.stickers.add(new Sticker("1invite03.webp", "https://o-static.ihago.net/ikxd/a9547a2c92754e08d28ed7c8bd7e968b/1invite03.webp"));
        r0.stickers.add(new Sticker("2invite01.webp", "https://o-static.ihago.net/ikxd/d40d57c671e6ec5a9a8137fefff67a5f/2invite01.webp"));
        r0.stickers.add(new Sticker("2invite02.webp", "https://o-static.ihago.net/ikxd/f960af58fda0bccf602e8ee961d31422/2invite02.webp"));
        r0.stickers.add(new Sticker("2invite04.webp", "https://o-static.ihago.net/ikxd/d29001854c8217160b096af692c020db/2invite04.webp"));
        r0.stickers.add(new Sticker("3invite01.webp", "https://o-static.ihago.net/ikxd/015926a9598df3827170a13c1982dc03/3invite01.webp"));
        r0.stickers.add(new Sticker("3invite02.webp", "https://o-static.ihago.net/ikxd/3b84b8fc707fa5cf69cbbaabf43e287a/3invite02.webp"));
        r0.stickers.add(new Sticker("3invite03.webp", "https://o-static.ihago.net/ikxd/a670641ebae9c8e60569026383233eb9/3invite03.webp"));
        r0.stickers.add(new Sticker("3invite04.webp", "https://o-static.ihago.net/ikxd/a7c5fd3959616ed459c39f516968b711/3invite04.webp"));
        r0.stickers.add(new Sticker("day2.webp", "https://o-static.ihago.net/ikxd/496e6d82cf01449de45c2a6125b9f5d5/day2.webp"));
        r0.stickers.add(new Sticker("day3.webp", "https://o-static.ihago.net/ikxd/2c11bcbfc453fff7fffc041f23ca8620/day3.webp"));
        r0.stickers.add(new Sticker("day4.webp", "https://o-static.ihago.net/ikxd/dd4fcb8bed5f5cb584d5bd7b422c52ef/day4.webp"));
        if (e0.e() == false) goto L5;
        r0.stickers.add(new Sticker("2invite03.webp", "https://o-static.ihago.net/ikxd/8937712091b2c6dfbb47928e9b962d49/2invite03.webp"));
        List<Sticker> r2 = r0.stickers;
        Sticker r3 = new Sticker("day5.webp", "https://o-static.ihago.net/ikxd/82eda7ca1ca974a931c13c84add3f938/day5.webp");
    L6:
        r2.add(r3);
        return r0;
    L5:
        r0.stickers.add(new Sticker("2invite03-en.webp", "https://o-static.ihago.net/ikxd/3c6fdd53a612e99e57d6a8bf9da26c08/2invite03-en.webp"));
        r2 = r0.stickers;
        r3 = new Sticker("day5-en.webp", "https://o-static.ihago.net/ikxd/5c1a62286c983e90edf8ea338669c89b/day5-en.webp");
        goto L6
    }

    public static String b(String r3) {
        if (p1.n("1day02.webp", r3) == false) goto L8;
        int r4 = R.string.btn_im_whats_app_emoji_good_night;
    L6:
        return x0.k(r4);
    L8:
        if (p1.n("1invite01.webp", r3) == false) goto L11;
        r4 = R.string.btn_im_whats_app_emoji_muah;
        goto L6
    L11:
        if (p1.n("1invite02.webp", r3) == false) goto L14;
        r4 = R.string.btn_im_whats_app_emoji_thank;
        goto L6
    L14:
        if (p1.n("1invite03.webp", r3) == false) goto L17;
        r4 = R.string.btn_im_whats_app_emoji_angry;
        goto L6
    L17:
        if (p1.n("2invite01.webp", r3) == false) goto L20;
        r4 = R.string.btn_im_whats_app_emoji_hello;
        goto L6
    L20:
        if (p1.n("2invite02.webp", r3) == false) goto L23;
        r4 = R.string.btn_im_whats_app_emoji_sorry;
        goto L6
    L23:
        if (p1.n("2invite04.webp", r3) == false) goto L26;
        r4 = R.string.btn_im_whats_app_emoji_shy;
        goto L6
    L26:
        if (p1.n("3invite01.webp", r3) == false) goto L29;
        r4 = R.string.btn_im_whats_app_emoji_get_out;
        goto L6
    L29:
        if (p1.n("3invite02.webp", r3) == false) goto L32;
        r4 = R.string.btn_im_whats_app_emoji_great;
        goto L6
    L32:
        if (p1.n("3invite03.webp", r3) == false) goto L35;
        r4 = R.string.btn_im_whats_app_emoji_oh;
        goto L6
    L35:
        if (p1.n("3invite04.webp", r3) == false) goto L38;
        r4 = R.string.btn_im_whats_app_emoji_tongue;
        goto L6
    L38:
        if (p1.n("day2.webp", r3) == false) goto L41;
        r4 = R.string.btn_im_whats_app_emoji_wow;
        goto L6
    L41:
        if (p1.n("day3.webp", r3) == false) goto L45;
        return x0.k(R.string.btn_im_whats_app_emoji_confused);
    L45:
        if (p1.n("day3.webp", r3) == false) goto L49;
        return x0.k(R.string.btn_im_whats_app_emoji_confused);
    L49:
        if (p1.n("day4.webp", r3) == false) goto L52;
        r4 = R.string.btn_im_whats_app_emoji_speechless;
        goto L6
    L52:
        if (p1.n("2invite03.webp", r3) == false) goto L54;
    L64:
        r4 = R.string.btn_im_whats_app_emoji_friend;
        goto L6
    L54:
        if (p1.n("2invite03-en.webp", r3) == true) goto L64;
        if (p1.n("day5.webp", r3) == false) goto L59;
    L63:
        r4 = R.string.btn_im_whats_app_emoji_awesome;
        goto L6
    L59:
        if (p1.n("day5-en.webp", r3) == true) goto L63;
        return "";
    }
}
