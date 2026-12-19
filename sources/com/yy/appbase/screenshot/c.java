package com.yy.appbase.screenshot;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.f3;
import com.live.party.R;
import com.yy.base.ani.h;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.framework.core.d0;
import com.yy.framework.core.v;

/* JADX INFO: loaded from: classes5.dex */
public class c extends YYFrameLayout implements View.OnClickListener, View.OnTouchListener {
    private View a;
    private e b;
    private boolean c;
    private int d;
    private int f;
    private int g;
    private long h;
    private TextView i;
    private com.yy.appbase.screenshot.b.c j;

    class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r3) {
            this.a.scrollTo(0, ((Integer) r3.getAnimatedValue()).intValue());
        }
    }

    class b implements Animator.AnimatorListener {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            if (c.gc(this.a) == null) goto L6;
            c.gc(this.a).q(this.a);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    /* JADX INFO: renamed from: com.yy.appbase.screenshot.c$c, reason: collision with other inner class name */
    class RunnableC0765c implements Runnable {
        final /* synthetic */ c a;

        RunnableC0765c(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.gc(this.a) == null) goto L6;
            c.gc(this.a).q(this.a);
            return;
        }
    }

    class d implements f3 {
        final /* synthetic */ RecycleImageView a;
        final /* synthetic */ String b;
        final /* synthetic */ c c;

        d(c r1, RecycleImageView r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // androidx.core.view.f3
        public void a(View r1) {
        }

        @Override // androidx.core.view.f3
        public void b(View r5) {
            RecycleImageView r6 = this.a;
            if (r6 != null) goto L6;
            com.yy.base.featurelog.d.b("FTScreenShot", "image null", new Object[0]);
            return;
        L6:
            g.L(r6, this.b, 0, w0.d(40.0f), w0.d(40.0f));
        }

        @Override // androidx.core.view.f3
        public void c(View r1) {
        }
    }

    public interface e {
        void p();

        void q(View r1);
    }

    public c(Context r3, String r4, long r5, int r7, e r8) {
        super(r3);
        LayoutInflater.from(r3).inflate(R.layout.layout_screenshot_view, this, true);
        FrameLayout.LayoutParams r6 = generateDefaultLayoutParams();
        ((ViewGroup.LayoutParams) r6).height = -2;
        setLayoutParams(r6);
        this.g = r7;
        this.h = r5;
        this.b = r8;
        jc(r4);
    }

    static /* synthetic */ e gc(c r0) {
        return r0.b;
    }

    private void hc(RecycleImageView r4, String r5) {
        View r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        ViewCompat.e(r0).q(this.a.getHeight()).i(300).j(new AccelerateInterpolator()).k(new d(this, r4, r5)).o();
    }

    private void jc(String r3) {
        RecycleImageView r0 = (RecycleImageView) findViewById(R.id.iv_screenshot_header);
        this.i = (TextView) findViewById(R.id.tv_screenshot_report);
        this.a = findViewById(R.id.rl_screenshot);
        setOnTouchListener(this);
        this.i.setOnClickListener(this);
        hc(r0, r3);
    }

    private void mc(int r6, int r7) {
        this.c = true;
        ValueAnimator r8 = h.ofInt(new int[]{r6, r7});
        com.yy.base.ani.a.c(r8, this, "ScreenShotView_Ani");
        r8.setDuration(800);
        r8.setRepeatCount(0);
        r8.setRepeatMode(1);
        r8.addUpdateListener(new a(this));
        r8.addListener(new b(this));
        r8.start();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void lc() {
        ViewCompat.e(this.a).q(-this.a.getHeight()).i(300).j(new AccelerateInterpolator()).r(new RunnableC0765c(this)).o();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r4) {
        if (r4.getId() != R.id.tv_screenshot_report) goto L19;
        com.yy.base.featurelog.d.b("FTScreenShot", "onClick", new Object[0]);
        TextView r0 = this.i;
        if (r0 == null) goto L7;
        r0.setEnabled(false);
    L7:
        e r5 = this.b;
        if (r5 == null) goto L10;
        r5.p();
        this.b.q(this);
    L10:
        Message r6 = Message.obtain();
        int r1 = this.g;
        if (r1 != 1) goto L14;
        r6.what = d0.d;
        r6.obj = Long.valueOf(this.h);
        v.r().v(r6);
        return;
    L14:
        if (r1 != 2) goto L21;
        com.yy.appbase.screenshot.b.c r2 = this.j;
        if (r2 == null) goto L22;
        r2.yd(2);
        return;
    L22:
        return;
    L21:
        return;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r3, MotionEvent r4) {
        if (this.c == false) goto L5;
        return false;
    L5:
        int r5 = r4.getAction();
        if (r5 != 0) goto L8;
        this.f = 0;
        this.d = (int) r4.getRawY();
        return true;
    L8:
        if (r5 == 2) goto L14;
        int r6 = this.f;
        if (r6 < 0) goto L12;
        return true;
    L12:
        if ((-r6) <= ((this.a.getMeasuredHeight() * 2) / 10)) goto L22;
        mc(-this.f, getMeasuredHeight());
        return true;
    L22:
        return true;
    L14:
        int r7 = (int) (r4.getRawY() - this.d);
        this.f = r7;
        if (r7 >= 0) goto L17;
        scrollTo(0, -r7);
        return true;
    L17:
        scrollTo(0, 0);
        return true;
    }

    public void setScreenShotListener(com.yy.appbase.screenshot.b.c r1) {
        this.j = r1;
    }
}
