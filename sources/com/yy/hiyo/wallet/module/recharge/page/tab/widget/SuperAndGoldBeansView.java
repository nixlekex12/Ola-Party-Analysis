package com.yy.hiyo.wallet.module.recharge.page.tab.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.s0;
import com.yy.hiyo.wallet.base.m;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.hiyo.wallet.base.pay.bean.SuperBeanInfo;
import com.yy.hiyo.wallet.databinding.q0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SuperAndGoldBeansView extends YYConstraintLayout {

    @NotNull
    private final q0 d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    public SuperAndGoldBeansView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        q0 r8 = q0.b(r7, this);     // Catch: Exception -> L5
    L7:
        this.d = r8;
        com.yy.base.event.kvo.helper.a r9 = new com.yy.base.event.kvo.helper.a(this);
        this.f = r9;
        r9.d(((m) ServiceManagerProxy.getService(m.class)).Sf());
        YYTextView r10 = r8.b;
        FontUtils.FontType r0 = FontUtils.FontType.HagoNumber;
        FontUtils.d(r10, FontUtils.b(r0));
        FontUtils.d(r8.l, FontUtils.b(r0));
        r8.j.setOnClickListener(new b());
        r8.k.setOnClickListener(new c());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = q0.b(r11, this);
        goto L7
    }

    public static /* synthetic */ void r3(View r0) {
        u3(r0);
    }

    public static /* synthetic */ void s3(View r0) {
        t3(r0);
    }

    private static final void t3(View r1) {
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(UriProvider.u());
    }

    private static final void u3(View r1) {
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(UriProvider.k1());
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a();
    }

    @KvoMethodAnnotation(name = "kvo_super_bean_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void superBeansUpdate(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        SuperBeanInfo r7 = (SuperBeanInfo) r6.o();
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.isShowSuperBean() == false) goto L14;
        k.Y(this);
        YYTextView r0 = this.d.l;
        if (r7.getSilverCoin() >= 0) goto L9;
        String r1 = "--";
    L10:
        r0.setText(r1);
        if (r7.getSilverWhitelist() != 1) goto L13;
        YYImageView r8 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.iconSuperBeanLabel");
        k.Y(r8);
        YYImageView r9 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.iconBeanLabel");
        k.E(r9);
        return;
    L13:
        YYImageView r10 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.iconSuperBeanLabel");
        k.E(r10);
        YYImageView r11 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.iconBeanLabel");
        k.Y(r11);
        return;
    L9:
        r1 = s0.a.c(r7.getSilverCoin());
        goto L10
    L14:
        k.E(this);
    }

    @KvoMethodAnnotation(name = "kvo_bean_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateBeanBalance(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        com.yy.base.event.kvo.e r7 = r6.t();
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo");
        long r0 = ((BalanceKvoInfo) r7).getBeanAmount();
        YYTextView r8 = this.d.b;
        if (r0 >= 0) goto L5;
        String r1 = "--";
    L6:
        r8.setText(r1);
        return;
    L5:
        r1 = s0.a.c(r0);
        goto L6
    }
}
