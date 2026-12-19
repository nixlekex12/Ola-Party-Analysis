package com.yy.hiyo.tools.revenue.calculator.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.component.seat.SeatTrack;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.tools.revenue.calculator.CalculatorStyleManager;

/* JADX INFO: loaded from: classes9.dex */
public class CalculatorAnimationView extends YYFrameLayout {
    private LinearLayout a;
    private LinearLayout b;
    private TextView c;
    private FrameLayout d;
    private RecycleImageView f;
    private RecycleImageView g;
    private ShimmerLayout h;
    private ShimmerLayout i;
    private View j;
    private Animation k;
    private FrameLayout l;
    private FrameLayout m;
    private TextView n;
    private RecycleImageView o;
    private boolean p;

    class a implements Animation.AnimationListener {
        final /* synthetic */ CharSequence a;
        final /* synthetic */ CalculatorAnimationView b;

        a(CalculatorAnimationView r1, CharSequence r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            if (CalculatorAnimationView.xc(this.b) == null) goto L6;
            CalculatorAnimationView.xc(this.b).setText(this.a);
            return;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class b implements Runnable {
        final /* synthetic */ CalculatorAnimationView a;

        b(CalculatorAnimationView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CalculatorAnimationView.pc(this.a) != null) goto L5;
            return;
        L5:
            if (CalculatorAnimationView.pc(this.a).getVisibility() != 0) goto L9;
            CalculatorAnimationView r0 = this.a;
            CalculatorAnimationView.qc(r0, CalculatorAnimationView.mc(r0));
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ CalculatorAnimationView a;

        c(CalculatorAnimationView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            CalculatorAnimationView r0 = this.a;
            CalculatorAnimationView.qc(r0, CalculatorAnimationView.uc(r0));
        }
    }

    class d implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ CalculatorAnimationView b;

        d(CalculatorAnimationView r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Rect r0 = new Rect();
            this.a.setEnabled(true);
            this.a.getHitRect(r0);
            r0.top = this.a.getTop() + w0.d(150.0f);
            r0.bottom = this.a.getBottom() + w0.d(150.0f);
            r0.left = this.a.getLeft() + w0.d(150.0f);
            r0.right = this.a.getRight() + w0.d(150.0f);
            TouchDelegate r1 = new TouchDelegate(r0, this.a);
            if ((this.a.getParent() instanceof View) == false) goto L6;
            ((View) this.a.getParent()).setTouchDelegate(r1);
            return;
        }
    }

    class e implements Animator.AnimatorListener {
        final /* synthetic */ CalculatorAnimationView a;

        e(CalculatorAnimationView r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r3) {
            if (CalculatorAnimationView.gc(this.a) != null) goto L5;
            return;
        L5:
            if (CalculatorAnimationView.hc(this.a) == null) goto L9;
            ViewGroup.LayoutParams r4 = CalculatorAnimationView.gc(this.a).getLayoutParams();
            r4.height = w0.d(12.0f);
            ViewGroup.LayoutParams r5 = CalculatorAnimationView.gc(this.a).getLayoutParams();
            r5.width = CalculatorAnimationView.hc(this.a).getMeasuredWidth() - w0.d(2.0f);
            CalculatorAnimationView r6 = this.a;
            CalculatorAnimationView.jc(r6, CalculatorAnimationView.gc(r6));
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r3) {
            if (CalculatorAnimationView.gc(this.a) != null) goto L5;
            return;
        L5:
            if (CalculatorAnimationView.hc(this.a) == null) goto L9;
            ViewGroup.LayoutParams r4 = CalculatorAnimationView.gc(this.a).getLayoutParams();
            r4.height = w0.d(12.0f);
            ViewGroup.LayoutParams r5 = CalculatorAnimationView.gc(this.a).getLayoutParams();
            r5.width = CalculatorAnimationView.hc(this.a).getMeasuredWidth() - w0.d(2.0f);
            CalculatorAnimationView r6 = this.a;
            CalculatorAnimationView.jc(r6, CalculatorAnimationView.gc(r6));
            return;
        }
    }

