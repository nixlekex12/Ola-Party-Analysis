package com.hiyo.grace;

import android.content.Context;
import com.hiyo.grace.exception.GraceContextNullException;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public class DefaultGraceContext implements a0 {
    private final boolean a;

    @Nullable
    private final com.hago.kmmbase.g b;

    @Nullable
    private final w1 c;

    @NotNull
    private final WeakReference<Context> d;

    @NotNull
    private final kotlin.j e;

    @NotNull
    private final kotlin.j f;

    public DefaultGraceContext(@NotNull Context r2, boolean r3, @Nullable com.hago.kmmbase.g r4, @Nullable w1 r5, @Nullable final n0 r6, @Nullable final q0 r7, final int r8) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = new WeakReference(r2.getApplicationContext());
        this.e = kotlin.k.b(new DefaultGraceContext$mCallEventMonitor$2(r6, this));
        this.f = kotlin.k.b(new DefaultGraceContext$mNetLibDisasterMonitor$2(r7, this, r8));
    }

    private final n0 c() {
        return (n0) this.e.getValue();
    }

    private final q0 d() {
        return (q0) this.f.getValue();
    }

    @NotNull
    public Context a() {
        Context r0 = this.d.get();
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new GraceContextNullException();
    }

    @Override // com.hiyo.grace.a0
    public /* bridge */ /* synthetic */ Object appContext() {
        return a();
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof DefaultGraceContext) == true) goto L8;
        return false;
    L8:
        DefaultGraceContext r6 = (DefaultGraceContext) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(c(), r6.c()) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(d(), r6.d()) == true) goto L23;
        return false;
    L23:
        return true;
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public w1 getStatListener() {
        return this.c;
    }

    public int hashCode() {
        int r0 = androidx.privacysandbox.ads.adservices.adid.a.a(this.a) * 31;
        com.hago.kmmbase.g r1 = this.b;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        w1 r5 = this.c;
        if (r5 == null) goto L9;
        int r6 = r5.hashCode();
    L10:
        int r7 = (r4 + r6) * 31;
        n0 r8 = c();
        if (r8 == null) goto L13;
        int r9 = r8.hashCode();
    L14:
        int r10 = (r7 + r9) * 31;
        q0 r11 = d();
        if (r11 == null) goto L18;
        r2 = r11.hashCode();
    L18:
        return r10 + r2;
    L13:
        r9 = 0;
        goto L14
    L9:
        r6 = 0;
        goto L10
    L5:
        r3 = 0;
        goto L6
    }

    @Override // com.hiyo.grace.a0
    public boolean isDebuggable() {
        return this.a;
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public com.hago.kmmbase.g logger() {
        return this.b;
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public c0 pool() {
        return a0.a.b(this);
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public n0 q() {
        return c();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public c0 queue() {
        return a0.a.c(this);
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public q0 s() {
        return d();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public c0 v() {
        return a0.a.a(this);
    }
}
