package com.yy.hiyo.login.basicprofile;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.service.EmptyWindow;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.LoginTypeConfigData;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.databinding.x;
import com.yy.hiyo.login.security.route.BaseLoginWindow;
import com.yy.hiyo.login.v0;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class SetPwdWindow extends BaseLoginWindow {

    @NotNull
    private final Function0<Unit> b;

    @NotNull
    private final x c;

    @NotNull
    private final kotlin.j d;

    public static final class a implements com.yy.hiyo.login.phone.b {
        final /* synthetic */ SetPwdWindow a;

        a(SetPwdWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.phone.b
        public void a(boolean r2) {
            SetPwdWindow.Fc(this.a).b.setEnabled(r2);
        }
    }

    public SetPwdWindow(@NotNull Function0<Unit> r10) {
        Intrinsics.checkNotNullParameter(r10, "onFinish");
        super("SetPwdProfile", null, null, null, 14, null);
        this.b = r10;
        ViewGroup r11 = getBaseLayer();
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        boolean r2 = false;
        LayoutInflater r4 = LayoutInflater.from(r1);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L9
        if (r11 == null) goto L6;
        boolean r5 = true;
    L7:
        x r12 = x.c(r4, r11, r5);     // Catch: Exception -> L9
    L14:
        Intrinsics.checkNotNullExpressionValue(r12, "bindingInflate(baseLayer…dProfileBinding::inflate)");
        this.c = r12;
        com.yy.hiyo.login.base.utils.a.a.d(true);
        r12.c.J3(new a(this));
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LOGIN_TYPE_CONFIG);
        if ((r0 instanceof LoginTypeConfigData) == false) goto L17;
        LoginTypeConfigData r3 = (LoginTypeConfigData) r0;
    L18:
        Jc(r3);
        r12.f.setOnClickListener(new k(this));
        com.yy.weight.extensions.k.k(r12.b, 0, new AnonymousClass3(this), 1, null);
        this.d = kotlin.k.b(new SetPwdWindow$source$2(this));
        return;
    L17:
        r3 = null;
        goto L18
    L6:
        r5 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r6 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");
        if (r11 == null) goto L13;
        r2 = true;
    L13:
        r12 = x.c(r6, r11, r2);
        goto L14
    }

    public static /* synthetic */ void Cc(SetPwdWindow r0, View r1) {
        Ec(r0, r1);
    }

    private static final void Ec(SetPwdWindow r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        v0.l("set_password_pg_set_skip_click", j0.k(new Pair[]{o.a("uid", String.valueOf(com.yy.appbase.account.b.n())), o.a("password_set_source", r3.getSource())}));
        EmptyWindow.Ac(r3, false, 1, null);
        r3.b.invoke();
    }

    public static final /* synthetic */ x Fc(SetPwdWindow r0) {
        return r0.c;
    }

    public static final /* synthetic */ String Ic(SetPwdWindow r0) {
        return r0.getSource();
    }

    private final void Jc(LoginTypeConfigData r4) {
        String r0 = x0.k(R.string.login_phone_password_rule_notice);
        String r1 = "(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}";
        if (r4 != null) goto L5;
    L10:
        this.c.c.K3(r1, r0);
        return;
    L5:
        if (p1.G(r4.passwordRule) == false) goto L8;
        r1 = r4.passwordRule;
    L8:
        if (p1.G(r4.passwrodRuleDesc) == false) goto L10;
        r0 = r4.passwrodRuleDesc;
        goto L10
    }

    private final String getSource() {
        return (String) this.d.getValue();
    }

    @NotNull
    public final Function0<Unit> getOnFinish() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        com.yy.hiyo.login.base.utils.a.a.d(false);
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        v0.l("set_password_pg_show", j0.k(new Pair[]{o.a("uid", String.valueOf(com.yy.appbase.account.b.n())), o.a("password_set_source", getSource())}));
    }
}
