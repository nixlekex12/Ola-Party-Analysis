package com.yy.hiyo.channel.plugins.pickme.seat.wrapper;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.base.env.l;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.k;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.HatEffectData;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.h;
import com.yy.hiyo.channel.component.seat.widget.StrokeTextView;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes7.dex */
public class d extends h<PickMeSeatItem> {
    private RecycleImageView M;
    private YYTextView N;
    private YYRelativeLayout O;
    private SVGAImageView P;
    private View Q;
    private com.yy.hiyo.channel.plugins.pickme.ui.callback.d R;
    private SVGAImageView S;
    private RecycleImageView T;
    private boolean U;
    private boolean V;
    private int W;
    private int X;
    private boolean Y;
    private boolean Z;
    private ObjectAnimator a0;
    HatEffectData b0;
    private com.yy.hiyo.channel.cbase.context.c c0;
    AnimatorSet d0;
    private HatEffectData.HatState e0;
    private int f0;
    private final com.yy.base.event.kvo.helper.a g0;

    class a implements View.OnClickListener {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            PickMeSeatItem r6 = (PickMeSeatItem) this.a.getData();
            if (r6 != null) goto L5;
        L7:
            m.d("FTPickMe#SeatHolder", "click event not invoke!!! check data:%s, handler:%s", new Object[]{r6, d.B0(this.a)});
            return;
        L5:
            if (d.B0(this.a) == null) goto L7;
            d.B0(this.a).b(r6.getPickMode(), r6.uid);
        }
    }

    class b implements a0 {
        final /* synthetic */ long a;
        final /* synthetic */ UserInfoKS b;
        final /* synthetic */ int c;
        final /* synthetic */ d d;

        b(d r1, long r2, UserInfoKS r4, int r5) {
            this.d = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.appbase.service.callback.a0
        public void b(int r4, List<UserInfoKS> r5) {
            PickMeSeatItem r6 = (PickMeSeatItem) this.d.getData();
            if (PickMeSeatItem.isSameMainMode(r6.getPickMode(), TJ.FLAG_FORCESSE3) == true) goto L5;
            return;
        L5:
            if (r6.getPickedPerson() != null) goto L7;
            return;
        L7:
            if (r6.getPickedPerson().uid != this.a) goto L12;
            com.yy.base.imageloader.g.R(d.C0(this.d), this.b.avatar, this.c);
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ UserInfoKS a;
        final /* synthetic */ long b;
        final /* synthetic */ d c;

        c(d r1, UserInfoKS r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r3) {
            m.d("FTPickMe#SeatHolder", "loadSvga err:" + r3, new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r5) {
            d.D0(this.c, r5, this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.pickme.seat.wrapper.d$d, reason: collision with other inner class name */
    class C1622d implements com.yy.base.imageloader.g.d {
        final /* synthetic */ z a;
        final /* synthetic */ long b;
        final /* synthetic */ UserInfoKS c;
        final /* synthetic */ d d;

        C1622d(d r1, z r2, long r3, UserInfoKS r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r3) {
            m.d("FTPickMe#SeatHolder", "onLoadFailed", new Object[0]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r5) {
            if (d.H0(this.d, this.a, this.b) == false) goto L46;
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            r0.n(r5, "chosen");
            int r6 = -1;
            if (d.B0(this.d) == null) goto L7;
            r6 = d.B0(this.d).a(this.c.uid);
        L7:
            if (r6 <= 0) goto L42;
            int r1 = 0;
            if (r6 != 1) goto L12;
            r1 = R.drawable.icon_pickme_1;
        L38:
            if (r1 == 0) goto L42;
            Bitmap r7 = x1.f(d.I0(this.d).getContext(), r1);
            if (r7 == null) goto L42;
            r0.n(r7, "number");
            goto L42
        L12:
            if (r6 != 2) goto L15;
            r1 = R.drawable.icon_pickme_2;
            goto L38
        L15:
            if (r6 != 3) goto L18;
            r1 = R.drawable.icon_pickme_3;
            goto L38
        L18:
            if (r6 != 4) goto L21;
            r1 = R.drawable.icon_pickme_4;
            goto L38
        L21:
            if (r6 != 5) goto L24;
            r1 = R.drawable.icon_pickme_5;
            goto L38
        L24:
            if (r6 != 6) goto L27;
            r1 = R.drawable.icon_pickme_6;
            goto L38
        L27:
            if (r6 != 7) goto L30;
            r1 = R.drawable.icon_pickme_7;
            goto L38
        L30:
            if (r6 != 8) goto L33;
            r1 = R.drawable.icon_pickme_8;
            goto L38
        L33:
            if (r6 != 9) goto L36;
            r1 = R.drawable.icon_pickme_9;
            goto L38
        L36:
            if (r6 != 10) goto L38;
            r1 = R.drawable.icon_pickme_10;
        L42:
            com.opensource.svgaplayer.h r8 = new com.opensource.svgaplayer.h(this.a, r0);
            d.I0(this.d).setImageDrawable(r8);
            d.I0(this.d).A();
            if (d.B0(this.d) == null) goto L47;
            d.B0(this.d).F0(((PickMeSeatItem) this.d.getData()).uid);
            return;
        L47:
            return;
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

    class e implements a0 {
        final /* synthetic */ Runnable a;
        final /* synthetic */ d b;

        e(d r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r1, List<UserInfoKS> r2) {
            this.a.run();
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    class f implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ d a;

        f(d r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r5) {
            m.c("FTPickMe#SeatHolder", "load picked svga fail:%s", r5, new Object[0]);
            d.G0(this.a, false);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            if (d.E0(this.a) != null) goto L5;
        L7:
            d.G0(this.a, false);
            return;
        L5:
            if (d.F0(this.a) == false) goto L7;
            d.E0(this.a).A();
        }
    }

    public d(View r4, com.yy.hiyo.channel.cbase.context.c r5) {
        super(r4, r5);
        this.W = w0.d(21.0f);
        this.X = w0.d(20.0f);
        this.Y = false;
        this.Z = true;
        this.a0 = null;
        this.b0 = null;
        this.c0 = null;
        this.d0 = com.yy.base.ani.f.a();
        this.e0 = HatEffectData.HatState.DEFAULT;
        this.f0 = 0;
        this.g0 = new com.yy.base.event.kvo.helper.a(this);
        this.c0 = r5;
        this.Q = r4.findViewById(R.id.base_item_root);
        this.M = (RecycleImageView) r4.findViewById(R.id.iv_pm_pick_status);
        this.N = (YYTextView) r4.findViewById(R.id.tv_pm_action);
        this.O = (YYRelativeLayout) r4.findViewById(R.id.rl_action);
        this.P = (SVGAImageView) r4.findViewById(R.id.svga_pm_picked);
        this.S = (SVGAImageView) r4.findViewById(R.id.sv_result);
        this.T = (RecycleImageView) r4.findViewById(R.id.pick_hat);
        this.S.setFillMode(SVGAImageView.FillMode.Forward);
        this.S.setClearsAfterStop(false);
        this.S.setLoops(1);
        this.O.setOnClickListener(new a(this));
    }

    public static /* synthetic */ void A0(d r0, UserInfoKS r1, z r2, long r3) {
        r0.N0(r1, r2, r3);
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.pickme.ui.callback.d B0(d r0) {
        return r0.R;
    }

    static /* synthetic */ RecycleImageView C0(d r0) {
        return r0.M;
    }

    static /* synthetic */ void D0(d r0, z r1, UserInfoKS r2, long r3) {
        r0.X0(r1, r2, r3);
    }

    static /* synthetic */ SVGAImageView E0(d r0) {
        return r0.P;
    }

    static /* synthetic */ boolean F0(d r0) {
        return r0.U;
    }

    static /* synthetic */ boolean G0(d r0, boolean r1) {
        r0.V = r1;
        return r1;
    }

    static /* synthetic */ boolean H0(d r0, z r1, long r2) {
        return r0.J0(r1, r2);
    }

    static /* synthetic */ SVGAImageView I0(d r0) {
        return r0.S;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean J0(z r3, long r4) {
        if (this.S == null) goto L14;
        if (r3 == null) goto L14;
        if (getData() == 0) goto L14;
        if (PickMeSeatItem.isSameMainMode(((PickMeSeatItem) getData()).getPickMode(), TJ.FLAG_FORCESSE3) == false) goto L14;
        if (((PickMeSeatItem) getData()).getPickedPerson() == null) goto L14;
        if (((PickMeSeatItem) getData()).getPickedPerson().uid != r4) goto L14;
        return true;
    L14:
        return false;
    }

    private void K0() {
        ObjectAnimator r0 = this.a0;
        if (r0 == null) goto L7;
        r0.removeAllListeners();
        if (this.a0.isStarted() == false) goto L7;
        this.a0.end();
    L7:
        AnimatorSet r1 = this.d0;
        if (r1 == null) goto L13;
        r1.removeAllListeners();
        if (this.d0.isStarted() == false) goto L14;
        this.d0.end();
        return;
    L14:
        return;
    }

    private ObjectAnimator L0() {
        return com.yy.base.ani.g.d(this.T, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 0.2f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 0.2f, 1.0f}), PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.2f, 1.0f})});
    }

    private /* synthetic */ void M0(ValueAnimator r5) {
        float r6 = r5.getAnimatedFraction();
        if (this.Z == true) goto L5;
        return;
    L5:
        if (r6 <= 0.5d) goto L9;
        this.Z = false;
        O0();
        return;
    }

    private /* synthetic */ void N0(UserInfoKS r10, z r11, long r12) {
        com.yy.base.imageloader.g.H(this.M.getContext(), r10.avatar + x1.r(), new C1622d(this, r11, r12, r10));
    }

    private void O0() {
        HatEffectData r0 = this.b0;
        if (r0 != null) goto L5;
    L7:
        String r1 = "";
    L8:
        com.yy.base.imageloader.g.R(this.T, r1 + x1.s(com.yy.appbase.f.e), 0);
        return;
    L5:
        if (this.r == null) goto L7;
        m.l("FTPickMe#SeatHolder", "loadImg : %s", new Object[]{Integer.valueOf(r0.a())});
        r1 = this.r.A(this.b0.a());
        goto L8
    }

    private void T0(HatEffectData r9) {
        this.b0 = r9;
        RecycleImageView r10 = this.T;
        if (r10 != null) goto L5;
        return;
    L5:
        ConstraintLayout.LayoutParams r11 = (ConstraintLayout.LayoutParams) r10.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) r11).rightMargin = 0;
        ((ViewGroup.MarginLayoutParams) r11).bottomMargin = 0;
        this.T.setLayoutParams(r11);
        this.T.setTranslationX(0.0f);
        this.T.setTranslationY(0.0f);
        this.a0 = com.yy.base.ani.g.d(this.T, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{0.0f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{0.0f, 1.0f}), PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{0.0f, -com.yy.appbase.f.f})});
        ObjectAnimator r12 = com.yy.base.ani.g.d(this.T, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 0.8f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 0.8f})});
        ObjectAnimator r2 = com.yy.base.ani.g.d(this.T, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{0.8f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{0.8f, 1.0f})});
        ObjectAnimator r1 = com.yy.base.ani.g.d(this.T, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{0.0f, -com.yy.appbase.f.p}), PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{-com.yy.appbase.f.t})});
        this.a0.setDuration(500);
        r1.setDuration(500);
        r12.setDuration(500);
        r2.setDuration(1000);
        AnimatorSet r3 = this.d0;
        if (r3 == null) goto L8;
        com.yy.base.ani.a.c(r3, this.T, "");
        this.d0.play(r1).after(this.a0).with(r12).before(r2);
        this.d0.start();
    L8:
        O0();
        this.T.setVisibility(0);
    }

    private void U0(HatEffectData r3) {
        this.b0 = r3;
        this.Z = true;
        ObjectAnimator r4 = L0();
        this.a0 = r4;
        r4.addUpdateListener(new com.yy.hiyo.channel.plugins.pickme.seat.wrapper.b(this));
        this.a0.setDuration(800);
        this.a0.start();
        this.T.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void V0() {
        if (((PickMeSeatItem) getData()).uid > 0) goto L6;
        this.U = false;
    L6:
        if (this.U == true) goto L9;
        this.P.setVisibility(4);
        this.P.I();
        this.V = false;
        return;
    L9:
        if (this.V == true) goto L11;
        this.V = true;
        DyResLoader.a.k(this.P, com.yy.hiyo.channel.plugins.pickme.a.k, new f(this));
    L11:
        this.P.setVisibility(0);
    }

    private void W0(PickMeSeatItem r3) {
        if (PickMeSeatItem.isSameMainMode(r3.getPickMode(), 4) == false) goto L5;
        this.M.setVisibility(0);
        this.M.setImageDrawable(x0.e(R.drawable.icon_pickme_picked));
        ViewGroup.LayoutParams r4 = this.M.getLayoutParams();
        r4.height = this.X;
        ViewGroup.LayoutParams r5 = this.M.getLayoutParams();
        r5.width = this.X;
        return;
    L5:
        this.M.setImageDrawable(null);
        this.M.setVisibility(4);
    }

    private void X0(final z r8, final UserInfoKS r9, final long r10) {
        Runnable r6 = new com.yy.hiyo.channel.plugins.pickme.seat.wrapper.c(this, r9, r8, r10);
        if (p1.G(r9.avatar) == false) goto L5;
        r6.run();
        return;
    L5:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r9.uid, new e(this, r6));
    }

    public static /* synthetic */ void z0(d r0, ValueAnimator r1) {
        r0.M0(r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void D() {
        super.D();
        this.z.add(Integer.valueOf(R.id.iv_pm_pick_status));
        this.z.add(Integer.valueOf(R.id.sv_result));
        this.A.add(Integer.valueOf(R.id.rl_action));
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected View G() {
        return this.Q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void P0(PickMeSeatItem r3) {
        if (((PickMeSeatItem) getData()) == r3) goto L5;
        boolean r0 = true;
    L6:
        super.X(r3);
        if (r0 == false) goto L9;
        this.g0.b("seat");
        this.g0.e("seat", r3);
    L10:
        com.yy.hiyo.channel.cbase.context.c r1 = this.c0;
        if (r1 != null) goto L13;
    L16:
        this.T.setVisibility(8);
        return;
    L13:
        if (r1.getChannel().Q2().Xb() == false) goto L16;
        if (r3 == null) goto L18;
        R0(r3.mCalculatorData);
        return;
    L18:
        return;
    L9:
        onPickModeChange(null);
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    public void Q0(com.yy.hiyo.channel.plugins.pickme.ui.callback.d r1) {
        this.R = r1;
    }

    public void R0(com.yy.hiyo.channel.base.bean.g r4) {
        if (this.T != null) goto L6;
        return;
    L6:
        if (r4 != null) goto L8;
    L32:
        this.T.setVisibility(8);
        this.e0 = HatEffectData.HatState.DEFAULT;
        this.f0 = 0;
        return;
    L8:
        if (r4.c() == null) goto L32;
        if (this.e0 == r4.c().d()) goto L13;
    L15:
        this.e0 = r4.c().d();
        this.f0 = r4.c().a();
        K0();
        if (r4.i() == true) goto L18;
        return;
    L18:
        if (r4.c().d() != HatEffectData.HatState.OBTAIN_HAT) goto L21;
        T0(r4.c());
    L21:
        if (r4.c().d() != HatEffectData.HatState.UPGRADE_HAT) goto L24;
        U0(r4.c());
    L24:
        if (r4.c().d() != HatEffectData.HatState.SHOW_HAT) goto L35;
        AnimatorSet r1 = this.d0;
        if (r1 != null) goto L28;
    L30:
        this.T.setTranslationX(0.0f);
        this.T.setTranslationY(0.0f);
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) this.T.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) r2).rightMargin = com.yy.appbase.f.v;
        ((ViewGroup.MarginLayoutParams) r2).bottomMargin = com.yy.appbase.f.t;
        this.T.setLayoutParams(r2);
        this.b0 = r4.c();
        O0();
        this.T.setVisibility(0);
        return;
    L28:
        if (r1.isStarted() == false) goto L30;
        this.d0.end();
        goto L30
    L35:
        return;
    L13:
        if (this.f0 != r4.c().a()) goto L15;
    }

    public void S0(boolean r1) {
        this.U = r1;
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    public /* bridge */ /* synthetic */ void X(SeatItem r1) {
        P0((PickMeSeatItem) r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    public void destroy() {
        this.Y = true;
        super.destroy();
        K0();
        this.a0 = null;
        this.d0 = null;
        SVGAImageView r1 = this.P;
        if (r1 != null) goto L5;
    L7:
        this.g0.b("seat");
        this.c0 = null;
        return;
    L5:
        if (r1.m() == false) goto L7;
        this.P.I();
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void e0(String r5) {
        super.e0(r5);
        if (getData() != 0) goto L5;
        return;
    L5:
        if (this.f != null) goto L8;
        return;
    L8:
        if (((PickMeSeatItem) getData()).isVipSeat() == false) goto L10;
        YYTextView r6 = this.f;
        int r0 = i.e("#FFDB63");
    L11:
        r6.setTextColor(r0);
        if (((PickMeSeatItem) getData()).hasUser() == false) goto L14;
        return;
    L14:
        if (((PickMeSeatItem) getData()).isManagerSeat() == false) goto L18;
        YYTextView r7 = this.f;
        String r1 = x0.l(R.string.short_tips_seat_index, new Object[]{Integer.valueOf(((PickMeSeatItem) getData()).index)});
    L16:
        r7.setText(r1);
        return;
    L18:
        if (((PickMeSeatItem) getData()).isVipSeat() == false) goto L23;
        r7 = this.f;
        r1 = x0.k(R.string.pickme_vip_seat_empty_nick);
        goto L16
    L23:
        return;
    L10:
        r6 = this.f;
        r0 = x0.b(R.color.white);
        goto L11
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void f0(boolean r2) {
        YYRelativeLayout r0 = this.O;
        if (r0 != null) goto L5;
    L9:
        super.f0(r2);
        return;
    L5:
        if (r0.getVisibility() != 0) goto L9;
        if (r2 == false) goto L9;
        super.f0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.component.seat.holder.h
    public void j0() {
        super.j0();
        if (getData() == 0) goto L6;
        ((PickMeSeatItem) getData()).isSpeaking = true;
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.component.seat.holder.h
    public void l0() {
        super.l0();
        if (getData() == 0) goto L6;
        ((PickMeSeatItem) getData()).isSpeaking = false;
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "pickMode", sourceClass = PickMeSeatItem.class)
    public void onPickModeChange(com.yy.base.event.kvo.b r18) {
        PickMeSeatItem r0 = (PickMeSeatItem) getData();
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.getPickMode();
        int r14 = 0;
        if (PickMeSeatItem.isSameMainMode(r1, 8) == false) goto L13;
        if (r0.uid <= 0) goto L13;
        m.l("FTPickMe#SeatHolder", "onPickModeChange UNPICK_IN_SEAT index:%d, uid:%d, mode:%d", new Object[]{Integer.valueOf(r0.index), Long.valueOf(r0.uid), Integer.valueOf(r1)});
        W0(r0);
        this.N.setVisibility(0);
        this.O.setVisibility(0);
        this.N.setText(x0.k(R.string.btn_picme_pick));
        this.O.setBackgroundDrawable(x0.e(R.drawable.icon_pickme_pick));
        this.N.setTextColor(x0.b(R.color.white));
        f0(false);
        this.d.setVisibility(4);
        this.U = false;
        this.V = false;
    L10:
        this.S.I();
        this.S.setVisibility(8);
    L11:
        V0();
        return;
    L13:
        if (PickMeSeatItem.isSameMainMode(r1, 16) == false) goto L18;
        if (r0.uid <= 0) goto L18;
        m.l("FTPickMe#SeatHolder", "onPickModeChange PICKED_IN_SEAT index:%d, uid:%d, mode:%d", new Object[]{Integer.valueOf(r0.index), Long.valueOf(r0.uid), Integer.valueOf(r1)});
        W0(r0);
        this.N.setVisibility(0);
        this.O.setVisibility(0);
        this.O.setBackgroundDrawable(x0.e(R.drawable.bg_pickme_cancel));
        this.N.setTextColor(x0.b(R.color.color_DF0ED8));
        this.N.setText(x0.k(R.string.str_button_cancel));
        f0(false);
        this.d.setVisibility(4);
        this.S.I();
        this.S.setVisibility(8);
        this.U = true;
    L18:
        if (PickMeSeatItem.isSameMainMode(r1, 32) == false) goto L23;
        if (r0.uid <= 0) goto L23;
        m.l("FTPickMe#SeatHolder", "onPickModeChange WAIT_OWNER_PUBLISH index:%d, uid:%d, mode:%d", new Object[]{Integer.valueOf(r0.index), Long.valueOf(r0.uid), Integer.valueOf(r1)});
        this.M.setVisibility(0);
        this.M.setImageDrawable(x0.e(R.drawable.icon_pickme_unpublish));
        this.M.getLayoutParams().width = this.W;
        this.M.getLayoutParams().height = this.W;
        this.O.setVisibility(4);
        this.N.setVisibility(4);
        f0(true);
        this.d.setVisibility(0);
    L23:
        if (PickMeSeatItem.isSameMainMode(r1, 64) == false) goto L28;
        if (r0.uid <= 0) goto L28;
        m.l("FTPickMe#SeatHolder", "onPickModeChange WAIT_SELF_PUBLISH index:%d, uid:%d, mode:%d", new Object[]{Integer.valueOf(r0.index), Long.valueOf(r0.uid), Integer.valueOf(r1)});
        this.M.setVisibility(0);
        this.M.setImageDrawable(x0.e(R.drawable.icon_pickme_unpublish));
        this.M.getLayoutParams().width = this.W;
        this.M.getLayoutParams().height = this.W;
        this.O.setVisibility(0);
        this.N.setVisibility(0);
        this.N.setText(x0.k(R.string.btn_picme_publish));
        this.O.setBackgroundDrawable(x0.e(R.drawable.icon_pickme_pick));
        this.N.setTextColor(x0.b(R.color.white));
        f0(false);
        this.d.setVisibility(4);
    L28:
        if (PickMeSeatItem.isSameMainMode(r1, TJ.FLAG_FORCESSE3) == false) goto L49;
        if (r0.uid <= 0) goto L49;
        m.l("FTPickMe#SeatHolder", "onPickModeChange PUBLISHED index:%d, uid:%d, mode:%d", new Object[]{Integer.valueOf(r0.index), Long.valueOf(r0.uid), Integer.valueOf(r1)});
        UserInfoKS r4 = r0.getPickedPerson();
        if (r4 != null) goto L34;
        this.M.setVisibility(8);
        this.M.setImageDrawable(null);
        this.S.I();
        this.S.setVisibility(8);
    L47:
        this.N.setVisibility(4);
        this.O.setVisibility(4);
        f0(true);
        this.d.setVisibility(0);
        goto L11
    L34:
        com.yy.hiyo.channel.plugins.pickme.ui.callback.d r2 = this.R;
        if (r2 != null) goto L37;
    L46:
        this.M.setVisibility(8);
        this.M.setImageDrawable(null);
        this.S.I();
        this.S.setVisibility(0);
        DyResLoader.a.k(this.S, com.yy.hiyo.channel.plugins.pickme.a.l, new c(this, r4, r4.uid));
        goto L47
    L37:
        if (r2.y0(((PickMeSeatItem) getData()).uid) == false) goto L46;
        this.M.setVisibility(0);
        this.M.setImageDrawable(null);
        this.S.I();
        this.S.setVisibility(4);
        long r3 = r4.uid;
        if (r4.sex != 0) goto L41;
        int r5 = R.drawable.icon_avatar_default_female;
    L43:
        if (p1.G(r4.avatar) == false) goto L45;
        com.yy.base.imageloader.g.R(this.M, r4.avatar, r5);
        goto L47
    L45:
        this.M.setImageDrawable(x0.e(r5));
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r4.uid, new b(this, r3, r4, r5));
        goto L47
    L41:
        r5 = R.drawable.icon_avatar_default_male;
    L49:
        if (PickMeSeatItem.isSameMainMode(r1, 1) == true) goto L53;
        if (r0.uid == 0) goto L53;
        return;
    L53:
        if (l.E() == false) goto L55;
        m.l("FTPickMe#SeatHolder", "onPickModeChange NOT_VALID index:%d, uid:%d, mode:%d", new Object[]{Integer.valueOf(r0.index), Long.valueOf(r0.uid), Integer.valueOf(r1)});
    L55:
        W0(r0);
        this.N.setVisibility(8);
        this.O.setVisibility(8);
        f0(true);
        this.U = false;
        StrokeTextView r6 = this.d;
        if (((PickMeSeatItem) getData()).hasUser() == true) goto L59;
        r14 = 8;
    L59:
        r6.setVisibility(r14);
        V0();
        this.S.I();
        this.S.setVisibility(8);
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.g0.b("seat");
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        P0((PickMeSeatItem) r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void t0(SeatItem r2) {
        if (r2.isLocked() == false) goto L5;
    L8:
        super.t0(r2);
        return;
    L5:
        if (((PickMeSeatItem) getData()).isVipSeat() == false) goto L8;
        com.yy.base.imageloader.g.s0(this.g.getCircleImageView(), "").p(R.drawable.icon_pickme_vip_seat_empty).m();
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void x0() {
        this.i.setVisibility(8);
    }
}
