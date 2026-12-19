package com.inmobi.media;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.security.MessageDigest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class be {

    @NotNull
    public static final be a = null;

    @Nullable
    public static q0 b;

    static {
        a = new be();
    }

    public be() {
    }

    public static final void g() {
        a.e();
    }

    @Nullable
    public final String a(@Nullable String r2) {
        return a(r2, "SHA-1");
    }

    public final String a(String r9, String r10) {
        if (r9 != null) goto L36;
        return "TEST_EMULATOR";
    L36:
        int r1 = r9.length() - 1;     // Catch: Exception -> L33
        int r3 = 0;
        int r4 = 0;
        boolean r5 = false;
    L4:
        if (r4 > r1) goto L20;
        if (r5 == true) goto L7;
        int r6 = r4;
    L9:
        if (Intrinsics.h(r9.charAt(r6), 32) > 0) goto L11;
        boolean r7 = true;
    L12:
        if (r5 == false) goto L13;
        if (r7 == false) goto L20;
        r1 = r1 - 1;     // Catch: Exception -> L33
        goto L4
    L13:
        if (r7 == false) goto L14;
        r4 = r4 + 1;     // Catch: Exception -> L33
        goto L4
    L14:
        r5 = true;
        goto L4
    L11:
        r7 = false;
        goto L12
    L7:
        r6 = r1;
    L20:
        if (Intrinsics.c("", r9.subSequence(r4, r1 + 1).toString()) == true) goto L49;
        MessageDigest r11 = MessageDigest.getInstance(r10);     // Catch: Exception -> L33
        byte[] r12 = r9.getBytes(kotlin.text.b.b);     // Catch: Exception -> L33
        Intrinsics.checkNotNullExpressionValue(r12, "(this as java.lang.String).getBytes(charset)");     // Catch: Exception -> L33
        r11.update(r12);     // Catch: Exception -> L33
        byte[] r13 = r11.digest();     // Catch: Exception -> L33
        StringBuilder r14 = new StringBuilder();     // Catch: Exception -> L33
        Intrinsics.checkNotNullExpressionValue(r13, "byteData");     // Catch: Exception -> L33
        int r0 = r13.length;     // Catch: Exception -> L33
    L23:
        if (r3 >= r0) goto L30;
        byte r2 = r13[r3];     // Catch: Exception -> L33
        r3 = r3 + 1;     // Catch: Exception -> L33
        String r8 = Integer.toString(((byte) (r2 & ((byte) 255))) + PublisherCallbacks.NORMAL_FLOW, CharsKt.checkRadix(16));     // Catch: Exception -> L33
        Intrinsics.checkNotNullExpressionValue(r8, "java.lang.Integer.toStri…(this, checkRadix(radix))");     // Catch: Exception -> L33
        if (r8 == null) goto L28;
        String r15 = r8.substring(1);     // Catch: Exception -> L33
        Intrinsics.checkNotNullExpressionValue(r15, "(this as java.lang.String).substring(startIndex)");     // Catch: Exception -> L33
        r14.append(r15);     // Catch: Exception -> L33
        goto L23
    L28:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Exception -> L33
    L30:
        return r14.toString();
    L49:
        return "TEST_EMULATOR";
    L33:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("be", "TAG");
        Intrinsics.o("SDK encountered an unexpected error attempting to get digested UID; ", e.getMessage());
        return null;
    }

    @WorkerThread
    public final void a() {
        e();     // Catch: Exception -> L4
        d();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("be", "TAG");
        Intrinsics.o("SDK encountered an unexpected error while initializing the UID helper component; ", e.getMessage());
    }

    @Nullable
    public final q0 b() {
        return b;
    }

    @Nullable
    public final String b(@Nullable String r2) {
        return a(r2, "MD5");
    }

    @Nullable
    public final Boolean c() {
        q0 r0 = b;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.c();
    }

    public final void d() {
        q0 r2 = b;     // Catch: Exception -> L9
        if (r2 == null) goto L14;
        String r3 = r2.a();     // Catch: Exception -> L9
        if (r3 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue("be", "TAG");     // Catch: Exception -> L9
        p7.a((byte) 2, "be", Intrinsics.o("Publisher device Id is ", r3));     // Catch: Exception -> L9
        return;
    L15:
        return;
    L14:
        return;
    L9:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("be", "TAG");
        Intrinsics.o("SDK encountered an unexpected error attempting to print the publisher test ID; ", e.getMessage());
    }

    @WorkerThread
    public final void e() {
        Context r2 = vc.d();     // Catch: Exception -> L20
        if (r2 == null) goto L29;
        q0 r3 = new q0();     // Catch: Exception -> L20
        kotlin.jvm.internal.z.b(AdvertisingIdClient.class).f();     // Catch: NoClassDefFoundError -> L8 Exception -> L20
        boolean r4 = true;
    L9:
        if (r4 == false) goto L30;
        AdvertisingIdClient.Info r5 = AdvertisingIdClient.getAdvertisingIdInfo(r2);     // Catch: Exception -> L17
        Intrinsics.checkNotNullExpressionValue(r5, "getAdvertisingIdInfo(context)");     // Catch: Exception -> L17
        r3.a(r5.getId());     // Catch: Exception -> L17
        r3.a(r5.isLimitAdTrackingEnabled());     // Catch: Exception -> L17
        b = r3;     // Catch: Exception -> L17
        if (Intrinsics.c(lb.a.o(), Boolean.TRUE) == false) goto L31;
        q0 r6 = b;     // Catch: Exception -> L17
        if (r6 == null) goto L32;
        r6.a(null);     // Catch: Exception -> L17
    L33:
        return;
    L32:
        return;
    L31:
        return;
    L17:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("be", "TAG");     // Catch: Exception -> L20
        Intrinsics.o("SDK encountered unexpected error in trying to set the advertising ID ", e.getMessage());     // Catch: Exception -> L20
        return;
    L30:
        return;
    L8:
        r4 = false;
        goto L9
    L29:
        return;
    L20:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("be", "TAG");
        Intrinsics.o("SDK encountered unexpected error in setting the advertising ID; ", e.getMessage());
    }

    public final void f() {
        if (b == null) goto L17;
        String r1 = null;
        if (Intrinsics.c(lb.a.o(), Boolean.TRUE) == false) goto L10;
        q0 r0 = b;
        if (r0 == null) goto L20;
        r0.a(null);
        return;
    L20:
        return;
    L10:
        q0 r2 = b;
        if (r2 == null) goto L14;
        r1 = r2.a();
    L14:
        if (r1 != null) goto L19;
        vc.a(new vf());
        return;
    L19:
        return;
    }
}
