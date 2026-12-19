package com.joyy.hiyo.setting.security.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.login.security.setting.BindItem;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class PhoneBindStatusView extends YYLinearLayout {

    @NotNull
    private final com.joyy.hido.setting.databinding.r a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @JvmOverloads
    public PhoneBindStatusView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.joyy.hido.setting.databinding.r r7 = com.joyy.hido.setting.databinding.r.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Acc…ndStatusBinding::inflate)");
        this.a = r7;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.joyy.hido.setting.databinding.r.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ PhoneBindStatusView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    @KvoMethodAnnotation(name = "isBound", sourceClass = BindItem.class, thread = 1)
    private final void onBindChanged(com.yy.base.event.kvo.b r13) {
        com.yy.base.event.kvo.e r14 = r13.t();
        Intrinsics.checkNotNullExpressionValue(r14, "intent.source<BindItem>()");
        final BindItem r15 = (BindItem) r14;
        if (r15.isBound() == false) goto L5;
        ((com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class)).Db(r15.getCountryCode(), r15.getPhoneNum(), new AnonymousClass1(this, r15));
    L7:
        if (r15.isBound() == false) goto L9;
        this.a.c.setImageDrawable(r15.getIcon());
        DyResLoader r0 = DyResLoader.a;
        RecycleImageView r5 = this.a.c;
        com.yy.hiyo.dyres.inner.d r6 = com.joyy.hido.setting.a.c;
        Intrinsics.checkNotNullExpressionValue(r6, "account_security_status_big_phone");
        r0.f(r5, r6);
        this.a.d.setAlpha(1.0f);
        this.a.d.setTextSize(16.0f);
        this.a.d.setText('+' + r15.getCountryCode() + ' ' + r15.getPhoneNum());
        this.a.b.setActivated(false);
        YYTextView r16 = this.a.b;
        float r1 = (float) 24;
        IChainSpan r2 = IChainSpan.DefaultImpls.a(ChainSpan.b.c(ChainSpan.h, null, 1, null), x0.e(R.drawable.btn_security_modify_phone), com.yy.weight.span.d.a(w0.d(r1), w0.d(r1)), com.yy.weight.span.c.f(), false, 8, null).d();
        int r3 = R.string.btn_security_modify_mobile_number;
    L10:
        r16.setText(r2.append(x0.k(r3)).l());
        return;
    L9:
        this.a.c.setImageResource(R.drawable.account_security_phone_not_bound);
        this.a.d.setAlpha(0.5f);
        this.a.d.setTextSize(11.0f);
        this.a.d.setText(x0.l(R.string.tips_after_bind_phone, new Object[]{x0.k(R.string.hago_app_name)}));
        this.a.b.setActivated(true);
        r16 = this.a.b;
        float r4 = 24;
        r2 = IChainSpan.DefaultImpls.a(ChainSpan.b.c(ChainSpan.h, null, 1, null), x0.e(R.drawable.bind_your_account_dark), com.yy.weight.span.d.a(w0.d(r4), w0.d(r4)), com.yy.weight.span.c.f(), false, 8, null).d();
        r3 = R.string.btn_bind_mobile_number;
        goto L10
    L5:
        com.yy.weight.extensions.k.k(this.a.b, 0, AnonymousClass2.INSTANCE, 1, null);
        goto L7
    }

    public static /* synthetic */ void r(View r0) {
        setData$lambda$0(r0);
    }

    public static final /* synthetic */ com.joyy.hido.setting.databinding.r s(PhoneBindStatusView r0) {
        return r0.a;
    }

    private static final void setData$lambda$0(View r0) {
        ((com.yy.hiyo.login.security.setting.d) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.d.class)).r3();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull BindItem r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.a.f.setNavOnClickListener(new x());
        this.b.d(r3);
        if (r3.isBound() == false) goto L6;
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").e("phone_change_show");
        Intrinsics.checkNotNullExpressionValue(r4, "obtain()\n               …onId(\"phone_change_show\")");
        com.yy.appbase.extensions.e.b(r4);
        return;
    }
}
