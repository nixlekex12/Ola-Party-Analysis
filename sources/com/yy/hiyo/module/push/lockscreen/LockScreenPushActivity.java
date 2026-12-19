package com.yy.hiyo.module.push.lockscreen;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.WallpaperManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.callback.f;
import com.yy.appbase.push.NotificationManager;
import com.yy.appbase.push.NotificationTrack;
import com.yy.appbase.push.lockscreen.LockScreenInfo;
import com.yy.appbase.push.lockscreen.d;
import com.yy.appbase.push.t;
import com.yy.base.ani.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import ikxd.msg.StyleType;

/* JADX INFO: loaded from: classes8.dex */
public class LockScreenPushActivity extends FragmentActivity implements View.OnClickListener, View.OnTouchListener {
    private View j;
    private View k;
    private View l;
    private YYTextView m;
    private YYTextView n;
    private RecycleImageView o;
    private View p;
    private View q;
    private LockScreenInfo r;
    private boolean s;
    private int t;
    private int u;
    private float v;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ LockScreenPushActivity a;

        a(LockScreenPushActivity r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            LockScreenPushActivity.a(this.a).getViewTreeObserver().removeOnGlobalLayoutListener(this);
            m.l("LockScreenPushActivity", "addOnGlobalLayoutListener or: %s  slide Top: %s  mmViewContainer bottom: %s", new Object[]{Integer.valueOf(LockScreenPushActivity.b(this.a)), Integer.valueOf(LockScreenPushActivity.c(this.a).getTop()), Integer.valueOf(LockScreenPushActivity.a(this.a).getBottom())});
            LockScreenPushActivity.g(this.a);     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            m.l("LockScreenPushActivity", "updateViewLayoutParams changeLayout ex: %s", new Object[]{e});
        }
    }

    class b extends f {
        final /* synthetic */ LockScreenPushActivity a;

        b(LockScreenPushActivity r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            super.onAnimationEnd(r2);
            LockScreenPushActivity.h(this.a, false);
            LockScreenPushActivity.i(this.a);
        }
    }

    class c extends f {
        final /* synthetic */ LockScreenPushActivity a;

        c(LockScreenPushActivity r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            super.onAnimationEnd(r2);
            LockScreenPushActivity.h(this.a, false);
        }
    }

    public LockScreenPushActivity() {
        this.u = 1;
    }

    static /* synthetic */ View a(LockScreenPushActivity r0) {
        return r0.j;
    }

    static /* synthetic */ int b(LockScreenPushActivity r0) {
        return r0.u;
    }

    static /* synthetic */ View c(LockScreenPushActivity r0) {
        return r0.p;
    }

    static /* synthetic */ void g(LockScreenPushActivity r0) {
        r0.j();
    }

    static /* synthetic */ boolean h(LockScreenPushActivity r0, boolean r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ void i(LockScreenPushActivity r0) {
        r0.k();
    }

    private void j() {
        if (this.u != 1) goto L7;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(this.t, -2);
        r0.addRule(13);
        this.j.setLayoutParams(r0);
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) this.p.getLayoutParams();
        int r2 = w0.d(28.0f);
    L5:
        r1.bottomMargin = r2;
        this.p.setLayoutParams(r1);
        return;
    L7:
        if ((this.p.getTop() - this.j.getBottom()) >= w0.d(10.0f)) goto L10;
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(this.t, -2);
        r3.addRule(14);
        this.j.setLayoutParams(r3);
        r1 = (RelativeLayout.LayoutParams) this.p.getLayoutParams();
        r2 = 0;
        goto L5
    }

    private void k() {
        finish();
        if (this.r.style != StyleType.StyleTypeLockScreen1.getValue()) goto L5;
        this.r.avatar = this.r.avatar + "?x-oss-process=image/resize,m_fill,h_100,w_100";
    L5:
        t r0 = new t();
        r0.i(this.r.pushId);
        r0.e(this.r.fromChannel);
        r0.j(this.r.pushSource);
        r0.h(this.r.payload);
        r0.l(this.r.title);
        r0.c(this.r.content);
        r0.b(this.r.avatar);
        r0.m(this.r.uid);
        r0.k(StyleType.StyleTypeViewSquareSmallButton.getValue());
        r0.d(Boolean.valueOf(this.r.customize));
        r0.g(Boolean.valueOf(this.r.isOfflineMsg));
        NotificationManager.Instance.showNotification(this, r0);
    }

    private void l() {
        if (Math.abs((int) this.q.getTranslationY()) <= 350) goto L5;
        View r0 = this.q;
        ObjectAnimator r1 = g.b(r0, "translationY", new float[]{r0.getTranslationY(), -this.q.getHeight()});
        Animator.AnimatorListener r2 = new b(this);
    L6:
        r1.addListener(r2);
        r1.setDuration(200);
        this.s = true;
        r1.start();
        return;
    L5:
        View r3 = this.q;
        r1 = g.b(r3, "translationY", new float[]{r3.getTranslationY(), this.q.getTranslationY(), 0.0f});
        r2 = new c(this);
        goto L6
    }

    private void m() {
        m.l("LockScreenPushActivity", "handleJump payload: %s", new Object[]{this.r.payload});
        Intent r0 = new Intent("android.intent.action.VIEW");
        r0.addCategory("android.intent.category.DEFAULT");
        r0.setComponent(new ComponentName("com.live.party", "com.yy.hiyo.MainActivity"));
        r0.putExtra("payload", this.r.payload);
        r0.addFlags(270532608);
        startActivity(r0);
    }

    private void n(float r3) {
        float r4 = r3 - this.v;
        if (r4 < 0.0f) goto L5;
        r4 = 0.0f;
    L5:
        this.q.setTranslationY(r4);
    }

    private void o() {
        if (this.r.style == StyleType.StyleTypeLockScreen1.getValue()) goto L5;
    L7:
        this.j = findViewById(R.id.rl_text_container);
        this.l = findViewById(R.id.iv_text_close);
        this.m = (YYTextView) findViewById(R.id.tv_text_title);
        this.n = (YYTextView) findViewById(R.id.tv_text_desc);
        this.k = findViewById(R.id.tv_text_go);
    L8:
        this.j.setVisibility(0);
        View r0 = findViewById(R.id.ll_slide_arrow);
        this.p = r0;
        r0.setOnTouchListener(this);
        GradientDrawable r1 = new GradientDrawable();
        r1.setColor(i.e("#ff4a6d"));
        r1.setCornerRadius(w0.d(3.0f));
        this.k.setBackground(r1);
        this.k.setOnClickListener(this);
        this.j.setOnClickListener(this);
        this.l.setOnClickListener(this);
        LockScreenInfo r2 = this.r;
        s(r2.title, r2.content);
        t();
        return;
    L5:
        if (r.e(this.r.avatar) == true) goto L7;
        this.j = findViewById(R.id.rl_pic_container);
        this.o = (RecycleImageView) findViewById(R.id.iv_pic_head);
        this.l = findViewById(R.id.iv_pic_close);
        this.n = (YYTextView) findViewById(R.id.tv_pic_desc);
        this.m = (YYTextView) findViewById(R.id.tv_pic_title);
        this.k = findViewById(R.id.tv_pic_go);
        q(this.r.avatar);
        goto L8
    }

    private void p() {
        t r0 = new t();
        r0.i(this.r.pushId);
        r0.e(this.r.fromChannel);
        r0.j(this.r.pushSource);
        r0.h(this.r.payload);
        r0.l(this.r.title);
        r0.c(this.r.content);
        r0.b(this.r.avatar);
        r0.m(this.r.uid);
        r0.k(this.r.style);
        r0.d(Boolean.valueOf(this.r.customize));
        r0.g(Boolean.valueOf(this.r.isOfflineMsg));
        NotificationTrack.B(com.yy.base.g.b, r0);
    }

    private void r(int r2) {
        if (this.u != r2) goto L5;
        return;
    L5:
        this.u = r2;
        t();
    }

    private void t() {
        this.j.getViewTreeObserver().addOnGlobalLayoutListener(new a(this));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (this.s == false) goto L6;
        return;
    L6:
        if (r2 != this.l) goto L9;
        k();
        return;
    L9:
        if (r2 != this.j) goto L11;
    L12:
        m();
        finish();
        return;
    L11:
        if (r2 == this.k) goto L12;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration r3) {
        super.onConfigurationChanged(r3);
        w0.a();
        if (r3 == null) goto L5;
        r(r3.orientation);
    L5:
        m.l("LockScreenPushActivity", "onConfigurationChanged!!!!!!!", new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle r6) {
        super.onCreate(r6);
        if (getIntent() != null) goto L5;
    L7:
        LockScreenInfo r7 = null;
    L9:
        if (r7 != null) goto L12;
        m.d("LockScreenPushActivity", "onCreate LockScreenInfo is null!!!!!!", new Object[0]);
        finish();
        return;
    L12:
        Window r2 = getWindow();
        r2.addFlags(67108864);
        r2.addFlags(4718592);
        setContentView(R.layout.activity_lock_screen_layout);
        this.q = findViewById(R.id.rl_root_view);
    L17:
        e = move-exception;
        m.c("LockScreenPushActivity", "getDrawable fail", e, new Object[0]);
    L19:
        d.j().s(true);
        this.r = r7;
        int r8 = w0.j(this);
        this.t = r8;
        if (r8 > 0) goto L22;
        this.t = w0.d(390.0f);
    L22:
        this.u = getResources().getConfiguration().orientation;
        o();
        p();
        m.l("LockScreenPushActivity", "onCreate!!!!!!!", new Object[0]);
        return;
    L14:
        if (com.yy.base.utils.filestorage.b.z(this) == false) goto L19;
        Drawable r3 = WallpaperManager.getInstance(this).getDrawable();     // Catch: Exception -> L17
        this.q.setBackgroundDrawable(r3);     // Catch: Exception -> L17
        goto L19
    L5:
        if (getIntent().getParcelableExtra("lock_data_info") == null) goto L7;
        r7 = (LockScreenInfo) getIntent().getParcelableExtra("lock_data_info");
        goto L9
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        m.l("LockScreenPushActivity", "onDestroy !!!", new Object[0]);
        View r1 = this.q;
        if (r1 == null) goto L5;
        r1.clearAnimation();
    L5:
        d.j().s(false);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r3, MotionEvent r4) {
        if (r3 == this.p) goto L5;
        return false;
    L5:
        if (this.s == true) goto L20;
        int r5 = r4.getAction();
        float r6 = r4.getRawY();
        if (r5 == 0) goto L16;
        if (r5 != 1) goto L10;
    L15:
        l();
    L17:
        return true;
    L10:
        if (r5 != 2) goto L12;
        n(r6);
        goto L17
    L12:
        if (r5 == 3) goto L15;
    L16:
        this.v = r6;
        goto L17
    L20:
        return false;
    }

    public void q(String r3) {
        com.yy.base.imageloader.g.R(this.o, r3, R.drawable.bg_lock_screen);
    }

    public void s(String r2, String r3) {
        this.n.setText(r3);
        this.m.setText(r2);
    }
}
