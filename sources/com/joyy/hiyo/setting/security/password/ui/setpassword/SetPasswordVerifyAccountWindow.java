package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.joyy.hiyo.setting.security.password.Question;
import com.yy.appbase.account.LoginTypeData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.login.security.setting.BindItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class SetPasswordVerifyAccountWindow extends BasePasswordWindow {

    @NotNull
    private final String b;

    @NotNull
    private final List<Question> c;

    @NotNull
    private final com.joyy.hido.setting.databinding.y d;

    public SetPasswordVerifyAccountWindow(@NotNull String r10, @NotNull List<Question> r11) {
        Intrinsics.checkNotNullParameter(r10, "password");
        Intrinsics.checkNotNullParameter(r11, "questions");
        super("SetPasswordVerifyAccount", null, null, null, 14, null);
        this.b = r10;
        this.c = r11;
        ViewGroup r12 = getBaseLayer();
        Context r13 = getContext();
        Intrinsics.checkNotNullExpressionValue(r13, "context");
        LayoutInflater r3 = LayoutInflater.from(r13);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r12 == null) goto L6;
        boolean r4 = true;
    L7:
        com.joyy.hido.setting.databinding.y r14 = com.joyy.hido.setting.databinding.y.c(r3, r12, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r14, "bindingInflate(baseLayer…PasswordBinding::inflate)");
        this.d = r14;
        ((com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class)).I7(new AnonymousClass1(this));
        com.joyy.hiyo.setting.a.a("first_securitypassword_set_pg_show", new Pair[]{kotlin.o.a("first_securitypassword_set_pg_show_source", String.valueOf(((com.joyy.hiyo.setting.security.password.b) ServiceManagerProxy.getService(com.joyy.hiyo.setting.security.password.b.class)).ef().getSource()))});
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r13, e);
        LayoutInflater r15 = LayoutInflater.from(r13);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        if (r12 == null) goto L13;
        boolean r0 = true;
    L14:
        r14 = com.joyy.hido.setting.databinding.y.c(r15, r12, r0);
        goto L15
    L13:
        r0 = false;
        goto L14
    }

    public static /* synthetic */ void Cc(BindItem r0, SetPasswordVerifyAccountWindow r1, View r2) {
        Ic(r0, r1, r2);
    }

    public static final /* synthetic */ void Ec(SetPasswordVerifyAccountWindow r0, List r1) {
        r0.Fc(r1);
    }

    private final void Fc(List<BindItem> r6) {
        this.d.b.removeAllViews();
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        final BindItem r0 = (BindItem) r7.next();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        SetSecurityPasswordItemView r1 = new SetSecurityPasswordItemView(r2, null, 2, null);
        r1.setData(r0);
        r1.setOnClickListener(new x(r0, this));
        this.d.b.addView(r1);
        goto L4
    }

    private static final void Ic(final BindItem r2, SetPasswordVerifyAccountWindow r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "$data");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        LoginTypeData r0 = r2.getType();
        LoginTypeData r1 = LoginTypeData.PHONE;
        com.joyy.hiyo.setting.security.password.a r5 = ((com.joyy.hiyo.setting.security.password.b) ServiceManagerProxy.getService(com.joyy.hiyo.setting.security.password.b.class)).ef();
        if (r0 != r1) goto L5;
        r5.c(r3.b, r3.c, r2, new SetPasswordVerifyAccountWindow$onBindListChanged$1$1$1(r2));
        return;
    L5:
        r5.f(r3.b, r3.c, r2, new SetPasswordVerifyAccountWindow$onBindListChanged$1$1$2(r2));
    }
}
