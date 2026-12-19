package com.yy.hiyo.ktvtool.panel.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.ihago.ktv.srv.popularity.PopStageConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ClickableViewAccessibility"})
@SourceDebugExtension
public final class KTVPopularityView extends YYConstraintLayout implements View.OnClickListener {

    @NotNull
    public static final a H = null;

    @Nullable
    private AnimatorSet A;

    @Nullable
    private com.yy.weight.bubble.g B;
    private boolean C;
    private boolean D;

    @Nullable
    private ValueAnimator E;

    @NotNull
    private View.OnTouchListener F;

    @NotNull
    private final ValueAnimator.AnimatorUpdateListener G;

    @Nullable
    private com.yy.appbase.widget.d d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final View g;

    @NotNull
    private final RecycleImageView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final YYProgressBar j;

    @NotNull
    private final View k;

    @NotNull
    private final RecycleImageView l;

    @NotNull
    private final YYSvgaImageView m;

    @NotNull
    private final YYSvgaImageView n;

    @NotNull
    private final YYSvgaImageView o;

    @NotNull
    private final YYImageView p;
    private final int q;

    @Nullable
    private z r;

    @NotNull
    private String s;
    private int t;
    private int u;
    private boolean v;
    private boolean w;
    private long x;
    private int y;

    @Nullable
    private PackageGiftInfo z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.widget.d.b {
        final /* synthetic */ Ref$LongRef a;
        final /* synthetic */ KTVPopularityView b;
        final /* synthetic */ PackageGiftInfo c;
        final /* synthetic */ com.yy.base.callback.a<Boolean> d;

        b(Ref$LongRef r1, KTVPopularityView r2, PackageGiftInfo r3, com.yy.base.callback.a<Boolean> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.widget.d.b
        public void a() {
            KTVPopularityView.L3(this.b, this.c.getCount());
            KTVPopularityView.M3(this.b, null);
            KTVPopularityView.R3(this.b);
            this.d.onResponse(Boolean.TRUE);
        }

        @Override // com.yy.appbase.widget.d.b
        public void b(int r7) {
            Ref$LongRef r8 = this.a;
            long r0 = r8.element - 1;
            r8.element = r0;
            long r2 = 60;
            long r4 = r0 / r2;
            long r1 = r0 % r2;
            YYTextView r9 = KTVPopularityView.H3(this.b);
            d0 r3 = d0.a;
            String r5 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(r4), Long.valueOf(r1)}, 2));
            Intrinsics.checkNotNullExpressionValue(r5, "format(format, *args)");
            r9.setText(r5);
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ KTVPopularityView a;
        final /* synthetic */ d b;

