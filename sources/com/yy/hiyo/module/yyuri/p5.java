package com.yy.hiyo.module.yyuri;

import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.yy.appbase.deeplink.DeepLinkReportManager;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.login.account.AccountInfo;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public class p5 extends com.yy.framework.core.k {
    private String a;
    private final com.yy.hiyo.game.service.protocol.a b;
    private final List<Integer> c;
    private volatile boolean d;
    private ConcurrentHashMap<Uri, e> f;
    private boolean g;
    private final Function1<com.yy.appbase.deeplink.data.b, Unit> h;

    class a extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ p5 a;

        a(p5 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(com.yy.hiyo.game.service.bean.j r1, int r2) {
            p5.uO(this.a, "");
        }
    }

    class b implements Function1<com.yy.appbase.deeplink.data.b, Unit> {
        final /* synthetic */ p5 a;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ b b;

            a(b r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.q(com.yy.base.g.b, "handle uri: " + this.a, 1);
            }
        }

        b(p5 r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(com.yy.hiyo.gamelist.base.bean.b r0, com.yy.hiyo.gamelist.base.service.a r1) {
            c(r0, r1);
        }

        private static /* synthetic */ void c(com.yy.hiyo.gamelist.base.bean.b r0, com.yy.hiyo.gamelist.base.service.a r1) {
            r1.nx(r0);
        }

        public Unit b(com.yy.appbase.deeplink.data.b r8) {
            com.yy.base.featurelog.d.b("FTUriHandle", "handle action: %s, is login: %b", new Object[]{r8, Boolean.valueOf(p5.vO(this.a))});
            if (r8 == null) goto L25;
            Uri r2 = r8.e();
            String r3 = r2.toString();
            p5.uO(this.a, r2.toString());
            p5.wO(this.a, r2);
            if (com.yy.base.utils.g.e() == false) goto L8;
            com.yy.appbase.envsetting.a.j().o(r3);
            com.yy.base.taskexecutor.u.X(new a(this, r3), 6000);
        L8:
            if (p5.xO(this.a, r2, "", r8.b()) == true) goto L11;
            return null;
        L11:
            if (p5.yO(this.a) == false) goto L14;
            p5.zO(this.a, r2, r8.b());
            return null;
        L14:
            p5.AO(this.a, r2);
            if (r2.getBooleanQueryParameter("reqHome", false) == true) goto L17;
        L19:
            p5.BO(this.a, r8);
            Runnable r9 = r8.d();
            if (r9 == null) goto L25;
            if (com.yy.base.taskexecutor.u.O() == false) goto L24;
            r9.run();
            goto L25
        L24:
            com.yy.base.taskexecutor.u.W(r9);
            goto L25
        L17:
            if (com.yy.base.utils.p1.E(r3) == true) goto L19;
            final com.yy.hiyo.gamelist.base.bean.b r1 = new com.yy.hiyo.gamelist.base.bean.b();
            r1.c(r3);
            ServiceManagerProxy.c().d(com.yy.hiyo.gamelist.base.service.a.class, new q5(r1));
        L25:
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.yy.appbase.deeplink.data.b r1) {
            return b(r1);
        }
    }

    class c implements com.yy.weight.span.g.a {
        final /* synthetic */ p5 a;

        c(p5 r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.span.g.a
        public void a(String r3, View r4) {
            com.yy.base.featurelog.d.b("FTUriHandle", "onUrlGotoSpanClick : %s", new Object[]{r3});
            if (com.yy.base.utils.p1.E(r3) == false) goto L6;
            return;
        L6:
            if (r3.startsWith("http://") == false) goto L8;
        L9:
            com.yy.framework.core.x.d(p5.CO(this.a), r3);
            return;
        L8:
            if (r3.startsWith("https://") == true) goto L9;
        }
    }

    class d implements Runnable {
        final /* synthetic */ Map.Entry a;
        final /* synthetic */ p5 b;

        d(p5 r1, Map.Entry r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.Wb((Uri) this.a.getKey(), ((e) this.a.getValue()).a);
        }
    }

    private static class e {
        public Object a;

        e(Object r1) {
            this.a = r1;
        }
    }

    public p5(com.yy.framework.core.m r4) {
        super(r4);
        this.a = "";
        this.b = new a(this);
        this.c = Arrays.asList(new Integer[]{Integer.valueOf(com.yy.appbase.yyuri.a.V), Integer.valueOf(com.yy.appbase.yyuri.a.U), Integer.valueOf(com.yy.appbase.yyuri.a.i0), Integer.valueOf(com.yy.appbase.yyuri.a.X), Integer.valueOf(com.yy.appbase.yyuri.a.Y), Integer.valueOf(com.yy.appbase.yyuri.a.a0), Integer.valueOf(com.yy.appbase.yyuri.a.h0), Integer.valueOf(com.yy.appbase.yyuri.a.d0), Integer.valueOf(com.yy.appbase.yyuri.a.e0), Integer.valueOf(com.yy.appbase.yyuri.a.f0), Integer.valueOf(com.yy.appbase.yyuri.a.g0)});
        this.g = false;
        this.h = new b(this);
        com.yy.weight.span.g.a(new c(this));
        getServiceManager().d(com.yy.hiyo.game.service.f.class, new o5(this));
    }

    static /* synthetic */ void AO(p5 r0, Uri r1) {
        r0.IO(r1);
    }

    static /* synthetic */ void BO(p5 r0, com.yy.appbase.deeplink.data.b r1) {
        r0.DO(r1);
    }

    static /* synthetic */ Context CO(p5 r0) {
        return r0.mContext;
    }

    private void DO(com.yy.appbase.deeplink.data.b r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.r() == true) goto L7;
        return;
    L7:
        if (this.c.contains(Integer.valueOf(r3.a())) == false) goto L11;
        KO(r3.e(), r3.b());
        return;
    }

    private boolean EO(Uri r4, String r5, Object r6) {
        if (r4 == null) goto L4;
    L6:
        if (r4 == null) goto L26;
        if (r4.isOpaque() == true) goto L26;
        if (r4.getBooleanQueryParameter("ignoreLoginState", false) == false) goto L13;
        return true;
    L13:
        if (r5 == null) goto L18;
        if (r5.contains("login/changeBind") == false) goto L18;
        return true;
    L18:
        if (com.yy.base.env.l.K() == false) goto L21;
        LO(r4.getBooleanQueryParameter("show_guide", false));
    L21:
        if (this.d == true) goto L24;
        KO(r4, r6);
    L24:
        return this.d;
    L26:
        return this.d;
    L4:
        if (com.yy.base.utils.p1.G(r5) == false) goto L6;
        r4 = Uri.parse(r5);
        goto L6
    }

    private int FI(Uri r2) {
        return Wb(r2, null);
    }

    private void FO() {
        if (this.d == false) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() <= 0) goto L7;
        boolean r0 = true;
    L8:
        this.d = r0;
        GO();
        return;
    L7:
        r0 = false;
        goto L8
    }

    private void GO() {
        if (this.d == true) goto L7;
        com.yy.base.logger.m.w("FTUriHandle", "handle pending uri fail, is not login", new Object[0]);
        return;
    L7:
        if (com.yy.base.utils.r.g(this.f) == false) goto L10;
        com.yy.base.logger.m.w("FTUriHandle", "handle pending uri fail, pending is empty", new Object[0]);
        return;
    L10:
        com.yy.base.logger.m.l("FTUriHandle", "handlePendingUri size: %d", new Object[]{Integer.valueOf(com.yy.base.utils.r.u(this.f))});
        Iterator<Map.Entry<Uri, e>> r0 = this.f.entrySet().iterator();
    L12:
        if (r0.hasNext() == false) goto L14;
        com.yy.base.taskexecutor.u.W(new d(this, r0.next()));
        goto L12
    L14:
        this.f = null;
    }

    private void HO(Uri r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        boolean r1 = false;
        if (r8.getBooleanQueryParameter("noReportHiido", false) == true) goto L8;
        String r0 = r8.getQueryParameter("adId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028473").p("adid", r0).p("deeplink", URLEncoder.encode(r8.toString())).p("function_id", "1001").p("uid", String.valueOf(com.yy.appbase.account.b.n())));
    L8:
        if (com.yy.appbase.account.b.n() <= 0) goto L25;
        String r2 = r8.toString();
        DeepLinkReportManager r3 = DeepLinkReportManager.a;
        r3.g(r2);
        String r4 = r8.getQueryParameter("invite_uid");
        String r5 = r8.getQueryParameter("invite_code");
        if (TextUtils.isEmpty(r4) == true) goto L19;
        com.yy.base.featurelog.d.b("FTUriHandleDeepLink", "report uid : " + r4, new Object[0]);
        AccountInfo r6 = com.yy.hiyo.login.account.m.q().n();
        if (r6 != null) goto L14;
    L16:
        r1 = true;
    L17:
        r3.i(r4, r8.toString(), r1);
        goto L19
    L14:
        if (r6.resultType != 2) goto L16;
    L19:
        if (TextUtils.isEmpty(r5) == true) goto L21;
        r3.h(r5);
    L21:
        String r9 = r8.getQueryParameter("activeId");
        if (TextUtils.isEmpty(r9) == true) goto L26;
        r3.j(r9, r4, r5);
        return;
    L26:
        return;
    }

    private void IO(Uri r5) {
        String r0 = r5.getQueryParameter("start_page_gid");
        if (TextUtils.isEmpty(r0) == true) goto L6;
        com.yy.base.utils.d1.y("key_deeplink_to_start_page_gid" + com.yy.appbase.account.b.n(), r0);
        com.yy.base.utils.d1.y("key_deeplink_to_start_page_type" + com.yy.appbase.account.b.n(), r5.getQueryParameter("start_page_type"));
        return;
    }

    private /* synthetic */ void JO(com.yy.hiyo.game.service.f r2) {
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(this.b);
    }

    private void KO(Uri r4, Object r5) {
        com.yy.base.logger.m.l("FTUriHandle", "pendingUri, uri : %s, extendPram : %s", new Object[]{r4, r5});
        if (r4 != null) goto L6;
        return;
    L6:
        if (this.f != null) goto L8;
        this.f = new ConcurrentHashMap();
    L8:
        this.f.put(r4, new e(r5));
    }

    private void LO(boolean r4) {
        com.yy.base.logger.m.l("FTUriHandle", "setHomeGuideView isShow: %b", new Object[]{Boolean.valueOf(r4)});
        com.yy.base.utils.d1.u("game_guide_", r4);
    }

    private int bC(Uri r2) {
        return DeepLinkService.a.y(r2);
    }

    private int nO(String r2) {
        return oe(r2, null);
    }

    private int oe(String r4, Object r5) {
        com.yy.base.featurelog.d.b("FTUriHandle", "handleUriString : %s, extendPram : %s", new Object[]{r4, r5});
        if (EO(null, r4, r5) == true) goto L5;
        return -2;
    L5:
        return DeepLinkService.a.m(r4, r5, this.h);
    }

    private int py(String r1) {
        if (r1 == null) goto L4;
        Uri r2 = Uri.parse(r1);
    L6:
        return bC(r2);
    L4:
        r2 = null;
        goto L6
    }

    public static /* synthetic */ void tO(p5 r0, com.yy.hiyo.game.service.f r1) {
        r0.JO(r1);
    }

    static /* synthetic */ String uO(p5 r0, String r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ boolean vO(p5 r0) {
        return r0.d;
    }

    static /* synthetic */ void wO(p5 r0, Uri r1) {
        r0.HO(r1);
    }

    static /* synthetic */ boolean xO(p5 r0, Uri r1, String r2, Object r3) {
        return r0.EO(r1, r2, r3);
    }

    static /* synthetic */ boolean yO(p5 r0) {
        return r0.g;
    }

    static /* synthetic */ void zO(p5 r0, Uri r1, Object r2) {
        r0.KO(r1, r2);
    }

    public int Wb(Uri r4, Object r5) {
        com.yy.base.featurelog.d.b("FTUriHandle", "handleUri : %s, extendPram : %s", new Object[]{r4, r5});
        if (EO(r4, null, r5) == true) goto L5;
        return -2;
    L5:
        return DeepLinkService.a.l(r4, r5, this.h);
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r6) {
        int r0 = com.yy.hiyo.main.msg.a.Q;
        int r1 = r6.what;
        if (r0 != r1) goto L17;
        Object r2 = r6.obj;
        if ((r2 instanceof Uri) == false) goto L10;
        int r7 = FI((Uri) r2);
    L8:
        return Integer.valueOf(r7);
    L10:
        if ((r2 instanceof Object[]) == false) goto L44;
        Object[] r3 = (Object[]) r2;
        if (r3.length != 2) goto L44;
        Object r4 = r3[0];
        if ((r4 instanceof Uri) == false) goto L44;
        r7 = Wb((Uri) r4, r3[1]);
    L44:
        return super.handleMessageSync(r6);
    L17:
        if (com.yy.hiyo.main.msg.a.S != r1) goto L29;
        Object r5 = r6.obj;
        if ((r5 instanceof String) == false) goto L22;
        r7 = nO((String) r5);
        goto L8
    L22:
        if ((r5 instanceof Object[]) == false) goto L44;
        Object[] r8 = (Object[]) r5;
        if (r8.length != 2) goto L44;
        Object r9 = r8[0];
        if ((r9 instanceof String) == false) goto L44;
        r7 = oe((String) r9, r8[1]);
        goto L8
    L29:
        if (com.yy.hiyo.main.msg.a.R != r1) goto L37;
        Object r10 = r6.obj;
        if ((r10 instanceof Uri) == false) goto L34;
        r7 = bC((Uri) r10);
        goto L8
    L34:
        if ((r10 instanceof String) == false) goto L44;
        r7 = py((String) r10);
        goto L8
    L37:
        if (com.yy.framework.core.d.MSG_GET_GAME_INVITE_LINK != r1) goto L41;
        return this.a;
    L41:
        if (r1 != com.yy.hiyo.mixmodule.base.b.e) goto L44;
        FO();
        goto L44
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        int r6 = r5.a;
        if (r6 != com.yy.framework.core.e.q) goto L9;
        com.yy.base.featurelog.d.b("FTUriHandle", "N_LOGIN_SUCCESS, mIsLoginCompleted = %b", new Object[]{Boolean.valueOf(this.d)});
    L7:
        GO();
        return;
    L9:
        if (r6 != com.yy.framework.core.a0.w) goto L13;
        com.yy.base.featurelog.d.b("FTUriHandle", "N_SHOW_HOME_PAGE, mIsLoginCompleted = %b", new Object[]{Boolean.valueOf(this.d)});
    L11:
        FO();
        return;
    L13:
        if (r6 != com.yy.framework.core.a0.z) goto L16;
        com.yy.base.featurelog.d.b("FTUriHandle", "N_LOGIN_PROCESS_COMPLETED, mIsLoginCompleted = %b", new Object[]{Boolean.valueOf(this.d)});
        goto L11
    L16:
        if (r6 != com.yy.framework.core.e.r) goto L19;
        com.yy.base.featurelog.d.b("FTUriHandle", "N_LOGIN_LOGIN_OUT", new Object[0]);
        this.d = false;
        this.f = null;
        return;
    L19:
        if (r6 != com.yy.framework.core.a0.N) goto L22;
        com.yy.base.featurelog.d.b("FTUriHandle", "N_PERMISSION_REQUEST_SHOW", new Object[0]);
        this.g = true;
        return;
    L22:
        if (r6 != com.yy.framework.core.a0.O) goto L28;
        com.yy.base.featurelog.d.b("FTUriHandle", "N_PERMISSION_REQUEST_ANSWERED", new Object[0]);
        this.g = false;
        goto L7
    }
}
