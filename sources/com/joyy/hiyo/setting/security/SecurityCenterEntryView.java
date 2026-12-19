package com.joyy.hiyo.setting.security;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hido.setting.databinding.f0;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.joyy.hiyo.setting.security.password.SecurityPasswordData;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.framework.extension.c;
import com.yy.hiyo.login.security.setting.AccountSecurityData;
import com.yy.hiyo.login.security.setting.BossConfig;
import com.yy.hiyo.login.security.setting.g;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class SecurityCenterEntryView extends YYLinearLayout implements t {

    @NotNull
    private final f0 a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @NotNull
    private final com.joyy.hiyo.setting.security.a c;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.joyy.hiyo.setting.security.SecurityCenterEntryView$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0570a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C0570a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(ISecurityPasswordService.class, new C0570a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @JvmOverloads
    public SecurityCenterEntryView(@NotNull Context r3, @Nullable AttributeSet r4) {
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
        this.c = new com.joyy.hiyo.setting.security.a(null, null, 3, null);
        k.E(this);
        setOrientation(0);
        setBackgroundResource(R.drawable.setting_item_selector);
        float r0 = 15;
        setPadding(w0.d(r0), 0, w0.d(r0), 0);
        setGravity(16);
        r7.b.setText(x0.k(R.string.setting_security_center));
        z();
        setOnClickListener(new b());
        z.i().p(e.q, this);
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = f0.b(r8, this);
        goto L7
    }

    public /* synthetic */ SecurityCenterEntryView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final void A(com.joyy.hiyo.setting.security.a r5) {
        m.l("AccountSecurity.SecurityCenterEntryView", "checkTipsVisible " + r5 + ", isUnderProtect " + r5.a(), new Object[0]);
        YYTextView r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.rightTips");
        k.Y(r0);
        if (r5.a() == false) goto L5;
        this.a.c.setText(x0.k(R.string.setting_security_has_protection));
        com.yy.weight.e.a(this.a.c, R.drawable.setting_security_under_protect, 0, 0, 0);
        YYTextView r6 = this.a.c;
        int r1 = -16725654;
    L6:
        r6.setTextColor(r1);
        return;
    L5:
        this.a.c.setText(x0.k(R.string.setting_security_no_protection));
        com.yy.weight.e.a(this.a.c, R.drawable.setting_security_entry_no_protect, 0, 0, 0);
        r6 = this.a.c;
        r1 = -48029;
        goto L6
    }

    @KvoMethodAnnotation(name = "hasBindPhone", sourceClass = AccountSecurityData.class, thread = 1)
    private final void onBindPhoneChanged(com.yy.base.event.kvo.b r4) {
        m.l("AccountSecurity.SecurityCenterEntryView", "onBindPhoneChanged hasBindPhone " + r4.o(), new Object[0]);
        this.c.b(Boolean.valueOf(com.yy.appbase.extension.a.a((Boolean) r4.o())));
        A(this.c);
    }

    @KvoMethodAnnotation(name = "bossConfig", sourceClass = AccountSecurityData.class, thread = 1)
    private final void onEntryVisibleChanged(com.yy.base.event.kvo.b r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onEntryVisibleChanged ");
        BossConfig r1 = (BossConfig) r6.o();
        Boolean r2 = null;
        if (r1 == null) goto L5;
        Boolean r3 = Boolean.valueOf(r1.isSecurityCenterVisible());
    L6:
        r0.append(r3);
        r0.append(", isGuest ");
        r0.append(com.yy.appbase.account.b.r());
        int r4 = 0;
        m.l("AccountSecurity.SecurityCenterEntryView", r0.toString(), new Object[0]);
        if (com.yy.appbase.account.b.r() == true) goto L14;
        BossConfig r7 = (BossConfig) r6.o();
        if (r7 == null) goto L12;
        r2 = Boolean.valueOf(r7.isSecurityCenterVisible());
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

    @KvoMethodAnnotation(name = "hasPassword", sourceClass = SecurityPasswordData.class, thread = 1)
    private final void onSecurityPasswordChanged(com.yy.base.event.kvo.b r3) {
        m.l("AccountSecurity.SecurityCenterEntryView", "onSecurityPasswordChanged hasPassword " + r3.o(), new Object[0]);
        this.c.c(Boolean.valueOf(((ISecurityPasswordService) ServiceManagerProxy.getService(ISecurityPasswordService.class)).M().getHasPassword()));
        A(this.c);
    }

    public static /* synthetic */ void r(View r0) {
        s(r0);
    }

    private static final void s(View r3) {
        g.a.b((g) ServiceManagerProxy.getService(g.class), false, 1, null);
        com.joyy.hiyo.setting.a.b("setting_securitycenter_click", null, 2, null);
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a u(SecurityCenterEntryView r0) {
        return r0.b;
    }

    private final void z() {
        this.b.a();
        final com.yy.hiyo.login.security.setting.c r0 = (com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class);
        r0.vt();
        r0.rk(new SecurityCenterEntryView$bindService$1$1(this, r0));
        com.yy.hiyo.login.security.setting.e r1 = (com.yy.hiyo.login.security.setting.e) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.e.class);
        this.b.d(r1.M());
        r1.UJ();
        ServiceManagerProxy.b(new a(new SecurityCenterEntryView$bindService$3(this)));
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != e.q) goto L6;
        z();
        return;
    }
}
