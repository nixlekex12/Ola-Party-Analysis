package com.hiyo.kmm.feedback.internal.bridge;

import android.util.Base64;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.nio.charset.Charset;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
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

    @NotNull
    public final String a(@NotNull String r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r8, "key");
        Intrinsics.checkNotNullParameter(r9, "offset");
        Cipher r1 = Cipher.getInstance("AES/CBC/PKCS5Padding");     // Catch: Exception -> L5
        Charset r4 = kotlin.text.b.b;     // Catch: Exception -> L5
        byte[] r10 = r8.getBytes(r4);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).getBytes(charset)");     // Catch: Exception -> L5
        SecretKeySpec r3 = new SecretKeySpec(r10, "AES");     // Catch: Exception -> L5
        byte[] r11 = r9.getBytes(r4);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String).getBytes(charset)");     // Catch: Exception -> L5
        r1.init(1, r3, new IvParameterSpec(r11));     // Catch: Exception -> L5
        byte[] r12 = r7.getBytes(r4);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String).getBytes(charset)");     // Catch: Exception -> L5
        String r13 = Base64.encodeToString(r1.doFinal(r12), 0);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r13, "encodeToString(encryptedText, Base64.DEFAULT)");     // Catch: Exception -> L5
        return r13;
    L5:
        e = move-exception;
        e.printStackTrace();
        return "";
    }
}
