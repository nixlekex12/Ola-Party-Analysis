package com.joyy.hagorpc;

import android.content.Context;
import com.joyy.hagorpc.impl.DefaultNetworkDelegate;
import com.joyy.hagorpc.internal.f0;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class u {

    @NotNull
    private final Reference<Context> a;
    private boolean b;
    private int c;
    private int d;
    private boolean e;
    private boolean f;

    @Nullable
    private INetworkClient g;

    @NotNull
    private m h;

    @NotNull
    private l i;

    @NotNull
    private h j;

    @NotNull
    private j k;
    private boolean l;
    private long m;

    @NotNull
    private e n;

    public u(@Nullable Context r3, @Nullable INetworkClient r4) {
        this.c = -1;
        this.d = 3;
        this.e = true;
        this.m = 2000;
        this.n = new y(new com.joyy.hagorpc.impl.a());
        if (r3 != null) goto L5;
        WeakReference r5 = new WeakReference(null);
    L6:
        this.a = r5;
        this.g = r4;
        this.h = new DefaultNetworkDelegate();
        this.i = new com.joyy.hagorpc.impl.f();
        this.j = new com.joyy.hagorpc.impl.g();
        this.k = new com.joyy.hagorpc.impl.d();
        return;
    L5:
        r5 = new WeakReference(r3.getApplicationContext());
        goto L6
    }

    public u(@NotNull u r3) {
        Intrinsics.checkNotNullParameter(r3, "config");
        this.c = -1;
        this.d = 3;
        this.e = true;
        this.m = 2000;
        this.n = new y(new com.joyy.hagorpc.impl.a());
        Context r0 = r3.a();
        if (r0 != null) goto L5;
        WeakReference r1 = new WeakReference(null);
    L6:
        this.a = r1;
        this.b = r3.b;
        this.g = r3.g;
        this.c = r3.c;
        this.d = r3.d;
        this.e = r3.e;
        this.f = r3.f;
        this.h = r3.h;
        this.i = r3.i;
        this.j = r3.j;
        this.k = r3.k;
        e r2 = r3.n;
        if ((r2 instanceof y) == false) goto L9;
        r2 = ((y) r2).e();
    L9:
        if (r2 != null) goto L11;
        r2 = new com.joyy.hagorpc.impl.a();
    L11:
        r(r2);
        this.l = r3.l;
        this.m = r3.m;
        return;
    L5:
        r1 = new WeakReference(r0.getApplicationContext());
        goto L6
    }

    @Nullable
    public final Context a() {
        return this.a.get();
    }

    public final long b() {
        return this.m;
    }

    public final int c() {
        return this.c;
    }

    public final boolean d() {
        return this.l;
    }

    @NotNull
    public final j e() {
        return this.k;
    }

    @NotNull
    public final e f() {
        return this.n;
    }

    @NotNull
    public final l g() {
        return this.i;
    }

    @Nullable
    public final INetworkClient h() {
        return this.g;
    }

    @NotNull
    public final m i() {
        return this.h;
    }

    @NotNull
    public final h j() {
        return this.j;
    }

    public final boolean k() {
        return this.b;
    }

    public final int l() {
        return this.d;
    }

    public final boolean m() {
        return this.e;
    }

    public final boolean n() {
        return this.f;
    }

    public final void o(long r1) {
        this.m = r1;
    }

    public final void p(boolean r1) {
        this.l = r1;
    }

    public final void q(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    public final void r(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        y r0 = new y(r2);
        this.n = r0;
        com.joyy.hagorpc.internal.f.a.c(r0);
        f0.a.d(this.n);
    }

    public final void s(@NotNull l r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void t(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    @NotNull
    public String toString() {
        return "RPCConfig(mReliableBroadcast=" + this.b + ", mConnectRetryMax=" + this.c + ", mRequestRetryMax=" + this.d + ", mResendIfConnected=" + this.e + ", mUseGZip=" + this.f + ", enable423Handler=" + this.l + ", backOffStrategyTimeInterval=" + this.m + ", mNetworkDelegate=" + this.h.getClass().getName() + ", mMemoryDelegate=" + this.i.getClass().getName() + ", mNotifyFrequencyDelegate=" + this.j.getClass().getName() + ", mEventListener=" + this.k.getClass().getName() + ",mLogger=" + this.n + ')';
    }

    public final void u(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void v(boolean r1) {
        this.b = r1;
    }

    public final void w(int r1) {
        this.d = r1;
    }

    public final void x(boolean r1) {
        this.e = r1;
    }

    public final void y(boolean r1) {
        this.f = r1;
    }
}
