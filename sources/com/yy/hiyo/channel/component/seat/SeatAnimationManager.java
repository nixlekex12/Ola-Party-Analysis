package com.yy.hiyo.channel.component.seat;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import com.bumptech.glide.load.DataSource;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.unifyconfig.config.opt.ani.AniOptConfigItem;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.cp.base.bean.cpmicprivilege.CpMicHeadSvga;
import com.yy.hiyo.wallet.base.expiration.bean.ChangeFaceGiftItemInfo;
import com.yy.hiyo.wallet.base.expiration.bean.ChangeFaceUserData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SeatAnimationManager {

    @NotNull
    public static final a B = null;

    @NotNull
    private final kotlin.j A;

    @NotNull
    private final View a;

    @NotNull
    private final Set<Integer> b;

    @NotNull
    private final Set<Integer> c;

    @Nullable
    private List<? extends View> d;

    @Nullable
    private List<? extends View> e;

    @Nullable
    private AnimatorSet f;

    @Nullable
    private AnimatorSet g;

    @Nullable
    private AnimatorSet h;

    @Nullable
    private AnimatorSet i;

    @Nullable
    private SVGADynamicEntity j;

    @Nullable
    private YYSvgaImageView k;

    @Nullable
    private YYSvgaImageView l;

    @Nullable
    private YYSvgaImageView m;

    @Nullable
    private YYSvgaImageView n;

    @NotNull
    private String o;

    @NotNull
    private String p;

    @NotNull
    private String q;

    @Nullable
    private Bitmap r;
    private boolean s;
    private boolean t;

    @Nullable
    private ObjectAnimator u;

    @NotNull
    private final com.yy.base.event.kvo.helper.a v;
    private long w;
    private int x;
    private long y;

    @NotNull
    private AniOptConfigItem z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.appbase.callback.f {
        final /* synthetic */ SeatAnimationManager a;
        final /* synthetic */ String b;

        b(SeatAnimationManager r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            SeatAnimationManager.o(this.a, this.b);
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.appbase.callback.f {
        final /* synthetic */ SeatAnimationManager a;

        c(SeatAnimationManager r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            List r4 = SeatAnimationManager.f(this.a);
            if (r4 == null) goto L8;
            Iterator r5 = r4.iterator();
        L6:
            if (r5.hasNext() == false) goto L10;
            ((View) r5.next()).setAlpha(1.0f);
            goto L6
        L10:
            return;
        }
    }

    public static final class d implements com.yy.base.imageloader.g.d {
        final /* synthetic */ SeatAnimationManager a;
        final /* synthetic */ String b;
        final /* synthetic */ SVGADynamicEntity c;

        d(SeatAnimationManager r1, String r2, SVGADynamicEntity r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            SeatAnimationManager.m(this.a, "");
            com.yy.base.logger.m.l("SeatAnimationManager", "loadImage onLoadFailed url :" + this.b, new Object[0]);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r3) {
            Intrinsics.checkNotNullParameter(r3, "bitmap");
            this.c.n(r3, "touxiang2");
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

    public static final class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ SeatAnimationManager a;

        e(SeatAnimationManager r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            SeatAnimationManager.p(this.a);
            com.yy.base.logger.m.d("SeatAnimationManager", "playChangeFaceSvgaAnimation,svga load failed:" + r3, new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r1) {
            YYSvgaImageView r2 = SeatAnimationManager.d(this.a);
            if (r2 == null) goto L5;
            com.yy.weight.extensions.k.Y(r2);
        L5:
            YYSvgaImageView r3 = SeatAnimationManager.d(this.a);
            if (r3 == null) goto L9;
            r3.A();
            return;
        }
    }

    public static final class f implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ SeatAnimationManager a;
        final /* synthetic */ CpMicHeadSvga b;

        f(SeatAnimationManager r1, CpMicHeadSvga r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
            SeatAnimationManager.q(this.a);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r4) {
            if (SeatAnimationManager.e(this.a) == null) goto L7;
            if (r4 == null) goto L8;
            SeatAnimationManager r0 = this.a;
            YYSvgaImageView r1 = SeatAnimationManager.e(r0);
            Intrinsics.e(r1);
            Context r2 = r1.getContext();
            Intrinsics.checkNotNullExpressionValue(r2, "cpSvgaView!!.context");
            SeatAnimationManager.n(r0, r2, r4, this.b.getCpHeadUrl());
            return;
        L8:
            return;
        }
    }

    @SourceDebugExtension
    public static final class g implements Animator.AnimatorListener {
        final /* synthetic */ SeatAnimationManager a;

        g(SeatAnimationManager r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            onAnimationEnd(r2);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            List r5 = SeatAnimationManager.f(this.a);
            if (r5 == null) goto L8;
            Iterator r6 = r5.iterator();
        L6:
            if (r6.hasNext() == false) goto L8;
            ((View) r6.next()).setLayerType(0, null);
        L8:
            List r7 = SeatAnimationManager.i(this.a);
            if (r7 == null) goto L14;
            Iterator r8 = r7.iterator();
        L12:
            if (r8.hasNext() == false) goto L17;
            ((View) r8.next()).setLayerType(0, null);
            goto L12
        L17:
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }
    }

    @SourceDebugExtension
    public static final class h implements Animator.AnimatorListener {
        final /* synthetic */ SeatAnimationManager a;

        h(SeatAnimationManager r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            onAnimationEnd(r2);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            List r5 = SeatAnimationManager.f(this.a);
            if (r5 == null) goto L8;
            Iterator r6 = r5.iterator();
        L6:
            if (r6.hasNext() == false) goto L8;
            ((View) r6.next()).setLayerType(0, null);
        L8:
            List r7 = SeatAnimationManager.i(this.a);
            if (r7 == null) goto L14;
            Iterator r8 = r7.iterator();
        L12:
            if (r8.hasNext() == false) goto L17;
            ((View) r8.next()).setLayerType(0, null);
            goto L12
        L17:
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }
    }

    public static final class i implements com.opensource.svgaplayer.e {
        final /* synthetic */ SeatAnimationManager a;
        final /* synthetic */ View b;

        i(SeatAnimationManager r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            SeatAnimationManager.k(this.a, this.b);
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public static final class j implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ SeatAnimationManager a;
        final /* synthetic */ View b;

        j(SeatAnimationManager r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            com.yy.base.logger.m.d("SeatAnimationManager", "playCutAnimation,svga load failed:" + r3, new Object[0]);
            SeatAnimationManager.k(this.a, this.b);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r5) {
            if (SeatAnimationManager.b(this.a) == null) goto L5;
        L11:
            YYSvgaImageView r0 = SeatAnimationManager.j(this.a);
            if (r0 == null) goto L14;
            com.yy.weight.extensions.k.Y(r0);
        L14:
            com.yy.weight.extensions.k.J(this.b);
            SVGADynamicEntity r1 = new SVGADynamicEntity();
            Bitmap r2 = SeatAnimationManager.b(this.a);
            Intrinsics.e(r2);
            if (r2.isRecycled() == true) goto L17;
            Bitmap r3 = SeatAnimationManager.b(this.a);
            Intrinsics.e(r3);
            r1.n(r3, "headimage");
        L17:
            YYSvgaImageView r4 = SeatAnimationManager.j(this.a);
            if (r4 == null) goto L20;
            r4.x(r5, r1);
        L20:
            YYSvgaImageView r6 = SeatAnimationManager.j(this.a);
            if (r6 == null) goto L24;
            r6.setLoops(1);
        L24:
            YYSvgaImageView r7 = SeatAnimationManager.j(this.a);
            if (r7 == null) goto L29;
            r7.A();
            return;
        L29:
            return;
        L5:
            if (this.b.getWidth() > 0) goto L7;
            return;
        L7:
            if (this.b.getHeight() <= 0) goto L28;
            SeatAnimationManager.l(this.a, com.yy.base.memoryrecycle.b.a(this.b.getWidth(), this.b.getHeight(), Bitmap.Config.ARGB_8888));
            Bitmap r8 = SeatAnimationManager.b(this.a);
            Intrinsics.e(r8);
            Canvas r9 = new Canvas(r8);
            this.b.draw(r9);
            goto L11
        }
    }

    public static final class k extends com.yy.appbase.callback.g {
        final /* synthetic */ Ref$BooleanRef a;
        final /* synthetic */ SeatAnimationManager b;

        k(Ref$BooleanRef r1, SeatAnimationManager r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void b(int r3, double r4) {
            super.b(r3, r4);
            if (r4 <= 0.8d) goto L8;
            Ref$BooleanRef r5 = this.a;
            if (r5.element == true) goto L9;
            r5.element = true;
            SeatAnimationManager.g(this.b).start();
            return;
        L9:
            return;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            super.onFinished();
            YYSvgaImageView r0 = SeatAnimationManager.h(this.b);
            if (r0 == null) goto L5;
            com.yy.weight.extensions.k.E(r0);
        L5:
            Ref$BooleanRef r1 = this.a;
            if (r1.element == true) goto L9;
            r1.element = true;
            SeatAnimationManager.g(this.b).start();
            return;
        }
    }

    public static final class l implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ SeatAnimationManager a;
        final /* synthetic */ String b;

        l(SeatAnimationManager r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            com.yy.base.logger.m.l("SeatAnimationManager", "onFailed load url: " + this.b, new Object[0]);
            SeatAnimationManager.g(this.a).start();
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            YYSvgaImageView r3 = SeatAnimationManager.h(this.a);
            if (r3 == null) goto L5;
            com.yy.weight.extensions.k.Y(r3);
        L5:
            YYSvgaImageView r4 = SeatAnimationManager.h(this.a);
            if (r4 == null) goto L9;
            r4.setAlpha(1.0f);
        L9:
            YYSvgaImageView r5 = SeatAnimationManager.h(this.a);
            if (r5 == null) goto L13;
            r5.A();
            return;
        }
    }

    static {
        B = new a(null);
    }

    public SeatAnimationManager(@NotNull View r2, @NotNull Set<Integer> r3, @NotNull Set<Integer> r4) {
        Intrinsics.checkNotNullParameter(r2, "animView");
        Intrinsics.checkNotNullParameter(r3, "firstHalfField");
        Intrinsics.checkNotNullParameter(r4, "secondHalfFiled");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.o = "";
        this.p = "";
        this.q = "";
        this.v = new com.yy.base.event.kvo.helper.a(this);
        AniOptConfigItem r5 = com.yy.appbase.unifyconfig.config.opt.ani.a.b("animator");
        if (r5 != null) goto L5;
        r5 = new AniOptConfigItem();
    L5:
        this.z = r5;
        if (this.d != null) goto L9;
        this.d = w(r3);
    L9:
        if (this.e != null) goto L11;
        this.e = w(r4);
    L11:
        this.A = kotlin.k.b(new SeatAnimationManager$bitmapRecycleTask$2(this));
    }

    private final float A(float r3) {
        int r4 = w0.d(r3) + 1;
        return Random.Default.nextInt(-r4, r4);
    }

    private final ObjectAnimator B(View r5) {
        ObjectAnimator r6 = com.yy.base.ani.g.d(r5, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 0.2f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 0.2f, 1.0f})});
        Intrinsics.checkNotNullExpressionValue(r6, "ofPropertyValuesHolder(giftIv, scaleX, scaleY)");
        return r6;
    }

    private final void C(Context r2, String r3, SVGADynamicEntity r4) {
        this.p = r3;
        com.yy.base.imageloader.g.H(r2, r3, new d(this, r3, r4));
    }

    private final void E(String r11) {
        StringBuilder r0 = new StringBuilder();
        r0.append("playChangeFaceSvgaAnimation, isAnimating=");
        YYSvgaImageView r1 = this.m;
        if (r1 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r1.m());
    L6:
        r0.append(r2);
        r0.append(",svgaUrl=");
        r0.append(r11);
        com.yy.base.logger.m.l("SeatAnimationManager", r0.toString(), new Object[0]);
        if (TextUtils.isEmpty(r11) == true) goto L23;
        YYSvgaImageView r3 = this.m;
        if (r3 == null) goto L15;
        Intrinsics.e(r3);
        if (r3.m() == false) goto L15;
        if (Intrinsics.c(r11, this.o) == false) goto L15;
        return;
    L15:
        if (y() != null) goto L17;
        return;
    L17:
        if (this.m != null) goto L20;
        this.m = (YYSvgaImageView) this.a.findViewById(R.id.svga_change_face);
    L20:
        if (this.m == null) goto L26;
        com.yy.appbase.resource.file.e r4 = new com.yy.appbase.resource.file.e(r11, "", null, -1, null, 16, null);
        this.o = r11;
        ResPersistUtils.l(this.m, ResPersistUtils.Dir.GIFT_SVGA, r4, new e(this));
        return;
    L26:
        return;
    L23:
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void F() {
        CpMicHeadSvga r0 = ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).KC(this.w, this.x);
        String r1 = r0.getEffectSvgaUrl();
        if (r0.isExpire() == false) goto L5;
    L22:
        R();
        return;
    L5:
        if (TextUtils.isEmpty(r1) == true) goto L22;
        YYSvgaImageView r2 = this.n;
        if (r2 == null) goto L14;
        Intrinsics.e(r2);
        if (r2.m() == false) goto L14;
        if (Intrinsics.c(r1, this.q) == false) goto L14;
        return;
    L14:
        if (y() != null) goto L16;
        return;
    L16:
        if (this.n != null) goto L18;
        this.n = (YYSvgaImageView) this.a.findViewById(R.id.svga_cp_effect);
    L18:
        YYSvgaImageView r3 = this.n;
        if (r3 == null) goto L26;
        this.q = r1;
        com.yy.framework.core.ui.svga.i.l(r3, r1, new f(this, r0));
        return;
    }

    private final void G() {
        AnimatorSet r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L12;
        AnimatorSet r2 = this.f;
        if (r2 == null) goto L12;
        r2.cancel();
    L12:
        List<? extends View> r3 = this.d;
        if (r3 != null) goto L15;
    L17:
        boolean r4 = false;
    L18:
        if (r4 == false) goto L27;
        List<? extends View> r5 = this.e;
        if (r5 != null) goto L22;
    L24:
        boolean r6 = false;
    L25:
        if (r6 == false) goto L27;
        return;
    L22:
        if (r5.isEmpty() != true) goto L24;
        r6 = true;
    L27:
        String r7 = View.TRANSLATION_X.getName();
        Intrinsics.checkNotNullExpressionValue(r7, "TRANSLATION_X.name");
        PropertyValuesHolder r8 = z(r7, 2.5f, 5);
        String r9 = View.TRANSLATION_Y.getName();
        Intrinsics.checkNotNullExpressionValue(r9, "TRANSLATION_Y.name");
        PropertyValuesHolder r10 = z(r9, 2.5f, 5);
        String r11 = View.TRANSLATION_X.getName();
        Intrinsics.checkNotNullExpressionValue(r11, "TRANSLATION_X.name");
        PropertyValuesHolder r12 = z(r11, 1.5f, 5);
        String r13 = View.TRANSLATION_Y.getName();
        Intrinsics.checkNotNullExpressionValue(r13, "TRANSLATION_Y.name");
        PropertyValuesHolder r14 = z(r13, 1.5f, 5);
        ArrayList r15 = new ArrayList();
        List<? extends View> r16 = this.d;
        Integer r17 = null;
        if (r16 == null) goto L36;
        Iterator<T> r18 = r16.iterator();
    L31:
        if (r18.hasNext() == false) goto L36;
        View r19 = (View) r18.next();
        if (this.z.useHardwareLayerOpt == false) goto L35;
        r19.setLayerType(2, null);
    L35:
        ObjectAnimator r110 = com.yy.base.ani.g.d(r19, new PropertyValuesHolder[]{r8, r10});
        Intrinsics.checkNotNullExpressionValue(r110, "ofPropertyValuesHolder(it, pvh1, pvh2)");
        r15.add(r110);
    L36:
        List<? extends View> r20 = this.e;
        if (r20 == null) goto L46;
        Iterator<T> r21 = r20.iterator();
    L40:
        if (r21.hasNext() == false) goto L46;
        View r22 = (View) r21.next();
        if (this.z.useHardwareLayerOpt == false) goto L44;
        r22.setLayerType(2, null);
    L44:
        ObjectAnimator r23 = com.yy.base.ani.g.d(r22, new PropertyValuesHolder[]{r12, r14});
        Intrinsics.checkNotNullExpressionValue(r23, "ofPropertyValuesHolder(it, pvh3, pvh4)");
        r15.add(r23);
    L46:
        if (this.f != null) goto L57;
        this.f = com.yy.base.ani.f.a();
        List<? extends View> r24 = this.e;
        if (r24 == null) goto L50;
        r17 = Integer.valueOf(r24.size());
    L50:
        Intrinsics.e(r17);
        if (r17.intValue() <= 0) goto L57;
        List<? extends View> r25 = this.e;
        Intrinsics.e(r25);
        if (r25.get(0) == null) goto L57;
        List<? extends View> r26 = this.e;
        Intrinsics.e(r26);
        View r27 = r26.get(0);
        Intrinsics.e(r27);
        if ((r27.getParent() instanceof View) == false) goto L57;
        AnimatorSet r28 = this.f;
        List<? extends View> r29 = this.e;
        Intrinsics.e(r29);
        View r30 = r29.get(0);
        Intrinsics.e(r30);
        Object r31 = r30.getParent();
        Intrinsics.f(r31, "null cannot be cast to non-null type android.view.View");
        com.yy.base.ani.a.c(r28, (View) r31, "");
    L57:
        AnimatorSet r32 = this.f;
        if (r32 == null) goto L60;
        r32.playTogether(r15);
    L60:
        AnimatorSet r33 = this.f;
        if (r33 == null) goto L65;
        r33.setDuration(450);
    L65:
        if (this.z.useHardwareLayerOpt == false) goto L69;
        AnimatorSet r34 = this.f;
        if (r34 == null) goto L69;
        r34.addListener(new g(this));
    L69:
        AnimatorSet r35 = this.f;
        if (r35 == null) goto L79;
        r35.start();
        return;
    L79:
        return;
    L15:
        if (r3.isEmpty() != true) goto L17;
        r4 = true;
        goto L18
    L5:
        if (r0.isRunning() != true) goto L7;
        r1 = true;
        goto L8
    }

    private final void H(String r6) {
        if (this.l != null) goto L5;
        this.l = (YYSvgaImageView) this.a.findViewById(R.id.svga_seat);
    L5:
        List<? extends View> r0 = this.d;
        boolean r1 = true;
        if (r0 != null) goto L8;
    L10:
        r1 = false;
    L11:
        if (r1 == false) goto L13;
        return;
    L13:
        if (this.l == null) goto L20;
        long r2 = this.y;
        long r3 = this.w;
        if (r2 == r3) goto L21;
        this.y = r3;
        u(r6).start();
        return;
    L21:
        return;
    L20:
        return;
    L8:
        if (r0.isEmpty() != true) goto L10;
        goto L10
    }

    private final void I() {
        AnimatorSet r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L12;
        AnimatorSet r2 = this.g;
        if (r2 == null) goto L12;
        r2.cancel();
    L12:
        List<? extends View> r3 = this.d;
        if (r3 != null) goto L15;
    L17:
        boolean r4 = false;
    L18:
        if (r4 == false) goto L27;
        List<? extends View> r5 = this.e;
        if (r5 != null) goto L22;
    L24:
        boolean r6 = false;
    L25:
        if (r6 == false) goto L27;
        return;
    L22:
        if (r5.isEmpty() != true) goto L24;
        r6 = true;
    L27:
        String r7 = View.TRANSLATION_X.getName();
        Intrinsics.checkNotNullExpressionValue(r7, "TRANSLATION_X.name");
        PropertyValuesHolder r8 = z(r7, 2.5f, 1);
        String r9 = View.TRANSLATION_Y.getName();
        Intrinsics.checkNotNullExpressionValue(r9, "TRANSLATION_Y.name");
        PropertyValuesHolder r10 = z(r9, 2.5f, 1);
        String r11 = View.TRANSLATION_X.getName();
        Intrinsics.checkNotNullExpressionValue(r11, "TRANSLATION_X.name");
        PropertyValuesHolder r12 = z(r11, 1.5f, 1);
        String r13 = View.TRANSLATION_Y.getName();
        Intrinsics.checkNotNullExpressionValue(r13, "TRANSLATION_Y.name");
        PropertyValuesHolder r14 = z(r13, 1.5f, 1);
        ArrayList r15 = new ArrayList();
        List<? extends View> r16 = this.d;
        Integer r17 = null;
        if (r16 == null) goto L36;
        Iterator<T> r18 = r16.iterator();
    L31:
        if (r18.hasNext() == false) goto L36;
        View r19 = (View) r18.next();
        if (this.z.useHardwareLayerOpt == false) goto L35;
        r19.setLayerType(2, null);
    L35:
        ObjectAnimator r110 = com.yy.base.ani.g.d(r19, new PropertyValuesHolder[]{r8, r10});
        Intrinsics.checkNotNullExpressionValue(r110, "ofPropertyValuesHolder(it, pvh1, pvh2)");
        r15.add(r110);
    L36:
        List<? extends View> r20 = this.e;
        if (r20 == null) goto L46;
        Iterator<T> r21 = r20.iterator();
    L40:
        if (r21.hasNext() == false) goto L46;
        View r22 = (View) r21.next();
        if (this.z.useHardwareLayerOpt == false) goto L44;
        r22.setLayerType(2, null);
    L44:
        ObjectAnimator r23 = com.yy.base.ani.g.d(r22, new PropertyValuesHolder[]{r12, r14});
        Intrinsics.checkNotNullExpressionValue(r23, "ofPropertyValuesHolder(it, pvh3, pvh4)");
        r15.add(r23);
    L46:
        if (this.g != null) goto L57;
        this.g = com.yy.base.ani.f.a();
        List<? extends View> r24 = this.e;
        if (r24 == null) goto L50;
        r17 = Integer.valueOf(r24.size());
    L50:
        Intrinsics.e(r17);
        if (r17.intValue() <= 0) goto L57;
        List<? extends View> r25 = this.e;
        Intrinsics.e(r25);
        if (r25.get(0) == null) goto L57;
        List<? extends View> r26 = this.e;
        Intrinsics.e(r26);
        View r27 = r26.get(0);
        Intrinsics.e(r27);
        if ((r27.getParent() instanceof View) == false) goto L57;
        AnimatorSet r28 = this.f;
        List<? extends View> r29 = this.e;
        Intrinsics.e(r29);
        View r30 = r29.get(0);
        Intrinsics.e(r30);
        Object r31 = r30.getParent();
        Intrinsics.f(r31, "null cannot be cast to non-null type android.view.View");
        com.yy.base.ani.a.c(r28, (View) r31, "");
    L57:
        AnimatorSet r32 = this.g;
        if (r32 == null) goto L60;
        r32.playTogether(r15);
    L60:
        AnimatorSet r33 = this.g;
        if (r33 == null) goto L65;
        r33.setDuration(250);
    L65:
        if (this.z.useHardwareLayerOpt == false) goto L69;
        AnimatorSet r34 = this.g;
        if (r34 == null) goto L69;
        r34.addListener(new h(this));
    L69:
        AnimatorSet r35 = this.g;
        if (r35 == null) goto L79;
        r35.start();
        return;
    L79:
        return;
    L15:
        if (r3.isEmpty() != true) goto L17;
        r4 = true;
        goto L18
    L5:
        if (r0.isRunning() != true) goto L7;
        r1 = true;
        goto L8
    }

    private final void J(String r12) {
        StringBuilder r0 = new StringBuilder();
        r0.append("playSvgaAnimation, isAnimating=");
        YYSvgaImageView r1 = this.k;
        if (r1 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r1.m());
    L6:
        r0.append(r2);
        r0.append(",svgaUrl=");
        r0.append(r12);
        com.yy.base.logger.m.l("SeatAnimationManager", r0.toString(), new Object[0]);
        this.s = false;
        u.Z(v());
        if (TextUtils.isEmpty(r12) == true) goto L24;
        YYSvgaImageView r3 = this.k;
        if (r3 == null) goto L12;
        Intrinsics.e(r3);
        if (r3.m() == false) goto L12;
        return;
    L12:
        View r4 = y();
        if (r4 != null) goto L15;
        return;
    L15:
        if (this.k != null) goto L21;
        YYSvgaImageView r5 = (YYSvgaImageView) this.a.findViewById(R.id.svga_header);
        this.k = r5;
        if (r5 == null) goto L21;
        r5.setCallback(new i(this, r4));
    L21:
        if (this.k == null) goto L27;
        com.yy.appbase.resource.file.e r6 = new com.yy.appbase.resource.file.e(r12, "", null, -1, null, 16, null);
        ResPersistUtils.l(this.k, ResPersistUtils.Dir.GIFT_SVGA, r6, new j(this, r4));
        return;
    L27:
        return;
    L24:
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void K(View r4) {
        this.s = true;
        u.X(v(), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        YYSvgaImageView r0 = this.k;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.E(r0);
    L5:
        com.yy.weight.extensions.k.Y(r4);
    }

    private final void L(Context r2, z r3, String r4) {
        SVGADynamicEntity r0 = new SVGADynamicEntity();
        this.j = r0;
        Intrinsics.e(r0);
        C(r2, r4, r0);
        SVGADynamicEntity r5 = this.j;
        Intrinsics.e(r5);
        com.opensource.svgaplayer.h r6 = new com.opensource.svgaplayer.h(r3, r5);
        YYSvgaImageView r7 = this.n;
        if (r7 == null) goto L5;
        r7.setImageDrawable(r6);
    L5:
        YYSvgaImageView r8 = this.n;
        if (r8 == null) goto L8;
        r8.A();
    L8:
        YYSvgaImageView r9 = this.n;
        if (r9 == null) goto L12;
        com.yy.weight.extensions.k.Y(r9);
        return;
    }

    private static final void O(Ref$BooleanRef r4, View r5, int r6, ValueAnimator r7) {
        Intrinsics.checkNotNullParameter(r4, "$replacePic");
        Intrinsics.checkNotNullParameter(r5, "$view");
        Intrinsics.checkNotNullParameter(r7, "animation");
        float r8 = r7.getAnimatedFraction();
        if (r4.element == true) goto L5;
        return;
    L5:
        if (r8 <= 0.5d) goto L9;
        r4.element = false;
        r5.setBackgroundResource(r6);
        return;
    }

    private final void P(String r4) {
        if (this.l != null) goto L6;
        x().start();
        return;
    L6:
        Ref$BooleanRef r0 = new Ref$BooleanRef();
        YYSvgaImageView r1 = this.l;
        if (r1 == null) goto L10;
        r1.setCallback(new k(r0, this));
    L10:
        com.yy.framework.core.ui.svga.i.l(this.l, r4, new l(this, r4));
    }

    private final void Q() {
        YYSvgaImageView r0 = this.m;
        if (r0 == null) goto L5;
        r0.I();
    L5:
        YYSvgaImageView r1 = this.m;
        if (r1 == null) goto L8;
        com.yy.weight.extensions.k.E(r1);
    L8:
        this.o = "";
    }

    private final void R() {
        YYSvgaImageView r0 = this.n;
        if (r0 == null) goto L5;
        r0.I();
    L5:
        YYSvgaImageView r1 = this.n;
        if (r1 == null) goto L8;
        com.yy.weight.extensions.k.E(r1);
    L8:
        this.q = "";
        this.p = "";
        this.j = null;
    }

    public static /* synthetic */ void a(Ref$BooleanRef r0, View r1, int r2, ValueAnimator r3) {
        O(r0, r1, r2, r3);
    }

    public static final /* synthetic */ Bitmap b(SeatAnimationManager r0) {
        return r0.r;
    }

    public static final /* synthetic */ boolean c(SeatAnimationManager r0) {
        return r0.s;
    }

    public static final /* synthetic */ YYSvgaImageView d(SeatAnimationManager r0) {
        return r0.m;
    }

    public static final /* synthetic */ YYSvgaImageView e(SeatAnimationManager r0) {
        return r0.n;
    }

    public static final /* synthetic */ List f(SeatAnimationManager r0) {
        return r0.d;
    }

    public static final /* synthetic */ AnimatorSet g(SeatAnimationManager r0) {
        return r0.x();
    }

    public static final /* synthetic */ YYSvgaImageView h(SeatAnimationManager r0) {
        return r0.l;
    }

    public static final /* synthetic */ List i(SeatAnimationManager r0) {
        return r0.e;
    }

    public static final /* synthetic */ YYSvgaImageView j(SeatAnimationManager r0) {
        return r0.k;
    }

    public static final /* synthetic */ void k(SeatAnimationManager r0, View r1) {
        r0.K(r1);
    }

    public static final /* synthetic */ void l(SeatAnimationManager r0, Bitmap r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void m(SeatAnimationManager r0, String r1) {
        r0.p = r1;
    }

    public static final /* synthetic */ void n(SeatAnimationManager r0, Context r1, z r2, String r3) {
        r0.L(r1, r2, r3);
    }

    public static final /* synthetic */ void o(SeatAnimationManager r0, String r1) {
        r0.P(r1);
    }

    public static final /* synthetic */ void p(SeatAnimationManager r0) {
        r0.Q();
    }

    public static final /* synthetic */ void q(SeatAnimationManager r0) {
        r0.R();
    }

    private final void t() {
        AnimatorSet r0 = this.i;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        AnimatorSet r1 = this.h;
        if (r1 == null) goto L9;
        r1.cancel();
        return;
    }

    private final AnimatorSet u(String r7) {
        AnimatorSet r0 = this.i;
        if (r0 != null) goto L19;
        AnimatorSet r1 = com.yy.base.ani.f.a();
        this.i = r1;
        List<? extends View> r2 = this.d;
        if (r2 == null) goto L7;
        View r3 = r2.get(0);
    L8:
        Intrinsics.e(r3);
        com.yy.base.ani.a.c(r1, r3, "seatSvgaView");
        ArrayList r4 = new ArrayList();
        List<? extends View> r5 = this.d;
        if (r5 == null) goto L14;
        Iterator<T> r6 = r5.iterator();
    L12:
        if (r6.hasNext() == false) goto L14;
        ObjectAnimator r8 = com.yy.base.ani.g.d((View) r6.next(), new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f})});
        Intrinsics.checkNotNullExpressionValue(r8, "ofPropertyValuesHolder(childView, values)");
        r8.setDuration(500);
        r4.add(r8);
    L14:
        AnimatorSet r9 = this.i;
        Intrinsics.e(r9);
        r9.addListener(new b(this, r7));
        AnimatorSet r10 = this.i;
        if (r10 == null) goto L17;
        r10.playTogether(r4);
    L17:
        AnimatorSet r11 = this.i;
        Intrinsics.e(r11);
        return r11;
    L7:
        r3 = null;
        goto L8
    L19:
        Intrinsics.e(r0);
        return r0;
    }

    @KvoMethodAnnotation(name = "kvo_cp_avatar_url", sourceClass = CpMicHeadSvga.class, thread = 1)
    private final void updateCpAvatar(com.yy.base.event.kvo.b r3) {
        String r4 = (String) r3.o();
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        if (Intrinsics.c(this.p, r4) == true) goto L15;
        YYSvgaImageView r0 = this.n;
        if (r0 != null) goto L9;
        return;
    L9:
        if (this.j == null) goto L17;
        Intrinsics.e(r0);
        if (r0.m() == false) goto L18;
        YYSvgaImageView r1 = this.n;
        Intrinsics.e(r1);
        Context r2 = r1.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "cpSvgaView!!.context");
        Intrinsics.e(r4);
        SVGADynamicEntity r5 = this.j;
        Intrinsics.e(r5);
        C(r2, r4, r5);
        return;
    L18:
        return;
    L17:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_cp_effect_url", sourceClass = CpMicHeadSvga.class, thread = 1)
    private final void updateCpExpiration(com.yy.base.event.kvo.b r1) {
        F();
    }

    @KvoMethodAnnotation(name = "key_gift_using", sourceClass = ChangeFaceUserData.class, thread = 1)
    private final void updateExpiration(com.yy.base.event.kvo.b r6) {
        ChangeFaceGiftItemInfo r7 = (ChangeFaceGiftItemInfo) r6.o();
        if (r7 != null) goto L7;
        Q();
        return;
    L7:
        if (r7.getExpiration() > 0) goto L9;
    L11:
        Q();
        return;
    L9:
        if (CommonExtensionsKt.k(r7.getGiftInfo().getFaceChangeSvga()) == false) goto L11;
        String r8 = r7.getGiftInfo().getFaceChangeSvga();
        Intrinsics.checkNotNullExpressionValue(r8, "info.giftInfo.faceChangeSvga");
        E(r8);
    }

    private final Runnable v() {
        return (Runnable) this.A.getValue();
    }

    private final List<View> w(Set<Integer> r4) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        int r1 = ((Number) r5.next()).intValue();
        View r2 = this.a.findViewById(r1);
        if (r2 == null) goto L4;
        r0.add(r2);
        goto L4
    L8:
        return r0;
    }

    private final AnimatorSet x() {
        AnimatorSet r0 = this.h;
        if (r0 != null) goto L22;
        AnimatorSet r1 = com.yy.base.ani.f.a();
        this.h = r1;
        List<? extends View> r2 = this.d;
        if (r2 == null) goto L7;
        View r3 = r2.get(0);
    L8:
        Intrinsics.e(r3);
        com.yy.base.ani.a.c(r1, r3, "seatSvgaView");
        AnimatorSet r4 = this.h;
        if (r4 == null) goto L11;
        r4.addListener(new c(this));
    L11:
        ArrayList r5 = new ArrayList();
        PropertyValuesHolder r6 = PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{0.3f, 1.2f, 0.9f, 1.05f, 1.0f});
        PropertyValuesHolder r7 = PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{0.3f, 1.2f, 0.9f, 1.05f, 1.0f});
        PropertyValuesHolder r8 = PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.0f, 1.0f});
        List<? extends View> r9 = this.d;
        if (r9 == null) goto L17;
        Iterator<T> r10 = r9.iterator();
    L15:
        if (r10.hasNext() == false) goto L17;
        View r11 = (View) r10.next();
        ObjectAnimator r12 = com.yy.base.ani.g.d(r11, new PropertyValuesHolder[]{r6, r7});
        Intrinsics.checkNotNullExpressionValue(r12, "ofPropertyValuesHolder(it, scaleX, scaleY)");
        ObjectAnimator r13 = com.yy.base.ani.g.d(r11, new PropertyValuesHolder[]{r8});
        Intrinsics.checkNotNullExpressionValue(r13, "ofPropertyValuesHolder(it, alpha)");
        r12.setDuration(1000);
        r13.setDuration(500);
        r5.add(r12);
        r5.add(r13);
    L17:
        AnimatorSet r14 = this.h;
        if (r14 == null) goto L20;
        r14.playTogether(r5);
    L20:
        AnimatorSet r15 = this.h;
        Intrinsics.e(r15);
        return r15;
    L7:
        r3 = null;
        goto L8
    L22:
        Intrinsics.e(r0);
        return r0;
    }

    private final View y() {
        List<? extends View> r0 = this.d;
        if (r0 == null) goto L10;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L15;
        View r2 = (View) r1.next();
        if ((r2 instanceof HeadFrameImageView) == false) goto L6;
        return r2;
    L15:
        return null;
    L10:
        return null;
    }

    private final PropertyValuesHolder z(String r5, float r6, int r7) {
        ArrayList r0 = new ArrayList();
        Float r1 = Float.valueOf(0.0f);
        r0.add(r1);
        if (r7 < 0) goto L8;
        int r2 = 0;
    L5:
        r0.add(Float.valueOf(A(r6)));
        if (r2 == r7) goto L8;
        r2 = r2 + 1;
    L8:
        r0.add(r1);
        float[] r8 = kotlin.collections.r.R0(r0);
        PropertyValuesHolder r9 = PropertyValuesHolder.ofFloat(r5, Arrays.copyOf(r8, r8.length));
        Intrinsics.checkNotNullExpressionValue(r9, "ofFloat(property, *list.toFloatArray())");
        return r9;
    }

    public final void D(int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "svgaUrl");
        com.yy.base.logger.m.l("SeatAnimationManager", "playAnimation,animationType=" + r5 + ",svgaUrl=" + r6, new Object[0]);
        if (TextUtils.isEmpty(r6) == true) goto L9;
        if (r5 != 1000) goto L7;
        H(r6);
        return;
    L7:
        J(r6);
        return;
    L9:
        if (this.t == false) goto L13;
        com.yy.base.logger.m.l("SeatAnimationManager", "playAnimation, isInterceptAnim", new Object[0]);
        return;
    L13:
        if (r5 != 1) goto L15;
        G();
        return;
    L15:
        if (r5 != 2) goto L23;
        I();
        return;
    }

    public final void M(boolean r1) {
        this.t = r1;
    }

    public final void N(@NotNull final View r4, final int r5) {
        Intrinsics.checkNotNullParameter(r4, "view");
        this.u = B(r4);
        final Ref$BooleanRef r0 = new Ref$BooleanRef();
        r0.element = true;
        ObjectAnimator r1 = this.u;
        if (r1 == null) goto L5;
        r1.addUpdateListener(new com.yy.hiyo.channel.component.seat.e(r0, r4, r5));
    L5:
        ObjectAnimator r6 = this.u;
        if (r6 == null) goto L9;
        r6.setDuration(380);
    L9:
        ObjectAnimator r7 = this.u;
        if (r7 == null) goto L13;
        r7.start();
        return;
    }

    public final void r(long r6, int r8) {
        if (r6 != this.w) goto L5;
        return;
    L5:
        this.w = r6;
        this.x = r8;
        if (this.y == r6) goto L9;
        this.y = 0;
    L9:
        if (r6 > 0) goto L12;
        this.v.a();
        Q();
        R();
        return;
    L12:
        this.v.a();
        this.v.d(((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).KC(r6, r8));
        ChangeFaceUserData r7 = ((com.yy.hiyo.wallet.base.expiration.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.expiration.a.class)).bM(r6);
        this.v.d(r7);
    }

    public final void s() {
        t();
        AnimatorSet r0 = this.f;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.f = null;
        this.h = null;
        this.i = null;
        AnimatorSet r1 = this.g;
        if (r1 == null) goto L8;
        r1.cancel();
    L8:
        this.g = null;
        Bitmap r2 = this.r;
        if (r2 == null) goto L11;
        r2.recycle();
    L11:
        this.r = null;
        YYSvgaImageView r3 = this.l;
        if (r3 == null) goto L14;
        r3.I();
    L14:
        this.v.a();
        Q();
        R();
        u.Z(v());
    }
}
