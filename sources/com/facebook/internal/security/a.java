package com.facebook.internal.security;

import android.content.Context;
import android.content.pm.Signature;
import android.util.Base64;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @JvmStatic
    @NotNull
    public static final String a(@NotNull Context r6) {
        Intrinsics.checkNotNullParameter(r6, "ctx");
        Signature[] r7 = r6.getPackageManager().getPackageInfo(r6.getPackageName(), 64).signatures;     // Catch: Throwable -> L13
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L13
        MessageDigest r1 = MessageDigest.getInstance("SHA1");     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r7, "signatures");     // Catch: Throwable -> L13
        int r2 = r7.length;     // Catch: Throwable -> L13
        boolean r3 = false;
        int r4 = 0;
    L4:
        if (r4 >= r2) goto L7;
        Signature r5 = r7[r4];     // Catch: Throwable -> L13
        r4 = r4 + 1;     // Catch: Throwable -> L13
        r1.update(r5.toByteArray());     // Catch: Throwable -> L13
        r0.append(Base64.encodeToString(r1.digest(), 0));     // Catch: Throwable -> L13
        r0.append(":");     // Catch: Throwable -> L13
        goto L4
    L7:
        if (r0.length() <= 0) goto L9;
        r3 = true;
    L9:
        if (r3 == false) goto L11;
        r0.setLength(r0.length() - 1);     // Catch: Throwable -> L13
    L11:
        String r8 = r0.toString();     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r8, "sb.toString()");     // Catch: Throwable -> L13
        return r8;
    L13:
        return "";
    }
}
