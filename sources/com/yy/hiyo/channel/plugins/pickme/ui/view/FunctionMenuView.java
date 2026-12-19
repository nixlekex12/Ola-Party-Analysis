package com.yy.hiyo.channel.plugins.pickme.ui.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.pickme.bean.FuncBtnStatus;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;

/* JADX INFO: loaded from: classes7.dex */
public class FunctionMenuView extends YYRelativeLayout implements View.OnClickListener {
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public ImageView f;
    private boolean g;
    private int h;
    private int i;
    private boolean j;
    private Runnable k;
    private com.yy.hiyo.channel.plugins.pickme.ui.callback.c l;
    boolean m;
    private Runnable n;

    class a implements Runnable {
        final /* synthetic */ FunctionMenuView a;

        a(FunctionMenuView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.c0();
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ FunctionMenuView a;

        b(FunctionMenuView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            FunctionMenuView.T(this.a, false);
            FunctionMenuView.U(this.a);
            u.X(FunctionMenuView.V(this.a), FunctionMenuView.W(this.a));
        }
    }

    class c extends AnimatorListenerAdapter {
        final /* synthetic */ FunctionMenuView a;

        c(FunctionMenuView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            FunctionMenuView.T(this.a, false);
            FunctionMenuView.U(this.a);
        }
    }

    public FunctionMenuView(Context r1) {
        super(r1);
        this.h = 300;
        this.i = 3000;
        this.n = new com.yy.hiyo.channel.plugins.pickme.ui.view.a(this);
        Y();
    }

    public FunctionMenuView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.h = 300;
        this.i = 3000;
        this.n = new com.yy.hiyo.channel.plugins.pickme.ui.view.a(this);
        Y();
    }

