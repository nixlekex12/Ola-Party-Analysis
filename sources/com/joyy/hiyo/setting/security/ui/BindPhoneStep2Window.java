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
public final class BindPhoneStep2Window extends DefaultWindow {

    @NotNull
    private final com.joyy.hido.setting.databinding.s a;

    @NotNull
    private final y b;

    public static final class a implements com.yy.hiyo.login.phone.b {
        final /* synthetic */ BindPhoneStep2Window a;

        a(BindPhoneStep2Window r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.phone.b
        public void a(boolean r2) {
            BindPhoneStep2Window.Ec(this.a).b.setEnabled(r2);
            if (r2 == false) goto L6;
            BindPhoneStep2Window.Ec(this.a).c.v3();
            return;
        }
    }

    public BindPhoneStep2Window(@Nullable final Context r6, @Nullable g0 r7, @Nullable String r8) {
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
        com.joyy.hido.setting.databinding.s r11 = com.joyy.hido.setting.databinding.s.c(r3, r9, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…PhoneSmsBinding::inflate)");
        this.a = r11;
        y r12 = new y();
        this.b = r12;
        r11.f.setNavOnClickListener(new f(r6));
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
        r11 = com.joyy.hido.setting.databinding.s.c(r13, r9, r1);
        goto L15
    }

    public static /* synthetic */ void Ac(Context r0, View r1) {
        Bc(r0, r1);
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

    public static final /* synthetic */ void Cc(BindPhoneStep2Window r0) {
        r0.Fc();
    }

    public static final /* synthetic */ com.joyy.hido.setting.databinding.s Ec(BindPhoneStep2Window r0) {
        return r0.a;
    }

    private final void Fc() {
        final Ref$IntRef r0 = new Ref$IntRef();
        final int r2 = 60;
        com.yy.base.taskexecutor.i r1 = com.yy.base.taskexecutor.u.j(new e(r0, this, r2), 1000, true);
        r1.a(60);
        r1.c(this);
        r1.start();
    }

    private static final void Ic(Ref$IntRef r6, BindPhoneStep2Window r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, "$count");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        boolean r1 = true;
        int r0 = r6.element + 1;
        r6.element = r0;
        PhoneCodeItem r2 = r7.a.c;
        if (r0 < r8) goto L5;
        String r3 = x0.k(R.string.str_button_get_code);
    L6:
        Intrinsics.checkNotNullExpressionValue(r3, "if (count >= interval) {…al - count)\n            }");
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

    private static final void Kc(String r6, String r7, final BindPhoneStep2Window r8, View r9) {
        Intrinsics.checkNotNullParameter(r6, "$countryCode");
        Intrinsics.checkNotNullParameter(r7, "$phoneNum");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        ((com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class)).vm("", r6, r7, new BindPhoneStep2Window$setData$1$1(r8), new BindPhoneStep2Window$setData$1$2(r8));
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").e("bind_phone_send");
        Intrinsics.checkNotNullExpressionValue(r10, "obtain()\n               …tionId(\"bind_phone_send\")");
        com.yy.appbase.extensions.e.b(r10);
    }

    private static final void Mc(String r7, String r8, final BindPhoneStep2Window r9, View r10) {
        Intrinsics.checkNotNullParameter(r7, "$countryCode");
        Intrinsics.checkNotNullParameter(r8, "$phoneNum");
        Intrinsics.checkNotNullParameter(r9, "this$0");
        ((com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class)).Kz("", r7, r8, r9.a.c.getCode(), new BindPhoneStep2Window$setData$3$1(r9), new BindPhoneStep2Window$setData$3$2(r9));
    }

    public static /* synthetic */ void uc(String r0, String r1, BindPhoneStep2Window r2, View r3) {
        Kc(r0, r1, r2, r3);
    }

    public static /* synthetic */ void wc(Ref$IntRef r0, BindPhoneStep2Window r1, int r2) {
        Ic(r0, r1, r2);
    }

    public static /* synthetic */ void xc(String r0, String r1, BindPhoneStep2Window r2, View r3) {
        Mc(r0, r1, r2, r3);
    }

    public final void Jc(@NotNull final String r11, @NotNull final String r12, boolean r13) {
        Intrinsics.checkNotNullParameter(r11, "countryCode");
        Intrinsics.checkNotNullParameter(r12, "phoneNum");
        this.a.d.setText('+' + r11 + ' ' + r12);
        this.a.c.setCodeBtnEnable(r13 ^ true);
        if (r13 == false) goto L5;
        PhoneCodeItem r4 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.codeItem");
        PhoneCodeItem.J3(r4, false, x0.l(R.string.login_code_has_sent_tips, new Object[]{'+' + r11 + ' ' + r12}), null, 4, null);
        Fc();
    L5:
        this.a.c.setCodeBtnClick(new g(r11, r12, this));
        this.a.c.z3(new a(this));
        this.a.b.setOnClickListener(new h(r11, r12, this));
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.b.e();
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.b.b();
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.b.c();
    }
}
