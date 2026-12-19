package com.yy.hiyo.tools.revenue.giftmenu.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.ani.h;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.weight.bubble.BubbleStyle;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ClickableViewAccessibility"})
public final class GiftMenuItemView extends YYConstraintLayout {

    @NotNull
    public static final a q = null;

    @NotNull
    private final com.yy.hiyo.tools.revenue.giftmenu.callback.a d;

    @NotNull
    private final BubbleStyle.ArrowDirection f;
    private final AnimatorSet g;

    @NotNull
    private YYTextView h;

    @NotNull
    private RecycleImageView i;

    @NotNull
    private RecycleImageView j;

    @NotNull
    private RecycleImageView k;

    @Nullable
    private PackageGiftInfo l;

    @NotNull
    private final j m;

    @Nullable
    private ValueAnimator n;
    private boolean o;

    @NotNull
    private final ValueAnimator.AnimatorUpdateListener p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        q = new a(null);
    }

    public GiftMenuItemView(@NotNull Context r2, @NotNull com.yy.hiyo.tools.revenue.giftmenu.callback.a r3, @NotNull BubbleStyle.ArrowDirection r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "arrow");
        super(r2);
        this.d = r3;
        this.f = r4;
        this.g = com.yy.base.ani.f.a();
        this.m = k.b(new GiftMenuItemView$kvoBinder$2(this));
        View.inflate(getContext(), R.layout.gift_menu_item, this);
        setLayoutParams(new ViewGroup.LayoutParams(com.yy.appbase.f.h, -1));
        View r5 = findViewById(R.id.tvCount);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.tvCount)");
        this.h = (YYTextView) r5;
        View r6 = findViewById(R.id.bgGift);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.bgGift)");
        this.k = (RecycleImageView) r6;
        View r7 = findViewById(R.id.ivDiamond);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.ivDiamond)");
        this.i = (RecycleImageView) r7;
        View r8 = findViewById(R.id.ivGift);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.ivGift)");
        this.j = (RecycleImageView) r8;
        setOnTouchListener(new f(this));
        this.p = new g(this);
    }

    private final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return (com.yy.base.event.kvo.helper.a) this.m.getValue();
    }

    public static /* synthetic */ boolean r3(GiftMenuItemView r0, View r1, MotionEvent r2) {
        return t3(r0, r1, r2);
    }

    public static /* synthetic */ void s3(GiftMenuItemView r0, ValueAnimator r1) {
        v3(r0, r1);
    }

    private static final boolean t3(final GiftMenuItemView r2, View r3, MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        int r5 = r4.getAction();
        if (r5 == 0) goto L9;
        if (r5 != 1) goto L6;
    L8:
        com.yy.weight.extensions.k.w(r2, new GiftMenuItemView$1$1(r2));
    L19:
        return true;
    L6:
        if (r5 == 3) goto L8;
    L9:
        r2.y3();
        r2.w3();
        ValueAnimator r6 = h.ofFloat(new float[]{1.0f, 1.5f, 1.5f, 1.5f, 1.5f, 1.0f});
        r2.n = r6;
        com.yy.base.ani.a.c(r6, r2, "");
        ValueAnimator r7 = r2.n;
        if (r7 == null) goto L12;
        r7.addUpdateListener(r2.p);
    L12:
        ValueAnimator r8 = r2.n;
        if (r8 == null) goto L16;
        r8.setDuration(300);
    L16:
        ValueAnimator r9 = r2.n;
        if (r9 == null) goto L19;
        r9.start();
        goto L19
    }

    public static final /* synthetic */ PackageGiftInfo u3(GiftMenuItemView r0) {
        return r0.l;
    }

    private static final void v3(GiftMenuItemView r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "animation");
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Float");
        float r6 = ((Float) r5).floatValue();
        r3.k.setAlpha(Math.abs(1 - r6) * 2);
        r3.j.setScaleX(r6);
        r3.j.setScaleY(r6);
        r3.k.setScaleX(r6);
        r3.k.setScaleY(r6);
    }

    private final void w3() {
        ValueAnimator r0 = this.n;
        if (r0 == null) goto L5;
        r0.end();
    L5:
        ValueAnimator r1 = this.n;
        if (r1 == null) goto L8;
        r1.removeAllListeners();
    L8:
        this.g.end();
        this.g.removeAllListeners();
    }

    private final void y3() {
        if (this.o == false) goto L5;
        return;
    L5:
        RecycleImageView r0 = this.k;
        r0.setPivotY(r0.getMeasuredHeight());
        RecycleImageView r1 = this.j;
        r1.setPivotY(r1.getMeasuredHeight());
        this.o = true;
    }

    @NotNull
    public final BubbleStyle.ArrowDirection getArrow() {
        return this.f;
    }

    @NotNull
    public final com.yy.hiyo.tools.revenue.giftmenu.callback.a getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getKvoBinder().a();
        w3();
    }

    @KvoMethodAnnotation(name = "kvo_package_gift_count", sourceClass = PackageGiftInfo.class, thread = 1)
    public final void onGiftCountChanged(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        Integer r7 = (Integer) r6.o();
        if (r7 != null) goto L5;
        int r8 = 0;
    L6:
        m.l("GiftMenuItemView", "onGiftCountChanged count " + r8, new Object[0]);
        if (r8 <= 0) goto L9;
        this.i.setVisibility(8);
        this.h.setText(String.valueOf(r8));
        return;
    L9:
        PackageGiftInfo r9 = this.l;
        if (r9 == null) goto L12;
        GiftItemInfo r10 = r9.getGiftItemInfo();
    L13:
        long r1 = com.yy.hiyo.wallet.base.revenue.gift.c.o(r10);
        if (r1 <= 0) goto L20;
        this.i.setVisibility(0);
        PackageGiftInfo r11 = this.l;
        if (r11 != null) goto L18;
        return;
    L18:
        if (r11.getGiftItemInfo() == null) goto L24;
        this.h.setText(String.valueOf(r1));
        return;
    L24:
        return;
    L20:
        this.d.Wb();
        return;
    L12:
        r10 = null;
        goto L13
    L5:
        r8 = r7.intValue();
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_package_gift_info", sourceClass = PackageGiftInfo.class, thread = 1)
    public final void onGiftIconChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        PackageGiftInfo r4 = this.l;
        if (r4 == null) goto L8;
        GiftItemInfo r5 = r4.getGiftItemInfo();
        if (r5 == null) goto L9;
        com.yy.base.imageloader.g.Q(this.j, r5.getStaticIcon() + x1.s(75));
        return;
    L9:
        return;
    }

    public final void setData(@NotNull PackageGiftInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        this.l = r2;
        getKvoBinder().a();
        getKvoBinder().d(r2);
    }

    public final void z3() {
        y3();
        w3();
        ObjectAnimator r0 = ObjectAnimator.ofPropertyValuesHolder(this.j, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 1.5f, 1.5f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 1.5f, 1.5f})});
        Intrinsics.checkNotNullExpressionValue(r0, "ofPropertyValuesHolder(\n…1.5f, 1.5f)\n            )");
        r0.setDuration(640);
        ObjectAnimator r3 = ObjectAnimator.ofPropertyValuesHolder(this.j, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.5f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.5f, 1.0f})});
        Intrinsics.checkNotNullExpressionValue(r3, "ofPropertyValuesHolder(\n…, 1.5f, 1f)\n            )");
        r3.setDuration(160);
        AnimatorSet r12 = com.yy.base.ani.f.a();
        r12.play(r0).before(r3);
        ObjectAnimator r1 = ObjectAnimator.ofPropertyValuesHolder(this.k, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.0f, 1.0f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 1.5f, 1.5f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 1.5f, 1.5f})});
        Intrinsics.checkNotNullExpressionValue(r1, "ofPropertyValuesHolder(\n…1.5f, 1.5f)\n            )");
        r1.setDuration(640);
        ObjectAnimator r2 = ObjectAnimator.ofPropertyValuesHolder(this.k, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f}), PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.5f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.5f, 1.0f})});
        Intrinsics.checkNotNullExpressionValue(r2, "ofPropertyValuesHolder(\n…, 1.5f, 1f)\n            )");
        r2.setDuration(160);
        AnimatorSet r4 = com.yy.base.ani.f.a();
        r4.play(r1).before(r2);
        ObjectAnimator r5 = ObjectAnimator.ofPropertyValuesHolder(this.j, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ROTATION, new float[]{-13.0f, 0.0f, 13.0f})});
        Intrinsics.checkNotNullExpressionValue(r5, "ofPropertyValuesHolder(\n…f, 0f, 13f)\n            )");
        r5.setDuration(160);
        ObjectAnimator r6 = ObjectAnimator.ofPropertyValuesHolder(this.j, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ROTATION, new float[]{0.0f, -13.0f})});
        Intrinsics.checkNotNullExpressionValue(r6, "ofPropertyValuesHolder(\n…, 0f, -13f)\n            )");
        r6.setDuration(40);
        ObjectAnimator r7 = ObjectAnimator.ofPropertyValuesHolder(this.j, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ROTATION, new float[]{13.0f, 0.0f})});
        Intrinsics.checkNotNullExpressionValue(r7, "ofPropertyValuesHolder(\n…N, 13f, 0f)\n            )");
        r7.setDuration(120);
        AnimatorSet r8 = com.yy.base.ani.f.a();
        r8.setStartDelay(480);
        r8.play(r5).after(r7).before(r6);
        AnimatorSet r9 = com.yy.base.ani.f.a();
        r9.play(r12).with(r4).with(r8);
        r9.setStartDelay(400);
        AnimatorSet r10 = com.yy.base.ani.f.a();
        r10.play(r12).with(r4).with(r8);
        r10.setStartDelay(400);
        AnimatorSet r11 = com.yy.base.ani.f.a();
        r11.play(r12).with(r4).with(r8);
        r11.setStartDelay(400);
        com.yy.base.ani.a.c(this.g, this, "");
        this.g.play(r9).before(r10).after(r11);
        this.g.start();
    }
}
