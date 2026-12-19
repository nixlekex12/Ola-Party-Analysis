package com.inmobi.media;

import android.annotation.SuppressLint;
import android.util.Base64;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.nio.charset.Charset;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class f4 {

    @NotNull
    public static final f4 a = null;

    static {
        a = new f4();
    }

    public f4() {
    }

    @SuppressLint({"GetInstance"})
    @NotNull
    public final String a(@NotNull String r5, @Nullable byte[] r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullExpressionValue("f4", "TAG");
        Intrinsics.o("plainText = ", r5);
        SecretKeySpec r2 = new SecretKeySpec(r6, "AES");
        Cipher r7 = Cipher.getInstance("AES/ECB/PKCS7Padding");     // Catch: Throwable -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "getInstance(AES_ENCRYPTION_ALGORITHM)");     // Catch: Throwable -> L5
        r7.init(1, r2);     // Catch: Throwable -> L5
        byte[] r8 = r5.getBytes(kotlin.text.b.b);     // Catch: Throwable -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "(this as java.lang.String).getBytes(charset)");     // Catch: Throwable -> L5
        byte[] r9 = r7.doFinal(r8);     // Catch: Throwable -> L5
    L6:
        byte[] r10 = Base64.encode(r9, 2);
        Intrinsics.checkNotNullExpressionValue(r10, "encode(cipherText, NO_WRAP)");
        String r3 = new String(r10, kotlin.text.b.b);
        Intrinsics.checkNotNullExpressionValue("f4", "TAG");
        Intrinsics.o("cipherTextString = ", r3);
        return r3;
    L5:
        r9 = null;
        goto L6
    }

    @Nullable
    public final byte[] a(@Nullable String r5) {
        int r0 = 0;
        if (r5 != null) goto L5;
        int r1 = 0;
    L6:
        if (r5 != null) goto L8;
        String r6 = null;
    L9:
        String r7 = String.valueOf(r6);
    L10:
        if (r0 >= r1) goto L12;
        r7 = Intrinsics.o(r7, ContainerUtils.KEY_VALUE_DELIMITER);
        r0 = r0 + 1;
        goto L10
    L12:
        Charset r2 = kotlin.text.b.b;
        if (r7 == null) goto L17;
        byte[] r8 = r7.getBytes(r2);
        Intrinsics.checkNotNullExpressionValue(r8, "(this as java.lang.String).getBytes(charset)");
        return Base64.decode(r8, 2);
    L17:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    L8:
        r6 = kotlin.text.h.q1(r5).toString();
        goto L9
    L5:
        int r3 = r5.length() % 4;
        r1 = r3 + ((((r3 ^ 4) & ((-r3) | r3)) >> 31) & 4);
        goto L6
    }
}
