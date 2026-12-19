package com.yy.hiyo.mixmodule.whatsappsticker.utils;

import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.Sticker;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.StickerPack;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    public static String a(String r3) {
        String r0 = com.yy.base.utils.filestorage.b.l().d(false, "sticker").getAbsolutePath();
        StringBuilder r1 = new StringBuilder();
        r1.append(r0);
        String r2 = File.separator;
        r1.append(r2);
        r1.append("img");
        r1.append(r2);
        r1.append(r3);
        return r1.toString();
    }

    public static String b() {
        return com.yy.base.utils.filestorage.b.l().d(false, "sticker").getAbsolutePath() + File.separator + "content.txt";
    }

    public static String c() {
        return com.yy.base.utils.filestorage.b.l().d(false, "sticker").getAbsolutePath();
    }

    public static StickerPack d(String r9) {
        StickerPack r2 = null;
        if (r.e(r9) == false) goto L29;
        return null;
    L29:
        JSONObject r10 = com.yy.base.utils.json.a.f(r9);     // Catch: JSONException -> L24
        StickerPack r4 = new StickerPack();     // Catch: JSONException -> L24
        r4.androidPlayStoreLink = r10.optString("android_play_store_link");     // Catch: JSONException -> L22
        r4.identifier = r10.optString("identifier");     // Catch: JSONException -> L22
        r4.name = r10.optString("name");     // Catch: JSONException -> L22
        r4.publisher = r10.optString("publisher");     // Catch: JSONException -> L22
        r4.trayImageFile = r10.optString("tray_image_file");     // Catch: JSONException -> L22
        r4.trayImageUrl = r10.optString("tray_image_url");     // Catch: JSONException -> L22
        r4.publisherEmail = r10.optString("publisher_email");     // Catch: JSONException -> L22
        r4.publisherWebsite = r10.optString("publisher_website");     // Catch: JSONException -> L22
        r4.privacyPolicyWebsite = r10.optString("privacy_policy_website");     // Catch: JSONException -> L22
        r4.licenseAgreementWebsite = r10.optString("license_agreement_website");     // Catch: JSONException -> L22
        r4.stickers = new ArrayList();     // Catch: JSONException -> L22
        JSONArray r11 = r10.optJSONArray("stickers");     // Catch: JSONException -> L22
        if (r11 == null) goto L20;
        int r3 = 0;
    L11:
        if (r3 >= r11.length()) goto L20;
        JSONObject r5 = r11.getJSONObject(r3);     // Catch: JSONException -> L22
        Sticker r6 = new Sticker();     // Catch: JSONException -> L22
        r6.imageFile = r5.optString("image_file");     // Catch: JSONException -> L22
        r6.downloadUrl = r5.optString("download_url");     // Catch: JSONException -> L22
        if (r.e(r6.imageFile) == false) goto L15;
    L18:
        m.l("StickerUtils", "parseStickerContent Sticker error imageFileName: %s  downloadUrl: %s", new Object[]{r6.imageFile, r6.downloadUrl});     // Catch: JSONException -> L22
    L19:
        r3 = r3 + 1;     // Catch: JSONException -> L22
        goto L11
    L15:
        if (r.e(r6.downloadUrl) == true) goto L18;
        r4.stickers.add(r6);     // Catch: JSONException -> L22
    L20:
        m.o();     // Catch: JSONException -> L22
        return r4;
    L22:
        e = e;
        r2 = r4;
    L25:
        m.l("StickerUtils", "parseStickerContent ex: %s", new Object[]{e});
        return r2;
    L24:
        e = e;
        goto L25
    }
}
