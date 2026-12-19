package com.yy.hiyo.channel.plugins.party3d.anchoract.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.duowan.hiyo.virtualmall.resource.CommodityLabel;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.extensions.k;
import commodity.CommodityType;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.busitask.BoxRewardNotify;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d extends YYConstraintLayout {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.yy.base.callback.a<CommodityItem> d;

    @NotNull
    private final com.yy.hiyo.channel.plugins.party3d.databinding.e f;

    @Nullable
    private CommodityItem g;

    @NotNull
    private final Runnable h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            m.l("BoxRewardView", "startAnim onFailed", new Object[0]);
            d.y3(this.a);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r1) {
            d.w3(this.a).c.A();
            d.y3(this.a);
        }
    }

    static {
        i = new a(null);
    }

    public d(@NotNull Context r4, @NotNull com.yy.base.callback.a<CommodityItem> r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.d = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.party3d.databinding.e r8 = com.yy.hiyo.channel.plugins.party3d.databinding.e.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…wardViewBinding::inflate)");
        this.f = r8;
        this.h = new com.yy.hiyo.channel.plugins.party3d.anchoract.ui.a(this);
        FontUtils.d(r8.n, FontUtils.b(FontUtils.FontType.HagoTitle));
        YYTextView r9 = r8.k;
        FontUtils.FontType r0 = FontUtils.FontType.ROBOTO_BOLD;
        FontUtils.d(r9, FontUtils.b(r0));
        FontUtils.d(r8.m, FontUtils.b(r0));
        FontUtils.d(r8.h, FontUtils.b(FontUtils.FontType.HagoNumber));
        FontUtils.d(r8.d, FontUtils.b(FontUtils.FontType.ROBOTO_REGULAR));
        FontUtils.d(r8.b, FontUtils.b(r0));
        r8.getRoot().setOnClickListener(new com.yy.hiyo.channel.plugins.party3d.anchoract.ui.b());
        YYConstraintLayout r10 = r8.g;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.rewardContainer");
        k.E(r10);
        r8.b.setOnClickListener(new c(this));
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.party3d.databinding.e.b(r11, this);
        goto L7
    }

    private final void D3() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, this.f.g, "");
        r0.setDuration(375);
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.f.g, "scaleX", new float[]{0.0f, 1.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.b(this.f.g, "scaleY", new float[]{0.0f, 1.0f});
        r0.play(r1).with(r2);
        r0.start();
        YYConstraintLayout r3 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.rewardContainer");
        k.Y(r3);
        this.f.getRoot().setBackgroundColor(i.e("#99000000"));
    }

    public static /* synthetic */ void r3(d r0) {
        z3(r0);
    }

    public static /* synthetic */ void s3(d r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void t3(View r0) {
        u3(r0);
    }

    private static final void u3(View r0) {
    }

    private static final void v3(d r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131278").p("function_id", "accept_reward_bottom_click"));
        r2.d.onResponse(r2.g);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.party3d.databinding.e w3(d r0) {
        return r0.f;
    }

    public static final /* synthetic */ void y3(d r0) {
        r0.D3();
    }

    private static final void z3(d r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        YYTextView r2 = r1.f.n;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.titleTv");
        k.J(r2);
    }

    public final void B3(@NotNull BoxRewardNotify r10, @NotNull List<CommodityItem> r11) {
        Intrinsics.checkNotNullParameter(r10, "bean");
        Intrinsics.checkNotNullParameter(r11, "list");
        YYConstraintLayout r0 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.rewardContainer");
        k.E(r0);
        this.f.getRoot().setBackgroundColor(i.e("#00000000"));
        List<Reward> r1 = r10.reward;
        Intrinsics.checkNotNullExpressionValue(r1, "bean.reward");
        Reward r2 = (Reward) r.h0(r1);
        YYTextView r3 = this.f.k;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.rewardPriceTv");
        k.Y(r3);
        RecycleImageView r4 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.rewardPriceImg");
        k.Y(r4);
        this.f.k.setText(String.valueOf((int) r2.reward_price.floatValue()));
        YYTextView r5 = this.f.h;
        StringBuilder r6 = new StringBuilder();
        r6.append('x');
        r6.append(r2.amount);
        r5.setText(r6.toString());
        CommodityItem r12 = (CommodityItem) r.h0(r11);
        if (r12.getIdKey().a() != CommodityType.CommodityTypeEmpty.getValue()) goto L5;
        this.f.b.setText(x0.k(R.string.tips_empty_reward_ok));
        YYTextView r7 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.emptyRewardTv");
        k.Y(r7);
        RecycleImageView r8 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.rewardPriceImg");
        k.E(r8);
        YYTextView r9 = this.f.k;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.rewardPriceTv");
        k.E(r9);
        YYTextView r13 = this.f.h;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.rewardCountTv");
        k.E(r13);
        YYTextView r14 = this.f.m;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.rewardTagTv");
        k.E(r14);
        RecycleImageView r15 = this.f.i;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.rewardImg");
        k.E(r15);
        RecycleImageView r16 = this.f.l;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.rewardTagImg");
        k.E(r16);
    L7:
        if (r12.getIdKey().a() != CommodityType.CommodityTypeCrystal.getValue()) goto L10;
        YYTextView r17 = this.f.k;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.rewardPriceTv");
        k.E(r17);
        RecycleImageView r18 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.rewardPriceImg");
        k.E(r18);
    L10:
        if (r12.getLabel() == null) goto L18;
        CommodityLabel r19 = r12.getLabel();
        if (r19 == null) goto L14;
        String r20 = r19.getIcon();
    L16:
        if (CommonExtensionsKt.k(r20) == false) goto L18;
        RecycleImageView r21 = this.f.l;
        CommodityLabel r22 = r12.getLabel();
        Intrinsics.e(r22);
        com.yy.base.imageloader.g.C(r21, r22.getIcon(), w0.d(35), w0.d(19));
        YYTextView r23 = this.f.m;
        CommodityLabel r24 = r12.getLabel();
        Intrinsics.e(r24);
        r23.setText(r24.getName());
        YYTextView r25 = this.f.m;
        Intrinsics.checkNotNullExpressionValue(r25, "binding.rewardTagTv");
        k.Y(r25);
        RecycleImageView r26 = this.f.l;
        Intrinsics.checkNotNullExpressionValue(r26, "binding.rewardTagImg");
        k.Y(r26);
    L19:
        this.g = r12;
        YYTextView r110 = this.f.n;
        Intrinsics.checkNotNullExpressionValue(r110, "binding.titleTv");
        k.Y(r110);
        this.f.n.setText(r10.tips);
        RecycleImageView r111 = this.f.f;
        String r112 = r10.bg_pic;
        float r27 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        com.yy.base.imageloader.g.C(r111, r112, w0.d(r27), w0.d(r27));
        return;
    L14:
        r20 = null;
    L18:
        YYTextView r28 = this.f.m;
        Intrinsics.checkNotNullExpressionValue(r28, "binding.rewardTagTv");
        k.E(r28);
        RecycleImageView r29 = this.f.l;
        Intrinsics.checkNotNullExpressionValue(r29, "binding.rewardTagImg");
        k.E(r29);
        goto L19
    L5:
        YYTextView r30 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r30, "binding.emptyRewardTv");
        k.E(r30);
        YYTextView r31 = this.f.h;
        Intrinsics.checkNotNullExpressionValue(r31, "binding.rewardCountTv");
        k.Y(r31);
        this.f.b.setText(x0.k(R.string.tips_accept_reward));
        RecycleImageView r32 = this.f.i;
        Intrinsics.checkNotNullExpressionValue(r32, "binding.rewardImg");
        k.Y(r32);
        float r33 = 100;
        com.yy.base.imageloader.g.C(this.f.i, r12.getIcon(), w0.d(r33), w0.d(r33));
        goto L7
    }

    public final void C3() {
        YYConstraintLayout r0 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.rewardContainer");
        k.E(r0);
        this.f.getRoot().setBackgroundColor(i.e("#00000000"));
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r2 = this.f.c;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.channel.plugins.party3d.a.l;
        Intrinsics.checkNotNullExpressionValue(r3, "party_3d_box");
        r1.k(r2, r3, new b(this));
    }

    public final void H3() {
        u.Z(this.h);
        u.X(this.h, 3000);
    }

    @NotNull
    public final com.yy.base.callback.a<CommodityItem> getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u.Z(this.h);
    }
}
