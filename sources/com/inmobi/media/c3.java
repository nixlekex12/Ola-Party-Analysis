package com.inmobi.media;

import android.content.Context;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class c3 {

    @Nullable
    public final e a;
    public final long b;
    public final String c;

    @NotNull
    public final e3 d;
    public long e;

    @NotNull
    public final AtomicBoolean f;

    @NotNull
    public final AtomicBoolean g;

    public c3(@Nullable e r1, long r2) {
        this.a = r1;
        this.b = r2;
        this.c = c3.class.getSimpleName();
        this.d = new e3();
        this.e = -1;
        this.f = new AtomicBoolean();
        this.g = new AtomicBoolean();
    }

    public static final void a(c3 r9) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        d3 r0 = d3.a;
        e3 r10 = r9.d;
        Intrinsics.checkNotNullParameter(r10, "contextualDataModel");
        monitor-enter(r0);
        Intrinsics.checkNotNullExpressionValue("d3", "TAG");     // Catch: Throwable -> L7
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L7
        long r3 = r1 - ((long) (r0.d() * 1000));     // Catch: Throwable -> L7
        r0.a(r3, r0.e() - 1);     // Catch: Throwable -> L7
        List<String> r5 = r0.f();     // Catch: Throwable -> L7
        f4 r7 = f4.a;     // Catch: Throwable -> L7
        String r11 = f3.a.a(r10, r5).toString();     // Catch: Throwable -> L7
        Intrinsics.checkNotNullExpressionValue(r11, "ContextualDataUtils.getC…              .toString()");     // Catch: Throwable -> L7
        e4 r6 = new e4(r7.a(r11, d3.f), r1);     // Catch: Throwable -> L7
        d3.b.add(r6);     // Catch: Throwable -> L7
        d3.c = (LinkedList) d3.b.clone();     // Catch: Throwable -> L7
        r0.a(r6, r0.e(), r3);     // Catch: Throwable -> L7
        Unit r12 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void a() {
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("initialize ", this);
        e r0 = this.a;
        if (r0 == null) goto L16;
        Boolean r1 = r0.C();
        if (r1 == null) goto L16;
        boolean r2 = r1.booleanValue();
        d3 r3 = d3.a;
        Context r4 = vc.d();
        if (r4 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue("d3", "TAG");
        Intrinsics.o("setEnabled ", Boolean.valueOf(r2));
        if (r2 == r3.g()) goto L16;
        Intrinsics.checkNotNullExpressionValue("d3", "TAG");
        t6.b.a(r4, "c_data_store").b("isEnabled", r2);
        if (r2 == true) goto L16;
        r3.h();
    L16:
        if (d3.a.g() == true) goto L19;
        return;
    L19:
        if (this.f.getAndSet(true) == false) goto L21;
        return;
    L21:
        this.e = System.currentTimeMillis();
        if (this.g.get() == true) goto L33;
        e r5 = this.a;
        if (r5 != null) goto L26;
        String r6 = null;
    L27:
        if (r6 == null) goto L33;
        String r7 = this.a.h();
        if (r7 == null) goto L33;
        e3 r8 = this.d;
        r8.getClass();
        Intrinsics.checkNotNullParameter(r7, "<set-?>");
        r8.a = r7;
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("advertisedContent ", this);
        goto L33
    L26:
        r6 = r5.h();
    L33:
        if (this.g.get() == true) goto L42;
        e r9 = this.a;
        if (r9 == null) goto L42;
        Long r10 = r9.m();
        if (r10 == null) goto L42;
        this.d.b = r10.longValue();
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("setBidderId ", this);
    L42:
        if (this.g.get() == true) goto L45;
        e3 r11 = this.d;
        r11.e = this.b;
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("setPlacementId ", this);
    L45:
        if (this.g.get() == true) goto L50;
        e r12 = this.a;
        if (r12 == null) goto L50;
        this.d.f = r12.n();
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("setCASAdTypeId ", this);
    L50:
        long r13 = this.e / ((long) 1000);
        if (this.g.get() == true) goto L54;
        this.d.c = r13;
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("setImpressionTimeStamp ", this);
        return;
    }

    public final void b() {
        if (d3.a.g() == true) goto L7;
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("onDestroy Contextual Data is not enabled ", this);
        return;
    L7:
        if (this.f.get() == true) goto L10;
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("onDestroy Error, Contextual Data not initialised ", this);
        return;
    L10:
        int r0 = (int) (System.currentTimeMillis() - this.e);
        if (this.g.get() == true) goto L14;
        this.d.d = r0;
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("setViewTimeInMillis ", this);
    L14:
        if (this.g.getAndSet(true) == false) goto L17;
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("onDestroy Finalized Already ", this);
        return;
    L17:
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("onDestroy ", this);
        vc.a(new bg(this));
    }

    public final void c() {
        if (this.g.get() == true) goto L6;
        this.d.g = 1;
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("setHasClicked ", this);
        return;
    }

    public final void d() {
        if (this.g.get() == true) goto L6;
        this.d.i = 1;
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("setHasCompletedVideo ", this);
        return;
    }

    public final void e() {
        if (this.g.get() == true) goto L6;
        this.d.h = 1;
        Intrinsics.checkNotNullExpressionValue(this.c, "TAG");
        Intrinsics.o("setHasSkippedVideo ", this);
        return;
    }
}
