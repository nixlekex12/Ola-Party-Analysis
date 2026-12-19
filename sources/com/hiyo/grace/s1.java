package com.hiyo.grace;

import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public abstract class s1 implements Closeable {

    @NotNull
    public static final a b = null;

    @Nullable
    private com.hiyo.grace.singlerequest.a a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public s1() {
    }

    @Nullable
    public final com.hiyo.grace.common.d a() {
        BufferedSource r0 = i();
        if (r0 != null) goto L7;
        return null;
    L7:
        return new com.hiyo.grace.common.d(r0, this.a);
    }

    @Nullable
    public final byte[] b() throws IOException {
        long r0 = d();
        if (r0 > 2147483647L) goto L24;
        BufferedSource r1 = i();
        if (r1 != null) goto L25;
        return null;
    L25:
        byte[] r3 = r1.readByteArray();     // Catch: Throwable -> L8
        th = null;
    L27:
        r1.close();     // Catch: Throwable -> L12
    L16:
        if (th != null) goto L21;
        Intrinsics.e(r3);
        if (r3 != null) goto L29;
        return null;
    L29:
        return r3;
    L21:
        throw th;
    L12:
        th = move-exception;
        if (th != null) goto L15;
        th = th;
        goto L16
    L15:
        kotlin.e.a(th, th);
    L8:
        th = th;
        r3 = null;
        goto L27
    L24:
        throw new IOException("Cannot buffer entire body for content length: " + r0);
    }

    @NotNull
    public final com.hiyo.grace.bridge.a c() {
        k0 r0 = e();
        if (r0 == null) goto L7;
        com.hiyo.grace.bridge.a r1 = r0.c(com.hiyo.grace.bridge.b.e());
        if (r1 == null) goto L7;
        return r1;
    L7:
        return com.hiyo.grace.bridge.b.e();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        BufferedSource r0 = i();
        if (r0 == null) goto L6;
        com.hiyo.grace.common.a.d(r0);
        return;
    }

    public abstract long d();

    @Nullable
    public abstract k0 e();

    @Nullable
    public byte[] g() throws IOException {
        BufferedSource r0 = i();
        if (r0 == null) goto L7;
        byte[] r1 = r0.readByteArray();
        if (r1 == null) goto L7;
        return com.hago.kmmbase.m.e(r1);
    L7:
        return null;
    }

    public final void h(@Nullable com.hiyo.grace.singlerequest.a r1) {
        this.a = r1;
    }

    @Nullable
    public abstract BufferedSource i();

    @NotNull
    public final String string() throws IOException {
        BufferedSource r0 = i();
        if (r0 == null) goto L20;
        Throwable r1 = null;
        String r2 = com.hiyo.grace.bridge.d.k(r0.readByteArray(), com.hiyo.grace.common.a.i(r0, c()));     // Catch: Throwable -> L7
    L22:
        r0.close();     // Catch: Throwable -> L11
    L15:
        if (r1 != null) goto L19;
        Intrinsics.e(r2);
        if (r2 == null) goto L20;
        return r2;
    L19:
        throw r1;
    L11:
        th = move-exception;
        if (r1 != null) goto L14;
        r1 = th;
        goto L15
    L14:
        kotlin.e.a(r1, th);
    L7:
        th = move-exception;
        r2 = null;
        r1 = th;
    L20:
        return "";
    }
}
