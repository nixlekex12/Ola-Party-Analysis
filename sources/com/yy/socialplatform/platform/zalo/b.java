package com.yy.socialplatform.platform.zalo;

import android.util.Base64;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.SecureRandom;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    @NotNull
    public static final b a = null;

    @NotNull
    private static final String b = null;

    static {
        a = new b();
        b = "hg_zalo_access_token";
    }

    private b() {
    }

    private final String a(String r4) {
        Charset r0 = Charset.forName("US-ASCII");     // Catch: Exception -> L4
        Intrinsics.checkNotNullExpressionValue(r0, "forName(charsetName)");     // Catch: Exception -> L4
        byte[] r5 = r4.getBytes(r0);     // Catch: Exception -> L4
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).getBytes(charset)");     // Catch: Exception -> L4
        MessageDigest r1 = MessageDigest.getInstance("SHA-256");     // Catch: Exception -> L4
        r1.update(r5, 0, r5.length);     // Catch: Exception -> L4
        byte[] r6 = r1.digest();     // Catch: Exception -> L4
        Intrinsics.checkNotNullExpressionValue(r6, "md.digest()");     // Catch: Exception -> L4
        String r7 = Base64.encodeToString(r6, 11);     // Catch: Exception -> L4
    L6:
        if (r7 != null) goto L11;
        return "";
    L11:
        return r7;
    L4:
        e = move-exception;
        m.e("HGZalo", e);
        r7 = null;
        goto L6
    }

    private final String b() {
        byte[] r1 = new byte[32];
        new SecureRandom().nextBytes(r1);
        String r0 = Base64.encodeToString(r1, 11);
        Intrinsics.checkNotNullExpressionValue(r0, "encodeToString(code, Bas…RAP or Base64.NO_PADDING)");
        return r0;
    }

    @JvmStatic
    @NotNull
    public static final String e() {
        String r0 = d1.p(b, "");
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @NotNull
    public final a c() {
        String r0 = b();
        String r1 = a(r0);
        m.l("HGZalo", "genZaloCodeChallenge codeVerify: " + r0 + ", codeChallenge: " + r1, new Object[0]);
        return new a(r0, r1);
    }

    public final boolean d() {
        if (d1.n("hg_zalo_access_token_expire_at", 0) >= System.currentTimeMillis()) goto L5;
        return true;
    L5:
        return false;
    }
}
