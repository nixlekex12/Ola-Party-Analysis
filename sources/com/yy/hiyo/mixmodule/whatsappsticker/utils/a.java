package com.yy.hiyo.mixmodule.whatsappsticker.utils;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.base.logger.m;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.Sticker;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.StickerPack;
import java.net.URL;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    public static boolean a(StickerPack r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (TextUtils.isEmpty(r5.androidPlayStoreLink) == true) goto L12;
        if (c(r5.androidPlayStoreLink, "play.google.com") == true) goto L12;
        m.l("StickerContentValidator", "checkContentDataValidity androidPlayStoreLink error: %s", new Object[]{r5.androidPlayStoreLink});
        return false;
    L12:
        if (TextUtils.isEmpty(r5.identifier) == false) goto L14;
    L52:
        m.l("StickerContentValidator", "validateStickPack identifier : %s", new Object[]{r5.identifier});
        return false;
    L14:
        if (r5.identifier.length() > 128) goto L52;
        if (b(r5.identifier) == true) goto L21;
        m.l("StickerContentValidator", "validateStickPack checkStringValidity : %s", new Object[]{r5.identifier});
        return false;
    L21:
        if (TextUtils.isEmpty(r5.publisher) == false) goto L23;
    L50:
        m.l("StickerContentValidator", "validateStickPack publisher : %s", new Object[]{r5.publisher});
        return false;
    L23:
        if (r5.publisher.length() > 128) goto L50;
        if (TextUtils.isEmpty(r5.name) == false) goto L28;
    L48:
        m.l("StickerContentValidator", "validateStickPack name : %s", new Object[]{r5.name});
        return false;
    L28:
        if (r5.name.length() > 128) goto L48;
        if (TextUtils.isEmpty(r5.trayImageFile) == false) goto L35;
        m.l("StickerContentValidator", "validateStickPack trayImageFile is empty", new Object[0]);
        return false;
    L35:
        if (TextUtils.isEmpty(r5.trayImageUrl) == false) goto L38;
        m.l("StickerContentValidator", "validateStickPack trayImageUrl is empty", new Object[0]);
        return false;
    L38:
        List<Sticker> r1 = r5.stickers;
        if (r1 != null) goto L41;
    L46:
        m.l("StickerContentValidator", "validateStickPack stickers size error", new Object[0]);
        return false;
    L41:
        if (r1.size() < 3) goto L46;
        if (r5.stickers.size() > 30) goto L46;
        return true;
    }

    private static boolean b(@NonNull String r3) {
        if (r3.matches("[\\w-.,'\\s]+") == true) goto L7;
        m.l("StickerContentValidator", "checkStringValidity do not matches", new Object[0]);
        return false;
    L7:
        if (r3.contains("..") == false) goto L10;
        m.l("StickerContentValidator", "checkStringValidity contains ..", new Object[0]);
        return false;
    L10:
        return true;
    }

    private static boolean c(String r3, String r4) {
        if (r4.equals(new URL(r3).getHost()) == false) goto L9;
        return true;
    L9:
        return false;
    L7:
        e = move-exception;
        m.c("StickerContentValidator", "isValidWebsiteUrl MalformedURLException: %s", e, new Object[0]);
        goto L9
    }
}