        c(KTVPopularityView r1, d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            com.yy.base.logger.m.d("KTVPopularityView", "load ktv_popular_top_light_scan error!", new Object[0]);
            KTVPopularityView.S3(this.a);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r3) {
            if (r3 == null) goto L5;
            KTVPopularityView.N3(this.a, 0);
            KTVPopularityView.C3(this.a).setLoops(1);
            KTVPopularityView.C3(this.a).setCallback(this.b);
            KTVPopularityView.C3(this.a).A();
            return;
        L5:
            com.yy.base.logger.m.d("KTVPopularityView", "load ktv_popular_top_light_scan error!", new Object[0]);
            KTVPopularityView.S3(this.a);
        }
    }

    public static final class d extends com.yy.appbase.callback.g {
        final /* synthetic */ KTVPopularityView a;

        d(KTVPopularityView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
            KTVPopularityView.N3(this.a, r1);
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            if (KTVPopularityView.J3(this.a) <= 0) goto L6;
            KTVPopularityView.S3(this.a);
            return;
        }
    }

    public static final class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ KTVPopularityView a;
        final /* synthetic */ Function2<Integer, Integer, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        e(KTVPopularityView r1, Function2<? super Integer, ? super Integer, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            com.yy.base.logger.m.d("KTVPopularityView", "load ktv_popular_scan_default error!", new Object[0]);
            KTVPopularityView.T3(this.a);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r3) {
            if (r3 == null) goto L4;
            KTVPopularityView.O3(this.a, true);
            KTVPopularityView.B3(this.a).setLoops(1);
            com.yy.weight.extensions.k.Y(KTVPopularityView.B3(this.a));
            this.b.invoke(Integer.valueOf(r3.w()), Integer.valueOf(r3.s()));
            return;
        L4:
            com.yy.base.logger.m.d("KTVPopularityView", "load ktv_popular_scan_default error!", new Object[0]);
            KTVPopularityView.T3(this.a);
        }
    }

    public static final class f extends com.yy.appbase.callback.f {
        final /* synthetic */ Ref$IntRef a;
        final /* synthetic */ KTVPopularityView b;

        f(Ref$IntRef r1, KTVPopularityView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            Ref$IntRef r4 = this.a;
            int r0 = r4.element;
            r4.element = r0 + 1;
            if (r0 >= 3) goto L7;
            AnimatorSet r5 = KTVPopularityView.v3(this.b);
            if (r5 == null) goto L9;
            r5.start();
            return;
        L9:
            return;
        L7:
            KTVPopularityView r6 = this.b;
            r6.W3(KTVPopularityView.w3(r6));
            this.b.e4();
        }
    }

    public static final class g implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ KTVPopularityView a;

        g(KTVPopularityView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            com.yy.base.logger.m.d("KTVPopularityView", "load " + KTVPopularityView.y3(this.a) + " error!", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r1) {
            KTVPopularityView.D3(this.a).A();
        }
    }

    static {
        H = new a(null);
    }

    @JvmOverloads
    public KTVPopularityView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public KTVPopularityView(@NotNull Context r4, @Nullable AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5, r6);
        this.s = "";
        this.t = 100;
        LayoutInflater.from(r4).inflate(R.layout.view_ktv_popularity, this, true);
        View r7 = findViewById(R.id.giftPopularLayout);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.giftPopularLayout)");
        this.g = r7;
        View r8 = findViewById(R.id.giftPopularIv);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.giftPopularIv)");
        this.h = (RecycleImageView) r8;
        View r9 = findViewById(R.id.giftPopularTv);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.giftPopularTv)");
        YYTextView r10 = (YYTextView) r9;
        this.i = r10;
        com.yy.weight.extensions.k.H(r10);
        View r11 = findViewById(R.id.giftPopularContainer);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.giftPopularContainer)");
        this.k = r11;
        View r12 = findViewById(R.id.popularIm);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.popularIm)");
        this.l = (RecycleImageView) r12;
        View r13 = findViewById(R.id.giftPopularValueTv);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.giftPopularValueTv)");
        YYTextView r14 = (YYTextView) r13;
        this.f = r14;
        View r15 = findViewById(R.id.giftPopularSeekBar);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.giftPopularSeekBar)");
        YYProgressBar r16 = (YYProgressBar) r15;
        this.j = r16;
        View r0 = findViewById(R.id.giftPopularTopScanIv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.giftPopularTopScanIv)");
        this.m = (YYSvgaImageView) r0;
        View r1 = findViewById(R.id.giftPopularScanIv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.giftPopularScanIv)");
        this.o = (YYSvgaImageView) r1;
        View r2 = findViewById(R.id.giftPopularSeekBarGuideV);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.giftPopularSeekBarGuideV)");
        YYImageView r3 = (YYImageView) r2;
        this.p = r3;
        View r17 = findViewById(R.id.giftPopularTopScanLightIv);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.giftPopularTopScanLightIv)");
        this.n = (YYSvgaImageView) r17;
        r16.setOnTouchListener(new s(this));
        r16.setMax(this.t);
        r16.setProgress(this.u);
        r14.setText("0");
        this.q = x0.d(R.dimen.ktv_popularity_progress_height);
        if (com.yy.base.g.a() == 1) goto L6;
        com.yy.weight.extensions.k.Y(r3);
    L6:
        if (com.yy.base.g.a() == 1) goto L8;
        w4(r16.getProgress(), r16.getMax());
    L8:
        r14.setOnClickListener(this);
        findViewById(R.id.giftPopularProgressLy).setOnClickListener(this);
        d4();
        this.F = new t(this);
        this.G = new u(this);
    }

    public /* synthetic */ KTVPopularityView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ YYSvgaImageView B3(KTVPopularityView r0) {
        return r0.o;
    }

    public static final /* synthetic */ YYSvgaImageView C3(KTVPopularityView r0) {
        return r0.n;
    }

    public static final /* synthetic */ YYSvgaImageView D3(KTVPopularityView r0) {
        return r0.m;
    }

    public static final /* synthetic */ YYTextView H3(KTVPopularityView r0) {
        return r0.i;
    }

    public static final /* synthetic */ int J3(KTVPopularityView r0) {
        return r0.y;
    }

    private final void K1() {
        com.yy.base.logger.m.l("KTVPopularityView", "GiftPopularTopLight:startLightAnim", new Object[0]);
        com.yy.weight.extensions.k.E(this.m);
        com.yy.weight.extensions.k.Y(this.n);
        d r0 = new d(this);
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r2 = this.n;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.ktvtool.a.h;
        Intrinsics.checkNotNullExpressionValue(r3, "ktv_popular_top_light_scan");
        r1.k(r2, r3, new c(this, r0));
    }

    public static final /* synthetic */ z K3(KTVPopularityView r0) {
        return r0.r;
    }

    public static final /* synthetic */ void L3(KTVPopularityView r0, int r1) {
        r0.setGiftCount(r1);
    }

    public static final /* synthetic */ void M3(KTVPopularityView r0, com.yy.appbase.widget.d r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void N3(KTVPopularityView r0, int r1) {
        r0.y = r1;
    }

    public static final /* synthetic */ void O3(KTVPopularityView r0, boolean r1) {
        r0.v = r1;
    }

    public static final /* synthetic */ void P3(KTVPopularityView r0) {
        r0.K1();
    }

    public static final /* synthetic */ void Q3(KTVPopularityView r0, int r1) {
        r0.j4(r1);
    }

    public static final /* synthetic */ void R3(KTVPopularityView r0) {
        r0.n4();
    }

    public static final /* synthetic */ void S3(KTVPopularityView r0) {
        r0.p4();
    }

    public static final /* synthetic */ void T3(KTVPopularityView r0) {
        r0.t4();
    }

    private static final void V3(KTVPopularityView r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "animation");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        float r4 = ((Float) r3).floatValue();
        r1.k.setScaleX(r4);
        r1.k.setScaleY(r4);
    }

    private final AnimatorSet a4(boolean r13) {
        View r0 = this.k;
        PropertyValuesHolder[] r2 = new PropertyValuesHolder[1];
        Property r3 = View.ROTATION;
        float[] r5 = new float[2];
        r5[0] = 0.0f;
        float r8 = 18.4f;
        if (r13 == false) goto L5;
        float r10 = 18.4f;
    L6:
        r5[1] = r10;
        r2[0] = PropertyValuesHolder.ofFloat(r3, r5);
        ObjectAnimator r1 = ObjectAnimator.ofPropertyValuesHolder(r0, r2);
        Intrinsics.checkNotNullExpressionValue(r1, "ofPropertyValuesHolder(\n…lse -18.4f)\n            )");
        View r4 = this.k;
        PropertyValuesHolder[] r6 = new PropertyValuesHolder[1];
        Property r7 = View.ROTATION;
        float[] r11 = new float[2];
        if (r13 == true) goto L10;
        r8 = -18.4f;
    L10:
        r11[0] = r8;
        float r9 = 11.6f;
        if (r13 == false) goto L13;
        float r12 = 11.6f;
    L14:
        r11[1] = r12;
        r6[0] = PropertyValuesHolder.ofFloat(r7, r11);
        ObjectAnimator r14 = ObjectAnimator.ofPropertyValuesHolder(r4, r6);
        Intrinsics.checkNotNullExpressionValue(r14, "ofPropertyValuesHolder(\n…          )\n            )");
        View r15 = this.k;
        PropertyValuesHolder[] r16 = new PropertyValuesHolder[1];
        Property r17 = View.ROTATION;
        float[] r18 = new float[2];
        if (r13 == true) goto L18;
        r9 = -11.6f;
    L18:
        r18[0] = r9;
        r18[1] = 0.0f;
        r16[0] = PropertyValuesHolder.ofFloat(r17, r18);
        ObjectAnimator r19 = ObjectAnimator.ofPropertyValuesHolder(r15, r16);
        Intrinsics.checkNotNullExpressionValue(r19, "ofPropertyValuesHolder(\n…-11.6f, 0f)\n            )");
        r19.setDuration(100);
        r14.setDuration(50);
        r1.setDuration(150);
        AnimatorSet r20 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r20, this, "");
        r20.play(r14).before(r19).after(r1);
        Intrinsics.checkNotNullExpressionValue(r20, "animatorSet");
        return r20;
    L13:
        r12 = -11.6f;
        goto L14
    L5:
        r10 = -18.4f;
        goto L6
    }

    private final void d4() {
        DyResLoader r0 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.ktvtool.a.g;
        Intrinsics.checkNotNullExpressionValue(r1, "ktv_popular_scan_default");
        r0.c(r1, null);
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.ktvtool.a.i;
        Intrinsics.checkNotNullExpressionValue(r2, "ktv_popular_top_scan_default");
        r0.c(r2, null);
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.ktvtool.a.h;
        Intrinsics.checkNotNullExpressionValue(r3, "ktv_popular_top_light_scan");
        r0.c(r3, null);
    }

    private final void f4(int r2) {
        if (this.v == false) goto L5;
        return;
    L5:
        l4(new KTVPopularityView$startAddAnim$1(this));
        z r0 = this.r;
        if (r0 == null) goto L9;
        r0.d(r2);
        return;
    }

    private final void j4(int r6) {
        ObjectAnimator r7 = com.yy.base.ani.g.d(this.f, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 1.5f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 1.5f, 1.0f})}).setDuration(r6);
        Intrinsics.checkNotNullExpressionValue(r7, "ofPropertyValuesHolder(\n…ration(duration.toLong())");
        r7.start();
    }

    private final void l4(Function2<? super Integer, ? super Integer, Unit> r5) {
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.o;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.ktvtool.a.g;
        Intrinsics.checkNotNullExpressionValue(r2, "ktv_popular_scan_default");
        r0.k(r1, r2, new e(this, r5));
    }

    private final void n4() {
        View r0 = this.k;
        r0.setPivotX((float) (((double) r0.getMeasuredWidth()) * 0.5d));
        View r1 = this.k;
        r1.setPivotY((float) (((double) r1.getMeasuredWidth()) * 0.7d));
        AnimatorSet r2 = this.A;
        if (r2 == null) goto L5;
        r2.removeAllListeners();
    L5:
        AnimatorSet r3 = this.A;
        if (r3 == null) goto L8;
        r3.end();
    L8:
        AnimatorSet r4 = com.yy.base.ani.f.a();
        this.A = r4;
        com.yy.base.ani.a.c(r4, this, "");
        AnimatorSet r5 = this.A;
        if (r5 == null) goto L13;
        AnimatorSet.Builder r6 = r5.play(a4(true));
        if (r6 == null) goto L13;
        r6.before(a4(false));
    L13:
        AnimatorSet r7 = this.A;
        if (r7 == null) goto L16;
        r7.start();
    L16:
        Ref$IntRef r8 = new Ref$IntRef();
        AnimatorSet r9 = this.A;
        if (r9 == null) goto L20;
        r9.addListener(new f(r8, this));
        return;
    }

    private final void o4(int r2) {
        if (this.v == false) goto L5;
        return;
    L5:
        l4(new KTVPopularityView$startUpgradeAnim$1(this));
        z r0 = this.r;
        if (r0 == null) goto L9;
        r0.d(r2);
        return;
    }

    private final void p4() {
        com.yy.base.logger.m.l("KTVPopularityView", "GiftPopularTopLight:stopLightAnim", new Object[0]);
        this.v = false;
        this.n.setCallback(null);
        com.yy.weight.extensions.k.E(this.n);
        v4();
    }

    public static /* synthetic */ boolean r3(KTVPopularityView r0, View r1, MotionEvent r2) {
        return u3(r0, r1, r2);
    }

    public static /* synthetic */ void s3(KTVPopularityView r0, ValueAnimator r1) {
        V3(r0, r1);
    }

    private final void setGiftCount(int r4) {
        YYTextView r0 = this.i;
        StringBuilder r1 = new StringBuilder();
        r1.append('x');
        r1.append(r4);
        r0.setText(r1.toString());
    }

    private final void setGiftPrice(GiftItemInfo r4) {
        this.i.setText(String.valueOf(com.yy.hiyo.wallet.base.revenue.gift.c.o(r4)));
    }

    public static /* synthetic */ boolean t3(KTVPopularityView r0, View r1, MotionEvent r2) {
        return u4(r0, r1, r2);
    }

    private final void t4() {
        this.v = false;
        com.yy.weight.extensions.k.E(this.o);
        v4();
    }

    private static final boolean u3(KTVPopularityView r3, View r4, MotionEvent r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (Math.abs(SystemClock.elapsedRealtime() - r3.x) <= 1000) goto L9;
        r3.x = SystemClock.elapsedRealtime();
        z r6 = r3.r;
        if (r6 == null) goto L10;
        r6.c();
        return true;
    L10:
        return true;
    L9:
        return true;
    }

    private static final boolean u4(final KTVPopularityView r3, View r4, MotionEvent r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        int r6 = r5.getAction();
        if (r6 == 0) goto L8;
        if (r6 == 1) goto L7;
        if (r6 == 3) goto L7;
    L21:
        return true;
    L7:
        com.yy.weight.extensions.k.w(r3, new KTVPopularityView$touchListener$1$1(r3));
        goto L21
    L8:
        ValueAnimator r7 = r3.E;
        if (r7 == null) goto L11;
        r7.end();
    L11:
        ValueAnimator r8 = com.yy.base.ani.h.ofFloat(new float[]{1.0f, 1.1f, 1.0f});
        r3.E = r8;
        com.yy.base.ani.a.c(r8, r3, "");
        ValueAnimator r9 = r3.E;
        if (r9 == null) goto L14;
        r9.addUpdateListener(r3.G);
    L14:
        ValueAnimator r10 = r3.E;
        if (r10 == null) goto L18;
        r10.setDuration(500);
    L18:
        ValueAnimator r11 = r3.E;
        if (r11 == null) goto L21;
        r11.start();
        goto L21
    }

    public static final /* synthetic */ AnimatorSet v3(KTVPopularityView r0) {
        return r0.A;
    }

    private final void v4() {
        this.f.setText(String.valueOf(this.u));
        int r0 = this.j.getMax();
        int r1 = this.t;
        if (r0 == r1) goto L5;
        this.j.setMax(r1);
    L5:
        int r2 = this.u;
        int r3 = this.t;
        if (r2 <= r3) goto L8;
        this.j.setProgress(r3);
    L9:
        boolean r4 = true;
        if (com.yy.base.g.a() == 1) goto L13;
        w4(this.j.getProgress(), this.j.getMax());
    L13:
        if (this.m.getVisibility() == 0) goto L16;
        r4 = false;
    L16:
        if (r4 == true) goto L19;
        com.yy.weight.extensions.k.Y(this.m);
    L19:
        if (TextUtils.isEmpty(this.s) == false) goto L21;
        return;
    L21:
        if (Intrinsics.c(this.m.getTag(), this.s) == true) goto L25;
        this.m.setCallback(null);
        this.m.setLoops(-1);
        this.m.setTag(this.s);
        com.yy.framework.core.ui.svga.i.l(this.m, this.s, new g(this));
        return;
    L25:
        return;
    L8:
        this.j.setProgress(r2);
        goto L9
    }

    public static final /* synthetic */ PackageGiftInfo w3(KTVPopularityView r0) {
        return r0.z;
    }

    private final void w4(int r1, int r2) {
        float r3 = (r1 / r2) * this.q;
        ViewGroup.LayoutParams r4 = this.p.getLayoutParams();
        r4.height = (int) r3;
        this.p.setLayoutParams(r4);
    }

    public static final /* synthetic */ String y3(KTVPopularityView r0) {
        return r0.s;
    }

    public static final /* synthetic */ com.yy.appbase.widget.d z3(KTVPopularityView r0) {
        return r0.d;
    }

    public final void W3(@Nullable PackageGiftInfo r9) {
        StringBuilder r0 = new StringBuilder();
        r0.append("bindGiftInfo  ");
        String r1 = null;
        if (r9 == null) goto L5;
        Integer r2 = Integer.valueOf(r9.getPropId());
    L6:
        r0.append(r2);
        r0.append(" packageInitFinish ");
        r0.append(this.D);
        com.yy.base.logger.m.b("KTVPopularityView", r0.toString(), new Object[0]);
        if (this.D == true) goto L10;
        this.z = r9;
        Y3();
        this.g.setOnTouchListener(null);
        com.yy.weight.extensions.k.E(this.k);
        return;
    L10:
        if (r9 == null) goto L12;
        GiftItemInfo r3 = r9.getGiftItemInfo();
    L13:
        if (r3 != null) goto L15;
        com.yy.base.logger.m.l("KTVPopularityView", "bindGiftInfo return null", new Object[0]);
        this.z = null;
        Y3();
        this.g.setOnTouchListener(null);
        com.yy.weight.extensions.k.E(this.k);
        return;
    L15:
        this.g.setOnTouchListener(this.F);
        if (this.k.getVisibility() == 0) goto L22;
        com.yy.hiyo.channel.cbase.channelhiido.a r4 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        GiftItemInfo r5 = r9.getGiftItemInfo();
        if (r5 == null) goto L20;
        int r6 = r5.getPropsId();
    L21:
        r4.u0(r6, r9.getCount());
        goto L22
    L20:
        r6 = 0;
    L22:
        com.yy.weight.extensions.k.Y(this.k);
        if (this.C == false) goto L27;
        com.yy.base.logger.m.l("KTVPopularityView", "bindGiftInfo return freeGiftAnim is true", new Object[0]);
        this.z = r9;
        return;
    L27:
        if (r9.getCount() <= 0) goto L29;
        com.yy.weight.extensions.k.E(this.l);
        setGiftCount(r9.getCount());
    L30:
        this.z = r9;
        RecycleImageView r7 = this.h;
        GiftItemInfo r10 = r9.getGiftItemInfo();
        if (r10 == null) goto L33;
        r1 = r10.getStaticIcon();
    L33:
        com.yy.base.imageloader.g.Q(r7, CommonExtensionsKt.C(r1, 0, 0, false, 7, null));
        return;
    L29:
        com.yy.weight.extensions.k.Y(this.l);
        setGiftPrice(r9.getGiftItemInfo());
        goto L30
    L12:
        r3 = null;
        goto L13
    L5:
        r2 = null;
        goto L6
    }

    public final void X3(@Nullable com.yy.hiyo.ktvtool.base.bean.e r5) {
        if (r5 == null) goto L21;
        PopStageConf r0 = r5.a();
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.t == ((int) r0.max_pop_value.longValue())) goto L8;
    L10:
        this.t = (int) r0.max_pop_value.longValue();
        this.u = (int) r5.b().stage_value.longValue();
        String r6 = r0.top_resource;
        Intrinsics.checkNotNullExpressionValue(r6, "it.top_resource");
        this.s = r6;
        if (this.v == false) goto L14;
        return;
    L14:
        if (this.w == true) goto L18;
        v4();
        this.w = true;
        return;
    L18:
        if (this.j.getMax() == ((int) r0.max_pop_value.longValue())) goto L20;
        Integer r7 = r0.stage_level;
        Intrinsics.checkNotNullExpressionValue(r7, "it.stage_level");
        o4(r7.intValue());
        return;
    L20:
        Integer r8 = r0.stage_level;
        Intrinsics.checkNotNullExpressionValue(r8, "it.stage_level");
        f4(r8.intValue());
        return;
    L8:
        if (this.u != ((int) r5.b().stage_value.longValue())) goto L10;
        return;
    L21:
        o3();
    }

    public final void Y3() {
        com.yy.base.logger.m.l("KTVPopularityView", "endGiftGuidAnim", new Object[0]);
        com.yy.appbase.widget.d r1 = this.d;
        if (r1 == null) goto L5;
        r1.a();
    L5:
        AnimatorSet r2 = this.A;
        if (r2 == null) goto L8;
        r2.removeAllListeners();
    L8:
        this.d = null;
        AnimatorSet r3 = this.A;
        if (r3 == null) goto L11;
        r3.end();
    L11:
        this.A = null;
        com.yy.weight.bubble.g r4 = this.B;
        if (r4 == null) goto L14;
        r4.dismiss();
    L14:
        this.C = false;
    }

    public final void c4() {
        this.D = true;
        W3(this.z);
    }

    public final void destroy() {
        Y3();
        this.z = null;
        ValueAnimator r0 = this.E;
        if (r0 == null) goto L5;
        r0.end();
    L5:
        this.D = false;
    }

    public final void e4() {
        com.yy.weight.bubble.g r0 = this.B;
        int r2 = 0;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
        return;
    L10:
        if (this.z != null) goto L12;
        return;
    L12:
        if (this.k.isShown() == true) goto L38;
        Y3();
        String r4 = null;
        View r3 = View.inflate(getContext(), R.layout.dialog_channel_common_guide, null);
        r3.setBackgroundColor(x0.b(R.color.white));
        BubbleTextView r5 = (BubbleTextView) r3.findViewById(R.id.create_bubble_tv);
        Object[] r7 = new Object[1];
        PackageGiftInfo r8 = this.z;
        if (r8 == null) goto L19;
        GiftItemInfo r9 = r8.getGiftItemInfo();
        if (r9 == null) goto L19;
        r4 = r9.getName();
    L19:
        r7[0] = r4;
        r5.setText(x0.l(R.string.ktv_gift_pop_guide, r7));
        r5.setFillColor(x0.b(R.color.white));
        r5.setTextColor(x0.b(R.color.color_333333));
        r5.setCornerRadius(w0.d(3.0f));
        com.yy.weight.bubble.g r6 = new com.yy.weight.bubble.g(r3, r5);
        this.B = r6;
        r6.m(true);
        com.yy.weight.bubble.g r10 = this.B;
        if (r10 == null) goto L22;
        r10.k(5000);
    L22:
        com.yy.weight.bubble.g r11 = this.B;
        if (r11 == null) goto L25;
        r11.r(this.k, BubbleStyle.ArrowDirection.Right, com.yy.appbase.f.B);
    L25:
        com.yy.hiyo.channel.cbase.channelhiido.a r12 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        PackageGiftInfo r13 = this.z;
        if (r13 == null) goto L30;
        GiftItemInfo r14 = r13.getGiftItemInfo();
        if (r14 == null) goto L30;
        int r15 = r14.getPropsId();
    L31:
        PackageGiftInfo r16 = this.z;
        if (r16 == null) goto L34;
        r2 = r16.getCount();
    L34:
        r12.v0(r15, r2);
        return;
    L30:
        r15 = 0;
        goto L31
    L38:
        return;
    L5:
        if (r0.isShowing() != true) goto L7;
        r1 = true;
        goto L8
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void i4(@NotNull PackageGiftInfo r11, long r12, @NotNull com.yy.base.callback.a<Boolean> r14) {
        Intrinsics.checkNotNullParameter(r11, "packInfo");
        Intrinsics.checkNotNullParameter(r14, "callback");
        Y3();
        int r1 = 0;
        com.yy.base.logger.m.l("KTVPopularityView", "showFreeGiftGuide timeCount: " + r12, new Object[0]);
        Ref$LongRef r0 = new Ref$LongRef();
        r0.element = r12;
        com.yy.weight.extensions.k.E(this.l);
        this.C = true;
        RecycleImageView r2 = this.h;
        GiftItemInfo r3 = r11.getGiftItemInfo();
        Intrinsics.e(r3);
        com.yy.base.imageloader.g.Q(r2, CommonExtensionsKt.C(r3.getStaticIcon(), 0, 0, false, 7, null));
        this.d = new com.yy.appbase.widget.d((int) r12);
        com.yy.hiyo.channel.cbase.channelhiido.a r13 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        PackageGiftInfo r15 = this.z;
        if (r15 == null) goto L7;
        GiftItemInfo r16 = r15.getGiftItemInfo();
        if (r16 == null) goto L7;
        int r17 = r16.getPropsId();
    L8:
        PackageGiftInfo r4 = this.z;
        if (r4 == null) goto L11;
        r1 = r4.getCount();
    L11:
        r13.t0(r17, r1);
        com.yy.appbase.widget.d r18 = this.d;
        if (r18 == null) goto L15;
        r18.d(new b(r0, this, r11, r14));
    L15:
        com.yy.appbase.widget.d r19 = this.d;
        if (r19 == null) goto L19;
        r19.e();
        return;
    L19:
        return;
    L7:
        r17 = 0;
        goto L8
    }

    public final void o3() {
        this.w = false;
        this.v = false;
        this.t = 100;
        this.u = 0;
        this.f.setText("0");
        this.j.setMax(this.t);
        this.j.setProgress(this.u);
        if (com.yy.base.g.a() == 1) goto L6;
        w4(this.j.getProgress(), this.j.getMax());
    L6:
        if (Intrinsics.c(this.m.getTag(), "local") == true) goto L9;
        this.m.setTag("local");
        this.m.setLoops(-1);
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r2 = this.m;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.ktvtool.a.i;
        Intrinsics.checkNotNullExpressionValue(r3, "ktv_popular_top_scan_default");
        r0.m(r2, r3, true);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.v = false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r5) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L15;
        if (r5 != null) goto L11;
    L13:
        r0 = false;
    L14:
        if (r0 == true) goto L15;
        return;
    L11:
        if (r5.getId() != R.id.giftPopularProgressLy) goto L13;
    L15:
        z r6 = this.r;
        if (r6 == null) goto L20;
        r6.c();
        return;
    L20:
        return;
    L5:
        if (r5.getId() != R.id.giftPopularValueTv) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.weight.bubble.g r0 = this.B;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        this.B = null;
    }

    public final void setOnPopularityListener(@NotNull z r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.r = r2;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 != 0) goto L8;
        z r2 = this.r;
        if (r2 == null) goto L9;
        r2.a();
        return;
    L9:
        return;
    }
}
