package com.yy.hiyo.bbs.bussiness.discovery;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class AnimatedTabItemView extends YYFrameLayout {

    @NotNull
    public static final a s = null;
    private static final float t = 0.0f;
    private static final float u = 0.0f;
    private static final float v = 0.0f;
    private static final float w = 0.0f;

    @Nullable
    private com.yy.appbase.recommend.bean.p a;

    @NotNull
    private State b;
    private float c;
    private final int d;
    private final int f;

    @Nullable
    private ValueAnimator g;

    @Nullable
    private ValueAnimator h;

    @Nullable
    private ValueAnimator i;

    @Nullable
    private AnimatorSet j;
    private SVGAImageView k;
    private RecycleImageView l;
    private e m;

    @Nullable
    private String n;

    @Nullable
    private String o;

    @Nullable
    private String p;

    @NotNull
    private final kotlin.j q;
    private boolean r;

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State COLLAPSED = null;
        public static final State EXPANDED = null;

        private static final /* synthetic */ State[] $values() {
            return new State[]{COLLAPSED, EXPANDED};
        }

        static {
            COLLAPSED = new State("COLLAPSED", 0);
            EXPANDED = new State("EXPANDED", 1);
            $VALUES = $values();
        }

        private State(String r1, int r2) {
            super(r1, r2);
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.base.imageloader.g.d {
        final /* synthetic */ AnimatedTabItemView a;
        final /* synthetic */ com.opensource.svgaplayer.z b;

        b(AnimatedTabItemView r1, com.opensource.svgaplayer.z r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            SVGAImageView r3 = AnimatedTabItemView.lc(this.a);
            if (r3 != null) goto L5;
            Intrinsics.x("ivSvga");
            r3 = null;
        L5:
            r3.A();
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r5) {
            SVGAImageView r0 = null;
            if (r5 == null) goto L8;
            AnimatedTabItemView.mc(this.a).n(r5, "img_1152");
            SVGAImageView r6 = AnimatedTabItemView.lc(this.a);
            if (r6 != null) goto L7;
            Intrinsics.x("ivSvga");
            r6 = null;
        L7:
            r6.x(this.b, AnimatedTabItemView.mc(this.a));
        L8:
            SVGAImageView r7 = AnimatedTabItemView.lc(this.a);
            if (r7 != null) goto L11;
            Intrinsics.x("ivSvga");
        L12:
            r0.A();
            return;
        L11:
            r0 = r7;
            goto L12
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

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ AnimatedTabItemView a;

        c(AnimatedTabItemView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r5) {
            StringBuilder r0 = new StringBuilder();
            r0.append("failed to load svga ");
            SVGAImageView r1 = null;
            if (r5 == null) goto L5;
            String r6 = r5.getMessage();
        L6:
            r0.append(r6);
            com.yy.base.logger.m.b("AnimatedTabItemView", r0.toString(), new Object[0]);
            SVGAImageView r7 = AnimatedTabItemView.lc(this.a);
            if (r7 != null) goto L9;
            Intrinsics.x("ivSvga");
        L10:
            r1.setVisibility(0);
            return;
        L9:
            r1 = r7;
            goto L10
        L5:
            r6 = null;
            goto L6
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r3) {
            SVGAImageView r0 = AnimatedTabItemView.lc(this.a);
            if (r0 != null) goto L5;
            Intrinsics.x("ivSvga");
            r0 = null;
        L5:
            r0.setVisibility(0);
            if (r3 == null) goto L9;
            AnimatedTabItemView.pc(this.a, r3);
            return;
        }
    }

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ AnimatedTabItemView a;

        d(AnimatedTabItemView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r5) {
            if (r5 == null) goto L22;
            AnimatedTabItemView r0 = this.a;
            SVGAImageView r1 = AnimatedTabItemView.lc(r0);
            SVGAImageView r2 = null;
            if (r1 != null) goto L6;
            Intrinsics.x("ivSvga");
            r1 = null;
        L6:
            r1.setVideoItem(r5);
            SVGAImageView r6 = AnimatedTabItemView.lc(r0);
            if (r6 != null) goto L10;
            Intrinsics.x("ivSvga");
            r6 = null;
        L10:
            if (ViewCompat.a0(r6) == false) goto L16;
            SVGAImageView r7 = AnimatedTabItemView.lc(r0);
            if (r7 != null) goto L14;
            Intrinsics.x("ivSvga");
        L15:
            r2.A();
            return;
        L14:
            r2 = r7;
            goto L15
        L16:
            SVGAImageView r8 = AnimatedTabItemView.lc(r0);
            if (r8 != null) goto L19;
            Intrinsics.x("ivSvga");
        L20:
            r2.H(1.0d, false);
            return;
        L19:
            r2 = r8;
            goto L20
        }
    }

    static {
        s = new a(null);
        t = CommonExtensionsKt.d(13).floatValue();
        u = CommonExtensionsKt.d(10).floatValue();
        v = CommonExtensionsKt.d(5).floatValue();
        w = CommonExtensionsKt.d(4).floatValue();
    }

    public AnimatedTabItemView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.b = State.COLLAPSED;
        this.d = ContextCompat.getColor(getContext(), R.color.color_999999);
        this.f = ContextCompat.getColor(getContext(), R.color.white);
        this.q = kotlin.k.b(AnimatedTabItemView$svgaDynamicEntity$2.INSTANCE);
        this.r = true;
        Ec(r3, null);
    }

    public AnimatedTabItemView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        this.b = State.COLLAPSED;
        this.d = ContextCompat.getColor(getContext(), R.color.color_999999);
        this.f = ContextCompat.getColor(getContext(), R.color.white);
        this.q = kotlin.k.b(AnimatedTabItemView$svgaDynamicEntity$2.INSTANCE);
        this.r = true;
        Ec(r3, r4);
    }

    public AnimatedTabItemView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.b = State.COLLAPSED;
        this.d = ContextCompat.getColor(getContext(), R.color.color_999999);
        this.f = ContextCompat.getColor(getContext(), R.color.white);
        this.q = kotlin.k.b(AnimatedTabItemView$svgaDynamicEntity$2.INSTANCE);
        this.r = true;
        Ec(r2, r3);
    }

    private static final void Ac(AnimatedTabItemView r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "animation");
        Object r0 = r4.getAnimatedValue();
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Float");
        r3.qc(((Float) r0).floatValue());
        e r5 = r3.m;
        if (r5 != null) goto L6;
        Intrinsics.x("tvText");
        r5 = null;
    L6:
        if (com.yy.base.utils.e0.i() == false) goto L8;
        int r1 = r5.getPaddingLeft();
        int r2 = r5.getPaddingTop();
        Object r6 = r4.getAnimatedValue();
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Float");
        r5.setPadding(r1, r2, (int) Math.max(((Float) r6).floatValue() - w, u), r5.getPaddingBottom());
        return;
    L8:
        Object r7 = r4.getAnimatedValue();
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Float");
        r5.setPadding((int) Math.max(((Float) r7).floatValue() - w, u), r5.getPaddingTop(), r5.getPaddingRight(), r5.getPaddingBottom());
    }

    private final String Bc(String r3, String r4) {
        if (r3 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == true) goto L10;
        return r3;
    L10:
        if (this.r == true) goto L19;
        StringBuilder r5 = new StringBuilder();
        r5.append("default_country_code");
        com.yy.appbase.recommend.bean.p r1 = this.a;
        if (r1 == null) goto L15;
        Long r2 = Long.valueOf(r1.k());
    L16:
        r5.append(r2);
        return d1.p(r5.toString(), r4);
    L15:
        r2 = null;
        goto L16
    L19:
        return r4;
    L4:
        if (r3.length() == 0) goto L7;
        r0 = false;
        goto L8
    }

    private final boolean Cc() {
        if (TextUtils.isEmpty(this.n) == true) goto L5;
    L8:
        return true;
    L5:
        if (TextUtils.isEmpty(this.o) == false) goto L8;
        return false;
    }

    private final void Ec(Context r6, AttributeSet r7) {
        e r8 = new e(r6);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, -2);
        r0.gravity = 16;
        r8.setLayoutParams(r0);
        r8.setTypeface(Typeface.defaultFromStyle(1));
        float r1 = u;
        float r3 = v;
        r8.setPadding((int) r1, (int) r3, (int) r1, (int) r3);
        r8.setRadius(t);
        this.m = r8;
        addView(r8);
        YYSvgaImageView r9 = new YYSvgaImageView(r6);
        this.k = r9;
        Nc(this, r9, null, 2, null);
        SVGAImageView r10 = this.k;
        if (r10 != null) goto L5;
        Intrinsics.x("ivSvga");
        r10 = null;
    L5:
        r10.setVisibility(8);
        View r11 = this.k;
        if (r11 != null) goto L8;
        Intrinsics.x("ivSvga");
        r11 = null;
    L8:
        addView(r11);
        RecycleImageView r12 = new RecycleImageView(r6);
        this.l = r12;
        Nc(this, null, r12, 1, null);
        RecycleImageView r13 = this.l;
        if (r13 != null) goto L11;
        Intrinsics.x("ivView");
        r13 = null;
    L11:
        r13.setVisibility(8);
        View r14 = this.l;
        if (r14 != null) goto L14;
        Intrinsics.x("ivView");
        r14 = null;
    L14:
        addView(r14);
        setLayerType(2, null);
    }

    private final void Fc(com.opensource.svgaplayer.z r7) {
        String r0 = Bc(this.p, "");
        this.p = r0;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        SVGAImageView r3 = null;
        if (r2 == false) goto L14;
        com.yy.appbase.recommend.bean.p r4 = this.a;
        if (r4 == null) goto L17;
        String r5 = r4.g();
    L18:
        if (r5 != null) goto L20;
    L21:
        r1 = true;
    L22:
        if (r1 == false) goto L31;
        SVGAImageView r6 = this.k;
        if (r6 != null) goto L26;
        Intrinsics.x("ivSvga");
        r6 = null;
    L26:
        r6.setVideoItem(r7);
        SVGAImageView r8 = this.k;
        if (r8 != null) goto L29;
        Intrinsics.x("ivSvga");
    L30:
        r3.A();
        return;
    L29:
        r3 = r8;
        goto L30
    L31:
        com.yy.base.imageloader.g.H(getContext(), r5, new b(this, r7));
        return;
    L20:
        if (r5.length() != 0) goto L22;
    L17:
        r5 = null;
        goto L18
    L14:
        GlobalNationManager r9 = GlobalNationManager.a;
        String r10 = this.p;
        Intrinsics.e(r10);
        com.yy.appbase.nation.a r11 = GlobalNationManager.h(r9, r10, null, 2, null);
        if (r11 == null) goto L17;
        r5 = r11.b();
        goto L18
    L5:
        if (r0.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    private final void Jc() {
        this.b = State.EXPANDED;
        boolean r2 = true;
        if (Cc() == false) goto L7;
        ValueAnimator r0 = this.g;
        if (r0 == null) goto L7;
        r0.setFloatValues(new float[]{0.0f, this.c});
    L7:
        ValueAnimator r1 = this.h;
        if (r1 == null) goto L10;
        r1.setIntValues(new int[]{0, 255});
    L10:
        ValueAnimator r3 = this.i;
        if (r3 == null) goto L13;
        r3.setObjectValues(new Object[]{Integer.valueOf(this.d), Integer.valueOf(this.f)});
    L13:
        AnimatorSet r4 = this.j;
        if (r4 == null) goto L16;
        r4.start();
    L16:
        e r5 = this.m;
        RecycleImageView r6 = null;
        SVGAImageView r7 = null;
        r7 = null;
        if (r5 != null) goto L19;
        Intrinsics.x("tvText");
        r5 = null;
    L19:
        r5.f();
        if (TextUtils.isEmpty(this.n) == true) goto L47;
        com.yy.appbase.recommend.bean.p r8 = this.a;
        if (r8 != null) goto L24;
    L26:
        r2 = false;
    L28:
        if (r2 == false) goto L37;
        SVGAImageView r9 = this.k;
        if (r9 != null) goto L32;
        Intrinsics.x("ivSvga");
        r9 = null;
    L32:
        r9.setVisibility(8);
        SVGAImageView r10 = this.k;
        if (r10 != null) goto L35;
        Intrinsics.x("ivSvga");
    L36:
        String r11 = this.n;
        com.yy.framework.core.ui.svga.a r12 = new c(this);
    L45:
        com.yy.framework.core.ui.svga.i.l(r7, r11, r12);
        return;
    L35:
        r7 = r10;
        goto L36
    L37:
        SVGAImageView r13 = this.k;
        if (r13 != null) goto L40;
        Intrinsics.x("ivSvga");
        r13 = null;
    L40:
        r13.setVisibility(0);
        SVGAImageView r14 = this.k;
        if (r14 != null) goto L43;
        Intrinsics.x("ivSvga");
    L44:
        r11 = this.n;
        r12 = new d(this);
        goto L45
    L43:
        r7 = r14;
        goto L44
    L24:
        if (r8.r() != true) goto L26;
    L47:
        if (TextUtils.isEmpty(this.o) == true) goto L58;
        RecycleImageView r15 = this.l;
        if (r15 != null) goto L51;
        Intrinsics.x("ivView");
        r15 = null;
    L51:
        r15.setVisibility(0);
        RecycleImageView r16 = this.l;
        if (r16 != null) goto L54;
        Intrinsics.x("ivView");
    L55:
        com.yy.base.imageloader.g.Q(r6, this.o);
        return;
    L54:
        r6 = r16;
        goto L55
    }

    private final void Mc(SVGAImageView r2, RecycleImageView r3) {
        if (r2 != null) goto L5;
        View r4 = r3;
    L5:
        if (r4 == null) goto L9;
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(-2, -2);
        r5.gravity = 8388627;
        r4.setLayoutParams(r5);
    L9:
        if ((r4 instanceof SVGAImageView) == false) goto L11;
        SVGAImageView r6 = (SVGAImageView) r4;
        r6.setLoops(1);
        r6.setFillMode(SVGAImageView.FillMode.Forward);
        r6.setClearsAfterStop(false);
    L11:
        if (r4 == null) goto L15;
        r4.setRotationY(getContext().getResources().getInteger(R.integer.locale_rotate_icon));
        return;
    }

    static /* synthetic */ void Nc(AnimatedTabItemView r1, SVGAImageView r2, RecycleImageView r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = null;
    L8:
        r1.Mc(r2, r3);
    }

    public static /* synthetic */ void gc(AnimatedTabItemView r0, ValueAnimator r1) {
        xc(r0, r1);
    }

    private final SVGADynamicEntity getSvgaDynamicEntity() {
        return (SVGADynamicEntity) this.q.getValue();
    }

    public static /* synthetic */ void hc(AnimatedTabItemView r0, ValueAnimator r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void jc(AnimatedTabItemView r0, ValueAnimator r1) {
        wc(r0, r1);
    }

    public static final /* synthetic */ SVGAImageView lc(AnimatedTabItemView r0) {
        return r0.k;
    }

    public static final /* synthetic */ SVGADynamicEntity mc(AnimatedTabItemView r0) {
        return r0.getSvgaDynamicEntity();
    }

    public static final /* synthetic */ void pc(AnimatedTabItemView r0, com.opensource.svgaplayer.z r1) {
        r0.Fc(r1);
    }

    private final void qc(float r4) {
        SVGAImageView r0 = this.k;
        RecycleImageView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("ivSvga");
        r0 = null;
    L5:
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
        int r5 = (int) r4;
        r2.width = r5;
        r2.height = r5;
        r0.setLayoutParams(r2);
        RecycleImageView r3 = this.l;
        if (r3 != null) goto L8;
        Intrinsics.x("ivView");
    L9:
        ViewGroup.LayoutParams r6 = r1.getLayoutParams();
        r6.width = r5;
        r6.height = r5;
        r1.setLayoutParams(r6);
        return;
    L8:
        r1 = r3;
        goto L9
    }

    private final void uc() {
        ValueAnimator r1 = com.yy.base.ani.h.ofInt(new int[]{0, 255});
        r1.setDuration(300);
        r1.setInterpolator(new DecelerateInterpolator());
        r1.addUpdateListener(new com.yy.hiyo.bbs.bussiness.discovery.b(this));
        this.h = r1;
        e r4 = this.m;
        e r5 = null;
        if (r4 != null) goto L5;
        Intrinsics.x("tvText");
        r4 = null;
    L5:
        com.yy.base.ani.a.c(r1, r4, "AnimatedTabItemView_tvText_backgground");
        ValueAnimator r2 = com.yy.base.ani.h.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(this.d), Integer.valueOf(this.f)});
        if (r2 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r2.setDuration(300);
        r2.setInterpolator(new DecelerateInterpolator());
        r2.addUpdateListener(new com.yy.hiyo.bbs.bussiness.discovery.c(this));
    L8:
        this.i = r2;
        e r7 = this.m;
        if (r7 != null) goto L11;
        Intrinsics.x("tvText");
        r7 = null;
    L11:
        com.yy.base.ani.a.c(r2, r7, "AnimatedTabItemView_tvText_color");
        if (Cc() == false) goto L20;
        ValueAnimator r3 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 0.0f});
        if (r3 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r3.setDuration(300);
        r3.setInterpolator(new DecelerateInterpolator());
        r3.addUpdateListener(new com.yy.hiyo.bbs.bussiness.discovery.d(this));
    L16:
        this.g = r3;
        e r6 = this.m;
        if (r6 != null) goto L19;
        Intrinsics.x("tvText");
        r6 = null;
    L19:
        com.yy.base.ani.a.c(r3, r6, "AnimatedTabItemView_tvText_padding");
        AnimatorSet r8 = com.yy.base.ani.f.a();
        r8.playTogether(new Animator[]{this.g, this.i, this.h});
    L21:
        this.j = r8;
        AnimatorSet r0 = this.j;
        e r9 = this.m;
        if (r9 != null) goto L24;
        Intrinsics.x("tvText");
    L25:
        com.yy.base.ani.a.c(r0, r5, "AnimatedTabItemView_tvText");
        return;
    L24:
        r5 = r9;
        goto L25
    L20:
        r8 = com.yy.base.ani.f.a();
        r8.playTogether(new Animator[]{this.i, this.h});
        goto L21
    }

    private static final void wc(AnimatedTabItemView r2, ValueAnimator r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "animation");
        e r4 = r2.m;
        LayerDrawable r0 = null;
        if (r4 != null) goto L5;
        Intrinsics.x("tvText");
        r4 = null;
    L5:
        Drawable r5 = r4.getBackground();
        if ((r5 instanceof LayerDrawable) == false) goto L8;
        r0 = (LayerDrawable) r5;
    L8:
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.getNumberOfLayers() <= 1) goto L14;
        Drawable r6 = r0.getDrawable(1);
        Object r7 = r3.getAnimatedValue();
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Int");
        r6.setAlpha(((Integer) r7).intValue());
        return;
    }

    private static final void xc(AnimatedTabItemView r2, ValueAnimator r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "animation");
        e r0 = r2.m;
        if (r0 != null) goto L5;
        Intrinsics.x("tvText");
        r0 = null;
    L5:
        Object r4 = r3.getAnimatedValue();
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Int");
        r0.setTextColor(((Integer) r4).intValue());
        r2.postInvalidate();
    }

    public final void Ic() {
        if (this.b != State.EXPANDED) goto L5;
        return;
    L5:
        Jc();
    }

    public final void Kc() {
        State r0 = this.b;
        State r1 = State.COLLAPSED;
        if (r0 != r1) goto L5;
        return;
    L5:
        this.b = r1;
        if (Cc() == false) goto L10;
        ValueAnimator r2 = this.g;
        if (r2 == null) goto L10;
        r2.setFloatValues(new float[]{this.c, 0.0f});
    L10:
        ValueAnimator r3 = this.h;
        if (r3 == null) goto L13;
        r3.setIntValues(new int[]{255, 0});
    L13:
        ValueAnimator r4 = this.i;
        if (r4 == null) goto L16;
        r4.setObjectValues(new Object[]{Integer.valueOf(this.f), Integer.valueOf(this.d)});
    L16:
        AnimatorSet r5 = this.j;
        if (r5 == null) goto L19;
        r5.start();
    L19:
        e r6 = this.m;
        SVGAImageView r7 = null;
        if (r6 != null) goto L22;
        Intrinsics.x("tvText");
        r6 = null;
    L22:
        r6.b();
        if (this.n == null) goto L30;
        SVGAImageView r8 = this.k;
        if (r8 != null) goto L27;
        Intrinsics.x("ivSvga");
    L28:
        r7.I();
        return;
    L27:
        r7 = r8;
        goto L28
    }

    public final boolean getDefaultGlobalNation() {
        return this.r;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setDefaultGlobalNation(boolean r1) {
        this.r = r1;
    }

    public final void setItemConfig(@NotNull com.yy.hiyo.bbs.bussiness.discovery.a r7) {
        Intrinsics.checkNotNullParameter(r7, "config");
        e r0 = this.m;
        String r2 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("tvText");
        r0 = null;
    L6:
        if (r7.d() != 0) goto L8;
        int r3 = R.string.discover_tab_new_all;
    L9:
        r0.setText(x0.k(r3));
        e r1 = this.m;
        if (r1 != null) goto L12;
        Intrinsics.x("tvText");
        r1 = null;
    L12:
        r1.setTextSize(1, r7.h());
        e r4 = this.m;
        if (r4 != null) goto L15;
        Intrinsics.x("tvText");
        r4 = null;
    L15:
        r4.setTextColor(this.d);
        String r5 = "#FFB717";
        if (r7.d() != 0) goto L18;
        String r6 = "#FFB717";
    L20:
        if (r7.d() == 0) goto L23;
        r5 = "#5347FF";
    L23:
        e r8 = this.m;
        if (r8 != null) goto L27;
        Intrinsics.x("tvText");
        r8 = null;
    L27:
        if (r8.e(r6, r5) == false) goto L35;
        e r9 = this.m;
        if (r9 != null) goto L31;
        Intrinsics.x("tvText");
        r9 = null;
    L31:
        r9.setRound(t);
        e r10 = this.m;
        if (r10 != null) goto L34;
        Intrinsics.x("tvText");
        r10 = null;
    L34:
        Context r11 = getContext();
        int r12 = R.drawable.bg_discover_new_tab_default;
    L39:
        r10.setBackground(ContextCompat.getDrawable(r11, r12));
        e r13 = this.m;
        if (r13 != null) goto L42;
        Intrinsics.x("tvText");
        r13 = null;
    L42:
        Drawable r14 = r13.getBackground();
        if ((r14 instanceof LayerDrawable) == false) goto L45;
        LayerDrawable r15 = (LayerDrawable) r14;
    L46:
        if (r15 != null) goto L48;
    L50:
        this.c = r7.g();
        com.yy.hiyo.dyres.inner.d r16 = r7.f();
        if (r16 == null) goto L53;
        r2 = r16.f();
    L53:
        this.n = r2;
        uc();
        requestLayout();
        return;
    L48:
        if (r15.getNumberOfLayers() <= 1) goto L50;
        r15.getDrawable(1).setAlpha(0);
        goto L50
    L45:
        r15 = null;
        goto L46
    L35:
        r10 = this.m;
        if (r10 != null) goto L38;
        Intrinsics.x("tvText");
        r10 = null;
    L38:
        r11 = getContext();
        r12 = r7.c();
        goto L39
    L18:
        r6 = "#2ABCFF";
        goto L20
    L8:
        r3 = R.string.discover_tab_new_nearby;
        goto L9
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        e r0 = this.m;
        if (r0 != null) goto L5;
        Intrinsics.x("tvText");
        r0 = null;
    L5:
        r0.setText(r2);
        requestLayout();
    }
}