    class f implements Animation.AnimationListener {
        final /* synthetic */ View a;
        final /* synthetic */ CalculatorAnimationView b;

        f(CalculatorAnimationView r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            this.a.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class g implements com.yy.base.imageloader.g.d {
        final /* synthetic */ CalculatorAnimationView a;

        g(CalculatorAnimationView r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r2) {
            if (CalculatorAnimationView.hc(this.a) == null) goto L6;
            CalculatorAnimationView.hc(this.a).setBackgroundResource(R.drawable.first_charmvalue_bg);
            return;
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r3) {
            if (CalculatorAnimationView.hc(this.a) == null) goto L6;
            CalculatorAnimationView.hc(this.a).setBackground(new BitmapDrawable(r3));
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    class h implements com.yy.base.imageloader.g.d {
        final /* synthetic */ CalculatorAnimationView a;

        h(CalculatorAnimationView r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r2) {
            if (CalculatorAnimationView.lc(this.a) == null) goto L6;
            CalculatorAnimationView.lc(this.a).setBackgroundResource(R.drawable.calculator_special_bg);
            return;
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r3) {
            if (CalculatorAnimationView.lc(this.a) == null) goto L6;
            CalculatorAnimationView.lc(this.a).setBackground(new BitmapDrawable(r3));
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    class i implements View.OnClickListener {
        final /* synthetic */ SeatItem a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.hiyo.channel.base.callback.b c;
        final /* synthetic */ CalculatorAnimationView d;

        i(CalculatorAnimationView r1, SeatItem r2, String r3, com.yy.hiyo.channel.base.callback.b r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            SeatItem r6 = this.a;
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.mCalculatorData == null) goto L13;
            SeatTrack.INSTANCE.calculatorCharmClick(this.b, String.valueOf(r6.uid), String.valueOf(this.a.mCalculatorData.a()));
            com.yy.hiyo.channel.base.callback.b r7 = this.c;
            if (r7 == null) goto L12;
            SeatItem r0 = this.a;
            r7.T9(r0.uid, r0.userInfo.nick, r0.mCalculatorData);
            return;
        L12:
            return;
        }
    }

    class j implements View.OnClickListener {
        final /* synthetic */ SeatItem a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.hiyo.channel.base.callback.b c;
        final /* synthetic */ CalculatorAnimationView d;

        j(CalculatorAnimationView r1, SeatItem r2, String r3, com.yy.hiyo.channel.base.callback.b r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            SeatItem r6 = this.a;
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.mCalculatorData == null) goto L13;
            SeatTrack.INSTANCE.calculatorCharmClick(this.b, String.valueOf(r6.uid), String.valueOf(this.a.mCalculatorData.a()));
            com.yy.hiyo.channel.base.callback.b r7 = this.c;
            if (r7 == null) goto L12;
            SeatItem r0 = this.a;
            r7.T9(r0.uid, r0.userInfo.nick, r0.mCalculatorData);
            return;
        L12:
            return;
        }
    }

    class k implements Animator.AnimatorListener {
        final /* synthetic */ CalculatorAnimationView a;

        k(CalculatorAnimationView r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            if (CalculatorAnimationView.mc(this.a) == null) goto L12;
            if (CalculatorAnimationView.gc(this.a) == null) goto L12;
            if (CalculatorAnimationView.mc(this.a).getVisibility() != 0) goto L12;
            if (CalculatorAnimationView.pc(this.a).getVisibility() != 0) goto L18;
            CalculatorAnimationView r3 = this.a;
            ShimmerLayout r0 = CalculatorAnimationView.mc(r3);
        L16:
            CalculatorAnimationView.qc(r3, r0);
            return;
        L18:
            return;
        L12:
            if (CalculatorAnimationView.uc(this.a) != null) goto L14;
            return;
        L14:
            if (CalculatorAnimationView.uc(this.a).getVisibility() != 0) goto L20;
            r3 = this.a;
            r0 = CalculatorAnimationView.uc(r3);
            goto L16
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class l implements Animation.AnimationListener {
        final /* synthetic */ CharSequence a;
        final /* synthetic */ CalculatorAnimationView b;

        l(CalculatorAnimationView r1, CharSequence r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            if (CalculatorAnimationView.wc(this.b) == null) goto L6;
            CalculatorAnimationView.wc(this.b).setText(this.a);
            return;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    public CalculatorAnimationView(Context r1, AttributeSet r2) {
        super(r1, r2);
        initView(r1);
    }

    public CalculatorAnimationView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        initView(r1);
    }

    private void Bc(View r3) {
        ((View) r3.getParent()).post(new d(this, r3));
    }

    private Drawable Cc(String r4) {
        int r5 = Color.parseColor(r4);
        float r0 = w0.d(30.0f) * 1.0f;
        GradientDrawable r1 = new GradientDrawable();
        r1.setGradientType(0);
        r1.setColor(r5);
        r1.setCornerRadii(new float[]{r0, r0, r0, r0, r0, r0, r0, r0});
        return r1;
    }

    private void Ic() {
        LinearLayout r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.f != null) goto L7;
        return;
    L7:
        if (this.g != null) goto L9;
        return;
    L9:
        if (this.i != null) goto L11;
        return;
    L11:
        if (r0.getLayoutParams().width <= w0.d(40.0f)) goto L13;
        ViewGroup.LayoutParams r1 = this.a.getLayoutParams();
        r1.width = w0.d(40.0f);
    L13:
        FrameLayout.LayoutParams r2 = (FrameLayout.LayoutParams) this.g.getLayoutParams();
        r2.rightMargin = w0.d(5.0f);
        com.yy.weight.e.e(r2);
        FrameLayout.LayoutParams r3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        r3.leftMargin = w0.d(5.0f);
        com.yy.weight.e.e(r3);
        ViewGroup.LayoutParams r4 = this.i.getLayoutParams();
        r4.width = w0.d(50.0f);
    }

    private void Mc(View r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getVisibility() != 8) goto L7;
        return;
    L7:
        AlphaAnimation r0 = new AlphaAnimation(0.0f, 0.5f);
        r0.setDuration(300);
        r0.setStartOffset(1000);
        r0.setAnimationListener(new f(this, r4));
        r4.startAnimation(r0);
    }

    private void Nc(View r4, Animation.AnimationListener r5) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getVisibility() != 8) goto L7;
        return;
    L7:
        TranslateAnimation r0 = new TranslateAnimation(0.0f, 0.0f, 0.0f, -w0.d(14.0f));
        r0.setDuration(180);
        r4.setAnimation(r0);
        r0.setAnimationListener(r5);
        r4.startAnimation(r0);
    }

    private void Oc(View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.h.setAnimationListener(new e(this));
        if (this.h.getVisibility() != 0) goto L9;
        ShimmerLayout r3 = this.h;
    L7:
        r3.Jc();
        return;
    L9:
        if (this.i.getVisibility() != 0) goto L12;
        r3 = this.i;
        goto L7
    }

    static /* synthetic */ View gc(CalculatorAnimationView r0) {
        return r0.j;
    }

    static /* synthetic */ LinearLayout hc(CalculatorAnimationView r0) {
        return r0.a;
    }

    private void initView(Context r2) {
        View.inflate(r2, R.layout.layout_calculator_animation_view, this);
        this.a = (LinearLayout) findViewById(R.id.ll_first_seat_count);
        this.c = (TextView) findViewById(R.id.seat_first_number_view);
        this.d = (FrameLayout) findViewById(R.id.fl_first_seat_count);
        this.f = (RecycleImageView) findViewById(R.id.rv_count_left);
        this.g = (RecycleImageView) findViewById(R.id.rv_count_right);
        this.h = (ShimmerLayout) findViewById(R.id.rl_first_light);
        this.j = findViewById(R.id.view_first_bg);
        this.l = (FrameLayout) findViewById(R.id.fl_style_common);
        this.m = (FrameLayout) findViewById(R.id.fl_style_special);
        this.n = (TextView) findViewById(R.id.seat_first_number_view_special);
        this.i = (ShimmerLayout) findViewById(R.id.rl_calculator_speacial);
        this.o = (RecycleImageView) findViewById(R.id.rv_special);
        this.b = (LinearLayout) findViewById(R.id.ll_first_seat_count_special);
        Bc(this.a);
    }

    static /* synthetic */ void jc(CalculatorAnimationView r0, View r1) {
        r0.Mc(r1);
    }

    static /* synthetic */ LinearLayout lc(CalculatorAnimationView r0) {
        return r0.b;
    }

    static /* synthetic */ ShimmerLayout mc(CalculatorAnimationView r0) {
        return r0.h;
    }

    static /* synthetic */ FrameLayout pc(CalculatorAnimationView r0) {
        return r0.d;
    }

    static /* synthetic */ void qc(CalculatorAnimationView r0, View r1) {
        r0.Oc(r1);
    }

    static /* synthetic */ ShimmerLayout uc(CalculatorAnimationView r0) {
        return r0.i;
    }

    static /* synthetic */ TextView wc(CalculatorAnimationView r0) {
        return r0.c;
    }

    static /* synthetic */ TextView xc(CalculatorAnimationView r0) {
        return r0.n;
    }

    public void Ac() {
        this.p = true;
    }

    public void Ec(String r3, SeatItem r4, com.yy.hiyo.channel.base.callback.b r5) {
        this.a.setOnClickListener(new i(this, r4, r3, r5));
        this.b.setOnClickListener(new j(this, r4, r3, r5));
    }

    public void Fc(String r11, com.yy.hiyo.channel.base.bean.g r12) {
        if (r12 != null) goto L4;
        return;
    L4:
        com.yy.hiyo.tools.revenue.calculator.bean.a r0 = CalculatorStyleManager.INSTANCE.getData(r12.d());
        if (r0 != null) goto L7;
        return;
    L7:
        int r1 = r0.d();
        if (r1 != 1) goto L28;
        com.yy.base.imageloader.g.R(this.f, r0.f(), R.drawable.first_charmvalue_left);
        com.yy.base.imageloader.g.R(this.g, r0.g(), R.drawable.first_charmvalue_right);
        if (TextUtils.isEmpty(r0.b()) == false) goto L14;
        LinearLayout r2 = this.a;
        if (r2 == null) goto L15;
        r2.setBackgroundResource(R.drawable.first_charmvalue_bg);
    L15:
        this.n.setVisibility(8);
        this.c.setVisibility(0);
        this.l.setVisibility(0);
        this.m.setVisibility(8);
        this.i.setVisibility(8);
        this.h.setVisibility(0);
        this.h.setShimmerColor(Color.parseColor(r0.h()));
        if (r11.length() > 2) goto L18;
    L26:
        this.a.getLayoutParams().width = w0.d(50.0f);
    L27:
        this.j.setBackground(Cc(r0.h()));
        this.j.setVisibility(8);
        TextView r13 = this.c;
        FontUtils.FontType r14 = FontUtils.FontType.DINMittelschriftAlternate;
        FontUtils.d(r13, FontUtils.b(r14));
        FontUtils.d(this.n, FontUtils.b(r14));
    L36:
        if (this.p == false) goto L39;
        Ic();
        return;
    L39:
        return;
    L18:
        if (r12.a() > 999) goto L20;
    L23:
        this.a.getLayoutParams().width = w0.d(40.0f) + (w0.n(9.0f) * (r11.length() - 2));
    L25:
        if (this.a.getLayoutParams().width <= w0.d(50.0f)) goto L27;
    L20:
        if (r11.length() <= 6) goto L22;
        this.a.getLayoutParams().width = w0.d(30.0f) + (w0.n(9.0f) * (r11.length() - 2));
        goto L25
    L22:
        r11.length();
        goto L23
    L14:
        com.yy.base.imageloader.g.H(getContext(), r0.b() + x1.r(), new g(this));
        goto L15
    L28:
        if (r1 != 2) goto L36;
        this.l.setVisibility(8);
        this.m.setVisibility(0);
        this.n.setVisibility(0);
        this.c.setVisibility(8);
        this.i.setVisibility(0);
        this.h.setVisibility(8);
        this.i.setShimmerColor(Color.parseColor(r0.h()));
        com.yy.base.imageloader.g.R(this.o, r0.e(), R.drawable.calculator_special);
        if (TextUtils.isEmpty(r0.b()) == false) goto L34;
        LinearLayout r15 = this.b;
        if (r15 == null) goto L36;
        r15.setBackgroundResource(R.drawable.calculator_special_bg);
        goto L36
    L34:
        com.yy.base.imageloader.g.H(getContext(), r0.b(), new h(this));
        goto L36
    }

    public void Jc(View r4, Animator.AnimatorListener r5, long r6) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getVisibility() != 8) goto L7;
        return;
    L7:
        r4.setTag(R.id.seat_number_view, Long.valueOf(r6));
        AnimatorSet r7 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r7, r4, "");
        ObjectAnimator r0 = com.yy.base.ani.g.b(r4, "scaleX", new float[]{1.0f, 1.3f, 1.0f});
        ObjectAnimator r8 = com.yy.base.ani.g.b(r4, "scaleY", new float[]{1.0f, 1.3f, 1.0f});
        r7.setDuration(360);
        r7.setInterpolator(new AccelerateInterpolator());
        r7.play(r0).with(r8);
        r7.start();
        if (r5 == null) goto L11;
        r7.addListener(r5);
        return;
    }

