package com.joyy.hiyo.setting.security.accountsecurity;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.joyy.hido.setting.databinding.f0;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.login.security.setting.AccountSecurityData;
import com.yy.hiyo.login.security.setting.BossConfig;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class AccountSecurityEntryView extends YYLinearLayout {

    @NotNull
    private final f0 a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @JvmOverloads
    public AccountSecurityEntryView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        f0 r7 = f0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Sim…EntryRowBinding::inflate)");
        this.a = r7;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        com.yy.weight.extensions.k.E(this);
        setOrientation(0);
        setBackgroundResource(R.drawable.setting_item_selector);
        float r8 = 15;
        setPadding(w0.d(r8), 0, w0.d(r8), 0);
        setGravity(16);
        final com.yy.hiyo.login.security.setting.c r9 = (com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class);
        r9.vt();
        r9.rk(new AccountSecurityEntryView$1$1(this, r9));
        setOnClickListener(new a());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r10 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r7 = f0.b(r10, this);
        goto L7
    }

    @KvoMethodAnnotation(name = "hasBindPhone", sourceClass = AccountSecurityData.class, thread = 1)
    private final void onBindPhoneChanged(com.yy.base.event.kvo.b r5) {
        int r1 = 0;
        com.yy.base.logger.m.l("AccountSecurity.AccountSecurityEntryView", "onBindPhoneChanged hasBindPhone " + r5.o(), new Object[0]);
        YYTextView r0 = this.a.c;
        if (com.yy.appbase.extension.a.a((Boolean) r5.o()) == false) goto L5;
        r1 = 8;
    L5:
        r0.setVisibility(r1);
    }

    @KvoMethodAnnotation(name = "bossConfig", sourceClass = AccountSecurityData.class, thread = 1)
    private final void onEntryVisibleChanged(com.yy.base.event.kvo.b r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onEntryVisibleChanged ");
        BossConfig r1 = (BossConfig) r6.o();
        Boolean r2 = null;
        if (r1 == null) goto L5;
        Boolean r3 = Boolean.valueOf(r1.isAccountSecurityVisible());
    L6:
        r0.append(r3);
        r0.append(", isGuest ");
        r0.append(com.yy.appbase.account.b.r());
        int r4 = 0;
        com.yy.base.logger.m.l("AccountSecurity.AccountSecurityEntryView", r0.toString(), new Object[0]);
        if (com.yy.appbase.account.b.r() == true) goto L14;
        BossConfig r7 = (BossConfig) r6.o();
        if (r7 == null) goto L12;
        r2 = Boolean.valueOf(r7.isAccountSecurityVisible());
    L12:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L14;
    L15:
        setVisibility(r4);
        return;
    L14:
        r4 = 8;
        goto L15
    L5:
        r3 = null;
        goto L6
    }

    public static /* synthetic */ void r(View r0) {
        s(r0);
    }

    private static final void s(View r1) {
        ((com.yy.hiyo.login.security.setting.d) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.d.class)).r3();
        com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").e("account_security_click");
        Intrinsics.checkNotNullExpressionValue(r2, "obtain()\n               …\"account_security_click\")");
        com.yy.appbase.extensions.e.b(r2);
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a u(AccountSecurityEntryView r0) {
        return r0.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
