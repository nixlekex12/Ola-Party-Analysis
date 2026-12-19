package com.facebook.internal.security;

import android.util.Base64;
import android.util.Log;
import com.facebook.w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.h;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static final String b = null;

    static {
        a = new c();
        b = "/.well-known/oauth/openid/keys/";
    }

    private c() {
    }

    public static /* synthetic */ void a(URL r0, Ref$ObjectRef r1, String r2, ReentrantLock r3, Condition r4) {
        d(r0, r1, r2, r3, r4);
    }

    @JvmStatic
    @NotNull
    public static final PublicKey b(@NotNull String r13) {
        Intrinsics.checkNotNullParameter(r13, "key");
        byte[] r14 = Base64.decode(h.J(h.J(h.J(r13, "\n", "", false, 4, null), "-----BEGIN PUBLIC KEY-----", "", false, 4, null), "-----END PUBLIC KEY-----", "", false, 4, null), 0);
        Intrinsics.checkNotNullExpressionValue(r14, "decode(pubKeyString, Base64.DEFAULT)");
        X509EncodedKeySpec r0 = new X509EncodedKeySpec(r14);
        PublicKey r15 = KeyFactory.getInstance("RSA").generatePublic(r0);
        Intrinsics.checkNotNullExpressionValue(r15, "kf.generatePublic(x509publicKey)");
        return r15;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    @Nullable
    public static final String c(@NotNull final String r11) {
        Intrinsics.checkNotNullParameter(r11, "kid");
        final URL r2 = new URL("https", Intrinsics.o("www.", w.v()), b);
        final ReentrantLock r0 = new ReentrantLock();
        final Condition r7 = r0.newCondition();
        final Ref$ObjectRef r8 = new Ref$ObjectRef();
        w.u().execute(new b(r2, r8, r11, r0, r7));
        r0.lock();
        r7.await(5000, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L6
        r0.unlock();
        return (String) r8.element;
    L6:
        th = move-exception;
        r0.unlock();
        throw th;
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.String] */
    private static final void d(URL r3, Ref$ObjectRef r4, String r5, ReentrantLock r6, Condition r7) {
        Intrinsics.checkNotNullParameter(r3, "$openIdKeyUrl");
        Intrinsics.checkNotNullParameter(r4, "$result");
        Intrinsics.checkNotNullParameter(r5, "$kid");
        Intrinsics.checkNotNullParameter(r6, "$lock");
        URLConnection r8 = r3.openConnection();
        if (r8 == null) goto L38;
        HttpURLConnection r9 = (HttpURLConnection) r8;
        InputStream r0 = r9.getInputStream();     // Catch: Throwable -> L16 Exception -> L18
        Intrinsics.checkNotNullExpressionValue(r0, "connection.inputStream");     // Catch: Throwable -> L16 Exception -> L18
        Reader r2 = new InputStreamReader(r0, kotlin.text.b.b);     // Catch: Throwable -> L16 Exception -> L18
        if ((r2 instanceof BufferedReader) == false) goto L8;
        BufferedReader r10 = (BufferedReader) r2;     // Catch: Throwable -> L16 Exception -> L18
    L9:
        String r1 = TextStreamsKt.f(r10);     // Catch: Throwable -> L16 Exception -> L18
        r9.getInputStream().close();     // Catch: Throwable -> L16 Exception -> L18
        r4.element = new JSONObject(r1).optString(r5);     // Catch: Throwable -> L16 Exception -> L18
        r9.disconnect();
        r6.lock();
        r7.signal();     // Catch: Throwable -> L13
        Unit r11 = Unit.a;     // Catch: Throwable -> L13
    L12:
        r6.unlock();
        return;
    L13:
        th = move-exception;
        r6.unlock();
        throw th;
    L8:
        r10 = new BufferedReader(r2, Segment.SIZE);     // Catch: Throwable -> L16 Exception -> L18
    L16:
        th = move-exception;
        r9.disconnect();
        r6.lock();
        r7.signal();     // Catch: Throwable -> L34
        Unit r12 = Unit.a;     // Catch: Throwable -> L34
        r6.unlock();
        throw th;
    L34:
        th = move-exception;
        r6.unlock();
        throw th;
    L18:
        e = move-exception;
        String r13 = a.getClass().getName();     // Catch: Throwable -> L16
        String r14 = e.getMessage();     // Catch: Throwable -> L16
        if (r14 != null) goto L22;
        r14 = "Error getting public key";
    L22:
        Log.d(r13, r14);     // Catch: Throwable -> L16
        r9.disconnect();
        r6.lock();
        r7.signal();     // Catch: Throwable -> L27
        Unit r15 = Unit.a;     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        r6.unlock();
        throw th;
    L38:
        throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
    }

    @JvmStatic
    public static final boolean e(@NotNull PublicKey r1, @NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r1, "publicKey");
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "signature");
        Signature r0 = Signature.getInstance("SHA256withRSA");     // Catch: Exception -> L5
        r0.initVerify(r1);     // Catch: Exception -> L5
        byte[] r4 = r2.getBytes(kotlin.text.b.b);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r4, "(this as java.lang.String).getBytes(charset)");     // Catch: Exception -> L5
        r0.update(r4);     // Catch: Exception -> L5
        byte[] r5 = Base64.decode(r3, 8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "decode(signature, Base64.URL_SAFE)");     // Catch: Exception -> L5
        return r0.verify(r5);
    L5:
        return false;
    }
}
