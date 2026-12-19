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
import com.yy.hiyo.login.security.setting.BindItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class UnbindOtherStep1Window extends DefaultWindow {

    @NotNull
    private final com.joyy.hido.setting.databinding.a0 a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    public static final class a implements com.yy.hiyo.login.phone.b {
        final /* synthetic */ UnbindOtherStep1Window a;

        a(UnbindOtherStep1Window r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.phone.b
        public void a(boolean r2) {
            UnbindOtherStep1Window.Ec(this.a).b.setEnabled(r2);
            if (r2 == false) goto L6;
            UnbindOtherStep1Window.Ec(this.a).c.v3();
            return;
        }
    }

    public UnbindOtherStep1Window(@Nullable final Context r6, @Nullable g0 r7, @Nullable String r8) {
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
        com.joyy.hido.setting.databinding.a0 r11 = com.joyy.hido.setting.databinding.a0.c(r3, r9, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…ifyPhoneBinding::inflate)");
        this.a = r11;
        this.b = "";
        this.c = "";
        r11.g.setNavOnClickListener(new c0(r6));
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r12 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        if (r9 != null) goto L14;
        r1 = false;
    L14:
        r11 = com.joyy.hido.setting.databinding.a0.c(r12, r9, r1);
        goto L15
    }

    public static /* synthetic */ void Ac(UnbindOtherStep1Window r0, String r1, View r2) {
        Mc(r0, r1, r2);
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

    public static final /* synthetic */ void Cc(UnbindOtherStep1Window r0) {
        r0.Ic();
    }

    public static final /* synthetic */ com.joyy.hido.setting.databinding.a0 Ec(UnbindOtherStep1Window r0) {
        return r0.a;
    }

    public static final /* synthetic */ void Fc(UnbindOtherStep1Window r0, BindItem r1) {
        r0.Sc(r1);
    }

    private final void Ic() {
        final Ref$IntRef r0 = new Ref$IntRef();
        final int r2 = 60;
        com.yy.base.taskexecutor.i r1 = com.yy.base.taskexecutor.u.j(new z(r0, this, r2), 1000, true);
        r1.a(60);
        r1.c(this);
        r1.start();
    }

    private static final void Jc(Ref$IntRef r6, UnbindOtherStep1Window r7, int r8) {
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

    private static final void Mc(final UnbindOtherStep1Window r1, final String r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$phoneNum");
        ((com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class)).Q8(new UnbindOtherStep1Window$setData$1$1(r1, r2), new UnbindOtherStep1Window$setData$1$2(r1));
    }

    private static final void Nc(UnbindOtherStep1Window r0, BindItem r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$otherItem");
        r0.Oc(r1);
    }

    private final void Oc(final BindItem r11) {
        String r1 = x0.l(R.string.tips_account_security_other_unbind_confirm, new Object[]{r11.getTitle()});
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_…confirm, otherItem.title)");
        String r2 = x0.k(R.string.dialog_btn_yes);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.dialog_btn_yes)");
        Function0<Unit> r3 = new UnbindOtherStep1Window$showConfirmDialog$1(this, r11);
        String r4 = x0.k(R.string.dialog_btn_no);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.dialog_btn_no)");
        u r9 = new u(r1, r2, r3, r4, new UnbindOtherStep1Window$showConfirmDialog$2(this), false, 32, null);
        Context r12 = getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "context");
        r9.e(r12);
    }

    private final void Sc(final BindItem r11) {
        ((com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class)).Bf(r11.getType(), r11.getOpenId(), r11.getOpenKey(), r11.getOpenSource(), this.a.c.getCode(), this.b + this.c, new UnbindOtherStep1Window$unbindOther$1(r11), new UnbindOtherStep1Window$unbindOther$2(this, r11));
    }

    public static /* synthetic */ void uc(UnbindOtherStep1Window r0, BindItem r1, View r2) {
        Nc(r0, r1, r2);
    }

    public static /* synthetic */ void wc(Context r0, View r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void xc(Ref$IntRef r0, UnbindOtherStep1Window r1, int r2) {
        Jc(r0, r1, r2);
    }

    public final void Kc(@NotNull String r4, @NotNull final String r5, @NotNull final BindItem r6) {
        Intrinsics.checkNotNullParameter(r4, "countryCode");
        Intrinsics.checkNotNullParameter(r5, "phoneNum");
        Intrinsics.checkNotNullParameter(r6, "otherItem");
        this.b = r4;
        this.c = r5;
        this.a.d.setText('+' + r4 + ' ' + r5);
        this.a.c.setCodeBtnEnable(true);
        this.a.c.setCodeBtnClick(new a0(this, r5));
        this.a.c.z3(new a(this));
        this.a.b.setOnClickListener(new b0(this, r6));
    }
}
