package com.yy.hiyo.login.account;

import android.os.Build;
import androidx.annotation.NonNull;
import com.joyy.hagorpc.WsStatus;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.http.dns.HTTPDnsUtils;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.c1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.login.t0;
import com.yy.hiyo.proto.r;
import ikxd.cproxy.WsCode;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class m {
    private static final m i = null;
    private static int j = -1;

    @NonNull
    private final AccountInfo a;
    private com.yy.hiyo.login.account.a b;
    private com.yy.hiyo.proto.callback.h c;
    private b d;
    private a e;
    private boolean f;
    private volatile boolean g;
    private final androidx.collection.e<p> h;

    public interface a {
        boolean a(int r1);
    }

    public interface b {
        void a(long r1, int r3);
    }

    static {
        i = new m();
    }

    private m() {
        this.a = new AccountInfo();
        this.h = new androidx.collection.e();
    }

    public static boolean A() {
        if (d1.n("4c41dd1dcb783cde006fcb9744e11455", -1) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    private /* synthetic */ void B(WsStatus r1, int r2, String r3, String r4) {
        Q(r1, r2, r3, r4);
    }

    private /* synthetic */ void C(final WsStatus r8, final String r9, final int r10, final String r11) {
        if (com.yy.appbase.account.b.n() == r.o().j()) goto L6;
        return;
    L6:
        if (u.O() == false) goto L8;
        Q(r8, r10, r9, r11);
        return;
    L8:
        u.W(new h(this, r8, r10, r9, r11));
    }

    private /* synthetic */ void D() {
        Object[] r0 = new Object[3];
        int r2 = 0;
        r0[0] = String.valueOf(this.a.uuid);
        r0[1] = Integer.valueOf(this.a.loginType);
        if (this.a.token == null) goto L5;
        r2 = this.a.token.length();
    L5:
        r0[2] = String.valueOf(r2);
        com.yy.base.logger.m.l("AccountModel", "login init:%s type:%d token length:%s", r0);
    }

    private /* synthetic */ void E() {
        if (this.c == null) goto L6;
        r.o().F(this.c);
        return;
    }

    private static /* synthetic */ void F(long r1) {
        com.yy.hiyo.login.stat.b.K(r1, 6);
    }

    private static /* synthetic */ void G(int r2) {
        com.yy.base.logger.m.l("AccountModel", "oginOutByLifecycle %d", new Object[]{Integer.valueOf(r2)});
    }

    private static /* synthetic */ void H(long r1) {
        com.yy.hiyo.login.stat.b.K(r1, 7);
    }

    private static /* synthetic */ void I() {
        com.yy.base.logger.m.l("AccountModel", "loginOutByTokenInfoEmpty", new Object[0]);
    }

    private /* synthetic */ void J(long r6, int r8) {
        if (this.d != null) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() > 0) goto L9;
        this.d.a(r6, r8);
        return;
    }

    private void L(final int r6) {
        final long r0 = this.a.uuid;
        if (r0 <= 0) goto L5;
        u.r(new f(r0), 10000);
    L5:
        u.X(new g(r6), 4000);
        K();
    }

    private void M(final long r3) {
        u.r(new k(r3), 10000);
        u.X(new l(), 4000);
        K();
    }

    private void Q(WsStatus r9, final int r10, String r11, String r12) {
        int r1 = 0;
        com.yy.base.logger.m.l("AccountModel", "onSocketStateChanged %s, code %s, info %s", new Object[]{r9, Integer.valueOf(r10), r12});
        if (r10 != 1000) goto L6;
        return;
    L6:
        if (r9 == WsStatus.CONNECT_FAIL) goto L9;
        return;
    L9:
        if (com.yy.appbase.account.b.n() > 0) goto L11;
        return;
    L11:
        if (com.yy.appbase.account.b.n() == r.o().j()) goto L14;
        return;
    L14:
        if (p1.k(r11, r.o().i()) == true) goto L16;
        return;
    L16:
        com.yy.base.logger.m.l("AccountModel", "onSocketStateChanged code: %d, wsUrl: %s", new Object[]{Integer.valueOf(r10), r11});
        if (d1.g("wsTokenProtectNew", true) == true) goto L19;
    L35:
        if (r1 == 0) goto L54;
        final long r2 = com.yy.appbase.account.b.n();
        a r13 = this.e;
        if (r13 != null) goto L39;
    L40:
        if (r10 == 4004) goto L42;
        m(com.yy.appbase.account.b.n());
    L42:
        b r14 = this.d;
        if (r14 == null) goto L45;
        r14.a(com.yy.appbase.account.b.n(), r10);
        goto L54
    L45:
        K();
        if (r10 == 4004) goto L48;
        U(-1);
    L49:
        if (r10 != 4010) goto L54;
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L54;
        u.X(new c(this, r2, r10), 1500);
        goto L54
    L48:
        U(r2);
        goto L49
    L39:
        if (r13.a(r10) == false) goto L40;
    L54:
        if (c1.d() == false) goto L61;
        String r15 = this.a.token;
        long r16 = this.a.lifecycle;
        long r3 = this.a.localTimestamp;
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.f("ifield", r10);
        r0.f("ifieldtwo", com.yy.base.env.l.w());
        r0.f("ifieldthree", r1);
        r0.h("sfield", r15);
        r0.h("sfieldtwo", String.valueOf(r16));
        r0.h("sfieldthree", String.valueOf(r3));
        if (com.yy.base.utils.u.v() == false) goto L58;
        r0.h("sfieldfive", Build.MODEL);
    L58:
        r0.h("perftype", "wstokeninvalid");
        com.yy.yylite.commonbase.hiido.i.M(r0);
        return;
    L61:
        return;
    L19:
        if (r10 != 4101) goto L22;
    L20:
        int r17 = 1;
    L34:
        com.yy.base.logger.m.l("AccountModel", "login out by code: %d", new Object[]{Integer.valueOf(r10)});
        r1 = r17;
        goto L35
    L22:
        if (r10 == 4002) goto L29;
        if (r10 == 4000) goto L29;
        if (r10 == 4004) goto L29;
        if (r10 == WsCode.kWsCloseTokenNotAuthorized.getValue()) goto L29;
    L31:
        if (r10 == 4010) goto L20;
        r17 = 0;
    L29:
        if (this.f == true) goto L31;
        goto L31
    }

    private void R() {
        if (com.yy.appbase.account.b.r() == false) goto L5;
        String r0 = "B";
    L6:
        com.yy.yylite.commonbase.hiido.i.E("login", r0);
        return;
    L5:
        r0 = "A";
        goto L6
    }

    private void Y() {
        this.b.l(this.a);
    }

    public static /* synthetic */ void a(m r0) {
        r0.R();
    }

    public static /* synthetic */ void b(long r0) {
        F(r0);
    }

    public static /* synthetic */ void c(m r0, WsStatus r1, String r2, int r3, String r4) {
        r0.C(r1, r2, r3, r4);
    }

    public static /* synthetic */ void d(m r0) {
        r0.D();
    }

    public static /* synthetic */ void e(int r0) {
        G(r0);
    }

    public static /* synthetic */ void f(long r0) {
        H(r0);
    }

    public static /* synthetic */ void g(m r0) {
        r0.E();
    }

    public static /* synthetic */ void h(m r0, long r1, int r3) {
        r0.J(r1, r3);
    }

    public static /* synthetic */ void i() {
        I();
    }

    public static /* synthetic */ void j(m r0, WsStatus r1, int r2, String r3, String r4) {
        r0.B(r1, r2, r3, r4);
    }

    private void k() {
        if (this.a.uuid <= 0) goto L9;
        if (p1.E(this.a.token) == false) goto L9;
        M(this.a.uuid);
        return;
    L9:
        if (p1.G(this.a.token) == true) goto L11;
        return;
    L11:
        if (this.a.localTimestamp > 0) goto L13;
        return;
    L13:
        if (this.a.lifecycle <= 0) goto L26;
        long r0 = System.currentTimeMillis();
        if (r0 > 0) goto L17;
        com.yy.base.logger.m.l("AccountModel", "checkToken curTime invalid " + r0, new Object[0]);
        return;
    L17:
        if ((this.a.localTimestamp + ((this.a.lifecycle * 60) * 1000)) >= r0) goto L20;
    L18:
        L((int) this.a.lifecycle);
        return;
    L20:
        if (r0 < (this.a.localTimestamp - ((this.a.lifecycle * 60) * 1000))) goto L18;
        return;
    }

    private void l() {
        com.yy.base.g.b.getSharedPreferences("game_sdk_shared_pref", 0).edit().clear().commit();
    }

    public static m q() {
        return i;
    }

    private void u() {
        v(false, false);
    }

    private void v(boolean r6, boolean r7) {
        if (this.a.token == null) goto L5;
        CommonHttpHeader.setAuthToken(this.a.token);
    L5:
        com.yy.appbase.account.b.y(this.a.loginType);
        com.yy.appbase.account.b.C(this.a.resultType);
        com.yy.appbase.account.b.H(this.a.uuid);
        com.yy.appbase.account.b.z(this.a.isNewRegister());
        com.yy.appbase.account.b.B(this.a.registerCountry);
        com.yy.appbase.account.b.D();
        com.yy.appbase.account.b.A(this.a.realCountry);
        boolean r1 = true;
        if (d1.g("countryusehago", true) == false) goto L8;
        SystemUtils.A(com.yy.appbase.account.b.v());
    L8:
        CommonHttpHeader.setCountryCode();
        if (r6 == false) goto L12;
        HTTPDnsUtils.INSTANCE.onAccountUpdate();
    L12:
        if (com.yy.base.g.d == false) goto L22;
        r r0 = r.o();
        long r2 = this.a.uuid;
        String r4 = this.a.token;
        if (r6 == false) goto L17;
        if (r7 == false) goto L17;
    L18:
        r0.O(r2, r4, r1);
        if (this.c != null) goto L21;
        this.c = new com.yy.hiyo.login.account.b(this);
    L21:
        r.o().e(this.c);
    L17:
        r1 = false;
    L22:
        com.yy.yylite.commonbase.a.d(this.a.uuid, this.a.token);
        u.X(new d(this), 5000);
        if (this.a.uuid > 0) goto L25;
        return;
    L25:
        if (p1.E(this.a.token) == true) goto L28;
        return;
    L28:
        throw new RuntimeException("token is empty!");
    }

    public static int w() {
        if (j != (-1)) goto L9;
        if (d1.m("last4c41dd1dcb783cde006fcb9744e11455") <= 0) goto L7;
        j = d1.k("lastad881fe8abae3cdff2736e66208d9356");
        goto L9
    L7:
        return -1;
    L9:
        return j;
    }

    public void K() {
        this.f = false;
        u.W(new i(this));
        long r1 = this.a.uuid;
        if (r1 <= 0) goto L5;
        V(AccountInfo.obtain(this.a));
    L5:
        this.a.lifecycle = -1;
        this.a.updateToken("AccountModel.loginOut", -1, "", "");
        this.a.localTimestamp = -1;
        this.a.loginType = -1;
        this.a.registerCountry = "";
        this.a.realCountry = "";
        this.a.resultType = -1;
        this.a.hasPhonePwd = false;
        d1.x("fbb5f182d5838f153823f706dace4085", -1);
        d1.x("4c41dd1dcb783cde006fcb9744e11455", -1);
        d1.x("8f39b35b85cf0026dba472c3e984a7e6", -1);
        d1.w("ad881fe8abae3cdff2736e66208d9356", -1);
        d1.y("f809867cfc1983b3a1c87a84e66ed953", "");
        d1.y("6ab5d4d6bfd4465fba03dd147e1396e9", "");
        d1.y("e2e23441234hu4124141u4wer3ef45er", "");
        d1.y("23432fhuhfi2u327382h3h3r4t5y6u7a", "");
        d1.u("5f1dd2abdc7f9b386cc634fc83791d09", false);
        u();
        com.yy.appbase.abtest.b.s().y(-1);
        l();
        t0.b();
        u.s(new j(), 0, u.a);
        com.yy.base.logger.m.l("AccountModel", "login out %s", new Object[]{String.valueOf(r1)});
    }

    public void N() {
        this.f = true;
        com.yy.base.logger.m.l("AccountModel", "onBannedNotify!", new Object[0]);
    }

    public void O() {
        this.f = true;
        com.yy.base.logger.m.l("AccountModel", "onKickOffNotify!", new Object[0]);
    }

    public void P() {
    }

    public void S(long r17, p r19) {
        boolean r4 = false;
        if (r19 != null) goto L6;
        com.yy.base.logger.m.w("AccountModel", "savePhoneRecord fail, record is null", new Object[0]);
        return;
    L6:
        boolean r7 = true;
        com.yy.base.logger.m.l("AccountModel", "savePhoneRecord uid: %s, country %s, countryCode: %s, phoneNumber %s, hadPwd: %b", new Object[]{Long.valueOf(r17), r19.b(), r19.c(), r19.f(), Boolean.valueOf(r19.d())});
        if (r17 > 0) goto L25;
        p r1 = s();
        if (p1.k(r1.f(), r19.f()) == true) goto L12;
        d1.y("key_last_login_phonenum", r19.f());
        r4 = true;
    L12:
        if (p1.k(r1.b(), r19.b()) == true) goto L15;
        d1.y("key_last_login_country", r19.b());
        r4 = true;
    L15:
        if (p1.k(r1.c(), r19.c()) == true) goto L18;
        d1.y("key_last_login_country_code", r19.c());
        r4 = true;
    L18:
        if (r1.d() == r19.d()) goto L22;
        d1.u("key_login_had_pwd_" + r19.f(), r19.d());
        if (r19.d() == false) goto L23;
        d1.u("key_had_phone_pwd_ever", true);
    L23:
        if (r7 == false) goto L50;
        this.h.m(-1, r19.a());
        return;
    L50:
        return;
    L22:
        r7 = r4;
        goto L23
    L25:
        p r5 = r(r17);
        com.yy.base.logger.m.m("AccountModel", "savePhoneRecord uid: %d, password: %s, phone: %s", new Object[]{Long.valueOf(r17), r19.e(), r19.f()});
        if (p1.k(r5.f(), r19.f()) == true) goto L29;
        d1.y("key_last_login_phonenum" + r17, r19.f());
        r4 = true;
    L29:
        if (p1.k(r5.b(), r19.b()) == true) goto L32;
        d1.y("key_last_login_country" + r17, r19.b());
        r4 = true;
    L32:
        if (p1.k(r5.c(), r19.c()) == true) goto L35;
        d1.y("key_last_login_country_code" + r17, r19.c());
        r4 = true;
    L35:
        if (r5.d() == r19.d()) goto L38;
        d1.u("key_login_had_pwd_" + r19.f(), r19.d());
        r4 = true;
    L38:
        if (p1.G(r19.e()) == true) goto L40;
    L42:
        r7 = r4;
    L43:
        if (r7 == false) goto L52;
        this.h.m(r17, r19.a());
        AccountInfo r3 = n();
        if (r3 != null) goto L47;
        return;
    L47:
        if (r3.uuid != r17) goto L54;
        r3.hasPhonePwd = r19.d();
        return;
    L54:
        return;
    L52:
        return;
    L40:
        if (p1.k(r5.e(), r19.e()) == true) goto L42;
        d1.y("key_last_login_password" + r17, r19.e());
        d1.u("key_had_phone_pwd_ever", true);
        goto L43
    }

    public void T(p r3) {
        S(-1, r3);
    }

    public void U(long r2) {
        d1.x("needautoreloginuid", r2);
    }

    public void V(AccountInfo r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        j = r4.loginType;
        d1.x("lastfbb5f182d5838f153823f706dace4085", r4.lifecycle);
        d1.y("last6ab5d4d6bfd4465fba03dd147e1396e9", r4.sessionKey);
        d1.x("last4c41dd1dcb783cde006fcb9744e11455", r4.uuid);
        d1.x("last8f39b35b85cf0026dba472c3e984a7e6", r4.localTimestamp);
        d1.w("lastad881fe8abae3cdff2736e66208d9356", r4.loginType);
        d1.y("lastf809867cfc1983b3a1c87a84e66ed953", r4.token);
        d1.y("laste2e23441234hu4124141u4wer3ef45er", r4.registerCountry);
        d1.y("last23432fhuhfi2u327382h3h3r4t5y6u7a", r4.realCountry);
    }

    public void W(a r1) {
        this.e = r1;
    }

    public void X(b r1) {
        this.d = r1;
    }

    public void Z(AccountInfo r12, boolean r13) {
        if (r12 != null) goto L4;
        return;
    L4:
        if (r12.isValid() == false) goto L46;
        int r3 = 0;
        if (this.a.loginType != 10) goto L9;
        boolean r0 = true;
    L10:
        U(-1);
        if (this.a.lifecycle == r12.lifecycle) goto L16;
        if (r12.lifecycle <= 0) goto L16;
        AccountInfo r1 = this.a;
        r1.lifecycle = r12.lifecycle;
        d1.x("fbb5f182d5838f153823f706dace4085", this.a.lifecycle);
    L16:
        if (this.a.localTimestamp == r12.localTimestamp) goto L19;
        AccountInfo r2 = this.a;
        r2.localTimestamp = r12.localTimestamp;
        d1.x("8f39b35b85cf0026dba472c3e984a7e6", this.a.localTimestamp);
    L19:
        if (this.a.loginType != r12.loginType) goto L21;
    L23:
        this.a.updateToken("AccountModel.updateLoginData", r12.uuid, r12.token, r12.sessionKey);
        d1.x("4c41dd1dcb783cde006fcb9744e11455", r12.uuid);
        d1.y("f809867cfc1983b3a1c87a84e66ed953", r12.token);
        d1.y("6ab5d4d6bfd4465fba03dd147e1396e9", r12.sessionKey);
        AccountInfo r4 = this.a;
        r4.resultType = r12.resultType;
        if (p1.G(r12.registerCountry) == false) goto L29;
        if (p1.m(this.a.registerCountry, r12.registerCountry) == true) goto L29;
        AccountInfo r5 = this.a;
        r5.registerCountry = r12.registerCountry;
        d1.y("e2e23441234hu4124141u4wer3ef45er", this.a.registerCountry);
    L29:
        if (p1.G(r12.realCountry) == true) goto L31;
    L33:
        AccountInfo r6 = this.a;
        r6.hasPhonePwd = r12.hasPhonePwd;
        d1.u("5f1dd2abdc7f9b386cc634fc83791d09", r12.hasPhonePwd);
        if (p1.G(r12.anti) == false) goto L36;
        d1.y("d30d8488bd6d8411f7f55cda6f24cb52", r12.anti);
    L36:
        v(r13, r0);
        com.yy.appbase.abtest.b.s().y(this.a.uuid);
        Object[] r14 = new Object[5];
        r14[0] = String.valueOf(this.a.uuid);
        r14[1] = Integer.valueOf(this.a.loginType);
        if (this.a.token == null) goto L39;
        r3 = this.a.token.length();
    L39:
        r14[2] = String.valueOf(r3);
        r14[3] = Integer.valueOf((int) this.a.lifecycle);
        r14[4] = Boolean.valueOf(this.a.hasPhonePwd);
        com.yy.base.logger.m.l("AccountModel", "login update:%s type:%d token length:%s lifecycle:%d, hasPwd: %b", r14);
        com.yy.hiyo.login.account.a r15 = this.b;
        if (r13 == false) goto L42;
        r15.d(this.a);
        return;
    L42:
        r15.l(this.a);
        return;
    L31:
        if (p1.m(this.a.realCountry, r12.realCountry) == true) goto L33;
        AccountInfo r7 = this.a;
        r7.realCountry = r12.realCountry;
        d1.y("23432fhuhfi2u327382h3h3r4t5y6u7a", this.a.realCountry);
        goto L33
    L21:
        if (r12.loginType == (-1)) goto L23;
        AccountInfo r8 = this.a;
        r8.loginType = r12.loginType;
        d1.w("ad881fe8abae3cdff2736e66208d9356", this.a.loginType);
        goto L23
    L9:
        r0 = false;
        goto L10
    }

    public void a0(List<UserInfoKS> r2) {
        this.b.m(r2);
    }

    public void m(long r2) {
        this.b.e(r2);
    }

    public AccountInfo n() {
        if (this.g == true) goto L6;
        com.yy.base.logger.m.d("AccountModel", "getAccountInfo 还没 init", new Object[0]);
        x();
    L6:
        return this.a;
    }

    public void o(com.yy.hiyo.login.account.a.h r2) {
        this.b.h(r2);
    }

    public long p() {
        return d1.n("needautoreloginuid", -1);
    }

    @NonNull
    public p r(long r12) {
        p r0 = this.h.i(r12);
        if (r0 != null) goto L5;
        r0 = new p();
        r0.k(d1.p("key_last_login_phonenum" + r12, ""));
        r0.h(d1.p("key_last_login_country_code" + r12, ""));
        r0.g(d1.p("key_last_login_country" + r12, ""));
        r0.j(d1.p("key_last_login_password" + r12, ""));
        r0.i(d1.g("key_login_had_pwd_" + r0.f(), false));
        com.yy.base.logger.m.m("AccountModel", "getPhoneRecord phoneNum: %s, country: %s, countryCode: %s, password: %s, hadPwd: %b", new Object[]{r0.f(), r0.b(), r0.c(), r0.e(), Boolean.valueOf(r0.d())});
        this.h.m(r12, r0);
    L7:
        return r0.a();
    L5:
        com.yy.base.logger.m.m("AccountModel", "getPhoneRecord from map phoneNum: %s, country: %s, countryCode: %s, password: %s, hadPwd: %b", new Object[]{r0.f(), r0.b(), r0.c(), r0.e(), Boolean.valueOf(r0.d())});
        goto L7
    }

    @NonNull
    public p s() {
        p r0 = this.h.i(-1);
        if (r0 != null) goto L5;
        r0 = new p();
        r0.k(d1.p("key_last_login_phonenum", ""));
        r0.h(d1.p("key_last_login_country_code", ""));
        r0.g(d1.p("key_last_login_country", ""));
        r0.i(d1.g("key_login_had_pwd_" + r0.f(), false));
        com.yy.base.logger.m.m("AccountModel", "getRecentPhoneRecord phoneNum: %s, country: %s, countryCode: %s, hadPwd: %b", new Object[]{r0.f(), r0.b(), r0.c(), Boolean.valueOf(r0.d())});
        this.h.m(-1, r0);
    L7:
        return r0.a();
    L5:
        com.yy.base.logger.m.m("AccountModel", "getRecentPhoneRecord from map phoneNum: %s, country: %s, countryCode: %s, hadPwd: %b", new Object[]{r0.f(), r0.b(), r0.c(), Boolean.valueOf(r0.d())});
        goto L7
    }

    public boolean t() {
        return d1.g("key_had_phone_pwd_ever", false);
    }

    public synchronized void x() {
        monitor-enter(this);
        com.yy.base.logger.m.l("AccountModel", "init accountInfo hash %s", new Object[]{Integer.valueOf(this.a.hashCode())});     // Catch: Throwable -> L11
        String r11 = d1.p("6ab5d4d6bfd4465fba03dd147e1396e9", "");     // Catch: Throwable -> L11
        String r10 = d1.p("f809867cfc1983b3a1c87a84e66ed953", "");     // Catch: Throwable -> L11
        this.a.updateToken("AccountModel.init", d1.m("4c41dd1dcb783cde006fcb9744e11455"), r10, r11);     // Catch: Throwable -> L11
        this.a.loginType = d1.l("ad881fe8abae3cdff2736e66208d9356", -1);     // Catch: Throwable -> L11
        this.a.localTimestamp = d1.m("8f39b35b85cf0026dba472c3e984a7e6");     // Catch: Throwable -> L11
        this.a.lifecycle = d1.m("fbb5f182d5838f153823f706dace4085");     // Catch: Throwable -> L11
        this.a.registerCountry = d1.p("e2e23441234hu4124141u4wer3ef45er", "");     // Catch: Throwable -> L11
        this.a.realCountry = d1.p("23432fhuhfi2u327382h3h3r4t5y6u7a", "");     // Catch: Throwable -> L11
        this.a.hasPhonePwd = d1.g("5f1dd2abdc7f9b386cc634fc83791d09", false);     // Catch: Throwable -> L11
        k();     // Catch: Throwable -> L11
        u();     // Catch: Throwable -> L11
        this.b = new com.yy.hiyo.login.account.a();     // Catch: Throwable -> L11
        Y();     // Catch: Throwable -> L11
        this.g = true;     // Catch: Throwable -> L11
        if (this.a.uuid <= 0) goto L8;
        AccountInfo r0 = this.a;     // Catch: Throwable -> L11
        if (r0.hasPhonePwd == true) goto L8;
        p r1 = r(r0.uuid);     // Catch: Throwable -> L11
        this.a.hasPhonePwd = r1.d();     // Catch: Throwable -> L11
    L8:
        u.X(new e(this), 5000);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public boolean y() {
        if (n() != null) goto L5;
    L11:
        return false;
    L5:
        if ("in".equals(n().registerCountry) == false) goto L11;
        if (com.yy.base.g.f == false) goto L12;
        com.yy.base.logger.m.l("AccountModel", "用户的注册国家是印度", new Object[0]);
        return true;
    L12:
        return true;
    }

    public boolean z(AccountInfo r10) {
        if (r10 != null) goto L5;
        return false;
    L5:
        if (r10.isValid() == true) goto L8;
        return false;
    L8:
        if (p1.G(r10.token) == true) goto L10;
        return false;
    L10:
        if (r10.localTimestamp > 0) goto L12;
        return false;
    L12:
        if (r10.lifecycle <= 0) goto L24;
        long r1 = System.currentTimeMillis();
        if (r1 <= 0) goto L25;
        com.yy.base.logger.m.l("AccountModel", "check account valid, localTimestamp: %d, lifecycle: %d, curTime %d", new Object[]{Long.valueOf(r10.localTimestamp), Long.valueOf(r10.lifecycle), Long.valueOf(r1)});
        long r3 = (r10.lifecycle * 60) * 1000;
        if ((r10.localTimestamp - r3) < r1) goto L18;
        return false;
    L18:
        if (r1 >= (r10.localTimestamp + r3)) goto L27;
        return true;
    L27:
        return false;
    L25:
        return false;
    L24:
        return false;
    }
}
