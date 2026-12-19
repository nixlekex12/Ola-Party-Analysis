package com.inmobi.media;

import android.R;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.google.android.gms.common.ConnectionResult;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class u9 extends FrameLayout {
    public static final /* synthetic */ int n = 0;
    public final String a;
    public final int b;

    @Nullable
    public s9 c;

    @Nullable
    public a d;

    @Nullable
    public v9 e;
    public boolean f;

    @NotNull
    public m3 g;

    @NotNull
    public m3 h;

    @NotNull
    public ProgressBar i;

    @NotNull
    public RelativeLayout j;
    public boolean k;
    public float l;

    @NotNull
    public final View.OnClickListener m;

    public static final class a extends Handler {

        @NotNull
        public final WeakReference<u9> a;

        public a(@NotNull u9 r2) {
            Intrinsics.checkNotNullParameter(r2, "controller");
            this.a = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            if (r3.what != 2) goto L18;
            u9 r4 = this.a.get();
            if (r4 == null) goto L23;
            r4.h();
            if (r4.f == false) goto L20;
            v9 r5 = r4.e;
            boolean r0 = true;
            if (r5 != null) goto L13;
        L15:
            r0 = false;
        L16:
            if (r0 == false) goto L21;
            Message r6 = obtainMessage(2);
            Intrinsics.checkNotNullExpressionValue(r6, "obtainMessage(MESSAGE_SHOW_PROGRESS)");
            sendMessageDelayed(r6, 200);
            return;
        L21:
            return;
        L13:
            if (r5.isPlaying() != true) goto L15;
        L20:
            return;
        L23:
            return;
        L18:
            super.handleMessage(r3);
        }
    }

    public u9(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        this.a = u9.class.getSimpleName();
        this.b = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        this.l = w3.a.d().a();
        this.j = new RelativeLayout(r3);
        l5 r0 = null;
        int r1 = 4;
        this.g = new m3(r3, 9, r0, r1);
        this.h = new m3(r3, 10, r0, r1);
        ProgressBar r6 = new ProgressBar(r3, null, R.attr.progressBarStyleHorizontal);
        this.i = r6;
        r6.setScaleY(0.8f);
        d();
        a();
        c();
        this.d = new a(this);
        this.m = new dl(this);
    }

    public static final void a(u9 r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        v9 r6 = r4.e;
        if (r6 == null) goto L40;
        Object r7 = r6.getTag();
        if ((r7 instanceof t9) == false) goto L7;
        t9 r8 = (t9) r7;
    L9:
        if (r4.k == false) goto L22;
        v9 r0 = r4.e;
        if (r0 == null) goto L14;
        r0.n();
    L14:
        r4.k = false;
        r4.j.removeView(r4.h);
        r4.j.removeView(r4.g);
        r4.a();
        if (r8 == null) goto L41;
        s9 r1 = r4.c;
        if (r1 == null) goto L42;
        r1.i(r8);     // Catch: Exception -> L20
        r8.z = true;     // Catch: Exception -> L20
        return;
    L20:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue(r4.a, "TAG");
        Intrinsics.o("SDK encountered unexpected error in handling the onVideoUnMuted event; ", e.getMessage());
        w5 r9 = w5.a;
        g2 r2 = new g2(e);
    L34:
        r9.a(r2);
        return;
    L42:
        return;
    L41:
        return;
    L22:
        v9 r3 = r4.e;
        if (r3 == null) goto L26;
        r3.g();
    L26:
        r4.k = true;
        r4.j.removeView(r4.g);
        r4.j.removeView(r4.h);
        r4.e();
        if (r8 == null) goto L43;
        s9 r10 = r4.c;
        if (r10 == null) goto L44;
        r10.e(r8);     // Catch: Exception -> L32
        r8.z = false;     // Catch: Exception -> L32
        return;
    L32:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue(r4.a, "TAG");
        Intrinsics.o("SDK encountered unexpected error in handling the onVideoMuted event; ", e.getMessage());
        r9 = w5.a;
        r2 = new g2(e);
        goto L34
    L44:
        return;
    L43:
        return;
    L7:
        r8 = null;
        goto L9
    }

    public final void a() {
        int r1 = (int) (30 * this.l);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(r1, r1);
        r0.addRule(9, -1);
        r0.addRule(12, -1);
        this.j.addView(this.g, r0);
        this.g.setOnClickListener(this.m);
    }

    public final void b() {
        if (this.e == null) goto L6;
        this.k = false;
        this.j.removeView(this.h);
        this.j.removeView(this.g);
        a();
        return;
    }

    public final void c() {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12, -1);
        float r2 = w3.a.d().c;
        r0.setMargins(0, (int) ((-6) * r2), 0, (int) ((-8) * r2));
        Drawable r3 = this.i.getProgressDrawable();
        if ((r3 instanceof LayerDrawable) == false) goto L5;
        LayerDrawable r4 = (LayerDrawable) r3;
    L7:
        if (r4 == null) goto L10;
        r4.getDrawable(0).setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        r4.getDrawable(2).setColorFilter(new PorterDuffColorFilter(-327674, PorterDuff.Mode.SRC_IN));
    L10:
        this.j.addView(this.i, r0);
        return;
    L5:
        r4 = null;
        goto L7
    }

    public final void d() {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        addView(this.j, r0);
        this.j.setPadding(0, 0, 0, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(@NotNull KeyEvent r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        int r0 = r6.getKeyCode();
        boolean r2 = false;
        if (r6.getRepeatCount() == 0) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (r0 == 24) goto L69;
        if (r0 == 25) goto L69;
        if (r0 == 27) goto L69;
        if (r0 != 62) goto L17;
    L58:
        if (r1 == false) goto L67;
        v9 r7 = this.e;
        if (r7 != null) goto L63;
    L66:
        i();
        goto L67
    L63:
        if (r7.isPlaying() == false) goto L65;
        r7.pause();
        goto L66
    L65:
        r7.start();
    L67:
        return true;
    L17:
        if (r0 == 79) goto L58;
        if (r0 == 164) goto L69;
        if (r0 == 85) goto L58;
        if (r0 != 86) goto L25;
    L44:
        if (r1 == false) goto L57;
        v9 r8 = this.e;
        if (r8 != null) goto L49;
    L51:
        if (r2 == false) goto L57;
        v9 r9 = this.e;
        if (r9 == null) goto L56;
        r9.pause();
    L56:
        i();
        goto L57
    L49:
        if (r8.isPlaying() != true) goto L51;
        r2 = true;
    L57:
        return true;
    L25:
        if (r0 != 126) goto L27;
        if (r1 == false) goto L43;
        v9 r10 = this.e;
        if (r10 != null) goto L35;
    L37:
        if (r2 == false) goto L43;
        v9 r11 = this.e;
        if (r11 == null) goto L42;
        r11.start();
    L42:
        i();
        goto L43
    L35:
        if (r10.isPlaying() == true) goto L37;
        r2 = true;
    L43:
        return true;
    L27:
        if (r0 == 127) goto L44;
        i();
        return super.dispatchKeyEvent(r6);
    L69:
        return super.dispatchKeyEvent(r6);
    L5:
        if (r6.getAction() != 0) goto L7;
        r1 = true;
        goto L9
    }

    public final void e() {
        int r1 = (int) (30 * this.l);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(r1, r1);
        r0.addRule(9, -1);
        r0.addRule(12, -1);
        this.j.addView(this.h, r0);
        this.h.setOnClickListener(this.m);
    }

    public final void f() {
        if (this.e == null) goto L6;
        this.k = true;
        this.j.removeView(this.g);
        this.j.removeView(this.h);
        e();
        return;
    }

    public final void g() {
        if (this.f == false) goto L16;
        a r0 = this.d;     // Catch: IllegalArgumentException -> L10
        if (r0 == null) goto L8;
        r0.removeMessages(2);     // Catch: IllegalArgumentException -> L10
    L8:
        setVisibility(8);     // Catch: IllegalArgumentException -> L10
    L12:
        this.f = false;
        return;
    L10:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue(this.a, "TAG");
        w5.a.a(new g2(e));
        goto L12
    }

    @NotNull
    public final Map<View, FriendlyObstructionPurpose> getFriendlyViews() {
        ProgressBar r1 = this.i;
        FriendlyObstructionPurpose r2 = FriendlyObstructionPurpose.VIDEO_CONTROLS;
        return kotlin.collections.j0.j(new Pair[]{kotlin.o.a(r1, r2), kotlin.o.a(this.g, r2), kotlin.o.a(this.h, r2)});
    }

    public final void h() {
        v9 r0 = this.e;
        if (r0 == null) goto L10;
        int r1 = r0.getCurrentPosition();
        int r2 = r0.getDuration();
        if (r2 == 0) goto L9;
        this.i.setProgress((r1 * 100) / r2);
        return;
    L9:
        return;
    }

    public final void i() {
        if (this.f == true) goto L22;
        h();
        this.f = true;
        v9 r0 = this.e;
        t9 r1 = null;
        if (r0 != null) goto L7;
        Object r2 = null;
    L9:
        if ((r2 instanceof t9) == false) goto L12;
        r1 = (t9) r2;
    L12:
        if (r1 == null) goto L21;
        m3 r3 = this.g;
        int r4 = 4;
        if (r1.A == false) goto L16;
        int r5 = 0;
    L17:
        r3.setVisibility(r5);
        ProgressBar r6 = this.i;
        if (r1.C == false) goto L20;
        r4 = 0;
    L20:
        r6.setVisibility(r4);
        goto L21
    L16:
        r5 = 4;
    L21:
        setVisibility(0);
        goto L22
    L7:
        r2 = r0.getTag();
    L22:
        a r7 = this.d;
        if (r7 == null) goto L27;
        r7.sendEmptyMessage(2);
        return;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(@NotNull AccessibilityEvent r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        super.onInitializeAccessibilityEvent(r2);
        r2.setClassName(u9.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NotNull AccessibilityNodeInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        super.onInitializeAccessibilityNodeInfo(r2);
        r2.setClassName(u9.class.getName());
    }

    @Override // android.view.View
    public boolean onTrackballEvent(@NotNull MotionEvent r3) {
        Intrinsics.checkNotNullParameter(r3, "ev");
        v9 r4 = this.e;
        boolean r0 = true;
        if (r4 != null) goto L6;
    L8:
        r0 = false;
    L9:
        if (r0 == true) goto L11;
    L14:
        return false;
    L11:
        if (this.f == false) goto L13;
        g();
        goto L14
    L13:
        i();
        goto L14
    L6:
        if (r4.e() != true) goto L8;
        goto L8
    }

    public final void setMediaPlayer(@NotNull v9 r3) {
        Intrinsics.checkNotNullParameter(r3, "videoView");
        this.e = r3;
        t9 r0 = null;
        if (r3 != null) goto L5;
        Object r4 = null;
    L7:
        if ((r4 instanceof t9) == false) goto L9;
        r0 = (t9) r4;
    L9:
        if (r0 != null) goto L12;
        return;
    L12:
        if (r0.A == true) goto L14;
        return;
    L14:
        if (r0.a() == true) goto L18;
        this.k = true;
        this.j.removeView(this.h);
        this.j.removeView(this.g);
        e();
        return;
    L18:
        return;
    L5:
        r4 = r3.getTag();
        goto L7
    }

    public final void setVideoAd(@Nullable s9 r1) {
        this.c = r1;
    }
}
