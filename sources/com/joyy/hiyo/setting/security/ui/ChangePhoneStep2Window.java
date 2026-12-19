package com.joyy.hiyo.setting.security.ui;

import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.account.LoginTypeData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.country.CountryHelper;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.login.phone.views.PhoneCodeItem;
import com.yy.hiyo.login.phone.views.PhoneNumberItem;
import com.yy.hiyo.login.security.setting.BindItem;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class ChangePhoneStep2Window extends DefaultWindow {

    @NotNull
    private final com.joyy.hido.setting.databinding.m a;
    private boolean b;

    @Nullable
    private com.yy.base.taskexecutor.i c;

    @NotNull
    private final y d;

    public static final class a implements com.yy.hiyo.login.phone.b {
        final /* synthetic */ ChangePhoneStep2Window a;

        a(ChangePhoneStep2Window r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.phone.b
        public void a(boolean r3) {
            YYTextView r0 = ChangePhoneStep2Window.Ic(this.a).b;
            if (r3 == true) goto L5;
        L7:
            boolean r1 = false;
        L8:
            r0.setEnabled(r1);
            if (ChangePhoneStep2Window.Jc(this.a) != null) goto L11;
            ChangePhoneStep2Window.Ic(this.a).c.setCodeBtnEnable(r3);
        L11:
            if (r3 == false) goto L14;
            ChangePhoneStep2Window.Ic(this.a).d.w3();
            return;
        L14:
            return;
        L5:
            if (ChangePhoneStep2Window.Ic(this.a).c.y3() == false) goto L7;
            r1 = true;
            goto L8
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ ChangePhoneStep2Window a;

        public b(ChangePhoneStep2Window r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PhoneNumberItem r0 = ChangePhoneStep2Window.Ic(this.a).d;
            Context r1 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r1, "context");
            r0.O(r1);
        }
    }

    public static final class c implements com.yy.hiyo.login.phone.b {
        final /* synthetic */ ChangePhoneStep2Window a;

        c(ChangePhoneStep2Window r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.phone.b
        public void a(boolean r3) {
            if (ChangePhoneStep2Window.Jc(this.a) != null) goto L5;
            ChangePhoneStep2Window.Ic(this.a).c.setCodeBtnEnable(r3);
        L5:
            YYTextView r0 = ChangePhoneStep2Window.Ic(this.a).b;
            if (r3 == true) goto L8;
        L12:
            boolean r1 = false;
        L13:
            r0.setEnabled(r1);
            if (r3 == false) goto L17;
            ChangePhoneStep2Window.Ic(this.a).d.w3();
            return;
        L17:
            return;
        L8:
            if (ChangePhoneStep2Window.Kc(this.a) == false) goto L12;
            if (ChangePhoneStep2Window.Ic(this.a).c.y3() == false) goto L12;
            r1 = true;
            goto L13
        }
    }

    public static final class d implements com.yy.hiyo.login.phone.b {
        final /* synthetic */ ChangePhoneStep2Window a;

        d(ChangePhoneStep2Window r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.phone.b
        public void a(boolean r3) {
            YYTextView r0 = ChangePhoneStep2Window.Ic(this.a).b;
            if (r3 == true) goto L5;
        L9:
            boolean r1 = false;
        L10:
            r0.setEnabled(r1);
            if (r3 == false) goto L14;
            ChangePhoneStep2Window.Ic(this.a).c.v3();
            return;
        L14:
            return;
        L5:
            if (ChangePhoneStep2Window.Kc(this.a) == false) goto L9;
            if (ChangePhoneStep2Window.Ic(this.a).d.y3() == false) goto L9;
            r1 = true;
            goto L10
        }
    }

    public ChangePhoneStep2Window(@Nullable Context r5, @Nullable g0 r6, @Nullable String r7) {
        super(r5, r6, r7);
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        boolean r10 = true;
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r3 = true;
    L7:
        com.joyy.hido.setting.databinding.m r11 = com.joyy.hido.setting.databinding.m.c(r2, r8, r3);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…NewPhoneBinding::inflate)");
        this.a = r11;
        y r12 = new y();
        this.d = r12;
        r11.g.setNavOnClickListener(new m());
        r11.c.setCodeBtnEnable(false);
        Tc();
        r12.d(new AnonymousClass2(this));
        return;
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r13 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        if (r8 != null) goto L14;
        r10 = false;
    L14:
        r11 = com.joyy.hido.setting.databinding.m.c(r13, r8, r10);
        goto L15
    }

    public static /* synthetic */ void Ac(ChangePhoneStep2Window r0, View r1) {
        Uc(r0, r1);
    }

    public static /* synthetic */ void Bc(ChangePhoneStep2Window r0, CountryHelper.CountryInfo r1) {
        Vc(r0, r1);
    }

    public static /* synthetic */ void Cc(String r0, ChangePhoneStep2Window r1, View r2) {
        ad(r0, r1, r2);
    }

    private static final void Ec(View r0) {
        ((com.yy.hiyo.login.security.setting.d) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.d.class)).sy();
    }

    public static final /* synthetic */ void Fc(ChangePhoneStep2Window r0) {
        r0.Oc();
    }

    public static final /* synthetic */ com.joyy.hido.setting.databinding.m Ic(ChangePhoneStep2Window r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.base.taskexecutor.i Jc(ChangePhoneStep2Window r0) {
        return r0.c;
    }

    public static final /* synthetic */ boolean Kc(ChangePhoneStep2Window r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean Mc(ChangePhoneStep2Window r0) {
        return r0.Yc();
    }

    public static final /* synthetic */ void Nc(ChangePhoneStep2Window r0, boolean r1) {
        r0.b = r1;
    }

    private final void Oc() {
        final Ref$IntRef r0 = new Ref$IntRef();
        final int r2 = 60;
        com.yy.base.taskexecutor.i r1 = com.yy.base.taskexecutor.u.j(new n(r0, this, r2), 1000, true);
        r1.a(60);
        r1.c(this);
        r1.start();
        this.c = r1;
    }

    private static final void Sc(Ref$IntRef r6, ChangePhoneStep2Window r7, int r8) {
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
        if (r6.element < r8) goto L9;
        com.yy.base.logger.m.l("AccountSecurity.ChangePhoneStep2Window", "autoTickCodeBtn end", new Object[0]);
        r7.c = null;
    L9:
        PhoneCodeItem r9 = r7.a.c;
        if (r6.element >= r8) goto L13;
        r1 = false;
    L13:
        r9.setCodeBtnEnable(r1);
        return;
    L5:
        r3 = x0.l(R.string.login_resend, new Object[]{Integer.valueOf(r8 - r0)});
        goto L6
    }

    private final void Tc() {
        this.a.d.setCountryClick(new q(this));
        this.a.d.z3(new a(this));
        com.yy.appbase.ui.country.a r0 = com.yy.appbase.ui.country.a.a();
        this.a.d.B3(r0.b, r0.a);
    }

    private static final void Uc(final ChangePhoneStep2Window r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.k;
        r3.obj = new r(r1);
        com.yy.framework.core.v.r().v(r3);
    }

    private static final void Vc(ChangePhoneStep2Window r1, CountryHelper.CountryInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.d.B3(r2.numberCode, r2.code);
    }

    private final boolean Yc() {
        Iterator<T> r0 = ((com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class)).M().getBindList().iterator();
    L3:
        String r2 = null;
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (((BindItem) r1).getType() != LoginTypeData.PHONE) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L3;
    L12:
        BindItem r4 = (BindItem) r1;
        StringBuilder r5 = new StringBuilder();
        if (r4 == null) goto L15;
        String r6 = r4.getCountryCode();
    L16:
        String r7 = "";
        if (r6 != null) goto L19;
        r6 = "";
    L19:
        r5.append(r6);
        if (r4 == null) goto L22;
        r2 = r4.getPhoneNum();
    L22:
        if (r2 == null) goto L25;
        r7 = r2;
    L25:
        r5.append(r7);
        return Intrinsics.c(r5.toString(), this.a.d.getCountryCode() + this.a.d.getPhoneNum());
    L15:
        r6 = null;
        goto L16
    L8:
        r3 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    private static final void ad(String r6, final ChangePhoneStep2Window r7, View r8) {
        Intrinsics.checkNotNullParameter(r6, "$bindSessionKey");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        ((com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class)).vm(r6, r7.a.d.getCountryCode(), r7.a.d.getPhoneNum(), new ChangePhoneStep2Window$setData$1$1(r7), new ChangePhoneStep2Window$setData$1$2(r7));
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").e("phone_change_new_send");
        Intrinsics.checkNotNullExpressionValue(r9, "obtain()\n               …(\"phone_change_new_send\")");
        com.yy.appbase.extensions.e.b(r9);
    }

    private static final void bd(String r7, final ChangePhoneStep2Window r8, View r9) {
        Intrinsics.checkNotNullParameter(r7, "$bindSessionKey");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        ((com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class)).Kz(r7, r8.a.d.getCountryCode(), r8.a.d.getPhoneNum(), r8.a.c.getCode(), new ChangePhoneStep2Window$setData$4$1(r8), new ChangePhoneStep2Window$setData$4$2(r8));
    }

    public static /* synthetic */ void uc(Ref$IntRef r0, ChangePhoneStep2Window r1, int r2) {
        Sc(r0, r1, r2);
    }

    public static /* synthetic */ void wc(View r0) {
        Ec(r0);
    }

    public static /* synthetic */ void xc(String r0, ChangePhoneStep2Window r1, View r2) {
        bd(r0, r1, r2);
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.base.taskexecutor.u.X(new b(this), 500);
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.d.e();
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

    public final void setData(@NotNull final String r3) {
        Intrinsics.checkNotNullParameter(r3, "bindSessionKey");
        this.a.c.setCodeBtnClick(new o(r3, this));
        this.a.d.z3(new c(this));
        this.a.c.z3(new d(this));
        this.a.b.setOnClickListener(new p(r3, this));
    }
}
