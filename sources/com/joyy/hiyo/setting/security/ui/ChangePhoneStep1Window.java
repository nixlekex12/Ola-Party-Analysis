package com.joyy.hiyo.setting.security.ui;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.login.phone.views.PhoneCodeItem;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class ChangePhoneStep1Window extends DefaultWindow {

    @NotNull
    private final com.joyy.hido.setting.databinding.b a;

    @Nullable
    private com.yy.base.taskexecutor.i b;
    private boolean c;

    @NotNull
    private final y d;

    public static final class a implements com.yy.hiyo.login.phone.b {
        final /* synthetic */ ChangePhoneStep1Window a;

        a(ChangePhoneStep1Window r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.phone.b
        public void a(boolean r2) {
            ChangePhoneStep1Window.Ec(this.a).b.setEnabled(r2);
            if (r2 == false) goto L6;
            ChangePhoneStep1Window.Ec(this.a).c.v3();
            return;
        }
    }

    public ChangePhoneStep1Window(@Nullable final Context r6, @Nullable g0 r7, @Nullable String r8) {
        super(r6, r7, r8);
        ViewGroup r9 = getBaseLayer();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        boolean r1 = true;
        LayoutInflater r3 = LayoutInflater.from(r10);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r4 = true;
    L7:
        com.joyy.hido.setting.databinding.b r11 = com.joyy.hido.setting.databinding.b.c(r3, r9, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…indPhoneBinding::inflate)");
        this.a = r11;
        y r12 = new y();
        this.d = r12;
        r11.g.setNavOnClickListener(new l(r6));
        r12.d(new AnonymousClass2(this));
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r13 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        if (r9 != null) goto L14;
        r1 = false;
    L14:
        r11 = com.joyy.hido.setting.databinding.b.c(r13, r9, r1);
        goto L15
    }

    public static /* synthetic */ void Ac(String r0, String r1, ChangePhoneStep1Window r2, View r3) {
        Sc(r0, r1, r2, r3);
    }

    private static final void Bc(Context r0, View r1) {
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

    public static final /* synthetic */ void Cc(ChangePhoneStep1Window r0) {
        r0.Kc();
    }

    public static final /* synthetic */ com.joyy.hido.setting.databinding.b Ec(ChangePhoneStep1Window r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.base.taskexecutor.i Fc(ChangePhoneStep1Window r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean Ic(ChangePhoneStep1Window r0) {
        return r0.c;
    }

    public static final /* synthetic */ void Jc(ChangePhoneStep1Window r0, boolean r1) {
        r0.c = r1;
    }

    private final void Kc() {
        final Ref$IntRef r0 = new Ref$IntRef();
        final int r2 = 60;
        com.yy.base.taskexecutor.i r1 = com.yy.base.taskexecutor.u.j(new i(r0, this, r2), 1000, true);
        r1.a(60);
        r1.c(this);
        r1.start();
        this.b = r1;
    }

    private static final void Mc(Ref$IntRef r6, ChangePhoneStep1Window r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, "$count");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        boolean r1 = true;
        int r0 = r6.element + 1;
        r6.element = r0;
        PhoneCodeItem r2 = r7.a.c;
        if (r0 < r8) goto L5;
        String r3 = x0.k(R.string.str_button_get_code);
    L6:
        Intrinsics.checkNotNullExpressionValue(r3, "if (count >= interval) {… count)\n                }");
        r2.setButtonContent(r3);
        PhoneCodeItem r9 = r7.a.c;
        if (r6.element >= r8) goto L10;
        r1 = false;
    L10:
        r9.setCodeBtnEnable(r1);
        return;
    L5:
        r3 = x0.l(R.string.login_resend, new Object[]{Integer.valueOf(r8 - r0)});
        goto L6
    }

    private static final void Oc(final String r2, final String r3, final ChangePhoneStep1Window r4, View r5) {
        Intrinsics.checkNotNullParameter(r2, "$countryCode");
        Intrinsics.checkNotNullParameter(r3, "$phoneNum");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        ((com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class)).Go(r2, r3, new ChangePhoneStep1Window$setData$1$1(r4, r2, r3), new ChangePhoneStep1Window$setData$1$2(r4));
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").e("old_phone_verify_send");
        Intrinsics.checkNotNullExpressionValue(r6, "obtain()\n               …(\"old_phone_verify_send\")");
        com.yy.appbase.extensions.e.b(r6);
    }

    private static final void Sc(String r6, String r7, final ChangePhoneStep1Window r8, View r9) {
        Intrinsics.checkNotNullParameter(r6, "$countryCode");
        Intrinsics.checkNotNullParameter(r7, "$phoneNum");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        ((com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class)).TB(r6, r7, r8.a.c.getCode(), ChangePhoneStep1Window$setData$3$1.INSTANCE, new ChangePhoneStep1Window$setData$3$2(r8));
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").e("old_phone_verify_click");
        Intrinsics.checkNotNullExpressionValue(r10, "obtain()\n               …\"old_phone_verify_click\")");
        com.yy.appbase.extensions.e.b(r10);
    }

    public static /* synthetic */ void uc(Context r0, View r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void wc(String r0, String r1, ChangePhoneStep1Window r2, View r3) {
        Oc(r0, r1, r2, r3);
    }

    public static /* synthetic */ void xc(Ref$IntRef r0, ChangePhoneStep1Window r1, int r2) {
        Mc(r0, r1, r2);
    }

    public final void Nc(@NotNull final String r4, @NotNull final String r5) {
        Intrinsics.checkNotNullParameter(r4, "countryCode");
        Intrinsics.checkNotNullParameter(r5, "phoneNum");
        this.a.d.setText('+' + r4 + ' ' + r5);
        this.a.c.setCodeBtnEnable(true);
        this.a.c.setCodeBtnClick(new j(r4, r5, this));
        this.a.c.z3(new a(this));
        this.a.b.setOnClickListener(new k(r4, r5, this));
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.d.e();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.base.taskexecutor.i r0 = this.b;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        this.b = null;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.d.b();
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.d.c();
    }
}
