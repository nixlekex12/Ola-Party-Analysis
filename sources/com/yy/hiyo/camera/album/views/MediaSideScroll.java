package com.yy.hiyo.camera.album.views;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.e0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaSideScroll extends YYRelativeLayout {
    private final long a;
    private float b;
    private float c;
    private long d;
    private int f;
    private int g;
    private float h;
    private int i;
    private boolean j;
    private boolean k;
    private float l;

    @NotNull
    private String m;

    @NotNull
    private Handler n;

    @Nullable
    private ViewGroup o;

    @Nullable
    private Activity p;
    private TextView q;
    private Function2<? super Float, ? super Float, Unit> r;

    public MediaSideScroll(@NotNull Context r3, @NotNull AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "attrs");
        super(r3, r4);
        this.a = 1000;
        this.f = -1;
        this.l = 8 * r3.getResources().getDisplayMetrics().density;
        this.m = "";
        this.n = new Handler();
    }

    public static /* synthetic */ void S(MediaSideScroll r0) {
        W(r0);
    }

    public static /* synthetic */ void T(MediaSideScroll r0) {
        c0(r0);
    }

    public static final /* synthetic */ void U(MediaSideScroll r0, int r1) {
        r0.i = r1;
    }

    private final void V(int r7) {
        float r8 = Math.min(255.0f, Math.max(0.0f, (float) (((double) this.f) + (((double) r7) * 2.55d))));
        this.g = (int) r8;
        int r9 = (int) ((r8 / 255.0f) * 100);
        Z(r9);
        Activity r0 = this.p;
        Intrinsics.e(r0);
        WindowManager.LayoutParams r1 = r0.getWindow().getAttributes();
        r1.screenBrightness = r9 / 100.0f;
        Activity r10 = this.p;
        Intrinsics.e(r10);
        r10.getWindow().setAttributes(r1);
        this.n.removeCallbacksAndMessages(null);
        this.n.postDelayed(new d(this), this.a);
    }

    private static final void W(MediaSideScroll r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        TextView r2 = r1.q;
        if (r2 != null) goto L5;
        Intrinsics.x("slideInfoView");
        r2 = null;
    L5:
        r2.animate().alpha(0.0f);
    }

    private final void Y(int r2) {
        if (this.j == false) goto L5;
        V(r2);
        return;
    L5:
        b0(r2);
    }

    private final void Z(int r4) {
        TextView r0 = this.q;
        if (r0 != null) goto L5;
        Intrinsics.x("slideInfoView");
        r0 = null;
    L5:
        r0.setText(this.m + ":\n" + r4 + '%');
        r0.setAlpha(1.0f);
    }

    private final void b0(int r6) {
        Activity r0 = this.p;
        Intrinsics.e(r0);
        int r1 = ContextKt.k(r0).getStreamMaxVolume(3);
        int r3 = Math.min(r1, Math.max(0, this.f + (r6 / (100 / r1))));
        Activity r4 = this.p;
        Intrinsics.e(r4);
        ContextKt.k(r4).setStreamVolume(3, r3, 0);
        Z((int) ((r3 / r1) * 100));
        this.n.removeCallbacksAndMessages(null);
        this.n.postDelayed(new e(this), this.a);
    }

    private static final void c0(MediaSideScroll r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        TextView r2 = r1.q;
        if (r2 != null) goto L5;
        Intrinsics.x("slideInfoView");
        r2 = null;
    L5:
        r2.animate().alpha(0.0f);
    }

    private final int getCurrentBrightness() {
        Activity r0 = this.p;     // Catch: Settings.SettingNotFoundException -> L4
        Intrinsics.e(r0);     // Catch: Settings.SettingNotFoundException -> L4
        return Settings.System.getInt(r0.getContentResolver(), "screen_brightness");
    L4:
        return 70;
    }

    private final int getCurrentVolume() {
        Activity r0 = this.p;
        if (r0 == null) goto L7;
        AudioManager r1 = ContextKt.k(r0);
        if (r1 == null) goto L7;
        return r1.getStreamVolume(3);
    L7:
        return 0;
    }

    public final void X(@NotNull Activity r2, @NotNull TextView r3, boolean r4, @Nullable ViewGroup r5, @NotNull Function2<? super Float, ? super Float, Unit> r6) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Intrinsics.checkNotNullParameter(r3, "slideInfoView");
        Intrinsics.checkNotNullParameter(r6, "callback");
        this.p = r2;
        this.q = r3;
        this.r = r6;
        this.o = r5;
        this.j = r4;
        if (r4 == false) goto L5;
        int r7 = R.string.brightness;
    L6:
        String r8 = r2.getString(r7);
        Intrinsics.checkNotNullExpressionValue(r8, "activity.getString(if (i…ess else R.string.volume)");
        this.m = r8;
        e0.g(this, new MediaSideScroll$initialize$1(this));
        return;
    L5:
        r7 = R.string.volume;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r2, "ev");
        if (this.k == false) goto L9;
        if (r2.getActionMasked() != 0) goto L7;
        this.k = false;
    L7:
        return false;
    L9:
        return super.dispatchTouchEvent(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent r7) {
        Intrinsics.checkNotNullParameter(r7, "event");
        if (this.k == true) goto L5;
    L7:
        int r0 = r7.getActionMasked();
        if (r0 == 0) goto L58;
        if (r0 != 1) goto L11;
        float r1 = this.b - r7.getX();
        float r2 = this.c - r7.getY();
        if (Math.abs(r1) >= 100.0f) goto L56;
        if (Math.abs(r2) >= 100.0f) goto L56;
        if ((System.currentTimeMillis() - this.d) >= 150) goto L56;
        Function2<? super Float, ? super Float, Unit> r3 = this.r;
        if (r3 != null) goto L54;
        Intrinsics.x("callback");
        r3 = null;
    L54:
        r3.invoke(Float.valueOf(r7.getRawX()), Float.valueOf(r7.getRawY()));
    L56:
        if (this.j == false) goto L65;
        int r8 = this.g;
    L64:
        this.f = r8;
    L65:
        return true;
    L11:
        if (r0 != 2) goto L65;
        float r4 = this.b - r7.getX();
        float r5 = this.c - r7.getY();
        if (Math.abs(r5) <= this.l) goto L31;
        if (Math.abs(r5) <= Math.abs(r4)) goto L31;
        int r6 = Math.min(100, Math.max(-100, ((int) ((r5 / this.i) * 100)) * 3));
        if (r6 == 100) goto L20;
    L21:
        if (r6 == (-100)) goto L23;
    L29:
        Y(r6);
    L35:
        this.h = r7.getY();
        goto L65
    L23:
        if (r7.getY() >= this.h) goto L29;
    L24:
        this.c = r7.getY();
        if (this.j == false) goto L27;
        int r9 = this.g;
    L28:
        this.f = r9;
        goto L29
    L27:
        r9 = getCurrentVolume();
        goto L28
    L20:
        if (r7.getY() > this.h) goto L24;
    L31:
        if (Math.abs(r4) > this.l) goto L37;
        if (Math.abs(r5) <= this.l) goto L35;
    L37:
        if (this.k == true) goto L41;
        r7.setAction(0);
        r7.setLocation(r7.getRawX(), r7.getY());
        ViewGroup r10 = this.o;
        if (r10 == null) goto L41;
        r10.dispatchTouchEvent(r7);
    L41:
        this.k = true;
        ViewGroup r11 = this.o;
        if (r11 == null) goto L44;
        r11.dispatchTouchEvent(r7);
    L44:
        return false;
    L58:
        this.b = r7.getX();
        this.c = r7.getY();
        this.h = r7.getY();
        this.d = System.currentTimeMillis();
        if (this.j == true) goto L61;
        r8 = getCurrentVolume();
        goto L64
    L61:
        if (this.f != (-1)) goto L65;
        r8 = getCurrentBrightness();
        goto L64
    L5:
        if (this.p != null) goto L7;
        return false;
    }
}
