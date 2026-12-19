package com.opensource.svgaplayer;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class SVGACache {

    @NotNull
    public static final SVGACache a = null;

    @NotNull
    private static Type b;

    @NotNull
    private static String c;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type DEFAULT = null;
        public static final Type FILE = null;

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{DEFAULT, FILE};
        }

        static {
            DEFAULT = new Type("DEFAULT", 0);
            FILE = new Type("FILE", 1);
            $VALUES = $values();
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    static {
        a = new SVGACache();
        b = Type.DEFAULT;
        c = "/";
    }

    private SVGACache() {
    }

    private final String g() {
        if (Intrinsics.c(c, "/") == true) goto L8;
        File r0 = new File(c);
        if (r0.exists() == true) goto L8;
        r0.mkdirs();
    L8:
        return c;
    }

    @NotNull
    public final File a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "audio");
        return new File(g() + r4 + ".mp3");
    }

    @NotNull
    public final File b(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cacheKey");
        return new File(g() + r4 + '/');
    }

    @NotNull
    public final String c(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "str");
        MessageDigest r0 = MessageDigest.getInstance("MD5");
        Charset r1 = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(r1, "forName(charsetName)");
        byte[] r9 = r8.getBytes(r1);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).getBytes(charset)");
        r0.update(r9);
        byte[] r10 = r0.digest();
        Intrinsics.checkNotNullExpressionValue(r10, "digest");
        int r2 = r10.length;
        String r3 = "";
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L5;
        byte r5 = r10[r4];
        StringBuilder r6 = new StringBuilder();
        r6.append(r3);
        d0 r7 = d0.a;
        String r11 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(r5)}, 1));
        Intrinsics.checkNotNullExpressionValue(r11, "format(format, *args)");
        r6.append(r11);
        r3 = r6.toString();
        r4 = r4 + 1;
        goto L3
    L5:
        return r3;
    }

    @NotNull
    public final String d(@NotNull URL r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        String r3 = r2.toString();
        Intrinsics.checkNotNullExpressionValue(r3, "url.toString()");
        return c(r3);
    }

    @NotNull
    public final File e(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cacheKey");
        return new File(g() + r4 + ".svga");
    }

    public final void f(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "path");
        File r0 = new File(r8);     // Catch: Exception -> L20
        if (r0.exists() == true) goto L7;
        r0 = null;
    L7:
        if (r0 == null) goto L28;
        File[] r1 = r0.listFiles();     // Catch: Exception -> L20
        if (r1 == null) goto L29;
        Intrinsics.checkNotNullExpressionValue(r1, "listFiles()");     // Catch: Exception -> L20
        int r2 = 0;
        int r3 = r1.length;     // Catch: Exception -> L20
    L11:
        if (r2 >= r3) goto L30;
        File r4 = r1[r2];     // Catch: Exception -> L20
        if (r4.exists() == true) goto L16;
    L19:
        r2 = r2 + 1;
        goto L11
    L16:
        if (r4.isDirectory() == false) goto L18;
        SVGACache r5 = a;     // Catch: Exception -> L20
        String r6 = r4.getAbsolutePath();     // Catch: Exception -> L20
        Intrinsics.checkNotNullExpressionValue(r6, "file.absolutePath");     // Catch: Exception -> L20
        r5.f(r6);     // Catch: Exception -> L20
    L18:
        r4.delete();     // Catch: Exception -> L20
        goto L19
    L30:
        return;
    L29:
        return;
    L28:
        return;
    L20:
        e = move-exception;
        com.opensource.svgaplayer.utils.log.d.c("SVGACache", "Clear svga cache path: " + r8 + " fail", e);
    }

    public final boolean h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cacheKey");
        if (i() == false) goto L5;
        File r3 = b(r2);
    L7:
        return r3.exists();
    L5:
        r3 = e(r2);
        goto L7
    }

    public final boolean i() {
        if (b != Type.DEFAULT) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean j() {
        if (Intrinsics.c("/", g()) == false) goto L5;
    L7:
        return false;
    L5:
        if (new File(g()).exists() == false) goto L7;
        return true;
    }

    public final void k(@Nullable Context r2) {
        l(r2, Type.DEFAULT);
    }

    public final void l(@Nullable Context r2, @NotNull Type r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        if (j() == false) goto L5;
        return;
    L5:
        if (r2 != null) goto L7;
        return;
    L7:
        c = r2.getCacheDir().getAbsolutePath() + "/svga/";
        File r4 = new File(g());
        if ((!r4.exists()) == true) goto L11;
        r4 = null;
    L11:
        if (r4 == null) goto L13;
        r4.mkdirs();
    L13:
        b = r3;
    }
}
