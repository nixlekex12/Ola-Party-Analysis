package com.inmobi.media;

import androidx.annotation.WorkerThread;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class p5<T> implements Runnable {
    public static final String d = null;

    @Nullable
    public final aa<T> a;

    @NotNull
    public final ic b;

    @Nullable
    public final Class<T> c;

    static {
        d = p5.class.getSimpleName();
    }

    public p5(@Nullable aa<T> r2, @NotNull ic r3, @Nullable Class<T> r4) {
        Intrinsics.checkNotNullParameter(r3, "request");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public void run() {
        int r0 = 0;
    L3:
        ic r1 = this.b;
        if (r0 > r1.y) goto L62;
        fa r2 = r1.b();
        if (this.b.B.get() == true) goto L7;
        if (r2.d() == false) goto L65;
        Intrinsics.checkNotNullExpressionValue(d, "TAG");
        ca r3 = r2.c;
        if (r3 != null) goto L17;
        String r4 = null;
    L18:
        Intrinsics.o("Get Unified Id failed:", r4);
        if (r0 == this.b.y) goto L20;
    L63:
        Thread.sleep(this.b.z * 1000);     // Catch: InterruptedException -> L52
    L55:
        if (this.b.B.get() == true) goto L56;
        r0 = r0 + 1;
        goto L3
    L56:
        aa<T> r5 = this.a;
        if (r5 == null) goto L78;
        r5.a();
        return;
    L78:
        return;
    L52:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue(d, "TAG");
        Intrinsics.o("Sleep interrupted", e.getMessage());
        goto L55
    L20:
        aa<T> r6 = this.a;
        if (r6 == null) goto L72;
        r6.a(r2.c);
        return;
    L72:
        return;
    L17:
        r4 = r3.b;
        goto L18
    L65:
        JSONObject r7 = new JSONObject(r2.b());     // Catch: Exception -> L39
        if (Intrinsics.c(this.c, JSONObject.class) == false) goto L31;
        aa<T> r8 = this.a;     // Catch: Exception -> L39
        if (r8 == null) goto L73;
        r8.onSuccess(r7);     // Catch: Exception -> L39
        return;
    L73:
        return;
    L31:
        Class<T> r9 = this.c;     // Catch: Exception -> L39
        if (r9 == null) goto L75;
        Object r10 = new m6().a(r7, r9);     // Catch: Exception -> L39
        aa<T> r11 = this.a;     // Catch: Exception -> L39
        if (r11 == null) goto L76;
        r11.onSuccess((T) r10);     // Catch: Exception -> L39
        return;
    L76:
        return;
    L75:
        return;
    L39:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue(d, "TAG");
        Intrinsics.o("Parsing Unified Id failed:", e.getMessage());
        if (r0 != this.b.y) goto L63;
        aa<T> r12 = this.a;
        if (r12 == null) goto L77;
        g4 r13 = g4.n;
        String r14 = e.getMessage();
        if (r14 != null) goto L48;
        r14 = "Exception while parsing the response";
    L48:
        r12.a(new ca(r13, r14));
        return;
    L77:
        return;
    L7:
        aa<T> r15 = this.a;
        if (r15 == null) goto L71;
        r15.a();
        return;
    L71:
        return;
    }
}
