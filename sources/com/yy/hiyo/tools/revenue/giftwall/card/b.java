package com.yy.hiyo.tools.revenue.giftwall.card;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.DataSource;
import com.hiyo.hgimage.HgImageLoader;
import com.hiyo.hgimage.api.ImageData;
import com.inmobi.commons.core.configs.CrashConfig;
import com.opensource.svgaplayer.z;
import com.yy.base.imageloader.k;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.tools.revenue.databinding.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.giftwall.CardSvgaNotify;
import net.ihago.money.api.giftwall.Gift;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b extends YYConstraintLayout {

    @NotNull
    public static final c o = null;
    private final int d;
    private final int f;

    @NotNull
    private final Function0<Unit> g;

    @NotNull
    private final m h;
    private final int i;
    private final int j;

    @NotNull
    private final ValueAnimator k;

    @Nullable
    private Bitmap l;
    private boolean m;
    private boolean n;

    public static final class a extends com.yy.appbase.callback.f {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            if (b.u3(this.a) == false) goto L5;
            return;
        L5:
            b.y3(this.a, true);
            b.s3(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.giftwall.card.b$b, reason: collision with other inner class name */
    public static final class C2372b extends com.yy.appbase.callback.g {
        final /* synthetic */ b a;

        C2372b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            if (b.u3(this.a) == false) goto L5;
            return;
        L5:
            Bitmap r0 = b.t3(this.a);
            if (r0 == null) goto L8;
            b.v3(this.a).d.setImageBitmap(r0);
        L8:
            this.a.getMLightUpEndCallback().invoke();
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
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r1) {
            if (b.u3(this.a) == false) goto L5;
            return;
        L5:
            b.s3(this.a);
        }
    }

    public static final class e implements com.yy.base.imageloader.g.d {
        final /* synthetic */ b a;
        final /* synthetic */ Gift b;
        final /* synthetic */ int c;

        e(b r1, Gift r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void a(Bitmap r0, b r1) {
            c(r0, r1);
        }

        public static /* synthetic */ void b(b r0, Bitmap r1) {
            d(r0, r1);
        }

        private static final void c(Bitmap r2, final b r3) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            final Bitmap r4 = com.yy.base.utils.e.h(r2, 0.0f, true);
            if (r4 != null) goto L5;
            return;
        L5:
            if (b.u3(r3) == true) goto L10;
            u.U(new com.yy.hiyo.tools.revenue.giftwall.card.d(r3, r4));
            return;
        }

        private static final void d(b r1, Bitmap r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$grayBm");
            b.v3(r1).d.setImageBitmap(r2);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            if (b.u3(this.a) == false) goto L5;
            return;
        L5:
            RecycleImageView r4 = b.v3(this.a).d;
            String r0 = this.b.static_icon;
            int r1 = this.c;
            com.yy.base.imageloader.g.C(r4, r0, r1, r1);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable final Bitmap r3) {
            if (b.u3(this.a) == false) goto L5;
            return;
        L5:
            b.w3(this.a, r3);
            final b r0 = this.a;
            u.q(new com.yy.hiyo.tools.revenue.giftwall.card.c(r3, r0));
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

    static {
        o = new c(null);
    }

    public b(@NotNull Context r4, int r5, int r6, @NotNull Function0<Unit> r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r7, "mLightUpEndCallback");
        super(r4);
        this.d = r5;
        this.f = r6;
        this.g = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        m r10 = m.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Gif…ItemViewBinding::inflate)");
        this.h = r10;
        int r11 = this.f;
        this.i = r11 * 76;
        this.j = r11 * 100;
        ValueAnimator r12 = com.yy.base.ani.h.ofInt(new int[]{0, 1});
        Intrinsics.checkNotNullExpressionValue(r12, "ofInt(0, 1)");
        this.k = r12;
        com.yy.base.ani.a.c(r12, this, "");
        r12.addListener(new a(this));
        r10.f.setCallback(new C2372b(this));
        r10.f.setLoops(1);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r13 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r10 = m.b(r13, this);
        goto L7
    }

    private static final void D3(b r2, int r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r4, "it");
        if (r2.m == false) goto L5;
        return;
    L5:
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");
        int r6 = ((Integer) r5).intValue();
        if (r6 >= r3) goto L8;
        return;
    L8:
        float r7 = r6 - r3;
        if (r7 >= 100.0f) goto L11;
        float r8 = (r7 * 1.1f) / 100;
    L12:
        r2.setScaleY(r8);
        r2.setScaleX(1.0f);
        return;
    L11:
        r8 = 1.1f - (((r7 - 100) * 0.1f) / 160);
        goto L12
    }

    public static /* synthetic */ void r3(b r0, int r1, ValueAnimator r2) {
        D3(r0, r1, r2);
    }

    public static final /* synthetic */ void s3(b r0) {
        r0.z3();
    }

    public static final /* synthetic */ Bitmap t3(b r0) {
        return r0.l;
    }

    public static final /* synthetic */ boolean u3(b r0) {
        return r0.m;
    }

    public static final /* synthetic */ m v3(b r0) {
        return r0.h;
    }

    public static final /* synthetic */ void w3(b r0, Bitmap r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void y3(b r0, boolean r1) {
        r0.n = r1;
    }

    private final void z3() {
        if (this.n == false) goto L6;
        this.h.f.A();
        return;
    }

    public final void B3(@NotNull CardSvgaNotify r3, @NotNull Gift r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r3, "cardInfo");
        Intrinsics.checkNotNullParameter(r4, "gift");
        Intrinsics.checkNotNullParameter(r5, "litupGiftFrame");
        Intrinsics.checkNotNullParameter(r6, "noLitupGiftFrame");
        Boolean r0 = r4.is_litup;
        Intrinsics.checkNotNullExpressionValue(r0, "gift.is_litup");
        if (r0.booleanValue() == false) goto L5;
        RecycleImageView r7 = this.h.c;
        Intrinsics.checkNotNullExpressionValue(r7, "vb.ivBg");
        int r1 = this.i;
        int r2 = this.j;
        ImageData.Builder<Drawable> r8 = HgImageLoader.t(r7).l(r5);
    L6:
        r8.y(r1, r2).m();
        String r9 = r3.gift_svga;
        Intrinsics.checkNotNullExpressionValue(r9, "cardInfo.gift_svga");
        if (r9.length() <= 0) goto L9;
        boolean r10 = true;
    L10:
        if (r10 == true) goto L12;
    L14:
        int r11 = this.f * 60;
        ViewGroup.LayoutParams r12 = this.h.d.getLayoutParams();
        Intrinsics.f(r12, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r13 = (ConstraintLayout.LayoutParams) r12;
        ((ViewGroup.MarginLayoutParams) r13).width = r11;
        ((ViewGroup.MarginLayoutParams) r13).height = r11;
        ((ViewGroup.MarginLayoutParams) r13).topMargin = this.f * 10;
        com.yy.base.imageloader.g.I(getContext(), r4.static_icon, new e(this, r4, r11), r11, r11);
        int r14 = this.f * 18;
        ViewGroup.LayoutParams r15 = this.h.b.getLayoutParams();
        Intrinsics.f(r15, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r16 = (ConstraintLayout.LayoutParams) r15;
        ((ViewGroup.MarginLayoutParams) r16).width = r14;
        ((ViewGroup.MarginLayoutParams) r16).height = r14;
        ((ViewGroup.MarginLayoutParams) r16).bottomMargin = this.f * 5;
        com.yy.base.imageloader.g.C(this.h.b, r4.avatar, r14, r14);
        this.h.g.setText(r4.nick);
        return;
    L12:
        if (Intrinsics.c(r3.litup_gift.props_id, r4.props_id) == false) goto L14;
        com.yy.framework.core.ui.svga.i.l(this.h.f, r3.gift_svga, new d(this));
        goto L14
    L9:
        r10 = false;
        goto L10
    L5:
        RecycleImageView r17 = this.h.c;
        Intrinsics.checkNotNullExpressionValue(r17, "vb.ivBg");
        r1 = this.i;
        r2 = this.j;
        r8 = HgImageLoader.t(r17).l(r6);
        goto L6
    }

    public final void C3() {
        final int r0 = (this.d * CrashConfig.DEFAULT_MAX_NO_OF_LINES) + 500;
        int r1 = r0 + 260;
        this.k.setIntValues(new int[]{0, r1});
        this.k.setDuration(r1).addUpdateListener(new com.yy.hiyo.tools.revenue.giftwall.card.a(this, r0));
        this.k.start();
    }

    public final int getIndex() {
        return this.d;
    }

    @NotNull
    public final Function0<Unit> getMLightUpEndCallback() {
        return this.g;
    }

    public final int getMUnitLength() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.m = true;
        this.n = false;
        this.h.f.setCallback(null);
        Bitmap r0 = this.l;
        if (r0 == null) goto L5;
        r0.recycle();
    L5:
        this.l = null;
        this.k.cancel();
    }
}
