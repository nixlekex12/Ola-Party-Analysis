package com.inmobi.media;

import android.content.Context;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class k4 implements m4 {

    @NotNull
    public final i4<?> a;

    @NotNull
    public final bb b;

    @Nullable
    public final tb c;
    public final String d;

    @NotNull
    public final AtomicBoolean e;

    @NotNull
    public final AtomicBoolean f;

    @NotNull
    public final List<String> g;

    @Nullable
    public ScheduledExecutorService h;

    @Nullable
    public h4 i;

    public k4(@NotNull i4<?> r2, @NotNull bb r3, @NotNull h4 r4, @Nullable tb r5) {
        Intrinsics.checkNotNullParameter(r2, "mEventDao");
        Intrinsics.checkNotNullParameter(r3, "mPayloadProvider");
        Intrinsics.checkNotNullParameter(r4, "eventConfig");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = k4.class.getSimpleName();
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.g = new LinkedList();
        this.i = r4;
    }

    public static final void a(k4 r13, ce r14, boolean r15) {
        Intrinsics.checkNotNullParameter(r13, "this$0");
        h4 r0 = r13.i;
        if (r13.f.get() == false) goto L5;
        return;
    L5:
        if (r13.e.get() == true) goto L33;
        if (r0 == null) goto L36;
        Intrinsics.checkNotNullExpressionValue(r13.d, "TAG");
        r13.a.a(r0.b);
        int r1 = r13.a.b();
        int r2 = u3.a.p();
        h4 r3 = r13.i;
        if (r3 != null) goto L11;
        int r5 = 0;
    L16:
        if (r3 != null) goto L19;
        long r4 = 0;
    L18:
        long r6 = r4;
        boolean r7 = r13.a.b(r0.d);
        boolean r8 = r13.a.a(r0.c, r0.d);
        if (r5 <= r1) goto L28;
        if (r7 == true) goto L28;
        if (r8 == true) goto L28;
        return;
    L28:
        j4 r9 = r13.b.a();
        if (r9 == null) goto L35;
        r13.e.set(true);
        l4 r10 = l4.a;
        String r11 = r0.k;
        int r12 = 1 + r0.a;
        Intrinsics.checkNotNullParameter(r9, "payload");
        Intrinsics.checkNotNullParameter(r13, "listener");
        r10.a(r9, r11, r12, r12, r6, r14, r13, r15);
        return;
    L35:
        return;
    L19:
        if (r2 == 0) goto L23;
        if (r2 != 1) goto L23;
        r4 = r3.i;
    L23:
        r4 = r3.j;
        goto L18
    L11:
        if (r2 == 0) goto L15;
        if (r2 != 1) goto L15;
        r5 = r3.e;
    L15:
        r5 = r3.g;
        goto L16
    L36:
        return;
    }

    public final void a() {
        ScheduledExecutorService r0 = this.h;
        if (r0 == null) goto L6;
        r0.shutdownNow();
    L6:
        this.h = null;
        this.e.set(false);
        this.f.set(true);
        this.g.clear();
        this.i = null;
    }

    public final void a(ce r10, long r11, final boolean r13) {
        if (this.g.contains("default") == true) goto L23;
        this.g.add("default");
        if (this.h != null) goto L7;
        String r1 = this.d;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        this.h = com.yy.base.taskexecutor.hook.a.k(new q5(r1), "\u200bcom.inmobi.media.k4", "com.inmobi.media.k4#a");
    L7:
        Intrinsics.checkNotNullExpressionValue(this.d, "TAG");
        ScheduledExecutorService r2 = this.h;
        if (r2 == null) goto L24;
        final ce r12 = null;
        Runnable r3 = new dh(this, r12, r13);
        h4 r14 = this.i;
        i4<?> r15 = this.a;
        r15.getClass();
        Context r0 = vc.d();
        long r4 = -1;
        if (r0 == null) goto L15;
        r4 = t6.b.a(r0, "batch_processing_info").a(Intrinsics.o(r15.a, "_last_batch_process"), -1);
    L15:
        if (((int) r4) != (-1)) goto L17;
        this.a.c(System.currentTimeMillis());
    L17:
        TimeUnit r16 = TimeUnit.MILLISECONDS;
        long r5 = r16.toSeconds(r4);
        if (r14 != null) goto L20;
        long r7 = 0;
    L21:
        r2.scheduleAtFixedRate(r3, Math.max(0, (r5 + r7) - r16.toSeconds(System.currentTimeMillis())), r11, TimeUnit.SECONDS);
        return;
    L20:
        r7 = r14.c;
        goto L21
    L24:
        return;
    }

    public final void a(@NotNull h4 r2) {
        Intrinsics.checkNotNullParameter(r2, "eventConfig");
        this.i = r2;
    }

    @Override // com.inmobi.media.m4
    public void a(@NotNull j4 r4) {
        Intrinsics.checkNotNullParameter(r4, "eventPayload");
        Intrinsics.checkNotNullExpressionValue(this.d, "TAG");
        this.a.a(r4.a);
        this.a.c(System.currentTimeMillis());
        tb r0 = this.c;
        if (r0 == null) goto L6;
        r0.a(r4.a, true);
    L6:
        this.e.set(false);
    }

    @Override // com.inmobi.media.m4
    public void a(@NotNull j4 r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "eventPayload");
        Intrinsics.checkNotNullExpressionValue(this.d, "TAG");
        if (r3.c == false) goto L6;
        if (r4 == false) goto L6;
        this.a.a(r3.a);
    L6:
        this.a.c(System.currentTimeMillis());
        tb r5 = this.c;
        if (r5 == null) goto L10;
        r5.a(r3.a, false);
    L10:
        this.e.set(false);
    }

    public final void a(boolean r4) {
        h4 r0 = this.i;
        if (this.f.get() == true) goto L8;
        if (r0 == null) goto L9;
        a(null, r0.c, r4);
        return;
    L9:
        return;
    }
}
