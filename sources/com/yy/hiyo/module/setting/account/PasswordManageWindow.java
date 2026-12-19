package com.yy.hiyo.module.setting.account;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.m;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class PasswordManageWindow extends DefaultWindow {
    private SimpleTitleBar a;
    private View b;
    private View c;

    public PasswordManageWindow(@NotNull Context r5, @NotNull final com.yy.hiyo.module.setting.main.b r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super(r5, r6, "pwdManage");
        View r1 = null;
        View r7 = View.inflate(getContext(), R.layout.layout_phone_password_manage, null);
        View r0 = r7.findViewById(R.id.titleBar);
        Intrinsics.checkNotNullExpressionValue(r0, "rootView.findViewById(R.id.titleBar)");
        SimpleTitleBar r2 = (SimpleTitleBar) r0;
        this.a = r2;
        if (r2 != null) goto L5;
        Intrinsics.x("mTitleBar");
        r2 = null;
    L5:
        r2.setLeftTitle(x0.k(R.string.setting_phone_password_item_title));
        SimpleTitleBar r3 = this.a;
        if (r3 != null) goto L8;
        Intrinsics.x("mTitleBar");
        r3 = null;
    L8:
        r3.C3(R.drawable.icon_nav_back, new a(r6));
        View r4 = r7.findViewById(R.id.pwdSetLl);
        Intrinsics.checkNotNullExpressionValue(r4, "rootView.findViewById<View>(R.id.pwdSetLl)");
        this.b = r4;
        if (r4 != null) goto L11;
        Intrinsics.x("mSetPwdLl");
        r4 = null;
    L11:
        r4.setOnClickListener(new b(r6));
        View r8 = r7.findViewById(R.id.pwdResetLl);
        Intrinsics.checkNotNullExpressionValue(r8, "rootView.findViewById<View>(R.id.pwdResetLl)");
        this.c = r8;
        if (r8 != null) goto L14;
        Intrinsics.x("mResetPwdLl");
    L15:
        r1.setOnClickListener(new c(r6));
        getBaseLayer().addView(r7);
        Ec(r6);
        return;
    L14:
        r1 = r8;
        goto L15
    }

    private static final void Ac(com.yy.hiyo.module.setting.main.b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.onBack();
    }

    private static final void Bc(com.yy.hiyo.module.setting.main.b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.QO();
    }

    private static final void Cc(com.yy.hiyo.module.setting.main.b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.PO();
    }

    private final void Ec(com.yy.hiyo.module.setting.main.b r4) {
        AccountInfo r0 = m.q().n();
        if (r0 != null) goto L6;
        r4.onBack();
        return;
    L6:
        View r2 = null;
        if (r0.hasPhonePwd == false) goto L16;
        View r5 = this.b;
        if (r5 != null) goto L11;
        Intrinsics.x("mSetPwdLl");
        r5 = null;
    L11:
        k.E(r5);
        View r6 = this.c;
        if (r6 != null) goto L14;
        Intrinsics.x("mResetPwdLl");
    L15:
        k.Y(r2);
        return;
    L14:
        r2 = r6;
        goto L15
    L16:
        View r7 = this.b;
        if (r7 != null) goto L19;
        Intrinsics.x("mSetPwdLl");
        r7 = null;
    L19:
        k.Y(r7);
        View r8 = this.c;
        if (r8 != null) goto L22;
        Intrinsics.x("mResetPwdLl");
    L23:
        k.E(r2);
        return;
    L22:
        r2 = r8;
        goto L23
    }

    public static /* synthetic */ void uc(com.yy.hiyo.module.setting.main.b r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void wc(com.yy.hiyo.module.setting.main.b r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void xc(com.yy.hiyo.module.setting.main.b r0, View r1) {
        Bc(r0, r1);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        SimpleTitleBar r0 = this.a;
        if (r0 != null) goto L6;
        Intrinsics.x("mTitleBar");
        return null;
    L6:
        return r0;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z.i().l(y.a(a0.G0));
    }
}
