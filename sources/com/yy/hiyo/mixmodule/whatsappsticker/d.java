package com.yy.hiyo.mixmodule.whatsappsticker;

import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.Sticker;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.StickerPack;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class d {
    private static d c;
    private List<StickerPack> a;
    private Boolean b;

    private d() {
        this.b = Boolean.FALSE;
    }

    private File a(boolean r4) {
        String r0 = com.yy.hiyo.mixmodule.whatsappsticker.utils.b.b();
        if (r4 == false) goto L5;
        File r1 = new File(com.yy.hiyo.mixmodule.whatsappsticker.utils.b.c());
        if (r1.exists() == true) goto L9;
        r1.mkdirs();
    L9:
        File r5 = new File(r0);
        if (r5.exists() == false) goto L16;
    L15:
        return r5;
    L16:
        r5.createNewFile();     // Catch: IOException -> L13
    L13:
        e = move-exception;
        com.yy.base.logger.m.l("StickerRecordPackManage", "getDataFile createNewFile ex: %s", new Object[]{e});
        goto L15
    L5:
        return new File(r0);
    }

    public static d b() {
        if (c != null) goto L15;
        monitor-enter(d.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new d();     // Catch: Throwable -> L11
    L9:
        monitor-exit(d.class);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    private void c() {
        File r1 = a(false);
        FileInputStream r4 = null;
        if (r1.exists() == true) goto L37;
        this.b = Boolean.TRUE;
        this.a = null;
        com.yy.base.logger.m.l("StickerRecordPackManage", "getRecordPackData dataFile not exist", new Object[0]);
        return;
    L37:
        FileInputStream r2 = new FileInputStream(r1);     // Catch: Throwable -> L18 IOException -> L20
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L14 IOException -> L16
        byte[] r5 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L14 IOException -> L16
    L8:
        int r6 = r2.read(r5);     // Catch: Throwable -> L14 IOException -> L16
        if (r6 == (-1)) goto L11;
        r3.append(new String(r5, 0, r6));     // Catch: Throwable -> L14 IOException -> L16
        goto L8
    L11:
        r2.close();     // Catch: Throwable -> L14 IOException -> L16
        d(r3.toString());     // Catch: Throwable -> L14 IOException -> L16
        r2.close();     // Catch: IOException -> L25
    L34:
        return;
    L16:
        e = e;
        r4 = r2;
    L21:
        com.yy.base.logger.m.l("StickerRecordPackManage", "getRecordPackData IO ex: %s", new Object[]{e});     // Catch: Throwable -> L18
        if (r4 == null) goto L46;
        r4.close();     // Catch: IOException -> L25
        goto L34
    L46:
        return;
    L14:
        th = th;
        r4 = r2;
    L28:
        if (r4 != null) goto L40;
    L33:
        throw th;
    L40:
        r4.close();     // Catch: IOException -> L31
    L31:
        e = move-exception;
        e.printStackTrace();
    L20:
        e = e;
    L18:
        th = th;
    L25:
        e = move-exception;
        e.printStackTrace();
    }

    private void d(String r11) {
        if (com.yy.base.utils.r.e(r11) == false) goto L20;
        this.b = Boolean.TRUE;
        this.a = null;
        com.yy.base.logger.m.l("StickerRecordPackManage", "getRecordPackData dataFile content is empty", new Object[0]);
    L20:
        ArrayList r0 = new ArrayList();     // Catch: JSONException -> L17
        JSONArray r3 = new JSONArray(r11);     // Catch: JSONException -> L17
        int r12 = 0;
    L7:
        if (r12 >= r3.length()) goto L15;
        JSONObject r4 = r3.getJSONObject(r12);     // Catch: JSONException -> L17
        StickerPack r5 = new StickerPack();     // Catch: JSONException -> L17
        r5.androidPlayStoreLink = r4.optString("android_play_store_link");     // Catch: JSONException -> L17
        r5.identifier = r4.optString("identifier");     // Catch: JSONException -> L17
        r5.name = r4.optString("name");     // Catch: JSONException -> L17
        r5.publisher = r4.optString("publisher");     // Catch: JSONException -> L17
        r5.trayImageFile = r4.optString("tray_image_file");     // Catch: JSONException -> L17
        r5.trayImageUrl = r4.optString("tray_image_url");     // Catch: JSONException -> L17
        r5.publisherEmail = r4.optString("publisher_email");     // Catch: JSONException -> L17
        r5.publisherWebsite = r4.optString("publisher_website");     // Catch: JSONException -> L17
        r5.privacyPolicyWebsite = r4.optString("privacy_policy_website");     // Catch: JSONException -> L17
        r5.licenseAgreementWebsite = r4.optString("license_agreement_website");     // Catch: JSONException -> L17
        r5.stickers = new ArrayList();     // Catch: JSONException -> L17
        JSONArray r6 = r4.optJSONArray("stickers");     // Catch: JSONException -> L17
        if (r6 == null) goto L14;
        int r7 = 0;
    L12:
        if (r7 >= r6.length()) goto L14;
        JSONObject r8 = r6.getJSONObject(r7);     // Catch: JSONException -> L17
        Sticker r9 = new Sticker();     // Catch: JSONException -> L17
        r9.imageFile = r8.optString("image_file");     // Catch: JSONException -> L17
        r9.downloadUrl = r8.optString("download_url");     // Catch: JSONException -> L17
        r5.stickers.add(r9);     // Catch: JSONException -> L17
        r7 = r7 + 1;     // Catch: JSONException -> L17
    L14:
        r0.add(r5);     // Catch: JSONException -> L17
        r12 = r12 + 1;     // Catch: JSONException -> L17
        goto L7
    L15:
        this.a = r0;     // Catch: JSONException -> L17
        this.b = Boolean.TRUE;     // Catch: JSONException -> L17
        return;
    L17:
        e = move-exception;
        com.yy.base.logger.m.l("StickerRecordPackManage", "parseRecordData json ex: %s", new Object[]{e});
    }

    public List<StickerPack> e() {
        if (this.b.booleanValue() == true) goto L15;
        Boolean r0 = this.b;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.b.booleanValue() == true) goto L9;
        com.yy.base.logger.m.l("StickerRecordPackManage", "need read from file", new Object[0]);     // Catch: Throwable -> L11
        c();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return this.a;
    }

    public void f(b r5) {
        File r0 = a(true);
        if (r0.exists() == true) goto L7;
        com.yy.base.logger.m.l("StickerRecordPackManage", "updateStickPackData createFile failed", new Object[0]);
    L5:
        r5.a(false);
        return;
    L7:
        List<StickerPack> r1 = a.c().b();
        if (r1 != null) goto L10;
        com.yy.base.logger.m.l("StickerRecordPackManage", "updateStickPackData mLocalStickPackList is null", new Object[0]);
        goto L5
    L10:
        boolean r2 = g(r1, r0);
        if (r2 == false) goto L13;
        this.a = r1;
    L13:
        r5.a(r2);
    }

    public boolean g(List<StickerPack> r6, File r7) {
        String r8 = com.yy.base.utils.json.a.o(r6);
        com.yy.base.logger.m.l("StickerRecordPackManage", "updateToLocalFile json: %s", new Object[]{r8});
        FileOutputStream r1 = null;
        FileOutputStream r4 = new FileOutputStream(r7);     // Catch: Throwable -> L14 Exception -> L16
        r4.write(r8.getBytes());     // Catch: Throwable -> L10 Exception -> L12
        r4.close();     // Catch: Throwable -> L10 Exception -> L12
        r4.close();     // Catch: IOException -> L7
    L9:
        return true;
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L9
    L12:
        e = e;
        r1 = r4;
    L17:
        com.yy.base.logger.m.l("StickerRecordPackManage", "updateToLocalFile ex: %s", new Object[]{e});     // Catch: Throwable -> L14
        if (r1 != null) goto L34;
    L23:
        return false;
    L34:
        r1.close();     // Catch: IOException -> L21
    L21:
        e = move-exception;
        e.printStackTrace();
    L10:
        th = th;
        r1 = r4;
    L24:
        if (r1 != null) goto L36;
    L29:
        throw th;
    L36:
        r1.close();     // Catch: IOException -> L27
    L27:
        e = move-exception;
        e.printStackTrace();
    L14:
        th = th;
    L16:
        e = e;
        goto L17
    }
}
