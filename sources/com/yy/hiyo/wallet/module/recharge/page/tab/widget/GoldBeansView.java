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
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.m;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.hiyo.wallet.base.pay.bean.SuperBeanInfo;
import com.yy.hiyo.wallet.databinding.k0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GoldBeansView extends YYLinearLayout {

    @NotNull
    private final k0 a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    public GoldBeansView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        k0 r8 = k0.b(r7, this);     // Catch: Exception -> L5
    L7:
        this.a = r8;
        com.yy.base.event.kvo.helper.a r9 = new com.yy.base.event.kvo.helper.a(this);
        this.b = r9;
        r9.d(((m) ServiceManagerProxy.getService(m.class)).Sf());
        r8.getRoot().setOnClickListener(new a());
        FontUtils.d(r8.b, FontUtils.b(FontUtils.FontType.HagoNumber));
        k.E(this);
        setGravity(16);
        setOrientation(0);
        setPadding(0, 0, 0, w0.d(10));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = k0.b(r10, this);
        goto L7
    }

    public static /* synthetic */ void r(View r0) {
        s(r0);
    }

    private static final void s(View r1) {
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(UriProvider.u());
    }

    private final String u(long r2) {
        return s0.a.c(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.a();
    }

    @KvoMethodAnnotation(name = "kvo_super_bean_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void superBeansUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        SuperBeanInfo r3 = (SuperBeanInfo) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isShowSuperBean() == false) goto L7;
        k.E(this);
        return;
    L7:
        k.Y(this);
    }

    @KvoMethodAnnotation(name = "kvo_bean_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateBeanBalance(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        com.yy.base.event.kvo.e r7 = r6.t();
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo");
        long r0 = ((BalanceKvoInfo) r7).getBeanAmount();
        YYTextView r8 = this.a.b;
        if (r8 != null) goto L6;
        return;
    L6:
        if (r0 >= 0) goto L8;
        String r1 = "--";
    L9:
        r8.setText(r1);
        return;
    L8:
        r1 = u(r0);
        goto L9
    }
}
