package com.joyy.hiyo.setting.security.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.country.CountryHelper;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class BindPhoneStep1Window extends DefaultWindow {

    @NotNull
    private final com.joyy.hido.setting.databinding.a a;

    public static final class a implements com.yy.hiyo.login.phone.b {
        final /* synthetic */ BindPhoneStep1Window a;

        a(BindPhoneStep1Window r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.phone.b
        public void a(boolean r2) {
            BindPhoneStep1Window.Ec(this.a).b.setEnabled(r2);
            if (r2 == false) goto L6;
            BindPhoneStep1Window.Ec(this.a).c.w3();
            return;
        }
    }

    public BindPhoneStep1Window(@NotNull final Context r6, @Nullable g0 r7, @Nullable String r8) {
        Intrinsics.checkNotNullParameter(r6, "context");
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
        com.joyy.hido.setting.databinding.a r11 = com.joyy.hido.setting.databinding.a.c(r3, r9, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…indPhoneBinding::inflate)");
        this.a = r11;
        r11.f.setNavOnClickListener(new com.joyy.hiyo.setting.security.ui.a(r6));
        Fc();
        r11.b.setOnClickListener(new b(this, r6));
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
        r11 = com.joyy.hido.setting.databinding.a.c(r12, r9, r1);
        goto L15
    }

    public static /* synthetic */ void Ac(BindPhoneStep1Window r0, View r1) {
        Ic(r0, r1);
    }

    private static final void Bc(Context r0, View r1) {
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

    private static final void Cc(final BindPhoneStep1Window r6, final Context r7, View r8) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$context");
        ((com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class)).vm("", r6.a.c.getCountryCode(), r6.a.c.getPhoneNum(), new BindPhoneStep1Window$2$1(r6), new BindPhoneStep1Window$2$2(r6, r7));
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").e("input_phone_bind_click");
        Intrinsics.checkNotNullExpressionValue(r9, "obtain()\n               …\"input_phone_bind_click\")");
        com.yy.appbase.extensions.e.b(r9);
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").e("bind_phone_send");
        Intrinsics.checkNotNullExpressionValue(r10, "obtain()\n               …tionId(\"bind_phone_send\")");
        com.yy.appbase.extensions.e.b(r10);
    }

    public static final /* synthetic */ com.joyy.hido.setting.databinding.a Ec(BindPhoneStep1Window r0) {
        return r0.a;
    }

    private final void Fc() {
        this.a.c.setCountryClick(new c(this));
        this.a.c.z3(new a(this));
        com.yy.appbase.ui.country.a r0 = com.yy.appbase.ui.country.a.a();
        this.a.c.B3(r0.b, r0.a);
    }

    private static final void Ic(final BindPhoneStep1Window r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.k;
        r3.obj = new d(r1);
        com.yy.framework.core.v.r().v(r3);
    }

    private static final void Jc(BindPhoneStep1Window r1, CountryHelper.CountryInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.c.B3(r2.numberCode, r2.code);
    }

    public static /* synthetic */ void uc(BindPhoneStep1Window r0, Context r1, View r2) {
        Cc(r0, r1, r2);
    }

    public static /* synthetic */ void wc(BindPhoneStep1Window r0, CountryHelper.CountryInfo r1) {
        Jc(r0, r1);
    }

    public static /* synthetic */ void xc(Context r0, View r1) {
        Bc(r0, r1);
    }
}
