package com.yy.hiyo.login.phone;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import androidx.annotation.Nullable;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.yy.appbase.abtest.localab.LocalAB;
import com.yy.appbase.account.LoginTypeData;
import com.yy.appbase.growth.l;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.country.CountryHelper;
import com.yy.appbase.ui.country.CountrySelectWindow;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.LoginTypeConfigData;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.j1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.m;
import com.yy.hiyo.login.account.n;
import com.yy.hiyo.login.account.o;
import com.yy.hiyo.login.account.p;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.phone.windows.PhoneLoginWindow;
import com.yy.hiyo.login.s0;
import com.yy.hiyo.login.v0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class h extends com.yy.hiyo.login.b implements com.yy.hiyo.login.phone.c, com.yy.hiyo.login.phone.windows.c.d {
    private PhoneLoginWindow h;
    private CountrySelectWindow i;
    private WeakReference<PhoneLoginWindow> j;
    private p k;
    private long l;
    private String m;
    private int n;
    private boolean o;
    private com.yy.hiyo.login.phone.hint.c p;
    private com.yy.hiyo.login.phone.hint.a q;
    private int r;
    private CountDownTimer s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;

    class a implements com.yy.hiyo.login.request.d {
        final /* synthetic */ com.yy.hiyo.login.bean.f a;
        final /* synthetic */ h b;

        a(h r1, com.yy.hiyo.login.bean.f r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.login.request.d
        public void a(boolean r5) {
            com.yy.base.featurelog.c.i("start phone login request sms code success", 1);
            com.yy.base.featurelog.d.b("FTLoginPhone", "start phone login request sms code success", new Object[0]);
            if (h.LO(this.b) != 8) goto L10;
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "ready_receive_code");
            if (r5 == false) goto L7;
            String r6 = "1";
        L8:
            com.yy.yylite.commonbase.hiido.i.O(r0.p("code_source", r6).p("phone_number", this.b.tO()));
            goto L10
        L7:
            r6 = "2";
        L10:
            if (h.MO(this.b) != null) goto L12;
        L14:
            this.b.getDialogLinkManager().a();
            CountryHelper.CountryInfo r7 = this.b.OP(h.aP(this.b).c() + h.aP(this.b).f());
            if (r7 == null) goto L17;
            h.aP(this.b).h(r7.numberCode);
            h.aP(this.b).g(r7.code);
            m.q().T(h.aP(this.b));
        L17:
            h.bP(this.b, this.a);
            return;
        L12:
            if (h.XO(this.b).jL() == null) goto L14;
            h.ZO(this.b).jL().G(true, "");
            goto L14
        }

        @Override // com.yy.hiyo.login.request.d
        public void b(String r5, String r6, String r7) {
            String r0 = "start phone login request sms code error errorCode = " + r5 + "  errorDescription = " + r6;
            com.yy.base.featurelog.c.i(r0, 0);
            com.yy.base.featurelog.d.b("FTLoginPhone", r0, new Object[0]);
            if (h.cP(this.b) != null) goto L5;
        L7:
            this.b.getDialogLinkManager().a();
            h.fP(this.b, r5, r6, r7, this.a);
            return;
        L5:
            if (h.dP(this.b).jL() == null) goto L7;
            h.eP(this.b).jL().G(false, r5);
            goto L7
        }
    }

    class b implements com.yy.hiyo.loginrequest.i {
        final /* synthetic */ com.yy.hiyo.login.bean.g a;
        final /* synthetic */ long b;
        final /* synthetic */ h c;

        b(h r1, com.yy.hiyo.login.bean.g r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(n r11) {
            if ((r11 instanceof o) == false) goto L5;
            o r12 = (o) r11;
            r12.v = this.a.f();
            h.NO(this.c, this.a, this.b, r12);
            return;
        L5:
            h.OO(this.c, this.a, this.b, "114", "");
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r7, String r8, String r9) {
            h.OO(this.c, this.a, this.b, r7, r8);
        }
    }

    class c implements com.yy.hiyo.loginrequest.i {
        final /* synthetic */ com.yy.hiyo.login.bean.g a;
        final /* synthetic */ long b;
        final /* synthetic */ h c;

        c(h r1, com.yy.hiyo.login.bean.g r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(n r11) {
            if ((r11 instanceof o) == false) goto L5;
            o r12 = (o) r11;
            r12.v = this.a.f();
            h.NO(this.c, this.a, this.b, r12);
            return;
        L5:
            h.OO(this.c, this.a, this.b, "114", "");
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r7, String r8, String r9) {
            h.OO(this.c, this.a, this.b, r7, r8);
        }
    }

    class d implements com.yy.hiyo.loginrequest.i {
        final /* synthetic */ com.yy.hiyo.login.bean.g a;
        final /* synthetic */ long b;
        final /* synthetic */ h c;

        d(h r1, com.yy.hiyo.login.bean.g r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(n r11) {
            if ((r11 instanceof o) == false) goto L5;
            o r12 = (o) r11;
            r12.v = this.a.f();
            h.NO(this.c, this.a, this.b, r12);
            return;
        L5:
            h.OO(this.c, this.a, this.b, "114", "");
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r7, String r8, String r9) {
            h.OO(this.c, this.a, this.b, r7, r8);
        }
    }

    class e implements com.yy.hiyo.loginrequest.i {
        final /* synthetic */ com.yy.hiyo.login.bean.g a;
        final /* synthetic */ h b;

        e(h r1, com.yy.hiyo.login.bean.g r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(n r4) {
            if ((r4 instanceof o) == false) goto L5;
            ToastUtils.n(h.PO(this.b), h.QO(this.b).getString(R.string.login_phone_pwd_done_title));
            o r5 = (o) r4;
            r5.v = this.a.f();
            h.RO(this.b, r5);
            return;
        L5:
            h.SO(this.b, this.a, "114", "");
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r2, String r3, String r4) {
            h.SO(this.b, this.a, r2, r3);
        }
    }

    class f implements com.yy.hiyo.loginrequest.i {
        final /* synthetic */ com.yy.hiyo.login.bean.g a;
        final /* synthetic */ h b;

        f(h r1, com.yy.hiyo.login.bean.g r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(n r4) {
            if ((r4 instanceof o) == false) goto L5;
            ToastUtils.n(h.TO(this.b), h.UO(this.b).getString(R.string.login_phone_pwd_done_title));
            o r5 = (o) r4;
            r5.v = this.a.f();
            h.RO(this.b, r5);
            return;
        L5:
            h.SO(this.b, this.a, "114", "");
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r2, String r3, String r4) {
            h.SO(this.b, this.a, r2, r3);
        }
    }

    class g extends CountDownTimer {
        final /* synthetic */ h a;

        g(h r1, long r2, long r4) {
            this.a = r1;
            super(r2, r4);
        }

        public static /* synthetic */ void a(g r0, long r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(long r7) {
            PhoneLoginWindow r0 = h.YO(this.a);
            if (r0 == null) goto L6;
            r0.re(x0.l(R.string.login_resend, new Object[]{Long.valueOf(r7 / 1000)}));
            v.r().e(l.g, new com.yy.hiyo.login.growth.a(r7, r0));
            return;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            boolean r1 = false;
            h.VO(this.a, false);
            h r0 = this.a;
            if (com.yy.appbase.account.b.n() > 0) goto L5;
        L6:
            r1 = true;
        L7:
            h.WO(r0, r1);
            return;
        L5:
            if (com.yy.appbase.account.b.r() == false) goto L7;
            goto L6
        }

        @Override // android.os.CountDownTimer
        public void onTick(final long r3) {
            h.VO(this.a, true);
            u.W(new i(this, r3));
        }
    }

    public h(com.yy.framework.core.m r2, com.yy.hiyo.login.e r3, JLoginTypeInfo r4) {
        super(r2, r3, r4, 2);
        this.k = new p();
        this.l = -1;
        this.n = -1;
        this.o = false;
        this.r = 0;
        this.t = true;
        this.u = false;
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(a0.G0, this);
    }

    private void AP(com.yy.hiyo.login.bean.g r7, String r8, String r9) {
        String r10 = "start phone pwd set fail, errorCode: " + r8;
        boolean r0 = false;
        com.yy.base.featurelog.c.i(r10, 0);
        com.yy.base.featurelog.d.b("FTLoginPhone", r10, new Object[0]);
        String r11 = x0.k(R.string.login_phone_password_set_fail_warning);
        String r2 = "4";
        if (p1.m(r8, "119") == false) goto L8;
        int r12 = R.string.login_code_invalid_check_tips;
    L5:
        r11 = x0.k(r12);
        r2 = "6";
    L6:
        boolean r1 = true;
    L25:
        if (r7 == null) goto L37;
        com.yy.hiyo.login.bean.f r4 = r7.a();
        if (r4 == null) goto L29;
        boolean r13 = r4.b(r8, r11, "");
    L31:
        if (r7.f() != 5) goto L34;
        v0.D(false, r2);
    L36:
        r0 = r13;
        goto L37
    L34:
        if (r7.f() != 6) goto L36;
        v0.C(false, r2);
        goto L36
    L29:
        r13 = false;
    L37:
        if (r0 == true) goto L42;
        if (r1 == false) goto L40;
        com.yy.appbase.ui.toast.h.c(r11, 1);
        return;
    L40:
        j1.e(this.mContext, r11);
        return;
    L42:
        return;
    L8:
        if (p1.m(r8, "120") == false) goto L11;
        r12 = R.string.login_phone_code_invalid_tips;
        goto L5
    L11:
        if (p1.k("20105", r8) == false) goto L15;
        int r14 = R.string.login_phone_pwd_error_excess_warning_three;
    L13:
        r11 = x0.k(r14);
        goto L6
    L15:
        if (p1.k("20106", r8) == false) goto L18;
        r14 = R.string.login_phone_pwd_error_excess_warning_ten;
        goto L13
    L18:
        if (p1.k("30001", r8) == false) goto L21;
        r11 = x0.k(R.string.login_phone_pwd_error_risk_warning);
        r2 = "5";
        goto L6
    L21:
        if (p1.k("20104", r8) == false) goto L23;
        r11 = x0.k(R.string.login_phone_old_invalid_warning);
        r2 = "0";
    L24:
        r1 = false;
        goto L25
    L23:
        r2 = "6";
        goto L24
    }

    private void BP(o r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        com.yy.base.logger.m.m("PhoneLoginController", "handleSetPwdSuccess data: " + r7, new Object[0]);
        com.yy.base.featurelog.c.i("start phone pwd set success", 1);
        com.yy.base.featurelog.d.b("FTLoginPhone", "start phone pwd set success", new Object[0]);
        if (p1.G(r7.u) == true) goto L7;
    L9:
        PP(true);
        int r8 = r7.v;
        if (r8 != 5) goto L13;
        v0.D(true, null);
        return;
    L13:
        if (r8 != 6) goto L17;
        v0.C(true, null);
        return;
    L17:
        return;
    L7:
        if (r7.b <= 0) goto L9;
        p r0 = m.q().r(r7.b);
        r0.j(r7.u);
        r0.i(r7.q);
        m.q().S(r7.b, r0);
        goto L9
    }

    private void CP() {
        com.yy.base.logger.m.l(nP(), "initSmsRetriever", new Object[0]);
    L7:
        th = move-exception;
        com.yy.base.logger.m.e("PhoneLoginController", th);
        return;
    L4:
        if (this.q != null) goto L12;
        com.yy.hiyo.login.phone.hint.a r0 = new com.yy.hiyo.login.phone.hint.a();     // Catch: Throwable -> L7
        this.q = r0;     // Catch: Throwable -> L7
        r0.c(new com.yy.hiyo.login.phone.e(this));     // Catch: Throwable -> L7
        this.q.d();     // Catch: Throwable -> L7
        return;
    }

    private boolean FP() {
        com.yy.base.logger.m.l(nP(), "isNeedPhoneNum phoneNum %s", new Object[]{mP()});
        return r.e(mP());
    }

    private void G() {
        long r0 = this.l;
        m r1 = m.q();
        if (r0 <= 0) goto L5;
        p r2 = r1.r(this.l);
    L6:
        this.k = r2;
        if (p1.E(this.k.b()) == false) goto L9;
        com.yy.appbase.ui.country.a r3 = com.yy.appbase.ui.country.a.a();
        this.k.g(r3.a);
        this.k.h(r3.b);
    L9:
        PhoneLoginWindow r4 = iP();
        if (r4 != null) goto L12;
        return;
    L12:
        if (p1.E(this.k.f()) == false) goto L15;
        this.k.k(r4.getPhoneNumFormat());
    L15:
        if (p1.E(this.m) == false) goto L19;
        this.m = r4.getCodeFormat();
        return;
    L19:
        return;
    L5:
        r2 = r1.s();
        goto L6
    }

    public static /* synthetic */ Unit HO(h r0, String r1) {
        return r0.JP(r1);
    }

    private /* synthetic */ void HP(boolean r4) {
        PhoneLoginWindow r0 = iP();
        if (r0 == null) goto L10;
        if (r4 == true) goto L6;
    L8:
        r0.re(x0.k(R.string.str_button_get_code));
        com.yy.hiyo.login.growth.a r5 = new com.yy.hiyo.login.growth.a(0, r0);
        v.r().e(l.g, r5);
        return;
    L6:
        if (p1.E(r0.getCodeViewText()) == false) goto L8;
        ap();
        goto L8
    }

    public static /* synthetic */ void IO(h r0, boolean r1) {
        r0.HP(r1);
    }

    private /* synthetic */ void IP(String r5) {
        com.yy.base.logger.m.l(nP(), "initSmsRetriever onResponse code %s", new Object[]{r5});
        this.m = r5;
        this.v = true;
        XP(true);
    }

    public static /* synthetic */ void JO(h r0, String r1) {
        r0.IP(r1);
    }

    private /* synthetic */ Unit JP(String r5) {
        if (p1.G(r5) == false) goto L7;
        com.yy.base.logger.m.l(nP(), "onNewIntent auto fill whatsapp smsCode: %s", new Object[]{r5});
        this.m = r5;
        this.v = true;
        XP(true);
        return null;
    L7:
        return null;
    }

    public static /* synthetic */ void KO(h r0, String r1) {
        r0.KP(r1);
    }

    private /* synthetic */ void KP(String r7) {
        com.yy.base.logger.m.l(nP(), "requestPhoneNumberHint response phoneNumber: %s", new Object[]{r7});
        if (r.e(r7) == false) goto L5;
    L4:
        UP();
        return;
    L5:
        CountryHelper.CountryInfo r0 = OP(r7);
        com.yy.base.logger.m.l(nP(), "requestPhoneNumberHint 对应的区号: %s", new Object[]{r0});
        if (r0 == null) goto L8;
        this.w = true;
        String r8 = r7.substring(r7.indexOf(r0.numberCode) + r.s(r0.numberCode));
        this.k.g(r0.code);
        this.k.h(r0.numberCode);
        this.k.k(com.yy.appbase.util.c.f(r8));
        m.q().T(this.k);
        YP(false);
        return;
    L8:
        com.yy.base.logger.m.d(nP(), "requestPhoneHint 获取区号出错", new Object[0]);
        goto L4
    }

    static /* synthetic */ int LO(h r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.login.e MO(h r0) {
        return r0.a;
    }

    private void MP() {
        if (this.i != null) goto L5;
        this.i = new CountrySelectWindow(this.mContext, this);
    L5:
        this.mWindowMgr.r(this.i, true);
    }

    static /* synthetic */ void NO(h r0, com.yy.hiyo.login.bean.g r1, long r2, o r4) {
        r0.xP(r1, r2, r4);
    }

    static /* synthetic */ void OO(h r0, com.yy.hiyo.login.bean.g r1, long r2, String r4, String r5) {
        r0.sP(r1, r2, r4, r5);
    }

    static /* synthetic */ Context PO(h r0) {
        return r0.mContext;
    }

    private void PP(boolean r6) {
        boolean r1 = true;
        if (this.i == null) goto L10;
        if (r6 == true) goto L6;
    L8:
        boolean r0 = false;
    L9:
        hP(r0, this.i);
        goto L10
    L6:
        if (getCurrentWindow() != this.i) goto L8;
        r0 = true;
    L10:
        WeakReference<PhoneLoginWindow> r2 = this.j;
        if (r2 != null) goto L13;
        PhoneLoginWindow r3 = null;
    L14:
        if (r3 == null) goto L22;
        if (r6 == true) goto L17;
    L19:
        boolean r4 = false;
    L20:
        hP(r4, r3);
        this.j = null;
        goto L22
    L17:
        if (getCurrentWindow() != r3) goto L19;
        r4 = true;
    L22:
        if (this.h == null) goto L29;
        if (r6 == true) goto L25;
    L27:
        r1 = false;
    L28:
        hP(r1, this.h);
        goto L29
    L25:
        if (getCurrentWindow() != this.h) goto L27;
    L29:
        getDialogLinkManager().a();
        return;
    L13:
        r3 = r2.get();
        goto L14
    }

    static /* synthetic */ Context QO(h r0) {
        return r0.mContext;
    }

    private void QP() {
        com.yy.base.logger.m.l(nP(), "requestPhoneHint", new Object[0]);
        this.o = true;
        lP().f(getActivity(), new com.yy.hiyo.login.phone.f(this));
    }

    static /* synthetic */ void RO(h r0, o r1) {
        r0.BP(r1);
    }

    private void RP(String r4, com.yy.hiyo.login.bean.f r5) {
        String r1 = null;
        if (this.b != 8) goto L7;
        Object r0 = v.r().i(l.i);
        if ((r0 instanceof String) == false) goto L7;
        r1 = (String) r0;
    L7:
        SP(r4, r1, r5);
    }

    static /* synthetic */ void SO(h r0, com.yy.hiyo.login.bean.g r1, String r2, String r3) {
        r0.AP(r1, r2, r3);
    }

    private void SP(String r8, @Nullable String r9, com.yy.hiyo.login.bean.f r10) {
        com.yy.base.featurelog.c.h("start phone login request sms code");
        com.yy.base.featurelog.d.b("FTLoginPhone", "start phone login request sms code", new Object[0]);
        this.a.IL().c0(this.k.f(), this.k.c(), r9, r8, new a(this, r10));
        j.e();
    }

    static /* synthetic */ Context TO(h r0) {
        return r0.mContext;
    }

    private void TP(boolean r14) {
        if (this.n == (-1)) goto L5;
        return;
    L5:
        if (r14 == false) goto L7;
        com.yy.hiyo.login.phone.windows.c r15 = new com.yy.hiyo.login.phone.windows.c(yO(), true, x0.k(R.string.login_return_dialog_title), x0.k(R.string.login_return_dialog_content), this);
    L8:
        r15.f(this.b);
        getDialogLinkManager().x(r15);
        this.n = r15.getId();
        com.yy.base.utils.a0.a((Activity) this.mContext);
        return;
    L7:
        r15 = new com.yy.hiyo.login.phone.windows.c(yO(), false, x0.k(R.string.login_try_other_ways), x0.k(R.string.login_try_other_ways_tips), this);
        goto L8
    }

    static /* synthetic */ Context UO(h r0) {
        return r0.mContext;
    }

    private void UP() {
        PhoneLoginWindow r0 = iP();
        if (r0 == null) goto L6;
        r0.ie();
        return;
    }

    static /* synthetic */ boolean VO(h r0, boolean r1) {
        r0.u = r1;
        return r1;
    }

    private void VP() {
        WP();
        this.s = new g(this, 60000, 1000).start();
    }

    static /* synthetic */ void WO(h r0, boolean r1) {
        r0.qP(r1);
    }

    private void WP() {
        CountDownTimer r0 = this.s;
        if (r0 == null) goto L5;
        r0.cancel();
        this.s = null;
    L5:
        this.u = false;
    }

    static /* synthetic */ com.yy.hiyo.login.e XO(h r0) {
        return r0.a;
    }

    private void XP(boolean r4) {
        PhoneLoginWindow r0 = iP();
        if (r0 == null) goto L6;
        r0.qd(this.m, r4, this.v);
        return;
    }

    static /* synthetic */ PhoneLoginWindow YO(h r0) {
        return r0.iP();
    }

    private void YP(boolean r5) {
        PhoneLoginWindow r0 = iP();
        if (r0 == null) goto L11;
        boolean r3 = false;
        r0.od(this.k.c(), this.k.b(), r5, false);
        String r1 = this.k.f();
        if (r5 == true) goto L7;
    L9:
        r0.pd(r1, r3, this.w);
        return;
    L7:
        if (p1.E(r0.getPhoneViewText()) == false) goto L9;
        r3 = true;
        goto L9
    }

    static /* synthetic */ com.yy.hiyo.login.e ZO(h r0) {
        return r0.a;
    }

    static /* synthetic */ p aP(h r0) {
        return r0.k;
    }

    static /* synthetic */ void bP(h r0, com.yy.hiyo.login.bean.f r1) {
        r0.pP(r1);
    }

    static /* synthetic */ com.yy.hiyo.login.e cP(h r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.login.e dP(h r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.login.e eP(h r0) {
        return r0.a;
    }

    static /* synthetic */ void fP(h r0, String r1, String r2, String r3, com.yy.hiyo.login.bean.f r4) {
        r0.oP(r1, r2, r3, r4);
    }

    private void hP(boolean r2, AbstractWindow r3) {
        if (r3 == null) goto L5;
        this.mWindowMgr.p(r2, r3);
        return;
    }

    @Nullable
    private PhoneLoginWindow iP() {
        AbstractWindow r0 = getCurrentWindow();
        if (EP(r0) == true) goto L5;
        AbstractWindow r1 = getEnvironment().k2().h(r0);
        if (EP(r1) == true) goto L9;
        return null;
    L9:
        return (PhoneLoginWindow) r1;
    L5:
        return (PhoneLoginWindow) r0;
    }

    private LocalAB jP() {
        if (com.yy.appbase.envsetting.a.j().n() == false) goto L7;
        return LocalAB.C;
    L7:
        return com.yy.appbase.abtest.localab.f.f.c();
    }

    private com.yy.hiyo.login.phone.hint.c lP() {
        if (this.p != null) goto L6;
        this.p = new com.yy.hiyo.login.phone.hint.c(getActivity());
    L6:
        return this.p;
    }

    private void oP(String r3, String r4, String r5, com.yy.hiyo.login.bean.f r6) {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L5;
        String r7 = x0.k(R.string.check_network_and_retry);
        boolean r1 = false;
    L16:
        if (r6 == null) goto L18;
        boolean r8 = r6.b(r3, r7, r5);
    L19:
        if (r8 == true) goto L24;
        if (r1 == false) goto L22;
        com.yy.appbase.ui.toast.h.d(r7, 0, false);
        return;
    L22:
        j1.e(this.mContext, r7);
        return;
    L24:
        return;
    L18:
        r8 = false;
        goto L19
    L5:
        r7 = x0.k(R.string.login_get_sms_code_error);
        if (r3 != null) goto L8;
    L11:
        if (r3 != null) goto L13;
    L15:
        r1 = true;
        goto L16
    L13:
        if (r3.equals("119") == false) goto L15;
        int r9 = R.string.login_get_sms_code_frequently;
    L10:
        r7 = x0.k(r9);
        goto L15
    L8:
        if (r3.equals("200") == false) goto L11;
        r9 = R.string.login_phone_invalid_new_tips;
        goto L10
    }

    private void pP(com.yy.hiyo.login.bean.f r6) {
        YP(false);
        String r1 = this.k.c() + " " + this.k.f();
        if (this.t == true) goto L5;
        String r2 = x0.k(R.string.login_code_has_resent_tips);
    L9:
        this.t = false;
        if (r6 == null) goto L12;
        boolean r7 = r6.a(r2);
    L13:
        if (r7 == true) goto L15;
        com.yy.appbase.ui.toast.h.f(r2, 0, false);
    L15:
        VP();
        return;
    L12:
        r7 = false;
        goto L13
    L5:
        if (zO() != LoginTypeData.WHATSAPP.getType()) goto L7;
        r2 = x0.l(R.string.login_code_has_sent_tips_whatsapp, new Object[]{r1});
        goto L9
    L7:
        r2 = x0.l(R.string.login_code_has_sent_tips, new Object[]{r1});
        goto L9
    }

    private void qP(final boolean r2) {
        u.W(new com.yy.hiyo.login.phone.g(this, r2));
    }

    private void rP() {
        if (gP() == false) goto L7;
        com.yy.base.logger.m.l("PhoneLoginController", "handleDefaultLogin chooseNewPage true", new Object[0]);
        G();
        if (this.k.d() == false) goto L8;
        this.r = 1;
    L9:
        com.yy.base.logger.m.l("PhoneLoginController", "handleDefaultLogin mode %s", new Object[]{Integer.valueOf(this.r)});
        LP(this.r, true);
        return;
    L8:
        this.r = 0;
        goto L9
    L7:
        com.yy.base.logger.m.l("PhoneLoginController", "handleDefaultLogin chooseNewPage false", new Object[0]);
        goto L8
    }

    private void sP(com.yy.hiyo.login.bean.g r3, long r4, String r6, String r7) {
        getDialogLinkManager().a();
        String r5 = "start phone login fail, errorCode: " + r6;
        com.yy.base.featurelog.c.i(r5, 0);
        com.yy.base.featurelog.d.b("FTLoginPhone", r5, new Object[0]);
        tP(r3, r6, r7);
        if (p1.k(r6, "30001") == false) goto L10;
        if (r3.f() != 1) goto L7;
    L8:
        EO();
        this.w = true;
        wH(0);
    L13:
        if (r3.f() != 4) goto L16;
        v0.p(false);
        return;
    L16:
        if (r3.f() != 1) goto L18;
    L19:
        v0.B(false, kP());
        return;
    L18:
        if (r3.f() == 2) goto L19;
        return;
    L7:
        if (r3.f() != 2) goto L13;
    L10:
        if (r3.f() != 2) goto L13;
        rP();
        goto L13
    }

    private void tP(com.yy.hiyo.login.bean.g r3, String r4, String r5) {
        if (p1.k(r4, "200") == false) goto L6;
    L4:
        String r0 = x0.k(R.string.login_phone_invalid_new_tips);
    L28:
        boolean r1 = false;
        if (r3 == null) goto L33;
        com.yy.hiyo.login.bean.f r6 = r3.a();
        if (r6 == null) goto L33;
        r1 = r6.b(r4, r0, "");
    L33:
        com.yy.hiyo.login.e r7 = this.a;
        if (r7 == null) goto L37;
        r7.z7(this, r1, r4, r5);
        return;
    L37:
        return;
    L6:
        if (p1.m(r4, "119") == false) goto L10;
        int r2 = R.string.login_code_invalid_check_tips;
    L8:
        r0 = x0.k(r2);
        goto L28
    L10:
        if (p1.m(r4, "120") == false) goto L13;
        r2 = R.string.login_phone_code_invalid_tips;
        goto L8
    L13:
        if (p1.k(r4, "20004") == true) goto L4;
        if (p1.k("20105", r4) == false) goto L19;
        r2 = R.string.login_phone_pwd_error_excess_warning_three;
        goto L8
    L19:
        if (p1.k("20106", r4) == false) goto L22;
        r2 = R.string.login_phone_pwd_error_excess_warning_ten;
        goto L8
    L22:
        if (p1.k("20104", r4) == false) goto L25;
        r2 = R.string.login_phone_password_login_fail_wraning;
        goto L8
    L25:
        if (p1.k("20107", r4) == false) goto L27;
        r2 = R.string.login_phone_pwd_error_nonexist_warning;
        goto L8
    L27:
        r0 = r5;
        goto L28
    }

    private void uP(@NotNull com.yy.hiyo.login.bean.g r11) {
        com.yy.base.featurelog.c.h("start phone login has pwd");
        long r0 = System.currentTimeMillis();
        this.a.NA(this);
        String r4 = r11.i();
        String r5 = r11.e();
        this.k.k(r4);
        this.k.g(r11.d());
        this.k.h(r5);
        m.q().T(this.k);
        this.a.IL().Y(r4, r5, null, r11.c(), null, new b(this, r11, r0));
    }

    private void vP(@NotNull com.yy.hiyo.login.bean.g r11) {
        com.yy.base.featurelog.c.h("start phone login has code");
        long r0 = System.currentTimeMillis();
        this.a.NA(this);
        String r4 = r11.i();
        String r5 = r11.e();
        this.k.k(r4);
        this.k.h(r5);
        this.k.g(r11.d());
        m.q().T(this.k);
        this.a.IL().Y(r4, r5, r11.b(), null, null, new d(this, r11, r0));
        if (this.b != 8) goto L5;
        v0.L();
        return;
    L5:
        v0.A(kP());
    }

    private void wP(@NotNull com.yy.hiyo.login.bean.g r11) {
        com.yy.base.featurelog.c.h("start phone login has code and pwd");
        long r0 = System.currentTimeMillis();
        this.a.NA(this);
        String r4 = r11.i();
        String r5 = r11.e();
        this.k.k(r4);
        this.k.h(r5);
        this.k.g(r11.d());
        m.q().T(this.k);
        this.a.IL().Y(r4, r5, r11.b(), r11.c(), null, new c(this, r11, r0));
    }

    private void xP(com.yy.hiyo.login.bean.g r4, long r5, o r7) {
        com.yy.base.featurelog.c.i("start phone login success", 1);
        com.yy.base.featurelog.d.b("FTLoginPhone", "start phone login success", new Object[0]);
        com.yy.base.logger.m.m("PhoneLoginController", "handleLoginSuccess loginData: " + r7, new Object[0]);
        WP();
        AccountInfo r6 = AccountInfo.obtain(r7);
        if (this.b != 8) goto L5;
        r6.loginType = 8;
    L6:
        if (r4 == null) goto L10;
        com.yy.hiyo.login.bean.f r8 = r4.a();
        if (r8 == null) goto L10;
        r8.a("");
    L10:
        com.yy.hiyo.login.e r9 = this.a;
        if (r9 == null) goto L14;
        r9.mg(this, r6);
    L14:
        if (r7.v == 2) goto L16;
        this.k.k(r7.b());
        this.k.g(r7.l);
        this.k.h(r7.s);
        this.k.j(r7.u);
        this.k.i(r7.q);
        m.q().T(this.k);
        m.q().S(r7.b, this.k);
    L16:
        int r10 = r7.v;
        if (r10 != 0) goto L19;
        return;
    L19:
        if (r10 != 3) goto L22;
        return;
    L22:
        if (r10 != 4) goto L24;
        v0.p(true);
        return;
    L24:
        if (r10 == 1) goto L26;
        if (r10 == 2) goto L26;
        return;
    L26:
        v0.B(true, kP());
        return;
    L5:
        r6.loginType = 2;
        goto L6
    }

    private void yP(@NotNull com.yy.hiyo.login.bean.g r5) {
        com.yy.base.featurelog.c.h("start phone reset pwd");
        this.a.IL().f0(r5.h(), r5.c(), new f(this, r5));
    }

    private void zP(@NotNull com.yy.hiyo.login.bean.g r5) {
        com.yy.base.featurelog.c.h("start phone set pwd");
        this.a.IL().h0(r5.b(), r5.c(), new e(this, r5));
    }

    @Override // com.yy.hiyo.login.b
    public void AO(AccountInfo r2, com.yy.hiyo.login.g r3) {
        if (r3 == null) goto L5;
        r3.onError(String.valueOf(LocationRequest.PRIORITY_NO_POWER), "");
        return;
    }

    @Override // com.yy.hiyo.login.b
    public void CO(Intent r2) {
        super.CO(r2);
        j.d(r2, new com.yy.hiyo.login.phone.d(this));
    }

    @Override // com.yy.hiyo.login.b
    public void DO() {
        if (zO() != 8) goto L5;
        this.r = 0;
        wH(0);
    L6:
        j.e();
        return;
    L5:
        rP();
        goto L6
    }

    public boolean DP() {
        return this.v;
    }

    @Override // com.yy.hiyo.login.b
    public void EO() {
        PP(false);
    }

    protected boolean EP(AbstractWindow r3) {
        if ((r3 instanceof PhoneLoginWindow) == true) goto L5;
        return false;
    L5:
        if (zO() != ((PhoneLoginWindow) r3).getCurrentLoginController().zO()) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean GP() {
        AbstractWindow r0 = getCurrentWindow();
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0 != this.i) goto L8;
    L14:
        return true;
    L8:
        if (r0 == this.h) goto L14;
        WeakReference<PhoneLoginWindow> r2 = this.j;
        if (r2 != null) goto L12;
        PhoneLoginWindow r3 = null;
    L13:
        if (r0 == r3) goto L14;
        return false;
    L12:
        r3 = r2.get();
        goto L13
    }

    public void LP(int r11, boolean r12) {
        if (r11 == 0) goto L20;
        if (r11 != 1) goto L6;
        String r1 = "PhonePwdLogin";
    L14:
        String r8 = r1;
        PhoneLoginWindow r2 = new PhoneLoginWindow(this.mContext, this, this, this, r11, r8, r12);
        if (r11 != this.r) goto L39;
        PhoneLoginWindow r13 = this.h;
        if (r13 == null) goto L36;
        this.mWindowMgr.n(r13, true);
        return;
    L36:
        this.h = r2;
        if (this.mWindowMgr.f() == this.h) goto L40;
        v0.E();
    L40:
        NP(r2);
        return;
    L39:
        this.j = new WeakReference(r2);
        goto L40
    L6:
        if (r11 != 3) goto L8;
        CP();
        r1 = "SmsPwdLogin";
        goto L14
    L8:
        if (r11 != 4) goto L10;
        CP();
        r1 = "PwdForgetLogin";
        goto L14
    L10:
        if (r11 != 5) goto L12;
        CP();
        r1 = "PhonePwdSet";
        goto L14
    L12:
        if (r11 == 6) goto L15;
        r1 = "";
        goto L14
    L15:
        r1 = "PhonePwdReset";
        goto L14
    L20:
        CP();
        if (zO() != 8) goto L24;
        r1 = "WhatsAppLogin";
        goto L14
    L24:
        if (m.q().t() == false) goto L26;
    L29:
        r1 = "PhoneSmsPwdNew";
        goto L14
    L26:
        if (((com.yy.hiyo.login.security.route.a) ServiceManagerProxy.getService(com.yy.hiyo.login.security.route.a.class)).Gh() == true) goto L29;
        r1 = "PhoneLogin";
        goto L14
    }

    protected void NP(PhoneLoginWindow r6) {
        G();
        com.yy.base.logger.m.m("PhoneLoginController", "openWindow name: %s, countryCode: %s, phone: %s, sms: %s, autoSend: %b, autoFill: %b", new Object[]{r6.getName(), this.k.c(), this.k.f(), this.m, Boolean.valueOf(this.w), Boolean.valueOf(this.v)});
        r6.od(this.k.c(), this.k.b(), false, false);
        r6.pd(this.k.f(), false, this.w);
        r6.qd(this.m, false, this.v);
        this.w = false;
        this.v = false;
        this.mWindowMgr.r(r6, true);
    }

    @Nullable
    CountryHelper.CountryInfo OP(String r4) {
        Iterator<CountryHelper.CountryInfo> r0 = CountryHelper.c().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        CountryHelper.CountryInfo r1 = r0.next();
        if (r.e(r1.numberCode) == true) goto L4;
        if (r4.startsWith(r1.numberCode) == false) goto L4;
        return r1;
    L10:
        return null;
    }

    public void ZP(long r1) {
        this.l = r1;
    }

    @Override // com.yy.hiyo.login.phone.c
    public void ap() {
        TP(false);
    }

    @Override // com.yy.appbase.ui.country.b
    public void c1(CountryHelper.CountryInfo r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.k.g(r3.code);
        this.k.h(r3.numberCode);
        hP(true, this.i);
        YP(true);
    }

    @Override // com.yy.hiyo.login.phone.windows.c.d
    public void cN(LoginTypeData r2, int r3) {
        com.yy.hiyo.login.e r0 = this.a;
        if (r0 == null) goto L6;
        r0.ew(r3, r2.getType());
        return;
    }

    public boolean gP() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LOGIN_TYPE_CONFIG);
        if ((r0 instanceof LoginTypeConfigData) == false) goto L5;
        boolean r1 = ((LoginTypeConfigData) r0).isPhonePwdEntranceOpen();
    L6:
        com.yy.base.logger.m.l("PhoneLoginController", "choose new page switch: " + r1, new Object[0]);
        if (r1 == false) goto L16;
        if (m.w() == (-1)) goto L11;
        return true;
    L11:
        if (jP() == LocalAB.C) goto L18;
        return false;
    L18:
        return true;
    L16:
        return m.q().t();
    L5:
        r1 = true;
        goto L6
    }

    public String kP() {
        LocalAB r0 = jP();
        if (r0 != LocalAB.A) goto L6;
        return "0";
    L6:
        if (r0 != LocalAB.B) goto L9;
        return "1";
    L9:
        if (r0 != LocalAB.C) goto L11;
        return "2";
    L11:
        return "";
    }

    @Override // com.yy.hiyo.login.phone.c
    public void kc(@Nullable com.yy.hiyo.login.bean.g r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        boolean r1 = false;
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L12;
        com.yy.hiyo.login.bean.f r7 = r6.a();
        String r0 = x0.k(R.string.check_network_and_retry);
        if (r7 == null) goto L9;
        r1 = r7.b("111", r0, "");
    L9:
        if (r1 == true) goto L26;
        j1.e(this.mContext, r0);
        return;
    L26:
        return;
    L12:
        this.k.h(r6.e());
        this.k.g(r6.d());
        if (p1.k(this.k.f(), r6.i()) == true) goto L15;
        this.t = true;
    L15:
        this.k.k(r6.i());
        getDialogLinkManager().a();
        getDialogLinkManager().x(new m0(x0.k(R.string.login_get_sms_code), false, false, null));
        RP(r6.j(), r6.a());
        com.yy.hiyo.login.e r8 = this.a;
        if (r8 == null) goto L21;
        if (r8.jL() == null) goto L21;
        this.a.jL().F();
    L21:
        if (this.b != 8) goto L23;
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20023769");
        String r2 = "wa_send";
    L24:
        com.yy.yylite.commonbase.hiido.i.O(r9.p("function_id", r2).p("phone_number", tO()));
        return;
    L23:
        r9 = com.yy.yylite.commonbase.hiido.a.o().d("20023769");
        r2 = "phone_send";
        goto L24
    }

    @Override // com.yy.hiyo.login.phone.c
    public void lw(com.yy.hiyo.login.bean.g r5) {
        if (r5 != null) goto L7;
        com.yy.base.featurelog.c.i("start phone param null, go action fail", 0);
        return;
    L7:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L10;
        String r6 = "start phone action: " + r5.f() + " fail, network unavailable";
        com.yy.base.featurelog.c.i(r6, 0);
        com.yy.base.featurelog.d.b("FTLoginPhone", r6, new Object[0]);
        j1.e(this.mContext, x0.k(R.string.check_network_and_retry));
        return;
    L10:
        com.yy.base.logger.m.m(nP(), "onGoAction param: " + r5, new Object[0]);
        getDialogLinkManager().a();
        com.yy.hiyo.login.e r0 = this.a;
        if (r0 != null) goto L13;
    L15:
        int r1 = r5.f();
        if (r1 != 0) goto L18;
        vP(r5);
        return;
    L18:
        if (r1 != 1) goto L20;
        uP(r5);
        return;
    L20:
        if (r1 != 3) goto L22;
    L30:
        wP(r5);
        return;
    L22:
        if (r1 == 4) goto L30;
        if (r1 != 5) goto L26;
        zP(r5);
        return;
    L26:
        if (r1 != 6) goto L38;
        yP(r5);
        return;
    L38:
        return;
    L13:
        if (r0.jL() == null) goto L15;
        this.a.jL().E(tO());
        goto L15
    }

    public String mP() {
        p r0 = this.k;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.f();
    }

    @Override // com.yy.hiyo.login.phone.c
    public void me() {
        MP();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "region_code"));
    }

    protected String nP() {
        return "PhoneLoginController";
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r4) {
        super.notify(r4);
        int r5 = r4.a;
        if (r5 != com.yy.framework.core.e.q) goto L8;
        if (this.n != com.yy.framework.core.ui.dialog.frame.g.l) goto L9;
        getDialogLinkManager().a();
    L9:
        this.v = false;
        this.w = false;
        this.m = "";
        return;
    L8:
        if (r5 == a0.G0) goto L9;
    }

    @Override // com.yy.hiyo.login.phone.windows.c.d
    public void onDismiss() {
        this.n = -1;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        if (getCurrentWindow() != this.h) goto L9;
        if (com.yy.appbase.account.b.n() > 0) goto L9;
        TP(true);
        return true;
    L9:
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (r2 != this.h) goto L9;
        this.h = null;
        this.i = null;
        this.j = null;
        com.yy.hiyo.login.phone.hint.a r0 = this.q;
        if (r0 == null) goto L7;
        r0.b();
        this.q = null;
    L7:
        this.v = false;
        this.w = false;
        this.o = false;
        com.yy.base.utils.a0.a(getActivity());
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r2) {
        super.onWindowShown(r2);
        if (this.h == r2) goto L5;
        return;
    L5:
        if (EP(r2) == true) goto L7;
        return;
    L7:
        if (this.o == false) goto L9;
        return;
    L9:
        if (FP() == false) goto L15;
        QP();
        return;
    }

    @Override // com.yy.appbase.ui.country.b
    public void pL(AbstractWindow r7) {
        if (r7 != this.i) goto L6;
        hP(true, r7);
        return;
    L6:
        if (r7 == this.h) goto L8;
        hP(true, r7);
        this.j = null;
        return;
    L8:
        if (com.yy.appbase.account.b.n() > 0) goto L10;
        TP(true);
        return;
    L10:
        PP(true);
    }

    @Override // com.yy.hiyo.login.b
    public String tO() {
        if (p1.G(this.k.c()) == true) goto L5;
    L14:
        PhoneLoginWindow r0 = this.h;
        if (r0 != null) goto L17;
        return "0";
    L17:
        if (p1.G(r0.getCountryViewText()) == false) goto L26;
        StringBuilder r1 = new StringBuilder();
        r1.append(this.h.getCountryViewText());
        r1.append("_");
        if (this.h.getPhoneViewText() == null) goto L21;
        String r2 = this.h.getPhoneViewText();
    L22:
        r1.append(r2);
        r1.append("_");
        PhoneLoginWindow r3 = this.h;
    L23:
        String r4 = r3.getCodeViewText();
    L12:
        r1.append(r4);
        return r1.toString();
    L21:
        r2 = "";
        goto L22
    L26:
        return "0";
    L5:
        if (p1.G(this.k.b()) == false) goto L14;
        if (p1.G(this.k.f()) == false) goto L14;
        r1 = new StringBuilder();
        r1.append(this.k.b());
        r1.append("  +");
        r1.append(this.k.c());
        r1.append("_");
        r1.append(this.k.f());
        r1.append("_");
        r3 = this.h;
        if (r3 != null) goto L23;
        r4 = "sms";
        goto L12
    }

    @Override // com.yy.hiyo.login.phone.c
    public boolean te() {
        return this.u;
    }

    @Override // com.yy.hiyo.login.phone.c
    public void wH(int r2) {
        LP(r2, false);
    }

    @Override // com.yy.hiyo.login.phone.windows.c.d
    public void xE() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "click_back").p("phone_number", tO()));
        PP(true);
        sendMessage(s0.h);
    }
}
