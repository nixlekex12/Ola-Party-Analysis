package com.joyy.hiyo.setting.security.accountsecurity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.joyy.hido.setting.databinding.e0;
import com.live.party.R;
import com.yy.appbase.account.LoginTypeData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.login.security.setting.AccountSecurityData;
import com.yy.hiyo.login.security.setting.BindItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class AccountSecurityWindow extends DefaultWindow {

    @NotNull
    private final e0 a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @NotNull
    private final kotlin.j c;

    /* JADX INFO: renamed from: com.joyy.hiyo.setting.security.accountsecurity.AccountSecurityWindow$3, reason: invalid class name */
    static final class AnonymousClass3 extends Lambda implements Function1<com.joyy.hiyo.setting.security.delaccount.service.a, Unit> {
        final /* synthetic */ AccountSecurityWindow this$0;

        AnonymousClass3(AccountSecurityWindow r1) {
            this.this$0 = r1;
            super(1);
        }

        public static /* synthetic */ void a(com.joyy.hiyo.setting.security.delaccount.service.a r0, View r1) {
            invoke$lambda$0(r0, r1);
        }

        private static final void invoke$lambda$0(com.joyy.hiyo.setting.security.delaccount.service.a r1, View r2) {
            Intrinsics.checkNotNullParameter(r1, "$this_serviceOf");
            r1.A5();
            com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "entry_2_click");
            Intrinsics.checkNotNullExpressionValue(r3, "obtain()\n               …ion_id\", \"entry_2_click\")");
            com.yy.appbase.extensions.e.b(r3);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.joyy.hiyo.setting.security.delaccount.service.a r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull final com.joyy.hiyo.setting.security.delaccount.service.a r3) {
            Intrinsics.checkNotNullParameter(r3, "$this$serviceOf");
            if (r3.nm() == false) goto L6;
            AccountSecurityWindow.Cc(this.this$0).c.setVisibility(0);
            AccountSecurityWindow.Cc(this.this$0).c.setOnClickListener(new i(r3));
            return;
        }
    }

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.joyy.hiyo.setting.security.accountsecurity.AccountSecurityWindow$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0575a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C0575a(Function1 r1) {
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
            r4.d(com.joyy.hiyo.setting.security.delaccount.service.a.class, new C0575a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public AccountSecurityWindow(@NotNull final Context r7, @Nullable g0 r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7, r8, "AccountSecurity");
        ViewGroup r9 = getBaseLayer();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        boolean r1 = true;
        LayoutInflater r4 = LayoutInflater.from(r2);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r5 = true;
    L7:
        e0 r10 = e0.c(r4, r9, r5);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(baseLayer…rityMainBinding::inflate)");
        this.a = r10;
        com.yy.base.event.kvo.helper.a r0 = new com.yy.base.event.kvo.helper.a(this);
        this.b = r0;
        this.c = kotlin.k.b(AccountSecurityWindow$service$2.INSTANCE);
        setBackgroundColor(-1);
        r10.j.setNavOnClickListener(new f(r7));
        r10.i.setRequestCallback(new g(this));
        r0.d(getService().M());
        Ic();
        getService().s9();
        ServiceManagerProxy.b(new a(new AnonymousClass3(this)));
        return;
    L6:
        r5 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r3 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
        if (r9 != null) goto L14;
        r1 = false;
    L14:
        r10 = e0.c(r3, r9, r1);
        goto L15
    }

    private static final void Ac(Context r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$context");
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r2 = (Activity) r0;
    L6:
        if (r2 == null) goto L9;
        r2.onBackPressed();
        return;
    L9:
        return;
    L5:
        r2 = null;
        goto L6
    }

    private static final void Bc(AccountSecurityWindow r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.a.i.showLoadingWithBG(-1, false);
        r2.Ic();
    }

    public static final /* synthetic */ e0 Cc(AccountSecurityWindow r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.login.security.setting.c Ec(AccountSecurityWindow r0) {
        return r0.getService();
    }

    private static final void Fc(BindItem r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$phoneItem");
        ((com.yy.hiyo.login.security.setting.d) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.d.class)).Ps(r0);
    }

    private final void Ic() {
        getService().rk(new AccountSecurityWindow$requestData$1(this));
    }

    private final com.yy.hiyo.login.security.setting.c getService() {
        return (com.yy.hiyo.login.security.setting.c) this.c.getValue();
    }

    public static /* synthetic */ void uc(Context r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void wc(BindItem r0, View r1) {
        Fc(r0, r1);
    }

    public static /* synthetic */ void xc(AccountSecurityWindow r0, int r1) {
        Bc(r0, r1);
    }

    @KvoMethodAnnotation(name = "bindList", sourceClass = AccountSecurityData.class, thread = 1)
    public final void onBindListChanged(@NotNull com.yy.base.event.kvo.b r10) {
        Intrinsics.checkNotNullParameter(r10, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        this.a.d.removeAllViews();
        com.yy.base.event.kvo.e r11 = r10.t();
        Intrinsics.checkNotNullExpressionValue(r11, "intent.source<AccountSecurityData>()");
        AccountSecurityData r12 = (AccountSecurityData) r11;
        List<BindItem> r0 = r12.getBindList();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L3:
        boolean r3 = true;
        if (r2.hasNext() == false) goto L11;
        Object r4 = r2.next();
        if (((BindItem) r4).getType() != LoginTypeData.PHONE) goto L9;
        r3 = false;
    L9:
        if (r3 == false) goto L3;
        r1.add(r4);
        goto L3
    L11:
        ArrayList r5 = new ArrayList(kotlin.collections.r.w(r1, 10));
        Iterator r6 = r1.iterator();
    L12:
        Object r7 = null;
        if (r6.hasNext() == false) goto L15;
        BindItem r8 = (BindItem) r6.next();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        r5.add(kotlin.o.a(r8, new AccountSecurityItemView(r9, null, 2, null)));
        goto L12
    L15:
        Iterator r13 = r5.iterator();
    L17:
        if (r13.hasNext() == false) goto L19;
        Pair r14 = (Pair) r13.next();
        this.a.d.addView((View) r14.getSecond());
        ((AccountSecurityItemView) r14.getSecond()).setData((BindItem) r14.getFirst());
        goto L17
    L19:
        Iterator<T> r15 = r12.getBindList().iterator();
    L21:
        if (r15.hasNext() == false) goto L28;
        Object r16 = r15.next();
        if (((BindItem) r16).getType() != LoginTypeData.PHONE) goto L25;
        boolean r17 = true;
    L26:
        if (r17 == false) goto L21;
        r7 = r16;
        goto L28
    L25:
        r17 = false;
    L28:
        final BindItem r18 = (BindItem) r7;
        if (r18 == null) goto L32;
        this.a.g.setData(r18);
        this.a.h.setOnClickListener(new h(r18));
    L32:
        if (r12.getBindList().isEmpty() == false) goto L34;
        this.a.i.showError();
        return;
    L34:
        this.a.i.showContent();
    }

    @KvoMethodAnnotation(name = "hasBindPhone", sourceClass = AccountSecurityData.class, thread = 1)
    public final void onPhoneBindChanged(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Object r7 = r6.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r7, "intent.caseNewValue(false)");
        boolean r8 = ((Boolean) r7).booleanValue();
        YYTextView r0 = this.a.f;
        if (r8 == false) goto L5;
        String r1 = x0.k(R.string.tips_account_security_phone_bind);
    L6:
        r0.setText(r1);
        YYTextView r2 = this.a.f;
        if (r8 == false) goto L9;
        int r9 = -535;
    L10:
        r2.setBackgroundColor(r9);
        return;
    L9:
        r9 = -2570;
        goto L10
    L5:
        r1 = x0.l(R.string.tips_account_security_phone_not_bind, new Object[]{x0.k(R.string.hago_app_name)});
        goto L6
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").e("account_security_show");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…(\"account_security_show\")");
        com.yy.appbase.extensions.e.b(r0);
    }
}