    public FunctionMenuView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.h = 300;
        this.i = 3000;
        this.n = new com.yy.hiyo.channel.plugins.pickme.ui.view.a(this);
        Y();
    }

    public static /* synthetic */ void S(FunctionMenuView r0) {
        r0.Z();
    }

    static /* synthetic */ boolean T(FunctionMenuView r0, boolean r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ void U(FunctionMenuView r0) {
        r0.g0();
    }

    static /* synthetic */ Runnable V(FunctionMenuView r0) {
        return r0.n;
    }

    static /* synthetic */ int W(FunctionMenuView r0) {
        return r0.i;
    }

    private void X() {
        u.Z(this.n);
        this.g = true;
        this.j = false;
        int r2 = w0.d(117.0f);
        if (e0.i() == false) goto L5;
        int r3 = w0.d(26.0f) - r2;
    L6:
        ObjectAnimator r0 = com.yy.base.ani.g.b(this, "translationX", new float[]{0.0f, r3});
        r0.setDuration(this.h);
        r0.start();
        r0.addListener(new c(this));
        return;
    L5:
        r3 = r2 - w0.d(26.0f);
        goto L6
    }

    private void Y() {
        View.inflate(getContext(), R.layout.view_pick_me_function_menu_channel, this);
        setBackgroundResource(R.drawable.shape_pick_me_bg_1);
        this.a = (TextView) findViewById(R.id.tv_func_btn);
        this.b = (TextView) findViewById(R.id.tv_end_btn);
        this.c = (TextView) findViewById(R.id.tv_queue_btn);
        this.d = (TextView) findViewById(R.id.tv_next_btn);
        this.f = (ImageView) findViewById(R.id.iv_pick_me);
        findViewById(R.id.lv_pick_me).setOnClickListener(this);
        this.a.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
    }

    private /* synthetic */ void Z() {
        if (this.j == false) goto L6;
        X();
        return;
    }

    private void b0() {
        u.Z(this.n);
        this.g = true;
        this.j = true;
        int r1 = w0.d(117.0f);
        if (e0.i() == false) goto L5;
        int r2 = w0.d(26.0f) - r1;
    L6:
        ObjectAnimator r0 = com.yy.base.ani.g.b(this, "translationX", new float[]{r2, 0.0f});
        r0.setDuration(this.h);
        r0.start();
        r0.addListener(new b(this));
        return;
    L5:
        r2 = r1 - w0.d(26.0f);
        goto L6
    }

    private void f0(FuncBtnStatus r2) {
        this.a.setActivated(r2.b());
    }

    private void g0() {
        if (this.j == false) goto L5;
        this.f.setImageResource(R.drawable.icon_pickme_func_opened);
        this.a.requestFocus();
    L6:
        com.yy.hiyo.channel.plugins.pickme.ui.callback.c r0 = this.l;
        if (r0 == null) goto L10;
        r0.c(this.j);
        return;
    L10:
        return;
    L5:
        this.f.setImageResource(R.drawable.icon_pickme_func_closed);
        this.a.clearFocus();
        goto L6
    }

    public void c0() {
        View r0 = View.inflate(getContext(), R.layout.dialog_channel_common_guide, null);
        r0.setBackgroundColor(x0.b(R.color.white));
        BubbleTextView r2 = (BubbleTextView) r0.findViewById(R.id.create_bubble_tv);
        r2.setText(R.string.short_tips_join_guide);
        r2.setFillColor(x0.b(R.color.white));
        r2.setTextColor(x0.b(R.color.color_333333));
        r2.setCornerRadius(w0.d(3.0f));
        com.yy.weight.bubble.g r1 = new com.yy.weight.bubble.g(r0, r2);
        r1.m(true);
        r1.k(10000);
        r1.r(this.f, BubbleStyle.ArrowDirection.Down, com.yy.appbase.f.B);
        d1.u("key_pick_me_queue_guide", true);
        this.m = true;
    }

    public void d0(boolean r3) {
        if (r3 == false) goto L10;
        this.c.setVisibility(0);
        if (this.k == null) goto L6;
        return;
    L6:
        if (this.m == true) goto L13;
        boolean r4 = d1.g("key_pick_me_queue_guide", false);
        this.m = r4;
        if (r4 == true) goto L14;
        a r5 = new a(this);
        this.k = r5;
        u.X(r5, 10000);
        return;
    L14:
        return;
    L13:
        return;
    L10:
        this.c.setVisibility(8);
        u.Z(this.k);
        this.k = null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @SuppressLint({"SetTextI18n"})
    public void h0(FuncBtnStatus r5) {
        if (r5.a() != 0) goto L8;
        TextView r0 = this.a;
        int r2 = R.string.title_pick_me;
    L5:
        r0.setText(r2);
    L6:
        f0(r5);
    L20:
        this.b.setActivated(true);
        return;
    L8:
        if (r5.a() != 1) goto L12;
        TextView r1 = this.a;
        StringBuilder r3 = new StringBuilder();
        r3.append("2.");
        int r4 = R.string.btn_pick_me_publish;
    L10:
        r3.append(x0.k(r4));
        r1.setText(r3.toString());
        goto L6
    L12:
        if (r5.a() != 2) goto L15;
        r0 = this.a;
        r2 = R.string.pickme_status_cp_gift_waiting;
        goto L5
    L15:
        if (r5.a() != 3) goto L18;
        r1 = this.a;
        r3 = new StringBuilder();
        r3.append("3.");
        r4 = R.string.pickme_status_cp_show;
        goto L10
    L18:
        if (r5.a() != 4) goto L20;
        r0 = this.a;
        r2 = R.string.btn_pick_me_new_round;
        goto L5
    }

    public void i0(int r4) {
        this.c.setText(x0.l(R.string.short_tips_queue, new Object[]{Integer.valueOf(r4)}));
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r4) {
        u.Z(this.n);
        u.X(this.n, this.i);
        com.yy.hiyo.channel.plugins.pickme.ui.callback.c r0 = this.l;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r4 != this.a) goto L9;
        r0.e();
        return;
    L9:
        if (r4 != this.b) goto L12;
        r0.a();
        return;
    L12:
        if (r4 != this.c) goto L15;
        r0.b();
        return;
    L15:
        if (r4.getId() == R.id.lv_pick_me) goto L17;
        return;
    L17:
        if (this.g == false) goto L20;
        return;
    L20:
        if (this.j == false) goto L22;
        X();
    L23:
        this.l.d();
        return;
    L22:
        b0();
        goto L23
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u.Z(this.n);
        u.Z(this.k);
        this.k = null;
        clearAnimation();
    }

    public void setListener(com.yy.hiyo.channel.plugins.pickme.ui.callback.c r1) {
        this.l = r1;
    }
}
