package com.joyy.hiyo.setting.security.accountsecurity;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hiyo.setting.security.ui.BindPhoneStep2Window;
import com.joyy.hiyo.setting.security.ui.BindStatusWindow;
import com.joyy.hiyo.setting.security.ui.ChangePhoneStep2Window;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.login.security.setting.BindItem;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class AccountSecurityUiService implements com.yy.hiyo.login.security.setting.d {

    @NotNull
    private final com.yy.framework.core.m a;

    @NotNull
    private final com.yy.framework.core.ui.f b;

    @Nullable
    private WeakReference<AccountSecurityWindow> c;

    @Nullable
    private WeakReference<BindStatusWindow> d;

    public static final class a extends EmptyUiCallback {
        final /* synthetic */ AccountSecurityUiService b;

        a(AccountSecurityUiService r2, com.yy.framework.core.m r3) {
            this.b = r2;
            super(r3, null, 2, null);
        }

        @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
        public void onWindowDetach(@Nullable AbstractWindow r2) {
            super.onWindowDetach(r2);
            AccountSecurityUiService.d(this.b, null);
        }
    }

    public AccountSecurityUiService(@NotNull com.yy.framework.core.m r2, @NotNull com.yy.framework.core.ui.f r3) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "windowManager");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ AccountSecurityUiService(com.yy.framework.core.m r1, com.yy.framework.core.ui.f r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = r1.k2();
        Intrinsics.checkNotNullExpressionValue(r2, "env.windowManager");
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ com.yy.framework.core.m b(AccountSecurityUiService r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f c(AccountSecurityUiService r0) {
        return r0.b;
    }

    public static final /* synthetic */ void d(AccountSecurityUiService r0, WeakReference r1) {
        r0.c = r1;
    }

    @Override // com.yy.hiyo.login.security.setting.d
    public void L7() {
        com.joyy.hiyo.setting.security.internal.a.a(3, new AccountSecurityUiService$openBindPhoneStep1$1(this));
    }

    @Override // com.yy.hiyo.login.security.setting.d
    public void O4(@NotNull final BindItem r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        com.joyy.hiyo.setting.security.internal.a.a(3, new AccountSecurityUiService$openChangedBindPhoneStep1$1(this, r2));
    }

    @Override // com.yy.hiyo.login.security.setting.d
    public void Ps(@NotNull BindItem r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        BindStatusWindow r0 = new BindStatusWindow(this.a.getContext(), new BackToMainUiCallback(this.a), "BindStatus" + r6.getType());
        r0.setData(r6);
        this.b.r(r0, true);
        this.d = new WeakReference(r0);
    }

    @Override // com.yy.hiyo.login.security.setting.d
    public void hB(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "session");
        ChangePhoneStep2Window r0 = new ChangePhoneStep2Window(this.a.getContext(), new EmptyUiCallback(this.a, new AccountSecurityUiService$openChangedBindPhoneStep2$window$1(this)), "NewPhone");
        this.b.r(r0, true);
        r0.setData(r6);
    }

    @Override // com.yy.hiyo.login.security.setting.d
    public void jo(@NotNull final BindItem r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        com.joyy.hiyo.setting.security.internal.a.a(3, new AccountSecurityUiService$openUnBindOtherStep1$1(this, r2));
    }

    @Override // com.yy.hiyo.login.security.setting.d
    public void lv(@NotNull String r7, @NotNull String r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r7, "countryCode");
        Intrinsics.checkNotNullParameter(r8, "phoneNum");
        BindPhoneStep2Window r0 = new BindPhoneStep2Window(this.a.getContext(), new EmptyUiCallback(this.a, null, 2, null), "BindPhoneStep2");
        this.b.r(r0, true);
        r0.Jc(r7, r8, r9);
    }

    @Override // com.yy.hiyo.login.security.setting.d
    public void r3() {
        WeakReference<AccountSecurityWindow> r0 = this.c;
        if (r0 == null) goto L5;
        AccountSecurityWindow r1 = r0.get();
    L7:
        if (r1 != null) goto L9;
        Context r2 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "env.context");
        AccountSecurityWindow r3 = new AccountSecurityWindow(r2, new a(this, this.a));
        this.b.r(r3, true);
        this.c = new WeakReference(r3);
        return;
    L9:
        this.b.n(r1, true);
        return;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.login.security.setting.d
    public void sy() {
        WeakReference<BindStatusWindow> r0 = this.d;
        if (r0 == null) goto L7;
        BindStatusWindow r1 = r0.get();
        if (r1 == null) goto L7;
        this.b.n(r1, true);
        return;
    L7:
        FragmentActivity r2 = this.a.getActivity();
        if (r2 == null) goto L12;
        r2.onBackPressed();
        return;
    }
}
