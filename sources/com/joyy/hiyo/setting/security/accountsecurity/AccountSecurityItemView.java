package com.joyy.hiyo.setting.security.accountsecurity;

import android.content.Context;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import com.yy.appbase.account.LoginTypeData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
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
public final class AccountSecurityItemView extends YYLinearLayout {

    @NotNull
    private final com.joyy.hido.setting.databinding.k a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @JvmOverloads
    public AccountSecurityItemView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.joyy.hido.setting.databinding.k r7 = com.joyy.hido.setting.databinding.k.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Acc…rityItemBinding::inflate)");
        this.a = r7;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.joyy.hido.setting.databinding.k.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ AccountSecurityItemView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void r(BindItem r0, AccountSecurityItemView r1, View r2) {
        s(r0, r1, r2);
    }

    private static final void s(final BindItem r1, final AccountSecurityItemView r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "$data");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1.isBound() == false) goto L5;
    L8:
        ((com.yy.hiyo.login.security.setting.d) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.d.class)).Ps(r1);
    L9:
        com.joyy.hiyo.setting.a.c(r1);
        return;
    L5:
        if (r1.getType() == LoginTypeData.PHONE) goto L8;
        ((com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class)).ub(r1, new AccountSecurityItemView$setData$1$1(r1, r2));
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "isBound", sourceClass = BindItem.class, thread = 1)
    public final void onAccountBindChanged(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        com.yy.base.event.kvo.e r9 = r8.t();
        Intrinsics.checkNotNullExpressionValue(r9, "intent.source<BindItem>()");
        BindItem r10 = (BindItem) r9;
        boolean r0 = r10.isBound();
        LoginTypeData r11 = r10.getType();
        if (r0 == false) goto L9;
        if (r11 != LoginTypeData.PHONE) goto L7;
        YYTextView r12 = this.a.d;
        float r2 = 20;
        float r1 = 5;
        IChainSpan r3 = ChainSpan.b.c(ChainSpan.h, null, 1, null).q(R.drawable.security_phone_account_bound, com.yy.weight.span.d.a(w0.d(r2), w0.d(r2)), com.yy.weight.span.c.f().d(w0.d(r1)).h(w0.d(r1))).append(getResources().getString(R.string.tips_security_account_bound));
    L11:
        CharSequence r4 = r3.l();
    L13:
        r12.setText(r4);
        return;
    L7:
        this.a.d.setText(R.string.tips_security_account_bound);
        return;
    L9:
        if (r11 != LoginTypeData.PHONE) goto L12;
        r12 = this.a.d;
        float r5 = 20;
        float r6 = 5;
        IChainSpan r7 = ChainSpan.b.c(ChainSpan.h, null, 1, null).q(R.drawable.setting_security_entry_no_protect, com.yy.weight.span.d.a(w0.d(r5), w0.d(r5)), com.yy.weight.span.c.f().d(w0.d(r6)).h(w0.d(r6)));
        String r13 = getResources().getString(R.string.setting_security_no_protection);
        TextAppearanceSpan r14 = com.yy.weight.span.f.d().c(-48029).e(14).b();
        Intrinsics.checkNotNullExpressionValue(r14, "of().color(0xffFF4463.toInt()).size(14).build()");
        r3 = r7.w(r13, new Object[]{r14});
        goto L11
    L12:
        r12 = this.a.d;
        r4 = "";
        goto L13
    }

    public final void setData(@NotNull final BindItem r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.a.c.setImageDrawable(r3.getIcon());
        this.a.b.setText(r3.getTitle());
        this.b.d(r3);
        setOnClickListener(new b(r3, this));
    }
}
