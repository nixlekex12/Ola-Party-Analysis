package com.yy.hiyo.wallet.prop.im.panel;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.appbase.abtest.newab.d;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.ani.g;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.s0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class ImGiftHolder extends BaseItemBinder.ViewHolder<GiftItemInfo> {

    @NotNull
    private final ImGiftPanelData b;

    @NotNull
    private final com.yy.hiyo.wallet.databinding.c c;

    @Nullable
    private com.yy.base.event.kvo.helper.a d;
    private boolean f;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ ImGiftHolder a;

        a(ImGiftHolder r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            ImGiftHolder.t(this.a).f.I();
            YYSvgaImageView r3 = ImGiftHolder.t(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r3, "vb.giftSvga");
            k.E(r3);
            RecycleImageView r4 = ImGiftHolder.t(this.a).c;
            Intrinsics.checkNotNullExpressionValue(r4, "vb.giftIcon");
            k.Y(r4);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r4) {
            if (r4 != null) goto L5;
        L7:
            ImGiftHolder.t(this.a).f.I();
            YYSvgaImageView r5 = ImGiftHolder.t(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r5, "vb.giftSvga");
            k.E(r5);
            RecycleImageView r6 = ImGiftHolder.t(this.a).c;
            Intrinsics.checkNotNullExpressionValue(r6, "vb.giftIcon");
            k.Y(r6);
            return;
        L5:
            if (ImGiftHolder.u(this.a) == false) goto L7;
            YYSvgaImageView r2 = ImGiftHolder.t(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r2, "vb.giftSvga");
            k.Y(r2);
            ImGiftHolder.t(this.a).f.setImageDrawable(new h(r4));
            ImGiftHolder.t(this.a).f.A();
            RecycleImageView r7 = ImGiftHolder.t(this.a).c;
            Intrinsics.checkNotNullExpressionValue(r7, "vb.giftIcon");
            k.J(r7);
        }
    }

    public ImGiftHolder(@NotNull ViewGroup r7, @NotNull ImGiftPanelData r8, @NotNull com.yy.hiyo.wallet.databinding.c r9) {
        Intrinsics.checkNotNullParameter(r7, "parent");
        Intrinsics.checkNotNullParameter(r8, "giftData");
        Intrinsics.checkNotNullParameter(r9, "vb");
        super(r9.b());
        this.b = r8;
        this.c = r9;
        YYTextView r10 = r9.g;
        Intrinsics.checkNotNullExpressionValue(r10, "vb.price");
        k.H(r10);
        k.k(r9.b(), 0, new AnonymousClass1(this), 1, null);
    }

    public /* synthetic */ ImGiftHolder(ViewGroup r1, ImGiftPanelData r2, com.yy.hiyo.wallet.databinding.c r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = com.yy.hiyo.wallet.databinding.c.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2, r3);
    }

    private final void A(GiftItemInfo r3) {
        w();
        this.itemView.setSelected(true);
        if (r3 == null) goto L6;
        Context r0 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.context");
        C(r3, r0);
        return;
    }

    private final void C(GiftItemInfo r2, Context r3) {
        String r4 = r2.getPreviewSvga();
        if (TextUtils.isEmpty(r4) == true) goto L5;
        this.f = true;
        i.l(this.c.f, r4, new a(this));
        return;
    L5:
        YYSvgaImageView r5 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.giftSvga");
        k.E(r5);
        RecycleImageView r6 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r6, "vb.giftIcon");
        k.Y(r6);
        if (com.yy.appbase.abtest.newab.a.f.equals(d.Q.getTest()) == true) goto L8;
        Animation r7 = AnimationUtils.loadAnimation(r3, R.anim.anim_scale_out_in);
        this.c.c.startAnimation(r7);
        return;
    L8:
        if (this.itemView.isSelected() == false) goto L13;
        z();
        return;
    }

    private final void D() {
        if (Intrinsics.c(this.b.getSelectItem(), getData()) == true) goto L8;
        com.yy.base.event.kvo.helper.a r0 = this.d;
        if (r0 == null) goto L9;
        r0.a();
        return;
    L9:
        return;
    }

    private final void E() {
        this.itemView.setSelected(false);
        x();
        D();
    }

    public static final /* synthetic */ ImGiftPanelData s(ImGiftHolder r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.databinding.c t(ImGiftHolder r0) {
        return r0.c;
    }

    public static final /* synthetic */ boolean u(ImGiftHolder r0) {
        return r0.f;
    }

    public static final /* synthetic */ void v(ImGiftHolder r0, GiftItemInfo r1) {
        r0.A(r1);
    }

    private final void w() {
        if (this.d != null) goto L5;
        this.d = new com.yy.base.event.kvo.helper.a(this);
    L5:
        com.yy.base.event.kvo.helper.a r0 = this.d;
        if (r0 == null) goto L9;
        r0.d(this.b);
        return;
    }

    private final void y() {
        Object r0 = this.c.c.getTag(R.id.gift_item_animator);
        if ((r0 instanceof ObjectAnimator) == false) goto L5;
        ObjectAnimator r1 = (ObjectAnimator) r0;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.getRepeatCount() == (-1)) goto L10;
        return;
    L10:
        if (r1.isRunning() == false) goto L15;
        this.c.c.clearAnimation();
        r1.end();
        r1.cancel();
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void z() {
        y();
        Keyframe r0 = Keyframe.ofFloat(0.0f, 1.0f);
        Keyframe r2 = Keyframe.ofFloat(0.5f, 1.1f);
        Keyframe r1 = Keyframe.ofFloat(1.0f, 1.0f);
        PropertyValuesHolder r4 = PropertyValuesHolder.ofKeyframe("scaleX", new Keyframe[]{r0, r2, r1});
        PropertyValuesHolder r3 = PropertyValuesHolder.ofKeyframe("scaleY", new Keyframe[]{r0, r2, r1});
        ObjectAnimator r5 = g.d(this.c.c, new PropertyValuesHolder[]{r4, r3}).setDuration(1000);
        Intrinsics.checkNotNullExpressionValue(r5, "ofPropertyValuesHolder(v…       .setDuration(1000)");
        r5.setRepeatCount(-1);
        this.c.c.setTag(R.id.gift_item_animator, r5);
        r5.start();
    }

    public void B(@NotNull GiftItemInfo r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        this.c.b().setSelected(true);
        YYConstraintLayout r0 = this.c.b();
        Intrinsics.checkNotNullExpressionValue(r0, "vb.root");
        k.Y(r0);
        RecycleImageView r1 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.giftIcon");
        k.q(r1, r6.getStaticIcon(), 60, 60);
        this.c.d.setText(r6.getName());
        long r2 = com.yy.hiyo.wallet.base.revenue.gift.c.o(r6);
        if (r2 != 0) goto L5;
        this.c.g.setText(x0.k(R.string.short_tips_free));
    L7:
        if (this.b.getSelectItem() != null) goto L9;
    L11:
        E();
        return;
    L9:
        if (Intrinsics.c(this.b.getSelectItem(), r6) == false) goto L11;
        A(r6);
        return;
    L5:
        this.c.g.setText(s0.a.c(r2));
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(GiftItemInfo r1) {
        B(r1);
    }

    @KvoMethodAnnotation(name = "selectItem", sourceClass = ImGiftPanelData.class, thread = 1)
    public final void updateSelected(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (Intrinsics.c(this.b.getSelectItem(), getData()) == true) goto L6;
        E();
        return;
    }

    public final void x() {
        RecycleImageView r0 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.giftIcon");
        k.Y(r0);
        y();
        YYSvgaImageView r1 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.giftSvga");
        k.E(r1);
        this.f = false;
    }
}
