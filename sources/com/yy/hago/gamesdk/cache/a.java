package com.yy.hago.gamesdk.cache;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hago.gamesdk.interfaces.d;
import com.yy.hago.gamesdk.interfaces.e;
import java.io.File;
import java.net.URI;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class a {
    private static String a;

    @NotNull
    public static d b;

    @NotNull
    private static String c;

    @NotNull
    private static String d;
    public static final a e = null;

    static {
        e = new a();
        c = "";
        d = "";
    }

    private a() {
    }

    private final String b(Context r2) {
        String r3 = a;
        if (r3 == null) goto L7;
        if (r3 != null) goto L6;
        Intrinsics.r();
    L6:
        return r3;
    L7:
        d r4 = b;
        if (r4 != null) goto L11;
        return "";
    L11:
        if (r4 != null) goto L13;
        Intrinsics.x("bridge");
    L13:
        String r5 = r4.a("webgame");
        a = r5;
        if (r5 != null) goto L16;
        Intrinsics.r();
    L16:
        return r5;
    }

    @JvmStatic
    @NotNull
    public static final String c() {
        return c;
    }

    @JvmStatic
    @NotNull
    public static final String d(@NotNull String r2) {
        Intrinsics.g(r2, "relativePath");
        return c() + r2;
    }

    @JvmStatic
    @NotNull
    public static final String e(@NotNull String r5) {
        Intrinsics.g(r5, RemoteMessageConst.Notification.URL);
        String r2 = "";
        if (TextUtils.isEmpty(r5) == false) goto L19;
    L16:
        return r2;
    L19:
        URI r1 = URI.create(r5);     // Catch: Exception -> L9
        Intrinsics.d(r1, "uri");     // Catch: Exception -> L9
        String r3 = r1.getPath();     // Catch: Exception -> L9
        Intrinsics.d(r3, "uri.path");     // Catch: Exception -> L9
        r2 = r3.substring(1, r3.length());     // Catch: Exception -> L8
        Intrinsics.d(r2, "(this as java.lang.Strin…ing(startIndex, endIndex)");     // Catch: Exception -> L8
    L13:
        e r4 = com.yy.hago.gamesdk.a.d();
        if (r4 == null) goto L16;
        r4.d("GameFile", "getFileRelativePathForEngineInputUrl input url:" + r5 + " , path:" + r2);
    L8:
        r2 = r3;
    L10:
        e r6 = com.yy.hago.gamesdk.a.d();
        if (r6 == null) goto L13;
        r6.e("GameFile", "parse uri exception!" + r5);
        goto L13
    }

    @JvmStatic
    @NotNull
    public static final String f(@NotNull String r11) {
        Intrinsics.g(r11, RemoteMessageConst.Notification.URL);
        String r2 = "";
        if (TextUtils.isEmpty(r11) == false) goto L27;
    L26:
        return r2;
    L27:
        URI r1 = URI.create(r11);     // Catch: Exception -> L19
        Intrinsics.d(r1, "uri");     // Catch: Exception -> L19
        String r3 = r1.getPath();     // Catch: Exception -> L19
        Intrinsics.d(r3, "uri.path");     // Catch: Exception -> L19
        String r4 = File.separator;     // Catch: Exception -> L18
        Intrinsics.d(r4, "File.separator");     // Catch: Exception -> L18
        int r10 = 0;
        List r5 = h.J0(r3, new String[]{r4}, false, 0, 6, null);     // Catch: Exception -> L18
        int r6 = r5.size() - 1;     // Catch: Exception -> L18
        if (r6 >= 0) goto L9;
    L17:
        r2 = r3;
    L23:
        e r7 = com.yy.hago.gamesdk.a.d();
        if (r7 == null) goto L26;
        r7.d("GameFile", "getFileRelativePathForEngineInputUrl input url:" + r11 + " , path:" + r2);
    L9:
        if (r10 < 3) goto L14;
        r2 = r2 + ((String) r5.get(r10));     // Catch: Exception -> L18
        if (r10 == (r5.size() - 1)) goto L14;
        r3 = r2 + File.separator;     // Catch: Exception -> L18
    L15:
        if (r10 == r6) goto L17;
        r10 = r10 + 1;
        r2 = r3;
    L14:
        r3 = r2;
    L18:
        r2 = r3;
    L20:
        e r8 = com.yy.hago.gamesdk.a.d();
        if (r8 == null) goto L23;
        r8.e("GameFile", "parse uri exception!" + r11);
        goto L23
    }

    @JvmStatic
    @NotNull
    public static final String g(@NotNull Context r1, @NotNull String r2) {
        Intrinsics.g(r1, "ctx");
        Intrinsics.g(r2, "gameId");
        String r3 = e.b(r1);
        if (TextUtils.isEmpty(r3) == true) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append(r3);
        String r4 = File.separator;
        r0.append(r4);
        r0.append(r2);
        r0.append(r4);
        String r5 = r0.toString();
        Intrinsics.d(r5, "result.append(root).appe…              .toString()");
        return r5;
    L5:
        return "";
    }

    @JvmStatic
    @NotNull
    public static final String h(@NotNull Context r1, @NotNull String r2) {
        Intrinsics.g(r1, "ctx");
        Intrinsics.g(r2, "gameId");
        String r3 = e.b(r1);
        if (TextUtils.isEmpty(r3) == true) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append(r3);
        String r4 = File.separator;
        r0.append(r4);
        r0.append(r2);
        r0.append(r4);
        r0.append("unzip");
        r0.append(r4);
        String r5 = r0.toString();
        Intrinsics.d(r5, "result.append(root).appe…ile.separator).toString()");
        return r5;
    L5:
        return "";
    }

    @JvmStatic
    @NotNull
    public static final String i(@NotNull Context r2, @NotNull String r3) {
        Intrinsics.g(r2, "ctx");
        Intrinsics.g(r3, "gameId");
        String r4 = g(r2, r3);
        if (TextUtils.isEmpty(r4) == false) goto L5;
        String r5 = "";
    L6:
        e r6 = com.yy.hago.gamesdk.a.d();
        if (r6 == null) goto L9;
        r6.i("GameFile", "game manifest path:" + r5);
    L9:
        return r5;
    L5:
        r5 = r4 + "unzip" + File.separator + "manifest.json";
        goto L6
    }

    @JvmStatic
    @NotNull
    public static final String j(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.g(r2, "relativePath");
        Intrinsics.g(r3, "gameId");
        Intrinsics.g(r4, "md5");
        StringBuilder r0 = new StringBuilder();
        r0.append(d);
        String r1 = File.separator;
        r0.append(r1);
        r0.append(r3);
        r0.append(r1);
        r0.append(r4);
        r0.append(r1);
        r0.append(r2);
        return r0.toString();
    }

    @JvmStatic
    @Nullable
    public static final String k(@NotNull Context r7, @NotNull String r8) {
        Intrinsics.g(r7, "ctx");
        Intrinsics.g(r8, "gameId");
        String r9 = h(r7, r8);
        if (TextUtils.isEmpty(r9) == true) goto L21;
        File r10 = new File(r9);
        if (r10.exists() == false) goto L21;
        String[] r11 = r10.list();
        if (r11 == null) goto L21;
        if (r11.length != 0) goto L11;
        boolean r1 = true;
    L13:
        if ((!r1) == false) goto L21;
        int r2 = r11.length;
        int r3 = 0;
    L15:
        if (r3 >= r2) goto L21;
        String r4 = r11[r3];
        Intrinsics.d(r4, "p");
        if (h.y(r4, "pkg", false, 2, null) == true) goto L19;
        r3 = r3 + 1;
        goto L15
    L19:
        return r9 + r4;
    L11:
        r1 = false;
    L21:
        return null;
    }

    @JvmStatic
    @NotNull
    public static final String l(@NotNull Context r2, @NotNull String r3) {
        Intrinsics.g(r2, "ctx");
        Intrinsics.g(r3, "gameId");
        String r4 = g(r2, r3);
        if (TextUtils.isEmpty(r4) == false) goto L5;
        String r5 = "";
    L6:
        e r6 = com.yy.hago.gamesdk.a.d();
        if (r6 == null) goto L9;
        r6.i("GameFile", "game version path:" + r5);
    L9:
        return r5;
    L5:
        r5 = r4 + "version.json";
        goto L6
    }

    @NotNull
    public final d a() {
        d r0 = b;
        if (r0 != null) goto L5;
        Intrinsics.x("bridge");
    L5:
        return r0;
    }

    public final void m(@NotNull d r2) {
        Intrinsics.g(r2, "<set-?>");
        b = r2;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        c = r2;
    }

    public final void o(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        d = r2;
    }
}
