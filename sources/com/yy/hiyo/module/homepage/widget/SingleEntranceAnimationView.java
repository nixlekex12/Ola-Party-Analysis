package com.yy.hiyo.module.homepage.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.yy.base.ani.f;
import com.yy.base.ani.h;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.r;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.GameDataBean;
import com.yy.hiyo.game.base.bean.SameScreenDataItem;
import com.yy.hiyo.game.base.bean.SingleGameListItem;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class SingleEntranceAnimationView extends YYFrameLayout {
    private YYFrameLayout a;
    private YYFrameLayout b;
    private YYFrameLayout c;
    private YYFrameLayout d;
    private RoundImageView f;
    private RoundImageView g;
    private RoundImageView h;
    private RoundImageView i;
    private RecycleImageView j;
    private RecycleImageView k;
    private RecycleImageView l;
    private RecycleImageView m;
    private AnimatorSet n;
    private ViewGroup o;
    private int p;
    private int q;
    private int r;
    private boolean s;
    private int t;
    private List<YYFrameLayout> u;
    private List<SingleGameListItem> v;
    private Runnable w;
    private List<SameScreenDataItem> x;
    private boolean y;

    class a implements Runnable {
        final /* synthetic */ SingleEntranceAnimationView a;

        a(SingleEntranceAnimationView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SingleEntranceAnimationView.gc(this.a) == true) goto L5;
            return;
        L5:
            if (this.a.getVisibility() != 0) goto L11;
            SingleEntranceAnimationView.lc(this.a);
            SingleEntranceAnimationView.xc(this.a);
            if (SingleEntranceAnimationView.hc(this.a) >= 4) goto L12;
            SingleEntranceAnimationView r0 = this.a;
            r0.postDelayed(SingleEntranceAnimationView.Ac(r0), 4000);
            return;
        L12:
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ SingleEntranceAnimationView a;

        b(SingleEntranceAnimationView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SingleEntranceAnimationView.Bc(this.a);
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ SingleEntranceAnimationView a;

        c(SingleEntranceAnimationView r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r2) {
            int r3 = ((Integer) r2.getAnimatedValue()).intValue();
            SingleEntranceAnimationView.Cc(this.a).setLoadingColor(r3);
            SingleEntranceAnimationView.Bc(this.a);
        }
    }

    class d extends AnimatorListenerAdapter {
        final /* synthetic */ SingleEntranceAnimationView a;

        class a implements g.d {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.hiyo.hgimage.api.g
            public void onLoadFailed(Exception r1) {
            }

            @Override // com.yy.base.imageloader.g.d
            public void onResourceReady(Bitmap r2) {
                SingleEntranceAnimationView.Ic(this.a.a).setImageBitmap(r2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.yy.base.imageloader.g.d
            public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                k.a(this, r1, r2, r3);
            }

            @Override // com.hiyo.hgimage.api.g
            public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                k.b(this, r1, r2, r3);
            }
        }

        class b implements g.d {
            final /* synthetic */ d a;

            b(d r1) {
                this.a = r1;
            }

            @Override // com.hiyo.hgimage.api.g
            public void onLoadFailed(Exception r1) {
            }

            @Override // com.yy.base.imageloader.g.d
            public void onResourceReady(Bitmap r2) {
                SingleEntranceAnimationView.Ic(this.a.a).setImageBitmap(r2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.yy.base.imageloader.g.d
            public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                k.a(this, r1, r2, r3);
            }

            @Override // com.hiyo.hgimage.api.g
            public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                k.b(this, r1, r2, r3);
            }
        }

        d(SingleEntranceAnimationView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r6) {
            if (SingleEntranceAnimationView.Ec(this.a) == false) goto L16;
            GameDataBean r7 = SingleEntranceAnimationView.Fc(this.a);
            String r0 = "";
            if (r7 != null) goto L7;
            String r1 = "";
        L8:
            if (r7 == null) goto L11;
            r0 = r7.getTagUrl();
        L11:
            Context r8 = this.a.getContext();
            SingleEntranceAnimationView r2 = this.a;
            g.I(r8, SingleEntranceAnimationView.Jc(r2, r1, SingleEntranceAnimationView.Ic(r2)), new a(this), SingleEntranceAnimationView.Ic(this.a).getWidth(), SingleEntranceAnimationView.Ic(this.a).getHeight());
            if (r.e(r0) == true) goto L14;
            RecycleImageView r9 = SingleEntranceAnimationView.jc(this.a);
            SingleEntranceAnimationView r3 = this.a;
            g.Q(r9, SingleEntranceAnimationView.Jc(r3, r0, SingleEntranceAnimationView.jc(r3)));
            RecycleImageView r10 = SingleEntranceAnimationView.mc(this.a);
        L15:
            r10.setImageBitmap(null);
            SingleEntranceAnimationView.pc(this.a).setImageBitmap(null);
            SingleEntranceAnimationView.qc(this.a).setImageBitmap(null);
            RoundImageView r11 = SingleEntranceAnimationView.uc(this.a);
            String r4 = "#ff834cff";
        L17:
            r11.setLoadingColor(Color.parseColor(r4));
            return;
        L14:
            SingleEntranceAnimationView.mc(this.a).setImageBitmap(null);
            r10 = SingleEntranceAnimationView.jc(this.a);
            goto L15
        L7:
            r1 = r7.getIconUrl();
            goto L8
        L16:
            Context r12 = this.a.getContext();
            SingleEntranceAnimationView r5 = this.a;
            g.I(r12, SingleEntranceAnimationView.Jc(r5, SingleEntranceAnimationView.wc(r5), SingleEntranceAnimationView.Ic(this.a)), new b(this), SingleEntranceAnimationView.Ic(this.a).getWidth(), SingleEntranceAnimationView.Ic(this.a).getHeight());
            r11 = SingleEntranceAnimationView.uc(this.a);
            r4 = "#ff5875ff";
            goto L17
        }
    }

    public SingleEntranceAnimationView(@NonNull Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        this.u = new ArrayList();
        this.w = new a(this);
        this.y = false;
        initView(r1);
    }

    public SingleEntranceAnimationView(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.u = new ArrayList();
        this.w = new a(this);
        this.y = false;
        initView(r1);
    }

    static /* synthetic */ Runnable Ac(SingleEntranceAnimationView r0) {
        return r0.w;
    }

    static /* synthetic */ void Bc(SingleEntranceAnimationView r0) {
        r0.Tc();
    }

    static /* synthetic */ RoundImageView Cc(SingleEntranceAnimationView r0) {
        return r0.g;
    }

    static /* synthetic */ boolean Ec(SingleEntranceAnimationView r0) {
        return r0.s;
    }

    static /* synthetic */ GameDataBean Fc(SingleEntranceAnimationView r0) {
        return r0.getSingleNext();
    }

    static /* synthetic */ RoundImageView Ic(SingleEntranceAnimationView r0) {
        return r0.h;
    }

    static /* synthetic */ String Jc(SingleEntranceAnimationView r0, String r1, View r2) {
        return r0.Mc(r1, r2);
    }

    private void Kc() {
        ViewGroup.MarginLayoutParams r0 = null;
        ViewGroup.MarginLayoutParams r2 = null;
        ViewGroup.MarginLayoutParams r3 = null;
        ViewGroup.MarginLayoutParams r4 = null;
        int r5 = 0;
    L4:
        if (r5 >= this.o.getChildCount()) goto L17;
        if (r5 != 0) goto L8;
        List<YYFrameLayout> r6 = this.u;
        YYFrameLayout r7 = r6.get((this.p + r5) % r6.size());
        this.d = r7;
        this.i = (RoundImageView) r7.getChildAt(0);
        this.m = (RecycleImageView) this.d.getChildAt(1);
        r4 = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        r4.width = a1.f().b(120);
        r4.height = a1.f().b(120);
        r4.leftMargin = a1.f().b(0);
        r4.topMargin = a1.f().b(0);
        setParamStartMargin(r4);
        YYFrameLayout r8 = this.d;
    L7:
        r8.requestLayout();
    L16:
        r5 = r5 + 1;
        goto L4
    L8:
        if (r5 != 1) goto L11;
        List<YYFrameLayout> r9 = this.u;
        YYFrameLayout r10 = r9.get((this.p + r5) % r9.size());
        this.c = r10;
        this.h = (RoundImageView) r10.getChildAt(0);
        this.l = (RecycleImageView) this.c.getChildAt(1);
        r3 = (ViewGroup.MarginLayoutParams) this.c.getLayoutParams();
        r3.width = a1.f().b(113);
        r3.height = a1.f().b(113);
        r3.leftMargin = a1.f().b(17);
        r3.topMargin = a1.f().b(7);
        setParamStartMargin(r3);
        r8 = this.c;
        goto L7
    L11:
        if (r5 != 2) goto L14;
        List<YYFrameLayout> r11 = this.u;
        YYFrameLayout r12 = r11.get((this.p + r5) % r11.size());
        this.b = r12;
        this.g = (RoundImageView) r12.getChildAt(0);
        this.k = (RecycleImageView) this.b.getChildAt(1);
        r2 = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        r2.width = a1.f().b(LocationRequest.PRIORITY_NO_POWER);
        r2.height = a1.f().b(LocationRequest.PRIORITY_NO_POWER);
        r2.leftMargin = a1.f().b(34);
        r2.topMargin = a1.f().b(14);
        setParamStartMargin(r2);
        r8 = this.b;
        goto L7
    L14:
        if (r5 != 3) goto L16;
        List<YYFrameLayout> r1 = this.u;
        YYFrameLayout r13 = r1.get((this.p + r5) % r1.size());
        this.a = r13;
        this.f = (RoundImageView) r13.getChildAt(0);
        this.j = (RecycleImageView) this.a.getChildAt(1);
        r0 = (ViewGroup.MarginLayoutParams) this.a.getLayoutParams();
        r0.width = a1.f().b(98);
        r0.height = a1.f().b(98);
        r0.leftMargin = a1.f().b(51);
        r0.topMargin = a1.f().b(21);
        setParamStartMargin(r0);
        r8 = this.a;
        goto L7
    L17:
        this.o.removeAllViews();
        this.o.addView(this.a, r0);
        this.o.addView(this.b, r2);
        this.o.addView(this.c, r3);
        this.o.addView(this.d, r4);
        this.o.requestLayout();
        this.p++;
    }

    private void M() {
        if (r.f(this.v) == true) goto L5;
    L13:
        Kc();     // Catch: Exception -> L10
        Sc();     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        m.e("SingleEntranceAnimation", e);
        return;
    L5:
        if (r.f(this.x) == false) goto L13;
        Nc();
    }

    private String Mc(String r3, View r4) {
        if (r4 != null) goto L4;
        return r3;
    L4:
        if (r4.getWidth() > 0) goto L6;
        return r3;
    L6:
        if (r4.getHeight() > 0) goto L9;
        return r3;
    L9:
        return r3 + x1.v(r4.getWidth(), r4.getHeight(), true);
    }

    private void Nc() {
        this.i.setLoadingColor(0);
        this.h.setLoadingColor(0);
        this.g.setLoadingColor(0);
        this.f.setLoadingColor(0);
    }

    private void Oc() {
        removeCallbacks(this.w);
        if (this.s == false) goto L5;
        post(this.w);
        return;
    L5:
        postDelayed(this.w, 1500);
    }

    private void Tc() {
        Iterator<YYFrameLayout> r0 = this.u.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        YYFrameLayout r1 = r0.next();
        r1.setPivotY(r1.getHeight());
        r1.setPivotX(r1.getWidth());
        goto L4
    }

    static /* synthetic */ boolean gc(SingleEntranceAnimationView r0) {
        return r0.y;
    }

    private String getSameNext() {
        if (r.f(this.x) == true) goto L6;
        List<SameScreenDataItem> r0 = this.x;
        int r1 = this.r;
        this.r = r1 + 1;
        return r0.get(r1 % r0.size()).gameBean.iconUrl;
    L6:
        return null;
    }

    private GameDataBean getSingleNext() {
        if (r.f(this.v) == true) goto L6;
        List<SingleGameListItem> r0 = this.v;
        int r1 = this.q;
        this.q = r1 + 1;
        return r0.get(r1 % r0.size()).dataItem;
    L6:
        return null;
    }

    static /* synthetic */ int hc(SingleEntranceAnimationView r0) {
        return r0.t;
    }

    private void initView(Context r3) {
        View r4 = LayoutInflater.from(r3).inflate(R.layout.view_single_homeentrance_animation, this, true);
        this.d = (YYFrameLayout) r4.findViewById(R.id.single_animation_frame1);
        this.c = (YYFrameLayout) r4.findViewById(R.id.single_animation_frame2);
        this.b = (YYFrameLayout) r4.findViewById(R.id.single_animation_frame3);
        this.a = (YYFrameLayout) r4.findViewById(R.id.single_animation_frame4);
        this.o = this;
        this.i = (RoundImageView) r4.findViewById(R.id.single_animation_frame1_iv);
        this.m = (RecycleImageView) r4.findViewById(R.id.single_animation_frame1_tag);
        this.h = (RoundImageView) r4.findViewById(R.id.single_animation_frame2_iv);
        this.l = (RecycleImageView) r4.findViewById(R.id.single_animation_frame2_tag);
        this.g = (RoundImageView) r4.findViewById(R.id.single_animation_frame3_iv);
        this.k = (RecycleImageView) r4.findViewById(R.id.single_animation_frame3_tag);
        this.f = (RoundImageView) r4.findViewById(R.id.single_animation_frame4_iv);
        this.j = (RecycleImageView) r4.findViewById(R.id.single_animation_frame4_tag);
        Nc();
        this.u.add(this.d);
        this.u.add(this.c);
        this.u.add(this.b);
        this.u.add(this.a);
        post(new b(this));
    }

    static /* synthetic */ RecycleImageView jc(SingleEntranceAnimationView r0) {
        return r0.l;
    }

    static /* synthetic */ int lc(SingleEntranceAnimationView r2) {
        int r0 = r2.t;
        r2.t = r0 + 1;
        return r0;
    }

    static /* synthetic */ RecycleImageView mc(SingleEntranceAnimationView r0) {
        return r0.m;
    }

    static /* synthetic */ RecycleImageView pc(SingleEntranceAnimationView r0) {
        return r0.k;
    }

    static /* synthetic */ RecycleImageView qc(SingleEntranceAnimationView r0) {
        return r0.j;
    }

    private void setParamStartMargin(ViewGroup.MarginLayoutParams r2) {
        if (r2 == null) goto L5;
        r2.setMarginStart(r2.leftMargin);
        return;
    }

    static /* synthetic */ RoundImageView uc(SingleEntranceAnimationView r0) {
        return r0.f;
    }

    static /* synthetic */ String wc(SingleEntranceAnimationView r0) {
        return r0.getSameNext();
    }

    static /* synthetic */ void xc(SingleEntranceAnimationView r0) {
        r0.M();
    }

    public void Sc() {
        int r1 = a1.f().a(-8.5f);
        if (e0.i() == false) goto L5;
        r1 = -r1;
    L5:
        ObjectAnimator r2 = com.yy.base.ani.g.b(this.d, "scaleX", new float[]{1.0f, 1.062f});
        ObjectAnimator r4 = com.yy.base.ani.g.b(this.d, "scaleY", new float[]{1.0f, 1.062f});
        ObjectAnimator r6 = com.yy.base.ani.g.b(this.d, "alpha", new float[]{1.0f, 0.0f});
        float r12 = 0;
        float r3 = r1;
        ObjectAnimator r8 = com.yy.base.ani.g.b(this.d, "translationX", new float[]{r12, r3});
        AnimatorSet r10 = f.a();
        com.yy.base.ani.a.c(r10, this.d, "");
        r10.playTogether(new Animator[]{r2, r4, r6, r8});
        r10.setDuration(450);
        ObjectAnimator r7 = com.yy.base.ani.g.b(this.c, "scaleX", new float[]{1.0f, 1.062f});
        ObjectAnimator r9 = com.yy.base.ani.g.b(this.c, "scaleY", new float[]{1.0f, 1.062f});
        ObjectAnimator r11 = com.yy.base.ani.g.b(this.c, "translationX", new float[]{r12, r3});
        AnimatorSet r15 = f.a();
        com.yy.base.ani.a.c(r15, this.c, "");
        r15.playTogether(new Animator[]{r7, r9, r11});
        r15.setDuration(450);
        ObjectAnimator r5 = com.yy.base.ani.g.b(this.b, "scaleX", new float[]{1.0f, 1.062f});
        ObjectAnimator r13 = com.yy.base.ani.g.b(this.b, "scaleY", new float[]{1.0f, 1.062f});
        ObjectAnimator r14 = com.yy.base.ani.g.b(this.b, "translationX", new float[]{r12, r3});
        AnimatorSet r16 = f.a();
        com.yy.base.ani.a.c(r16, this.b, "");
        r16.playTogether(new Animator[]{r5, r13, r14});
        r16.setDuration(450);
        ObjectAnimator r17 = com.yy.base.ani.g.b(this.a, "scaleX", new float[]{1.0f, 1.062f});
        ObjectAnimator r18 = com.yy.base.ani.g.b(this.a, "scaleY", new float[]{1.0f, 1.062f});
        ObjectAnimator r19 = com.yy.base.ani.g.b(this.a, "translationX", new float[]{r12, r3});
        ObjectAnimator r20 = com.yy.base.ani.g.b(this.a, "alpha", new float[]{0.0f, 1.0f});
        AnimatorSet r21 = f.a();
        com.yy.base.ani.a.c(r21, this.a, "");
        r21.playTogether(new Animator[]{r17, r18, r20, r19});
        r21.setDuration(450);
        if (this.s == false) goto L8;
        ValueAnimator r22 = h.ofObject(new ArgbEvaluator(), new Object[]{-8172289, -7641601});
    L9:
        com.yy.base.ani.a.c(r22, this, "");
        r22.addUpdateListener(new c(this));
        AnimatorSet r23 = f.a();
        this.n = r23;
        com.yy.base.ani.a.c(r23, this, "");
        this.n.playTogether(new Animator[]{r10, r15, r16, r21, r22});
        this.n.addListener(new d(this));
        this.n.start();
        return;
    L8:
        r22 = h.ofObject(new ArgbEvaluator(), new Object[]{-10979841, -9533185});
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        removeCallbacks(this.w);
        stop();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r2) {
        super.onWindowVisibilityChanged(r2);
        if (r2 != 8) goto L5;
    L6:
        stop();
        return;
    L5:
        if (r2 == 4) goto L6;
    }

    public void setSameScreenInfo(List<SameScreenDataItem> r2) {
        this.x = r2;
        this.v = null;
        this.s = false;
        this.y = true;
        this.t = 0;
        Oc();
    }

    public void setSingleGameInfo(List<SingleGameListItem> r1) {
        this.v = r1;
        this.x = null;
        this.s = true;
        this.y = true;
        this.t = 0;
        Oc();
    }

    public void stop() {
        this.y = false;
        this.t = 0;
        removeCallbacks(this.w);
    }
}
