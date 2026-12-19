package com.yy.hiyo.mixmodule.feedback.request.builder;

import android.util.Base64;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class FeedbackAes {

    @NotNull
    public static final FeedbackAes a = null;

    @NotNull
    private static final j b = null;

    @NotNull
    private static final j c = null;

    @Nullable
    private static Cipher d;

    static {
        a = new FeedbackAes();
        LazyThreadSafetyMode r1 = LazyThreadSafetyMode.NONE;
        b = k.a(r1, FeedbackAes$key$2.INSTANCE);
        c = k.a(r1, FeedbackAes$iv$2.INSTANCE);
        d = Cipher.getInstance("AES/CBC/PKCS5Padding");     // Catch: NoSuchPaddingException -> L5 NoSuchAlgorithmException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        StringBuilder r3 = new StringBuilder();
        r3.append("init NoSuchAlgorithmException e: ");
        e.printStackTrace();
        r3.append(Unit.a);
        m.l("FeedbackAes", r3.toString(), new Object[0]);
        return;
    L5:
        e = move-exception;
        StringBuilder r4 = new StringBuilder();
        r4.append("init NoSuchPaddingException e: ");
        e.printStackTrace();
        r4.append(Unit.a);
        m.l("FeedbackAes", r4.toString(), new Object[0]);
    }

    private FeedbackAes() {
    }

    @JvmStatic
    @NotNull
    public static final String a(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.CONTENT);
        byte[] r1 = null;
        Cipher r3 = d;     // Catch: Exception -> L10
        if (r3 == null) goto L6;
        FeedbackAes r5 = a;     // Catch: Exception -> L10
        r3.init(1, r5.c(), new IvParameterSpec(r5.b()));     // Catch: Exception -> L10
    L6:
        Cipher r4 = d;     // Catch: Exception -> L10
        if (r4 == null) goto L12;
        byte[] r9 = r8.getBytes(kotlin.text.b.b);     // Catch: Exception -> L10
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).getBytes(charset)");     // Catch: Exception -> L10
        r1 = r4.doFinal(r9);     // Catch: Exception -> L10
    L12:
        if (r1 != null) goto L15;
        m.l("FeedbackAes", "encrypt encryptedText == null", new Object[0]);
        return "encryptedText == null";
    L15:
        String r10 = Base64.encodeToString(r1, 0);
        Intrinsics.checkNotNullExpressionValue(r10, "encodeToString(encryptedText, Base64.DEFAULT)");
        return r10;
    L10:
        e = move-exception;
        StringBuilder r6 = new StringBuilder();
        r6.append("encrypt e: ");
        e.printStackTrace();
        r6.append(Unit.a);
        m.l("FeedbackAes", r6.toString(), new Object[0]);
        goto L12
    }

    private final byte[] b() {
        return (byte[]) c.getValue();
    }

    private final SecretKeySpec c() {
        return (SecretKeySpec) b.getValue();
    }
}
