package com.inmobi.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ClickableViewAccessibility"})
public final class y3 extends RelativeLayout {
    public int a;

    @Nullable
    public d4 b;

    @Nullable
    public b4 c;

    @Nullable
    public ke d;

    @Nullable
    public c7 e;

    @Nullable
    public l5 f;

    public y3(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = -1;
    }

    public static final boolean a(y3 r3, View r4, MotionEvent r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        d4 r0 = r3.b;
        if (r0 != null) goto L7;
        r3.b();
        return true;
    L7:
        if (r5.getAction() != 1) goto L14;
        r4.setBackgroundColor(-7829368);
        if (r0.canGoBack() == false) goto L11;
        r0.goBack();
    L12:
        return true;
    L11:
        r3.b();
        goto L12
    L14:
        if (r5.getAction() != 0) goto L16;
        r4.setBackgroundColor(-16711681);
    L16:
        return true;
    }

    public static final boolean b(y3 r2, View r3, MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r4.getAction() != 1) goto L14;
        r3.setBackgroundColor(-7829368);
        d4 r5 = r2.b;
        if (r5 == null) goto L11;
        c4 r6 = r5.g;
        if (r6 != null) goto L10;
        Intrinsics.x("embeddedBrowserViewClient");
        r6 = null;
    L10:
        r6.a("userclickClose");
    L11:
        r2.b();
        return true;
    L14:
        if (r4.getAction() != 0) goto L16;
        r3.setBackgroundColor(-16711681);
    L16:
        return true;
    }

    public static final boolean c(y3 r2, View r3, MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        d4 r5 = r2.b;
        if (r5 != null) goto L6;
        return true;
    L6:
        if (r4.getAction() != 1) goto L12;
        r3.setBackgroundColor(-7829368);
        if (r5.canGoForward() == false) goto L10;
        r5.goForward();
    L10:
        return true;
    L12:
        if (r4.getAction() != 0) goto L14;
        r3.setBackgroundColor(-16711681);
    L14:
        return true;
    }

    public static final boolean d(y3 r2, View r3, MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r4.getAction() != 1) goto L17;
        r3.setBackgroundColor(-7829368);
        d4 r5 = r2.b;
        if (r5 == null) goto L11;
        c4 r6 = r5.g;
        if (r6 != null) goto L10;
        Intrinsics.x("embeddedBrowserViewClient");
        r6 = null;
    L10:
        r6.a("userclickReload");
    L11:
        d4 r7 = r2.b;
        if (r7 == null) goto L15;
        r7.reload();
    L15:
        return true;
    L17:
        if (r4.getAction() != 0) goto L19;
        r3.setBackgroundColor(-16711681);
    L19:
        return true;
    }

    public final void a() {
        d4 r0 = this.b;
        if (r0 == null) goto L6;
        r0.destroy();
    L6:
        this.b = null;
        this.c = null;
        this.d = null;
        removeAllViews();
    }

    public final void a(LinearLayout r5, LinearLayout.LayoutParams r6) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        m3 r0 = new m3(r1, (byte) 4, this.f);
        r0.setId(65503);
        r0.setOnTouchListener(new nm(this));
        r5.addView(r0, r6);
    }

    public final void b() {
        b4 r0 = this.c;
        if (r0 == null) goto L7;
        r0.a();
        return;
    }

    public final void b(LinearLayout r5, LinearLayout.LayoutParams r6) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        m3 r0 = new m3(r1, (byte) 2, this.f);
        r0.setId(65516);
        r0.setOnTouchListener(new pm(this));
        r5.addView(r0, r6);
    }

    public final void c(LinearLayout r5, LinearLayout.LayoutParams r6) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        m3 r0 = new m3(r1, (byte) 6, this.f);
        r0.setId(1048283);
        r0.setOnTouchListener(new qm(this));
        r5.addView(r0, r6);
    }

    public final void d(LinearLayout r5, LinearLayout.LayoutParams r6) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        m3 r0 = new m3(r1, (byte) 3, this.f);
        r0.setId(65502);
        r0.setOnTouchListener(new om(this));
        r5.addView(r0, r6);
    }

    @Nullable
    public final c7 getLandingPageTelemetryMetaData() {
        return this.e;
    }

    @Nullable
    public final ke getUserLeftApplicationListener() {
        return this.d;
    }

    public final void setEmbeddedBrowserUpdateListener(@NotNull b4 r2) {
        Intrinsics.checkNotNullParameter(r2, "browserUpdateListener");
        this.c = r2;
    }

    public final void setLandingPageTelemetryMetaData(@Nullable c7 r1) {
        this.e = r1;
    }

    public final void setLogger(@NotNull l5 r2) {
        Intrinsics.checkNotNullParameter(r2, "logger");
        this.f = r2;
    }

    public final void setUserLeftApplicationListener(@Nullable ke r1) {
        this.d = r1;
    }
}
