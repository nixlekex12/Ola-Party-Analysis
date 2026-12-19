package com.yy.hiyo.im.session.model;

import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import com.live.party.R;
import com.yy.appbase.data.ChatSessionDBBean;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.session.base.interfaces.IChatSession;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ChatSession<LastMessage> extends androidx.databinding.a implements IChatSession, com.yy.hiyo.im.session.ui.adapter.e {
    public static Map<Integer, Class> T;
    public static Map<Integer, Class> U;
    private int A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f983J;
    private String K;
    private int L;

    @Nullable
    private String M;
    private UserOnlineDBBean N;

    @IChatSession.PresentWeight
    private int O;
    private long P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private ChatSessionDBBean a;
    private final int b;
    private String c;
    private String d;
    private CharSequence f;
    private CharSequence g;
    private int h;
    private long i;
    private long j;
    private long k;
    private volatile LastMessage l;
    private List<String> m;
    private int n;
    private String o;
    private boolean p;
    private long q;
    private String r;
    protected UserInfoKS s;
    private String t;
    private String u;
    private int v;
    private boolean w;
    private int x;
    private boolean y;
    private int z;

    @Retention(RetentionPolicy.SOURCE)
    public @interface SessionType {
    }

    static {
        T = new HashMap();
        U = new HashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChatSession(int r4, LastMessage r5) {
        this.f = "";
        this.g = "";
        this.k = -1;
        this.m = new ArrayList();
        this.n = R.drawable.icon_avatar_default_female;
        this.p = true;
        this.v = 0;
        this.w = true;
        this.y = false;
        this.z = 0;
        this.F = false;
        this.G = true;
        this.K = "";
        this.O = 0;
        this.S = false;
        this.b = r4;
        this.l = r5;
        if ((r5 instanceof ImMessageDBBean) == false) goto L5;
        b0(((ImMessageDBBean) r5).getFromDiscoveryPage());
    L5:
        I();
    }

    public static void J(com.yy.hiyo.im.session.bean.e r3) {
        if (r3 == null) goto L5;
        U.put(Integer.valueOf(r3.c()), r3.b());
        T.put(Integer.valueOf(r3.c()), r3.a());
        return;
    }

    public static ChatSession a(ChatSessionDBBean r9) {
        ChatSession r1 = null;
        int r2 = r9.i();     // Catch: Exception -> L26
        if (r9.k() != 10) goto L7;
        if (r2 == 3) goto L7;
        r2 = 3;
    L7:
        Object r3 = com.yy.base.utils.json.a.j(r9.e(), T.get(Integer.valueOf(r2)));     // Catch: Exception -> L26
        ChatSession r4 = (ChatSession) U.get(Integer.valueOf(r2)).getConstructor(new Class[]{T.get(Integer.valueOf(r2))}).newInstance(new Object[]{r3});     // Catch: Exception -> L26
        r4.x0(r9.l());     // Catch: Exception -> L24
        r4.r = r9.c();     // Catch: Exception -> L24
        r4.y0(r9.m());     // Catch: Exception -> L24
        r4.G = r9.d();     // Catch: Exception -> L24
        r4.k = r9.b();     // Catch: Exception -> L24
        r4.H = r9.p();     // Catch: Exception -> L24
        int r5 = r9.g();     // Catch: Exception -> L24
        int r6 = 5;
        if (r5 == 0) goto L15;
        if (r5 == 3) goto L15;
        if (r5 == 1) goto L15;
        if (r5 == 5) goto L15;
        r5 = 0;
    L15:
        if (r4.H == false) goto L18;
        if (r5 >= 5) goto L18;
    L19:
        r4.O = r6;     // Catch: Exception -> L24
        long r7 = r9.h();     // Catch: Exception -> L24
        if (r7 != 0) goto L22;
        r7 = r9.j();     // Catch: Exception -> L24
    L22:
        r4.P = r7;     // Catch: Exception -> L24
        r4.e0(r9.n());     // Catch: Exception -> L24
        r4.i0(r9.o());     // Catch: Exception -> L24
        return r4;
    L18:
        r6 = r5;
    L24:
        e = e;
        r1 = r4;
    L27:
        e.printStackTrace();
        if (r1 == null) goto L31;
        r1.B0(false);
    L31:
        return r1;
    L26:
        e = e;
        goto L27
    }

    @Bindable
    public int A() {
        return this.A;
    }

    public void A0(UserOnlineDBBean r1) {
        this.N = r1;
    }

    @Bindable
    public CharSequence B() {
        return this.f;
    }

    public void B0(boolean r1) {
        this.p = r1;
    }

    @Bindable
    public long C() {
        return this.i;
    }

    public void C0() {
    }

    @Bindable
    public boolean D() {
        return this.w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void D0(LastMessage r2) {
        this.l = r2;
        if ((r2 instanceof ImMessageDBBean) == false) goto L5;
        b0(((ImMessageDBBean) r2).getFromDiscoveryPage());
    L5:
        I();
    }

    @Bindable
    public int E() {
        return this.h;
    }

    @Bindable
    public int F() {
        return this.v;
    }

    @Bindable
    public CharSequence G() {
        return this.g;
    }

    @Nullable
    @Bindable
    public UserOnlineDBBean H() {
        return this.N;
    }

    public abstract void I();

    @Bindable
    public boolean K() {
        return this.f983J;
    }

    public boolean L() {
        long r0 = System.currentTimeMillis();
        long r2 = this.k;
        if ((r0 - r2) > 0) goto L5;
    L7:
        return false;
    L5:
        if (r2 <= 0) goto L7;
        return true;
    }

    public boolean M() {
        return this.Q;
    }

    @Bindable
    public boolean N() {
        return this.B;
    }

    public boolean O() {
        return this.R;
    }

    @Bindable
    public boolean P() {
        return this.S;
    }

    public boolean Q() {
        return this.H;
    }

    public boolean R() {
        if ("1".equals(this.r) == true) goto L5;
    L7:
        return false;
    L5:
        if (com.yy.appbase.extensions.f.b(this.s) == true) goto L7;
        return true;
    }

    public boolean S() {
        return this.p;
    }

    public void T(int r1) {
        this.z = r1;
        notifyPropertyChanged(4);
    }

    public void U(List<String> r2) {
        if (com.yy.base.utils.r.f(r2) == true) goto L5;
        this.m = r2;
    L5:
        notifyPropertyChanged(6);
    }

    public void V(int r1) {
        this.x = r1;
        notifyPropertyChanged(9);
    }

    public void W(long r1) {
        this.j = r1;
        notifyPropertyChanged(11);
    }

    public void X(String r1) {
        this.K = r1;
    }

    public void Y(int r1) {
        this.L = r1;
    }

    public void Z(int r1) {
        if (r1 == 0) goto L4;
        this.n = r1;
    L4:
        notifyPropertyChanged(16);
    }

    public void a0(long r1) {
        this.k = r1;
        notifyPropertyChanged(18);
    }

    public void b0(boolean r1) {
        this.I = r1;
        notifyPropertyChanged(21);
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.IChatSession
    public UserInfoKS c() {
        return this.s;
    }

    public void c0(@Nullable String r1) {
        this.M = r1;
        notifyPropertyChanged(24);
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.IChatSession
    public String d() {
        String r0 = this.K;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public void d0(boolean r1) {
        this.G = r1;
        notifyPropertyChanged(25);
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.IChatSession
    @Bindable
    public List<String> e() {
        return this.m;
    }

    public void e0(boolean r1) {
        this.Q = r1;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.IChatSession
    public int f() {
        return this.L;
    }

    public void f0(boolean r1) {
        this.C = r1;
        notifyPropertyChanged(30);
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.IChatSession
    @Bindable
    public int g() {
        return this.b;
    }

    public void g0(boolean r1) {
        this.D = r1;
        notifyPropertyChanged(31);
    }

    @Bindable
    public String getAvatarUrl() {
        return this.o;
    }

    @Bindable
    public String getDistance() {
        return this.t;
    }

    public int getListViewType() {
        return 0;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.IChatSession
    @Bindable
    public String getSessionId() {
        return this.c;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.IChatSession
    @Bindable
    public String getTitle() {
        return this.d;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.IChatSession
    public long getUid() {
        return this.q;
    }

    @Bindable
    public int h() {
        return this.z;
    }

    public void h0(boolean r1) {
        this.E = r1;
        notifyPropertyChanged(32);
    }

    @Bindable
    public int i() {
        return this.x;
    }

    public void i0(boolean r1) {
        this.R = r1;
    }

    @Bindable
    public long j() {
        return this.j;
    }

    public void j0(String r1) {
        this.u = r1;
        notifyPropertyChanged(34);
    }

    public ChatSessionDBBean k() {
        if (this.a != null) goto L5;
        this.a = new ChatSessionDBBean();
    L5:
        String r0 = "";
    L10:
        e = move-exception;
        e.printStackTrace();
    L12:
        this.a.B(this.c);
        this.a.v(r0);
        this.a.C(this.b);
        this.a.G(this.h);
        this.a.E(this.i);
        this.a.F(this.q);
        this.a.t(this.r);
        this.a.H(this.v);
        this.a.s(this.k);
        this.a.u(this.G);
        this.a.D(this.H);
        this.a.z(this.O);
        this.a.A(this.P);
        this.a.x(this.Q);
        this.a.y(this.R);
        return this.a;
    L7:
        if (this.l == null) goto L12;
        r0 = com.yy.base.utils.json.a.o(this.l);     // Catch: Exception -> L10
        goto L12
    }

    public void k0(int r1) {
        this.O = r1;
        notifyPropertyChanged(35);
    }

    @Bindable
    public int l() {
        return this.n;
    }

    public void l0(long r4) {
        if (r4 > this.P) goto L5;
        return;
    L5:
        this.P = r4;
        notifyPropertyChanged(36);
    }

    @Bindable
    public long m() {
        return this.k;
    }

    public void m0(boolean r1) {
        this.F = r1;
        notifyPropertyChanged(38);
    }

    @Bindable
    public boolean n() {
        return this.I;
    }

    public void n0(String r1) {
        this.r = r1;
    }

    @Nullable
    @Bindable
    public String o() {
        return this.M;
    }

    public void o0(String r1) {
        this.c = r1;
    }

    @Bindable
    public boolean p() {
        return this.G;
    }

    public void p0(boolean r1) {
        this.y = r1;
        notifyPropertyChanged(44);
    }

    @Bindable
    public LastMessage q() {
        return this.l;
    }

    public void q0(boolean r1) {
        this.S = r1;
        notifyPropertyChanged(46);
    }

    @Bindable
    public boolean r() {
        return this.C;
    }

    public void r0(int r1) {
        this.A = r1;
        notifyPropertyChanged(47);
    }

    @Bindable
    public boolean s() {
        return this.D;
    }

    public void s0(boolean r1) {
        this.H = r1;
    }

    public void setAvatarUrl(String r1) {
        this.o = r1;
        notifyPropertyChanged(5);
    }

    public void setDistance(String r1) {
        this.t = r1;
        notifyPropertyChanged(17);
    }

    public void setUid(long r1) {
        this.q = r1;
    }

    @Bindable
    public boolean t() {
        return this.E;
    }

    public void t0(CharSequence r1) {
        this.f = r1;
        notifyPropertyChanged(48);
    }

    @Bindable
    public String u() {
        return this.u;
    }

    public void u0(long r1) {
        this.i = r1;
        notifyPropertyChanged(49);
    }

    @IChatSession.PresentWeight
    @Bindable
    public int v() {
        return this.O;
    }

    public void v0(String r1) {
        this.d = r1;
        notifyPropertyChanged(com.yy.hiyo.im.session.a.b);
    }

    @Bindable
    public long w() {
        return this.P;
    }

    public void w0(boolean r1) {
        this.w = r1;
        notifyPropertyChanged(54);
    }

    @Bindable
    public boolean x() {
        return this.F;
    }

    public void x0(int r6) {
        com.yy.base.logger.m.l("ChatSession", "ChannelEntranceSession setUnReadCounts :%d, %s", new Object[]{Integer.valueOf(r6), getSessionId()});
        this.h = r6;
        this.g = x0.l(R.string.title_session_unread_txt, new Object[]{Integer.valueOf(r6)});
        notifyPropertyChanged(57);
        notifyPropertyChanged(59);
    }

    public String y() {
        return this.r;
    }

    public void y0(int r1) {
        this.v = r1;
        notifyPropertyChanged(58);
    }

    @Bindable
    public boolean z() {
        return this.y;
    }

    public void z0(UserInfoKS r1) {
        this.s = r1;
    }
}
