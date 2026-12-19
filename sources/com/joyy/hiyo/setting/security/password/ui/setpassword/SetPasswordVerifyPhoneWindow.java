package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.joyy.hiyo.setting.security.password.Question;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.phone.views.PhoneCodeItem;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class SetPasswordVerifyPhoneWindow extends BasePasswordWindow {

    @NotNull
    private final String b;

    @NotNull
    private final List<Question> c;

    @NotNull
    private final Function1<Boolean, Unit> d;

    @NotNull
    private final com.joyy.hido.setting.databinding.x f;

    @Nullable
    private com.yy.base.taskexecutor.i g;
    private boolean h;

    @NotNull
    private final com.joyy.hiyo.setting.security.ui.y i;
    private boolean j;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ SetPasswordVerifyPhoneWindow a;

        public a(SetPasswordVerifyPhoneWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SetPasswordVerifyPhoneWindow.Nc(this.a).invoke(Boolean.FALSE);
        }
    }

    public static final class b implements com.yy.hiyo.login.phone.b {
        final /* synthetic */ SetPasswordVerifyPhoneWindow a;

        b(SetPasswordVerifyPhoneWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.phone.b
        public void a(boolean r2) {
            SetPasswordVerifyPhoneWindow.Mc(this.a).b.setEnabled(r2);
            if (r2 == false) goto L6;
            SetPasswordVerifyPhoneWindow.Mc(this.a).c.v3();
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SetPasswordVerifyPhoneWindow(@NotNull String r10, @NotNull List<Question> r11, @NotNull Function1<? super Boolean, Unit> r12) {
        Intrinsics.checkNotNullParameter(r10, "password");
        Intrinsics.checkNotNullParameter(r11, "questions");
        Intrinsics.checkNotNullParameter(r12, "callback");
        super("SetPasswordVerifyPhone", null, null, null, 14, null);
        this.b = r10;
        this.c = r11;
        this.d = r12;
        ViewGroup r13 = getBaseLayer();
        Context r14 = getContext();
        Intrinsics.checkNotNullExpressionValue(r14, "context");
        boolean r15 = true;
        LayoutInflater r2 = LayoutInflater.from(r14);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r13 == null) goto L6;
        boolean r3 = true;
    L7:
        com.joyy.hido.setting.databinding.x r16 = com.joyy.hido.setting.databinding.x.c(r2, r13, r3);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r16, "bindingInflate(baseLayer…ifyPhoneBinding::inflate)");
        this.f = r16;
        com.joyy.hiyo.setting.security.ui.y r17 = new com.joyy.hiyo.setting.security.ui.y();
        this.i = r17;
        r16.g.setNavOnClickListener(new b0(this));
        r17.d(new AnonymousClass2(this));
        return;
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r14, e);
        LayoutInflater r18 = LayoutInflater.from(r14);
        Intrinsics.checkNotNullExpressionValue(r18, "from(context)");
        if (r13 != null) goto L14;
        r15 = false;
    L14:
        r16 = com.joyy.hido.setting.databinding.x.c(r18, r13, r15);
        goto L15
    }

    public static /* synthetic */ void Cc(String r0, String r1, SetPasswordVerifyPhoneWindow r2, View r3) {
        bd(r0, r1, r2, r3);
    }

    public static /* synthetic */ void Ec(Ref$IntRef r0, SetPasswordVerifyPhoneWindow r1, int r2) {
        Yc(r0, r1, r2);
    }

    public static /* synthetic */ void Fc(String r0, SetPasswordVerifyPhoneWindow r1, View r2) {
        cd(r0, r1, r2);
    }

    public static /* synthetic */ void Ic(SetPasswordVerifyPhoneWindow r0, View r1) {
        Jc(r0, r1);
    }

    private static final void Jc(SetPasswordVerifyPhoneWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Context r4 = r2.getContext();
        if ((r4 instanceof Activity) == false) goto L5;
        Activity r5 = (Activity) r4;
    L6:
        if (r5 == null) goto L9;
        r5.onBackPressed();
    L9:
        if (r2.j == true) goto L12;
        com.yy.base.taskexecutor.u.X(new a(r2), 0);
        return;
    L12:
        return;
    L5:
        r5 = null;
        goto L6
    }

    public static final /* synthetic */ void Kc(SetPasswordVerifyPhoneWindow r0) {
        r0.Vc();
    }

    public static final /* synthetic */ com.joyy.hido.setting.databinding.x Mc(SetPasswordVerifyPhoneWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ Function1 Nc(SetPasswordVerifyPhoneWindow r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.base.taskexecutor.i Oc(SetPasswordVerifyPhoneWindow r0) {
        return r0.g;
    }

    public static final /* synthetic */ boolean Sc(SetPasswordVerifyPhoneWindow r0) {
        return r0.h;
    }

    public static final /* synthetic */ void Tc(SetPasswordVerifyPhoneWindow r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void Uc(SetPasswordVerifyPhoneWindow r0, boolean r1) {
        r0.j = r1;
    }

    private final void Vc() {
        final Ref$IntRef r0 = new Ref$IntRef();
        final int r2 = 60;
        com.yy.base.taskexecutor.i r1 = com.yy.base.taskexecutor.u.j(new y(r0, this, r2), 1000, true);
        r1.a(60);
        r1.c(this);
        r1.start();
        this.g = r1;
    }

    private static final void Yc(Ref$IntRef r6, SetPasswordVerifyPhoneWindow r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, "$count");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        boolean r1 = true;
        int r0 = r6.element + 1;
        r6.element = r0;
        PhoneCodeItem r2 = r7.f.c;
        if (r0 < r8) goto L5;
        String r3 = x0.k(R.string.str_button_get_code);
    L6:
        Intrinsics.checkNotNullExpressionValue(r3, "if (count >= interval) {… count)\n                }");
        r2.setButtonContent(r3);
        PhoneCodeItem r9 = r7.f.c;
        if (r6.element >= r8) goto L10;
        r1 = false;
    L10:
        r9.setCodeBtnEnable(r1);
        return;
    L5:
        r3 = x0.l(R.string.login_resend, new Object[]{Integer.valueOf(r8 - r0)});
        goto L6
    }

    private static final void bd(final String r6, final String r7, final SetPasswordVerifyPhoneWindow r8, View r9) {
        Intrinsics.checkNotNullParameter(r6, "$countryCode");
        Intrinsics.checkNotNullParameter(r7, "$phoneNum");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        ((ISecurityPasswordService) ServiceManagerProxy.getService(ISecurityPasswordService.class)).wr("", r6, r7, new SetPasswordVerifyPhoneWindow$setData$1$1(r8, r6, r7), new SetPasswordVerifyPhoneWindow$setData$1$2(r8));
    }

    private static final void cd(String r7, final SetPasswordVerifyPhoneWindow r8, View r9) {
        Intrinsics.checkNotNullParameter(r7, "$phoneNum");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        ((ISecurityPasswordService) ServiceManagerProxy.getService(ISecurityPasswordService.class)).Kx(r7, r8.f.c.getCode(), r8.b, r8.c, new SetPasswordVerifyPhoneWindow$setData$3$1(r8), new SetPasswordVerifyPhoneWindow$setData$3$2(r8));
    }

    public final void ad(@NotNull final String r4, @NotNull final String r5) {
        Intrinsics.checkNotNullParameter(r4, "countryCode");
        Intrinsics.checkNotNullParameter(r5, "phoneNum");
        this.f.d.setText('+' + r4 + ' ' + r5);
        this.f.c.setCodeBtnEnable(true);
        this.f.c.setCodeBtnClick(new z(r4, r5, this));
        this.f.c.z3(new b(this));
        this.f.b.setOnClickListener(new a0(r5, this));
    }

    @Override // com.joyy.hiyo.setting.security.password.ui.setpassword.BasePasswordWindow, com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.i.e();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.base.taskexecutor.i r0 = this.g;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        this.g = null;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.i.b();
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.i.c();
    }
}
