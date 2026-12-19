package com.yy.hiyo.ktvtool.model.downloader;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.sword.SwordHelper;
import com.yy.base.utils.p1;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final String b = null;

    @NotNull
    private static final String c = null;

    @NotNull
    private static final String d = null;

    @NotNull
    private static final String e = null;

    @NotNull
    private static final String f = null;

    static {
        a = new a();
        b = "ktv";
        c = "instrumental";
        d = "lyric";
        e = "rhythm";
        f = "recordAudio";
    }

    private a() {
    }

    @NotNull
    public final String a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "songId");
        return r2 + ".mp3";
    }

    @NotNull
    public final String b(@NotNull String r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r9, "songId");
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.URL);
        if (h.n0(r10, ".", 0, false, 6, null) >= (r10.length() - 1)) goto L5;
        String r11 = r10.substring(h.n0(r10, ".", 0, false, 6, null) + 1);
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String).substring(startIndex)");
    L7:
        if (p1.G(r11) == false) goto L11;
        return r9 + '.' + r11;
    L11:
        return r9 + ".mp3";
    L5:
        r11 = "";
        goto L7
    }

    @NotNull
    public final String c() {
        return n() + c + File.separator;
    }

    @NotNull
    public final String d(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "songId");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        String r5 = c() + b(r3, r4);
        SwordHelper.INSTANCE.extendLife(r5);
        return r5;
    }

    @NotNull
    public final String e() {
        return n() + d + File.separator;
    }

    @NotNull
    public final String f(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "songId");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        String r5 = e() + k(r3, r4);
        SwordHelper.INSTANCE.extendLife(r5);
        return r5;
    }

    @NotNull
    public final String g() {
        return n() + f + File.separator;
    }

    @NotNull
    public final String h() {
        return n() + e + File.separator;
    }

    @NotNull
    public final String i(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "songId");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        String r5 = h() + m(r3, r4);
        SwordHelper.INSTANCE.extendLife(r5);
        return r5;
    }

    @NotNull
    public final String j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "songId");
        return r2 + ".lrc";
    }

    @NotNull
    public final String k(@NotNull String r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r9, "songId");
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.URL);
        if (h.n0(r10, ".", 0, false, 6, null) >= (r10.length() - 1)) goto L5;
        String r11 = r10.substring(h.n0(r10, ".", 0, false, 6, null) + 1);
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String).substring(startIndex)");
    L7:
        if (p1.G(r11) == false) goto L11;
        return r9 + '.' + r11;
    L11:
        return r9 + ".lrc";
    L5:
        r11 = "";
        goto L7
    }

    @NotNull
    public final String l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "songId");
        return r2 + ".bin";
    }

    @NotNull
    public final String m(@NotNull String r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r9, "songId");
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.URL);
        if (h.n0(r10, ".", 0, false, 6, null) >= (r10.length() - 1)) goto L5;
        String r11 = r10.substring(h.n0(r10, ".", 0, false, 6, null) + 1);
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String).substring(startIndex)");
    L7:
        if (p1.G(r11) == false) goto L11;
        return r9 + '.' + r11;
    L11:
        return r9 + ".bin";
    L5:
        r11 = "";
        goto L7
    }

    @NotNull
    public final String n() {
        StringBuilder r0 = new StringBuilder();
        r0.append(com.yy.base.utils.filestorage.b.l().j());
        String r1 = File.separator;
        r0.append(r1);
        r0.append(b);
        r0.append(r1);
        return r0.toString();
    }
}
