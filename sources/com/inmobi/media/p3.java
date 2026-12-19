package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class p3 extends ef {

    @Nullable
    public final l5 n;
    public final String o;

    @Nullable
    public ViewTreeObserver.OnPreDrawListener p;

    @NotNull
    public final WeakReference<View> q;

    public p3(@NotNull ef.a r2, @NotNull Activity r3, byte r4, @Nullable l5 r5) {
        Intrinsics.checkNotNullParameter(r2, "visibilityChecker");
        Intrinsics.checkNotNullParameter(r3, "activity");
        super(r2, r4, r5);
        this.n = r5;
        String r6 = p3.class.getSimpleName();
        this.o = r6;
        View r7 = r3.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(r7, "activity.window.decorView");
        this.q = new WeakReference(r7);
        ViewTreeObserver r8 = r7.getViewTreeObserver();
        if (r8.isAlive() == false) goto L5;
        ViewTreeObserver.OnPreDrawListener r9 = new dj(this);
        this.p = r9;
        r8.addOnPreDrawListener(r9);
        return;
    L5:
        if (r5 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r5.b(r6, "Visibility Tracker was unable to track views because the  root view tree observer was not alive");
        return;
    }

    public static final boolean a(p3 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g();
        return true;
    }

    @Override // com.inmobi.media.ef
    public void b() {
        h();
        super.b();
    }

    @Override // com.inmobi.media.ef
    public int c() {
        return 100;
    }

    @Override // com.inmobi.media.ef
    public void d() {
    }

    @Override // com.inmobi.media.ef
    public void e() {
        l5 r0 = this.n;
        if (r0 == null) goto L7;
        String r1 = this.o;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, "pause");
    L7:
        if (this.i.get() == true) goto L10;
        h();
        super.e();
        return;
    }

    @Override // com.inmobi.media.ef
    public void f() {
        l5 r0 = this.n;
        if (r0 == null) goto L7;
        String r2 = this.o;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, "resume");
    L7:
        if (this.i.get() == false) goto L19;
        View r1 = this.q.get();
        if (r1 == null) goto L17;
        ViewTreeObserver r3 = r1.getViewTreeObserver();
        if (r3.isAlive() == false) goto L13;
        r3.addOnPreDrawListener(this.p);
        goto L17
    L13:
        l5 r4 = this.n;
        if (r4 == null) goto L17;
        String r5 = this.o;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.b(r5, "Visibility Tracker was unable to track views because the root view tree observer was not alive");
    L17:
        super.f();
        return;
    }

    public final void h() {
        l5 r0 = this.n;
        if (r0 == null) goto L6;
        String r1 = this.o;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, "unregisterPreDrawListener");
    L6:
        View r2 = this.q.get();
        if (r2 == null) goto L12;
        ViewTreeObserver r3 = r2.getViewTreeObserver();
        if (r3.isAlive() == false) goto L13;
        r3.removeOnPreDrawListener(this.p);
        return;
    L13:
        return;
    }
}
