package com.yy.hiyo.camera.album.extensions;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 {

    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View a;
        final /* synthetic */ Function0<Unit> b;

        a(View r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.b.invoke();
        }
    }

    public static final void a(@NotNull View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setVisibility(8);
    }

    public static final void b(@NotNull View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setVisibility(4);
    }

    public static final void c(@NotNull View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setVisibility(0);
    }

    public static final void d(@NotNull View r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 == false) goto L5;
        c(r1);
        return;
    L5:
        a(r1);
    }

    public static final boolean e(@NotNull View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.getVisibility() != 8) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean f(@NotNull View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static final void g(@NotNull View r2, @NotNull Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "callback");
        r2.getViewTreeObserver().addOnGlobalLayoutListener(new a(r2, r3));
    }

    public static final void h(@NotNull View r9, float r10, float r11) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        long r3 = SystemClock.uptimeMillis();
        MotionEvent r12 = MotionEvent.obtain(r3, r3, 0, r10, r11, 0);
        r9.dispatchTouchEvent(r12);
        r12.setAction(1);
        r9.dispatchTouchEvent(r12);
    }
}
