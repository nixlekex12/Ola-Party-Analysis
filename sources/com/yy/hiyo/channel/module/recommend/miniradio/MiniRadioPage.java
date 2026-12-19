package com.yy.hiyo.channel.module.recommend.miniradio;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.base.utils.y1;
import com.yy.hiyo.channel.module.recommend.miniradio.view.GuideView;
import com.yy.hiyo.channel.module.recommend.miniradio.view.SoundWaveView;
import com.yy.hiyo.channel.module.recommend.v;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.widget.SimpleAnimationListener;
import com.yy.weight.WaveView;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MiniRadioPage extends YYFrameLayout implements View.OnClickListener {

    @Nullable
    private Context a;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.miniradio.a b;

    @Nullable
    private ConstraintLayout c;

    @Nullable
    private ConstraintLayout d;

    @Nullable
    private WaveView f;

    @Nullable
    private RecycleImageView g;

    @Nullable
    private SVGAImageView h;

    @Nullable
    private RecycleImageView i;

    @Nullable
    private YYTextView j;

    @Nullable
    private YYTextView k;

    @Nullable
    private SVGAImageView l;

    @Nullable
    private YYTextView m;

    @Nullable
    private YYTextView n;

    @Nullable
    private ConstraintLayout o;

    @Nullable
    private RecycleImageView p;

    @Nullable
    private SoundWaveView q;

    @Nullable
    private View r;

    @NotNull
    private ArrayList<AnimatorSet> s;
    private boolean t;

    @Nullable
    private List<String> u;
    private int v;

    @NotNull
    private Function0<Unit> w;

    public static final class a implements com.yy.base.imageloader.g.d {
        final /* synthetic */ boolean a;
        final /* synthetic */ MiniRadioPage b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ SVGADynamicEntity e;

        a(boolean r1, MiniRadioPage r2, String r3, String r4, SVGADynamicEntity r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r5) {
            Intrinsics.checkNotNullParameter(r5, "e");
            if (this.a == false) goto L6;
            MiniRadioPage.Ec(this.b, this.c, this.d, this.e, false);
            return;
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r3) {
            Intrinsics.checkNotNullParameter(r3, "bitmap");
            this.e.n(r3, this.d);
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

    public static final class b extends SimpleAnimationListener {
        final /* synthetic */ MiniRadioPage a;

        b(MiniRadioPage r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r2) {
            RecycleImageView r3 = MiniRadioPage.Ac(this.a);
            if (r3 == null) goto L7;
            r3.setVisibility(4);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.appbase.callback.f {
        final /* synthetic */ MiniRadioPage a;

        c(MiniRadioPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            SVGAImageView r4 = MiniRadioPage.wc(this.a);
            if (r4 == null) goto L5;
            r4.I();
        L5:
            ArrayList r5 = MiniRadioPage.uc(this.a);
            ArrayList r0 = new ArrayList(kotlin.collections.r.w(r5, 10));
            Iterator r6 = r5.iterator();
        L7:
            if (r6.hasNext() == false) goto L9;
            ((AnimatorSet) r6.next()).end();
            r0.add(Unit.a);
            goto L7
        L9:
            ConstraintLayout r7 = MiniRadioPage.xc(this.a);
            if (r7 == null) goto L15;
            r7.setVisibility(8);
            return;
        }
    }

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ MiniRadioPage a;
        final /* synthetic */ String b;

        d(MiniRadioPage r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r6) {
            Intrinsics.checkNotNullParameter(r6, "svgaVideoEntity");
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            MiniRadioPage.Ec(this.a, this.b + x1.j(75), "img_1190", r0, true);
            com.opensource.svgaplayer.h r1 = new com.opensource.svgaplayer.h(r6, r0);
            SVGAImageView r7 = MiniRadioPage.qc(this.a);
            if (r7 == null) goto L5;
            r7.setImageDrawable(r1);
        L5:
            SVGAImageView r8 = MiniRadioPage.qc(this.a);
            if (r8 == null) goto L8;
            r8.A();
        L8:
            SVGAImageView r9 = MiniRadioPage.qc(this.a);
            if (r9 == null) goto L13;
            r9.setVisibility(0);
            return;
        }
    }

    public static final class e extends com.yy.appbase.callback.f {
        final /* synthetic */ RecycleImageView a;
        final /* synthetic */ MiniRadioPage b;
        final /* synthetic */ int c;

        e(RecycleImageView r1, MiniRadioPage r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationRepeat(r3);
            com.yy.base.imageloader.g.R(this.a, MiniRadioPage.Cc(this.b), this.c);
        }
    }

    public static final class f extends com.yy.appbase.callback.f {
        final /* synthetic */ MiniRadioPage a;

        public static final class a implements GuideView.a {
            final /* synthetic */ MiniRadioPage a;

            a(MiniRadioPage r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.module.recommend.miniradio.view.GuideView.a
            public void onHide() {
                YYTextView r0 = MiniRadioPage.mc(this.a);
                if (r0 == null) goto L6;
                r0.setBackgroundResource(R.drawable.stroke_white_3dp);
                return;
            }
        }

        f(MiniRadioPage r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(GuideView r0, MiniRadioPage r1) {
            b(r0, r1);
        }

        private static final void b(GuideView r3, MiniRadioPage r4) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            if (r3 == null) goto L6;
            r3.lc(new View[]{MiniRadioPage.mc(r4), MiniRadioPage.pc(r4)});
            return;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r5) {
            Intrinsics.checkNotNullParameter(r5, "animation");
            MiniRadioPage.Fc(this.a, false);
            View r6 = MiniRadioPage.Bc(this.a);
            if (r6 == null) goto L7;
            r6.setVisibility(0);
        L7:
            if (d1.g("key_mini_radio_guide", false) == true) goto L25;
            ViewStub r0 = (ViewStub) this.a.findViewById(R.id.stub_guide_view);
            if (com.yy.appbase.util.u.j(r0) == false) goto L11;
            return;
        L11:
            View r1 = r0.inflate();
            if ((r1 instanceof GuideView) == false) goto L14;
            final GuideView r2 = (GuideView) r1;
        L15:
            YYTextView r3 = MiniRadioPage.pc(this.a);
            if (r3 == null) goto L18;
            final MiniRadioPage r4 = this.a;
            r3.post(new t(r2, r4));
        L18:
            if (r2 == null) goto L20;
            r2.setOnHideViewListener(new a(this.a));
        L20:
            YYTextView r7 = MiniRadioPage.mc(this.a);
            if (r7 == null) goto L23;
            r7.setBackgroundResource(R.drawable.bg_miniradio_change_guide);
        L23:
            d1.u("key_mini_radio_guide", true);
            return;
        L14:
            r2 = null;
            goto L15
        }
    }

    public static final class g implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ MiniRadioPage a;

        g(MiniRadioPage r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r1) {
            SVGAImageView r2 = MiniRadioPage.wc(this.a);
            if (r2 == null) goto L6;
            r2.A();
            return;
        }
    }

    public MiniRadioPage(@Nullable Context r1, @Nullable com.yy.hiyo.channel.module.recommend.miniradio.a r2) {
        super(r1);
        this.a = r1;
        this.b = r2;
        this.s = new ArrayList();
        Ic();
        this.w = new MiniRadioPage$mStopSoundWaveRunnable$1(this);
    }

    public static final /* synthetic */ RecycleImageView Ac(MiniRadioPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ View Bc(MiniRadioPage r0) {
        return r0.r;
    }

    public static final /* synthetic */ String Cc(MiniRadioPage r0) {
        return r0.getMatchingAvatarImg();
    }

    public static final /* synthetic */ void Ec(MiniRadioPage r0, String r1, String r2, SVGADynamicEntity r3, boolean r4) {
        r0.Kc(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void Fc(MiniRadioPage r0, boolean r1) {
        r0.t = r1;
    }

    private final void Ic() {
        LayoutInflater.from(this.a).inflate(R.layout.layout_miniradio_channel, this, true);
        this.f = (WaveView) findViewById(R.id.waveview);
        this.c = (ConstraintLayout) findViewById(R.id.layout_matching);
        this.d = (ConstraintLayout) findViewById(R.id.layout_matched);
        this.g = (RecycleImageView) findViewById(R.id.iv_matching_avatar);
        this.h = (SVGAImageView) findViewById(R.id.svga_matching_face);
        this.o = (ConstraintLayout) findViewById(R.id.layout_matched_info);
        this.k = (YYTextView) findViewById(R.id.tv_change);
        this.j = (YYTextView) findViewById(R.id.tv_gochat);
        this.i = (RecycleImageView) findViewById(R.id.iv_report);
        this.l = (SVGAImageView) findViewById(R.id.svga_avatar);
        this.m = (YYTextView) findViewById(R.id.tv_nick);
        this.n = (YYTextView) findViewById(R.id.tv_info);
        this.p = (RecycleImageView) findViewById(R.id.bg_match_success);
        this.q = (SoundWaveView) findViewById(R.id.voice_waveview);
        this.r = findViewById(R.id.view_soundwave_placeholder);
        ((RecycleImageView) findViewById(R.id.iv_back)).setOnClickListener(this);
        RecycleImageView r0 = this.i;
        if (r0 == null) goto L5;
        r0.setOnClickListener(this);
    L5:
        YYTextView r1 = this.k;
        if (r1 == null) goto L8;
        r1.setOnClickListener(this);
    L8:
        YYTextView r2 = this.j;
        if (r2 == null) goto L11;
        r2.setOnClickListener(this);
    L11:
        Jc();
    }

    private final void Jc() {
        WaveView r0 = this.f;
        if (r0 == null) goto L6;
        r0.setLooping(true);
        r0.setDuration(1500);
        r0.setSpeed(800);
        r0.setStyle(Paint.Style.FILL);
        r0.setColor(Color.parseColor("#ffffff"));
        r0.setAlphaPct(0.3f);
        r0.setInterpolator(new LinearInterpolator());
        r0.setInitialRadius(w0.d(50.0f));
        return;
    }

    private final void Kc(String r9, String r10, SVGADynamicEntity r11, boolean r12) {
        com.yy.base.imageloader.g.H(getContext(), r9, new a(r12, this, r9, r10, r11));
    }

    private final void Mc(final com.yy.hiyo.channel.module.recommend.miniradio.b r11, com.yy.appbase.callback.f r12) {
        ScaleAnimation r9 = new ScaleAnimation(1.0f, 0.3f, 1.0f, 0.3f, 1, 0.5f, 1, 0.5f);
        r9.setDuration(300);
        r9.setFillBefore(true);
        r9.setAnimationListener(new b(this));
        RecycleImageView r1 = this.g;
        if (r1 == null) goto L5;
        r1.startAnimation(r9);
    L5:
        ConstraintLayout r2 = this.c;
        Intrinsics.e(r2);
        ObjectAnimator r3 = com.yy.base.ani.g.b(r2, "alpha", new float[]{1.0f, 0.0f}).setDuration(600);
        Intrinsics.checkNotNullExpressionValue(r3, "ofFloat(mMatchingLayout!…1f, 0f).setDuration(600L)");
        r3.addListener(new c(this));
        r3.start();
        ConstraintLayout r4 = this.d;
        if (r4 == null) goto L9;
        r4.setVisibility(0);
    L9:
        ConstraintLayout r5 = this.d;
        Intrinsics.e(r5);
        ObjectAnimator r6 = com.yy.base.ani.g.b(r5, "alpha", new float[]{0.0f, 1.0f}).setDuration(800);
        Intrinsics.checkNotNullExpressionValue(r6, "ofFloat(mMatchedLayout!!…0f, 1f).setDuration(800L)");
        r6.addListener(r12);
        r6.start();
        com.yy.base.taskexecutor.u.X(new s(this, r11), 200);
        ConstraintLayout r13 = this.o;
        Intrinsics.e(r13);
        com.yy.base.ani.g.b(r13, "translationY", new float[]{0.0f, w0.d(-120.0f)}).setDuration(600).start();
        YYTextView r14 = this.k;
        Intrinsics.e(r14);
        com.yy.base.ani.g.b(r14, "translationY", new float[]{w0.d(100.0f), 0.0f}).setDuration(600).start();
        YYTextView r15 = this.j;
        Intrinsics.e(r15);
        com.yy.base.ani.g.b(r15, "translationY", new float[]{w0.d(150.0f), 0.0f}).setDuration(600).start();
    }

    private static final void Nc(MiniRadioPage r1, com.yy.hiyo.channel.module.recommend.miniradio.b r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L7;
        com.yy.hiyo.channel.module.recommend.miniradio.b.C1440b r3 = r2.c();
        if (r3 == null) goto L7;
        String r4 = r3.a();
    L8:
        r1.Oc(r4);
        return;
    L7:
        r4 = null;
        goto L8
    }

    private final void Oc(String r5) {
        DyResLoader r0 = DyResLoader.a;
        SVGAImageView r1 = this.l;
        com.yy.hiyo.dyres.inner.d r2 = v.t;
        Intrinsics.checkNotNullExpressionValue(r2, "miniradio_match_success");
        r0.k(r1, r2, new d(this, r5));
    }

    private final void Sc(RecycleImageView r6, long r7) {
        com.yy.base.imageloader.g.R(r6, getMatchingAvatarImg(), R.drawable.profile_default_header);
        ObjectAnimator r2 = com.yy.base.ani.g.b(r6, "scaleX", new float[]{0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f});
        ObjectAnimator r0 = com.yy.base.ani.g.b(r6, "scaleY", new float[]{0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f});
        r2.setRepeatCount(-1);
        r0.setRepeatCount(-1);
        r2.setDuration(3000);
        r0.setDuration(3000);
        r2.addListener(new e(r6, this, R.drawable.profile_default_header));
        AnimatorSet r8 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r8, this, "");
        AnimatorSet.Builder r1 = r8.play(r2);
        if (r1 == null) goto L5;
        r1.with(r0);
    L5:
        r8.setStartDelay(r7);
        r8.start();
        this.s.add(r8);
    }

    private static final void Uc(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void Vc(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    public static /* synthetic */ void gc(MiniRadioPage r0, com.yy.hiyo.channel.module.recommend.miniradio.b r1) {
        Nc(r0, r1);
    }

    private final String getMatchingAvatarImg() {
        if (com.yy.base.utils.r.f(this.u) == true) goto L10;
        int r0 = this.v;
        List<String> r1 = this.u;
        Intrinsics.e(r1);
        if (r0 < (r1.size() - 1)) goto L7;
        int r2 = 0;
    L8:
        this.v = r2;
        List<String> r3 = this.u;
        Intrinsics.e(r3);
        return r3.get(this.v);
    L7:
        r2 = this.v + 1;
        goto L8
    L10:
        return "";
    }

    public static /* synthetic */ void hc(Function0 r0) {
        Vc(r0);
    }

    public static /* synthetic */ void jc(Function0 r0) {
        Uc(r0);
    }

    public static final /* synthetic */ YYTextView lc(MiniRadioPage r0) {
        return r0.n;
    }

    public static final /* synthetic */ YYTextView mc(MiniRadioPage r0) {
        return r0.k;
    }

    public static final /* synthetic */ YYTextView pc(MiniRadioPage r0) {
        return r0.j;
    }

    public static final /* synthetic */ SVGAImageView qc(MiniRadioPage r0) {
        return r0.l;
    }

    public static final /* synthetic */ ArrayList uc(MiniRadioPage r0) {
        return r0.s;
    }

    public static final /* synthetic */ SVGAImageView wc(MiniRadioPage r0) {
        return r0.h;
    }

    public static final /* synthetic */ ConstraintLayout xc(MiniRadioPage r0) {
        return r0.c;
    }

    public final void Tc(boolean r4) {
        SoundWaveView r0 = this.q;
        if (r0 == null) goto L11;
        if (r4 == true) goto L6;
        r0.x();
        return;
    L6:
        if (r0.getRunning() == true) goto L8;
        r0.w();
        r0.v();
    L8:
        final Function0<Unit> r5 = this.w;
        com.yy.base.taskexecutor.u.Y(new q(r5));
        final Function0<Unit> r6 = this.w;
        com.yy.base.taskexecutor.u.X(new r(r6), 1000);
        return;
    }

    public final void Yc(@Nullable com.yy.hiyo.channel.module.recommend.miniradio.b r6) {
        boolean r0 = false;
        com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "showMatchedView", new Object[0]);
        WaveView r1 = this.f;
        if (r1 == null) goto L5;
        r1.p();
    L5:
        SVGAImageView r2 = this.l;
        if (r2 == null) goto L9;
        r2.setVisibility(4);
    L9:
        DyResLoader r3 = DyResLoader.a;
        RecycleImageView r4 = this.p;
        com.yy.hiyo.dyres.inner.d r5 = v.u;
        Intrinsics.checkNotNullExpressionValue(r5, "miniradio_match_success_bg");
        r3.f(r4, r5);
        this.t = true;
        Mc(r6, new f(this));
        String r7 = null;
        ChainSpan r8 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        if (r6 == null) goto L19;
        com.yy.hiyo.channel.module.recommend.miniradio.b.C1440b r9 = r6.c();
        if (r9 == null) goto L19;
        Integer r10 = r9.e();
        if (r10 == null) goto L19;
        if (r10.intValue() != 0) goto L19;
        r0 = true;
    L19:
        if (r0 == false) goto L21;
        int r11 = R.drawable.icn_miniradio_female;
    L22:
        IChainSpan r12 = r8.o(r11, com.yy.weight.span.d.a(w0.d(14.0f), w0.d(14.0f))).d();
        if (r6 == null) goto L27;
        com.yy.hiyo.channel.module.recommend.miniradio.b.C1440b r13 = r6.c();
        if (r13 == null) goto L27;
        String r14 = r13.b();
    L28:
        IChainSpan r15 = r12.append(String.valueOf(com.yy.base.utils.m.e(r14)));
        if (r6 == null) goto L33;
        com.yy.hiyo.channel.module.recommend.miniradio.b.C1440b r16 = r6.c();
        if (r16 == null) goto L33;
        String r17 = r16.c();
    L34:
        String r18 = "";
        if (com.yy.base.utils.r.e(r17) == true) goto L37;
        CharSequence r19 = ", ";
    L38:
        IChainSpan r20 = r15.append(r19);
        if (r6 == null) goto L46;
        com.yy.hiyo.channel.module.recommend.miniradio.b.C1440b r21 = r6.c();
        if (r21 == null) goto L46;
        String r22 = r21.c();
        if (r22 == null) goto L46;
        r18 = r22;
    L46:
        IChainSpan r23 = r20.append(r18).append(", ");
        if (r6 == null) goto L51;
        com.yy.hiyo.channel.module.recommend.miniradio.b.C1440b r24 = r6.c();
        if (r24 == null) goto L51;
        String r25 = r24.b();
    L52:
        r23.append(x0.k(y1.b(r25))).a(new MiniRadioPage$showMatchedView$2(this)).build();
        YYTextView r26 = this.m;
        if (r26 == null) goto L61;
        if (r6 == null) goto L59;
        com.yy.hiyo.channel.module.recommend.miniradio.b.C1440b r27 = r6.c();
        if (r27 == null) goto L59;
        r7 = r27.d();
    L59:
        r26.setText(r7);
        return;
    L61:
        return;
    L51:
        r25 = null;
        goto L52
    L37:
        r19 = "";
    L33:
        r17 = null;
    L27:
        r14 = null;
        goto L28
    L21:
        r11 = R.drawable.icn_miniradio_male;
        goto L22
    }

    public final void ad(@Nullable List<String> r5) {
        com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "showMatchingView", new Object[0]);
        this.u = r5;
        this.v = 0;
        ConstraintLayout r6 = this.d;
        if (r6 == null) goto L6;
        r6.setVisibility(8);
    L6:
        ConstraintLayout r7 = this.c;
        if (r7 == null) goto L10;
        r7.setVisibility(0);
    L10:
        ConstraintLayout r8 = this.c;
        if (r8 == null) goto L14;
        r8.setAlpha(1.0f);
    L14:
        RecycleImageView r9 = this.g;
        if (r9 == null) goto L18;
        r9.setVisibility(0);
    L18:
        SoundWaveView r10 = this.q;
        if (r10 == null) goto L21;
        r10.x();
    L21:
        WaveView r11 = this.f;
        if (r11 == null) goto L24;
        r11.o();
    L24:
        View r12 = this.r;
        if (r12 == null) goto L28;
        r12.setVisibility(8);
    L28:
        this.s.clear();
        Sc((RecycleImageView) findViewById(R.id.iv_matching_avatar1), 0);
        Sc((RecycleImageView) findViewById(R.id.iv_matching_avatar4), 350);
        Sc((RecycleImageView) findViewById(R.id.iv_matching_avatar3), 700);
        Sc((RecycleImageView) findViewById(R.id.iv_matching_avatar2), 1050);
        DyResLoader r13 = DyResLoader.a;
        SVGAImageView r0 = this.h;
        com.yy.hiyo.dyres.inner.d r1 = v.v;
        Intrinsics.checkNotNullExpressionValue(r1, "miniradio_matching_face");
        r13.k(r0, r1, new g(this));
        UserInfoKS r14 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r14, "getService(\n            …nfo(AccountUtil.getUid())");
        com.yy.base.imageloader.g.Q(this.g, r14.avatar);
        u.a.h();
    }

    public final void destroy() {
        com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "MiniRadioPage destroy", new Object[0]);
        ArrayList<AnimatorSet> r0 = this.s;
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r0, 10));
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        ((AnimatorSet) r2.next()).end();
        r1.add(Unit.a);
        goto L4
    L6:
        this.s.clear();
        SoundWaveView r3 = this.q;
        if (r3 == null) goto L9;
        r3.x();
    L9:
        WaveView r4 = this.f;
        if (r4 == null) goto L12;
        r4.p();
    L12:
        this.q = null;
        this.f = null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r3) {
        if (this.t == false) goto L6;
        com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "click but matchedView is Animing", new Object[0]);
        return;
    L6:
        if (r3 == null) goto L8;
        Integer r4 = Integer.valueOf(r3.getId());
    L10:
        if (r4 == null) goto L18;
        if (r4.intValue() != R.id.iv_back) goto L18;
        com.yy.hiyo.channel.module.recommend.miniradio.a r5 = this.b;
        if (r5 == null) goto L42;
        r5.clickBack();
        return;
    L42:
        return;
    L18:
        if (r4 == null) goto L26;
        if (r4.intValue() != R.id.iv_report) goto L26;
        com.yy.hiyo.channel.module.recommend.miniradio.a r6 = this.b;
        if (r6 == null) goto L44;
        r6.B5();
        return;
    L44:
        return;
    L26:
        if (r4 == null) goto L34;
        if (r4.intValue() != R.id.tv_change) goto L34;
        com.yy.hiyo.channel.module.recommend.miniradio.a r7 = this.b;
        if (r7 == null) goto L46;
        r7.mE();
        return;
    L46:
        return;
    L34:
        if (r4 != null) goto L37;
        return;
    L37:
        if (r4.intValue() != R.id.tv_gochat) goto L48;
        com.yy.hiyo.channel.module.recommend.miniradio.a r8 = this.b;
        if (r8 == null) goto L49;
        r8.Ee();
        return;
    L49:
        return;
    L48:
        return;
    L8:
        r4 = null;
        goto L10
    }
}