    public void Kc(long r3, CharSequence r5) {
        Jc(this.d, new k(this), r3);
        if (this.c.getVisibility() != 0) goto L7;
        TextView r4 = this.c;
        Animation.AnimationListener r6 = new l(this, r5);
    L5:
        Nc(r4, r6);
        return;
    L7:
        if (this.n.getVisibility() != 0) goto L10;
        r4 = this.n;
        r6 = new a(this, r5);
        goto L5
    }

    public void Sc(CharSequence r5) {
        ShimmerLayout r0 = this.h;
        if (r0 != null) goto L5;
    L9:
        ShimmerLayout r1 = this.i;
        if (r1 != null) goto L12;
        return;
    L12:
        if (r1.getVisibility() != 0) goto L17;
        u.X(new c(this), 100);
        TextView r2 = this.n;
    L14:
        r2.setText(r5);
        return;
    L17:
        return;
    L5:
        if (this.j == null) goto L9;
        if (r0.getVisibility() != 0) goto L9;
        u.X(new b(this), 100);
        r2 = this.c;
        goto L14
    }

    public void Tc() {
        Animation r0 = this.k;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    @Override // android.view.View
    public void clearAnimation() {
        m.l("CalculatorAnimationView", "clearAnimation", new Object[0]);
        ShimmerLayout r0 = this.h;
        if (r0 == null) goto L5;
        r0.Kc();
        this.h.clearAnimation();
    L5:
        ShimmerLayout r1 = this.i;
        if (r1 == null) goto L8;
        r1.Kc();
        this.i.clearAnimation();
    L8:
        this.c.clearAnimation();
        this.n.clearAnimation();
        this.d.clearAnimation();
        View r2 = this.j;
        if (r2 == null) goto L11;
        r2.clearAnimation();
    L11:
        Tc();
        super.clearAnimation();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setNumber(CharSequence r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        TextView r0 = this.c;
        if (r0 != null) goto L8;
    L11:
        TextView r1 = this.n;
        if (r1 != null) goto L14;
        return;
    L14:
        if (r1.getVisibility() != 0) goto L18;
        TextView r3 = this.n;
    L10:
        r3.setText(r2);
        return;
    L18:
        return;
    L8:
        if (r0.getVisibility() != 0) goto L11;
        r3 = this.c;
        goto L10
    }
}
