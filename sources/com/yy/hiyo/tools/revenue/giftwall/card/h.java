package com.yy.hiyo.tools.revenue.giftwall.card;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.DataSource;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.opensource.svgaplayer.z;
import com.yy.base.imageloader.k;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.tools.revenue.databinding.n;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.giftwall.CardInfo;
import net.ihago.money.api.giftwall.CardSvgaNotify;
import net.ihago.money.api.giftwall.Gift;
import net.ihago.money.api.giftwall.GiftWallNotify;
import net.ihago.money.api.giftwall.ResourceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class h extends YYFrameLayout {

    @NotNull
    public static final c j = null;

    @NotNull
    private final com.yy.base.callback.a<Boolean> a;

    @NotNull
    private final n b;
    private final int c;

    @NotNull
    private final ValueAnimator d;
    private boolean f;
    private boolean g;
    private boolean h;

    @Nullable
    private Bitmap i;

    public static final class a extends com.yy.appbase.callback.f {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            if (h.pc(this.a) == false) goto L6;
            return;
        L6:
            if (h.qc(this.a) == false) goto L10;
            int r0 = 0;
            h.Ac(this.a, false);
            int r5 = h.uc(this.a).d.getChildCount();
        L8:
            if (r0 >= r5) goto L13;
            View r1 = h.uc(this.a).d.getChildAt(r0);
            Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.tools.revenue.giftwall.card.GiftWallCardGiftItemView");
            ((com.yy.hiyo.tools.revenue.giftwall.card.b) r1).C3();
            r0 = r0 + 1;
            goto L8
        L13:
            return;
        L10:
            this.a.getMFinishCallback().onResponse(Boolean.TRUE);
        }
    }

    public static final class b extends com.yy.appbase.callback.g {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            if (h.pc(this.a) == false) goto L5;
            return;
        L5:
            Bitmap r0 = h.mc(this.a);
            if (r0 == null) goto L9;
            h.uc(this.a).b.setImageBitmap(r0);
            return;
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ h a;

        d(h r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r1) {
            h.lc(this.a);
        }
    }

    public static final class e implements com.yy.base.imageloader.g.d {
        final /* synthetic */ h a;
        final /* synthetic */ CardInfo b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        e(h r1, CardInfo r2, int r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void a(h r0, Bitmap r1) {
            d(r0, r1);
        }

        public static /* synthetic */ void b(Bitmap r0, h r1) {
            c(r0, r1);
        }

        private static final void c(Bitmap r2, final h r3) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            final Bitmap r4 = com.yy.base.utils.e.h(r2, 0.0f, true);
            if (r4 != null) goto L5;
            return;
        L5:
            if (h.pc(r3) == true) goto L10;
            u.U(new j(r3, r4));
            return;
        }

        private static final void d(h r1, Bitmap r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$grayBm");
            h.uc(r1).b.setImageBitmap(r2);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r4, "e");
            if (h.pc(this.a) == false) goto L5;
            return;
        L5:
            com.yy.base.imageloader.g.C(h.uc(this.a).b, this.b.card_bg.res_value, this.c, this.d);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable final Bitmap r3) {
            if (h.pc(this.a) == false) goto L5;
            return;
        L5:
            h.wc(this.a, r3);
            final h r0 = this.a;
            u.q(new i(r3, r0));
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

    public static final class f implements Function0<Unit> {
        final /* synthetic */ h a;

        f(h r1) {
            this.a = r1;
        }

        public void a() {
            if (h.pc(this.a) == false) goto L5;
            return;
        L5:
            h.xc(this.a, true);
            h.lc(this.a);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.a;
        }
    }

    static {
        j = new c(null);
    }

    public h(@NotNull Context r7, @NotNull com.yy.base.callback.a<Boolean> r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "mFinishCallback");
        super(r7);
        this.a = r8;
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r10 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L5
        n r11 = n.b(r10, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(this, Gif…rdLayoutBinding::inflate)");
        this.b = r11;
        int r12 = a1.f().j() / 360;
        this.c = r12;
        ValueAnimator r0 = com.yy.base.ani.h.ofInt(new int[]{0, 500});
        Intrinsics.checkNotNullExpressionValue(r0, "ofInt(0, ANIM_DURATION)");
        this.d = r0;
        r11.j.setMaxWidth(r12 * 160);
        ViewGroup.LayoutParams r1 = r11.j.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) r1).setMarginStart(r12 * LocationRequest.PRIORITY_NO_POWER);
        r11.h.setMaxWidth(r12 * 160);
        r11.i.setMaxWidth(r12 * 320);
        ViewGroup.LayoutParams r2 = r11.i.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        int r3 = r12 * 61;
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r2)).topMargin = r3;
        ViewGroup.LayoutParams r4 = r11.d.getLayoutParams();
        Intrinsics.f(r4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r5 = (ConstraintLayout.LayoutParams) r4;
        ((ViewGroup.MarginLayoutParams) r5).bottomMargin = r12 * 10;
        r5.setMarginStart((int) (((double) r12) * 17.5d));
        r5.setMarginEnd((int) (((double) r12) * 17.5d));
        ((ViewGroup.MarginLayoutParams) r5).height = r12 * 100;
        com.yy.base.ani.a.c(r0, this, "");
        r0.addListener(new a(this));
        r11.f.setLoops(1);
        r11.g.setLoops(1);
        r11.f.setCallback(new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r13 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r11 = n.b(r13, this);
        goto L7
    }

    public static final /* synthetic */ void Ac(h r0, boolean r1) {
        r0.f = r1;
    }

    private final void Bc() {
        if (this.h == false) goto L6;
        this.b.f.A();
        return;
    }

    private static final void Cc(h r2, ValueAnimator r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        if (r2.g == false) goto L5;
        return;
    L5:
        Object r4 = r3.getAnimatedValue();
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Int");
        r2.setAlpha(1.0f - (((Integer) r4).intValue() / 500));
    }

    private static final void Ec(h r4, ValueAnimator r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "it");
        if (r4.g == false) goto L5;
        return;
    L5:
        Object r6 = r5.getAnimatedValue();
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Int");
        float r7 = ((Integer) r6).intValue();
        r4.setAlpha(r7 / 500);
        if (r7 >= 200.0f) goto L8;
        float r1 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        float r0 = ((0.1f * r7) / r1) + 0.9f;
        float r8 = ((r7 * 0.3f) / r1) + 0.9f;
    L9:
        r4.setScaleX(r0);
        r4.setScaleY(r8);
        return;
    L8:
        r0 = 1.0f;
        r8 = 1.2f - (((r7 - CrashConfig.DEFAULT_MAX_NO_OF_LINES) * 0.2f) / 300);
        goto L9
    }

    public static /* synthetic */ void gc(h r0) {
        setData$lambda$9(r0);
    }

    public static /* synthetic */ void hc(h r0, ValueAnimator r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ void jc(h r0, ValueAnimator r1) {
        Cc(r0, r1);
    }

    public static final /* synthetic */ void lc(h r0) {
        r0.Bc();
    }

    public static final /* synthetic */ Bitmap mc(h r0) {
        return r0.i;
    }

    public static final /* synthetic */ boolean pc(h r0) {
        return r0.g;
    }

    public static final /* synthetic */ boolean qc(h r0) {
        return r0.f;
    }

    private static final void setData$lambda$9(h r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.g == false) goto L5;
        return;
    L5:
        r1.exit();
    }

    public static final /* synthetic */ n uc(h r0) {
        return r0.b;
    }

    public static final /* synthetic */ void wc(h r0, Bitmap r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void xc(h r0, boolean r1) {
        r0.h = r1;
    }

    public final void exit() {
        this.f = false;
        this.d.setIntValues(new int[]{0, 500});
        this.d.removeAllUpdateListeners();
        this.d.setDuration(500).addUpdateListener(new g(this));
        this.f = false;
        this.d.start();
    }

    @NotNull
    public final com.yy.base.callback.a<Boolean> getMFinishCallback() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g = true;
        this.f = false;
        this.b.f.I();
        this.b.g.I();
        this.d.cancel();
        Bitmap r0 = this.i;
        if (r0 == null) goto L5;
        r0.recycle();
    L5:
        this.i = null;
    }

    public final void setData(@NotNull GiftWallNotify r13) {
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.DATA);
        boolean r0 = true;
        this.f = true;
        int r1 = a1.f().j();
        int r2 = (r1 * CrashConfig.DEFAULT_MAX_NO_OF_LINES) / 360;
        int r3 = (r1 * 210) / 360;
        String r4 = r13.card_svga.card_svga;
        Intrinsics.checkNotNullExpressionValue(r4, "data.card_svga.card_svga");
        int r5 = 0;
        if (r4.length() <= 0) goto L5;
        boolean r6 = true;
    L6:
        if (r6 == false) goto L8;
        ViewGroup.LayoutParams r7 = this.b.f.getLayoutParams();
        Intrinsics.f(r7, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r8 = (FrameLayout.LayoutParams) r7;
        r8.width = r1;
        r8.height = r3;
        YYSvgaImageView r9 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r9, "vb.svgaAnim");
        com.yy.weight.extensions.k.Y(r9);
        com.yy.framework.core.ui.svga.i.l(this.b.f, r13.card_svga.card_svga, new d(this));
    L8:
        CardInfo r10 = r13.card_svga.card_info;
        YYConstraintLayout r11 = this.b.c;
        FrameLayout.LayoutParams r12 = new FrameLayout.LayoutParams(-2, -2);
        r12.gravity = 17;
        r12.width = r1;
        r12.height = r2;
        r11.setLayoutParams(r12);
        Integer r14 = r10.card_bg.res_type;
        int r15 = ResourceType.kResTypePNG.getValue();
        if (r14 != null) goto L12;
    L14:
        int r16 = ResourceType.kResTypeSVGA.getValue();
        if (r14 != null) goto L18;
    L20:
        this.b.j.setText(r10.name);
        String r17 = r10.card_txt;
        Intrinsics.checkNotNullExpressionValue(r17, "cardInfo.card_txt");
        if (r17.length() <= 0) goto L23;
        boolean r18 = true;
    L25:
        if (r18 == false) goto L27;
        this.b.h.setText(r10.card_txt);
        TextView r19 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r19, "vb.tvCardDesc");
        com.yy.weight.extensions.k.Y(r19);
        ViewGroup.LayoutParams r20 = this.b.j.getLayoutParams();
        Intrinsics.f(r20, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r21 = (ConstraintLayout.LayoutParams) r20;
        int r22 = this.c * 20;
    L28:
        ((ViewGroup.MarginLayoutParams) r21).topMargin = r22;
        String r23 = r10.gift_txt;
        Intrinsics.checkNotNullExpressionValue(r23, "cardInfo.gift_txt");
        if (r23.length() > 0) goto L33;
        r0 = false;
    L33:
        if (r0 == false) goto L35;
        this.b.i.setText(r10.gift_txt);
        TextView r24 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r24, "vb.tvGiftDesc");
        com.yy.weight.extensions.k.Y(r24);
        int r25 = this.c * 10;
    L36:
        ViewGroup.LayoutParams r26 = this.b.d.getLayoutParams();
        Intrinsics.f(r26, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r26)).bottomMargin = r25;
        int r27 = this.c;
        int r28 = r27 * 76;
        int r29 = r27 * 100;
        int r30 = (int) (((double) r27) * 2.5d);
        List<Gift> r31 = r10.card_gifts;
        Intrinsics.checkNotNullExpressionValue(r31, "cardInfo.card_gifts");
        Iterator<T> r32 = r31.iterator();
    L38:
        if (r32.hasNext() == false) goto L43;
        Object r33 = r32.next();
        int r34 = r5 + 1;
        if (r5 >= 0) goto L42;
        r.v();
    L42:
        Gift r35 = (Gift) r33;
        Context r36 = getContext();
        Intrinsics.checkNotNullExpressionValue(r36, "context");
        com.yy.hiyo.tools.revenue.giftwall.card.b r37 = new com.yy.hiyo.tools.revenue.giftwall.card.b(r36, r5, this.c, new f(this));
        r37.setScaleY(0.0f);
        YYLinearLayout r38 = this.b.d;
        LinearLayout.LayoutParams r39 = new LinearLayout.LayoutParams(r28, r29);
        r39.setMarginStart(r30);
        r39.setMarginEnd(r30);
        Unit r110 = Unit.a;
        r38.addView(r37, r39);
        CardSvgaNotify r40 = r13.card_svga;
        Intrinsics.checkNotNullExpressionValue(r40, "data.card_svga");
        Intrinsics.checkNotNullExpressionValue(r35, "gift");
        String r41 = r10.litup_gift_frame;
        Intrinsics.checkNotNullExpressionValue(r41, "cardInfo.litup_gift_frame");
        String r111 = r10.nolitup_gift_frame;
        Intrinsics.checkNotNullExpressionValue(r111, "cardInfo.nolitup_gift_frame");
        r37.B3(r40, r35, r41, r111);
        r5 = r34;
        goto L38
    L43:
        this.d.setIntValues(new int[]{0, 500});
        this.d.removeAllUpdateListeners();
        this.d.setDuration(500).addUpdateListener(new com.yy.hiyo.tools.revenue.giftwall.card.e(this));
        this.d.start();
        u.X(new com.yy.hiyo.tools.revenue.giftwall.card.f(this), 10000);
        return;
    L35:
        TextView r42 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r42, "vb.tvGiftDesc");
        com.yy.weight.extensions.k.E(r42);
        r25 = this.c * 20;
        goto L36
    L27:
        TextView r43 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r43, "vb.tvCardDesc");
        com.yy.weight.extensions.k.E(r43);
        ViewGroup.LayoutParams r44 = this.b.j.getLayoutParams();
        Intrinsics.f(r44, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        r21 = (ConstraintLayout.LayoutParams) r44;
        r22 = this.c * 27;
        goto L28
    L23:
        r18 = false;
        goto L25
    L18:
        if (r14.intValue() != r16) goto L20;
        YYSvgaImageView r45 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r45, "vb.svgaBg");
        com.yy.weight.extensions.k.Y(r45);
        ViewGroup.LayoutParams r46 = this.b.g.getLayoutParams();
        Intrinsics.f(r46, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r47 = (ConstraintLayout.LayoutParams) r46;
        ((ViewGroup.MarginLayoutParams) r47).width = r1;
        ((ViewGroup.MarginLayoutParams) r47).height = r2;
        com.yy.framework.core.ui.svga.i.m(this.b.g, r10.card_bg.res_value, true);
        goto L20
    L12:
        if (r14.intValue() != r15) goto L14;
        RecycleImageView r48 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r48, "vb.ivBg");
        com.yy.weight.extensions.k.Y(r48);
        com.yy.base.imageloader.g.I(getContext(), r10.card_bg.res_value, new e(this, r10, r1, r2), r1, r2);
        goto L20
    L5:
        r6 = false;
        goto L6
    }
}
