package com.hiyo.netquality.keep;

import android.content.Context;
import com.hiyo.grace.Grace;
import com.hiyo.grace.c0;
import com.hiyo.grace.s0;
import com.hiyo.grace.t0;
import com.hiyo.grace.v0;
import com.hiyo.netlibbase.NetLibDef;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class d implements Runnable {

    @NotNull
    private static final a c = null;

    @NotNull
    private final c a;

    @NotNull
    private final e b;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public d(@NotNull c r2, @NotNull e r3) {
        Intrinsics.checkNotNullParameter(r2, "item");
        Intrinsics.checkNotNullParameter(r3, "context");
        this.a = r2;
        this.b = r3;
    }

    public final void a() {
        c0 r0 = this.b.pool();
        if (r0 == null) goto L6;
        r0.execute(this);
        return;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context r1 = this.b.appContext();
        if (r1 != null) goto L5;
        return;
    L5:
        if (v0.a.c(r1) == false) goto L27;
        Result.a r2 = Result.Companion;     // Catch: Throwable -> L19
        this.b.i("KeepConnectReqTask", "start keep alive call " + this.a.a());     // Catch: Throwable -> L19
        String r3 = this.a.b();     // Catch: Throwable -> L19
        if (r3 != null) goto L9;
        r3 = "https://" + this.a.a();     // Catch: Throwable -> L19
    L9:
        Grace r4 = this.b.b();     // Catch: Throwable -> L19
        if (r4 == null) goto L14;
        t0 r5 = r4.E();     // Catch: Throwable -> L19
        if (r5 == null) goto L14;
        t0.b r6 = r5.e(r4.k(), null, r3, NetLibDef.CRONET.getNetLibName());     // Catch: Throwable -> L19
    L15:
        if (r6 == null) goto L18;
        s0.a.C0498a r7 = new s0.a.C0498a(r6.b(), null, r6.a());     // Catch: Throwable -> L19
        this.b.i("KeepConnectReqTask", "start keep alive call origin: " + this.a.a() + ",final: " + r7.b());     // Catch: Throwable -> L19
        r4.V(r.g(new s0.a.C0498a[]{r7}));     // Catch: Throwable -> L19
        Object r8 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L19
    L21:
        Throwable r9 = Result.m829exceptionOrNullimpl(r8);
        if (r9 == null) goto L28;
        this.b.e("KeepConnectReqTask", "keep alive call error", r9);
        return;
    L28:
        return;
    L18:
        throw new IllegalArgumentException("dispatch result is null");     // Catch: Throwable -> L19
    L14:
        r6 = null;
    L19:
        th = move-exception;
        Result.a r10 = Result.Companion;
        r8 = Result.m826constructorimpl(n.a(th));
        goto L21
    }
}
