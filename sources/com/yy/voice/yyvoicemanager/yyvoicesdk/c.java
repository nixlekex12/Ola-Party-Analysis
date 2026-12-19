package com.yy.voice.yyvoicemanager.yyvoicesdk;

import android.util.Base64;
import com.yy.appbase.envsetting.EnvSettingType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static final String b = null;
    private static int c;

    @NotNull
    private static final String d = null;

    @NotNull
    private static final String e = null;

    @NotNull
    private static final String f = null;

    @NotNull
    private static final String g = null;

    static {
        a = new c();
        b = "HmacSHA1";
        c = -1;
        d = "1164671593";
        e = "1365812526";
        f = "b4465c8e_be15_42";
        g = "2aeeb8de_2";
    }

    private c() {
    }

    private final String b() {
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L6;
        return d;
    L6:
        return e;
    }

    private final String c() {
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L6;
        return f;
    L6:
        return g;
    }

    private final byte[] d(ByteBuffer r3) {
        byte[] r0 = new byte[r3.position()];
        r3.position(0);
        r3.get(r0);
        r3.clear();
        r3.put(r0);
        return r0;
    }

    private final byte[] e(byte[] r3, byte[] r4) {
        String r0 = b;
        SecretKeySpec r1 = new SecretKeySpec(r4, r0);
        Mac r5 = Mac.getInstance(r0);
        r5.init(r1);
        byte[] r6 = r5.doFinal(r3);
        Intrinsics.checkNotNullExpressionValue(r6, "mac.doFinal(datas)");
        return r6;
    }

    @NotNull
    public final byte[] a(long r7, long r9, @Nullable byte[] r11) {
        byte[] r1 = c().getBytes(kotlin.text.b.b);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).getBytes(charset)");
        ByteBuffer r2 = ByteBuffer.allocate(100);
        r2.order(ByteOrder.BIG_ENDIAN);
        if (r11 == null) goto L5;
        int r4 = r11.length;
    L6:
        r2.putShort((short) (r4 + 48));
        r2.putLong(Long.parseLong(b()));
        r2.putLong(r7);
        r2.putLong(System.currentTimeMillis());
        r2.putInt((int) r9);
        if (r11 == null) goto L9;
        r2.putShort((short) r11.length);
        r2.put(r11);
    L16:
        Intrinsics.checkNotNullExpressionValue(r2, "buffer");     // Catch: Exception -> L12
        r2.put(e(d(r2), r1));     // Catch: Exception -> L12
    L14:
        Intrinsics.checkNotNullExpressionValue(r2, "buffer");
        byte[] r8 = Base64.encode(d(r2), 8);
        Intrinsics.checkNotNullExpressionValue(r8, "encode(\n            getB…buffer), Base64.URL_SAFE)");
        return r8;
    L12:
        e = move-exception;
        e.printStackTrace();
        goto L14
    L9:
        r2.putShort(0);
        goto L16
    L5:
        r4 = 0;
        goto L6
    }
}
