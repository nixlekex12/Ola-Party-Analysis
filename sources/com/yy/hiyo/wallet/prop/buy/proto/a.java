package com.yy.hiyo.wallet.prop.buy.proto;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.hiyo.grace.g;
import com.huawei.hms.common.internal.RequestManager;
import com.yy.appbase.data.f;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.revenue.gift.c;
import com.yy.hiyo.wallet.base.revenue.gift.event.e;
import com.yy.hiyo.wallet.base.revenue.proto.RevenueProtoRes;
import com.yy.hiyo.wallet.prop.data.param.d;
import com.yy.mobile.framework.revenuesdk.gift.protocol.v;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private final com.yy.hiyo.wallet.prop.buy.monitor.a a;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.buy.proto.a$a, reason: collision with other inner class name */
    class RunnableC2501a implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.prop.buy.proto.param.a a;
        final /* synthetic */ e b;
        final /* synthetic */ a c;

        RunnableC2501a(a r1, com.yy.hiyo.wallet.prop.buy.proto.param.a r2, e r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a(this.c, this.a, this.b);
        }
    }

    class b extends com.yy.hiyo.wallet.base.revenue.proto.a.c {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ e e;
        final /* synthetic */ com.yy.hiyo.wallet.prop.buy.proto.param.a f;
        final /* synthetic */ a g;

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.buy.proto.a$b$a, reason: collision with other inner class name */
        class RunnableC2502a implements Runnable {
            final /* synthetic */ RevenueProtoRes a;
            final /* synthetic */ b b;

            RunnableC2502a(b r1, RevenueProtoRes r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                b r0 = this.b;
                a.c(r0.g, r0.d, r0.f.d(), this.a, this.b.e);
            }
        }

        b(a r1, String r2, String r3, e r4, com.yy.hiyo.wallet.prop.buy.proto.param.a r5) {
            this.g = r1;
            this.c = r2;
            this.d = r3;
            this.e = r4;
            this.f = r5;
        }

        @Override // com.yy.base.okhttp.callback.a
        public void a(g r2, Exception r3, int r4) {
            m.c("FTGiftBuyPropRequest", "sendGift url: %s", r3, new Object[]{this.c});
            String r5 = r3.getMessage();
            a.b(this.g).f(this.d, String.valueOf(com.yy.base.utils.network.g.s(r3)));
            a.b(this.g).c(this.d, 10002, r5);
            c.b(this.e, 10002, r5);
        }

        @Override // com.yy.base.okhttp.callback.a
        public /* bridge */ /* synthetic */ void b(Object r1, int r2) {
            c((RevenueProtoRes) r1, r2);
        }

        public void c(RevenueProtoRes r4, int r5) {
            Object[] r0 = new Object[1];
            if (r4 != null) goto L5;
            boolean r2 = true;
        L6:
            r0[0] = Boolean.valueOf(r2);
            m.l("FTGiftBuyPropRequest", "sendDataAsync onResponse response == null: %b", r0);
            a.b(this.g).f(this.d, "0");
            if (r4 != null) goto L11;
            a.b(this.g).c(this.d, 10003, "response of send gift data is null");
            c.b(this.e, 10003, "response of send gift data is null");
            return;
        L11:
            if (r4.result == 1) goto L15;
            String r6 = "result of response error return from service with result: " + r4.result;
            a.b(this.g).c(this.d, r4.result + 21000, r6);
            c.b(this.e, r4.result + 21000, r6);
            return;
        L15:
            if (u.O() == false) goto L17;
            u.q(new RunnableC2502a(this, r4));
            return;
        L17:
            a.c(this.g, this.d, this.f.d(), r4, this.e);
            return;
        L5:
            r2 = false;
            goto L6
        }
    }

    public a() {
        this.a = new com.yy.hiyo.wallet.prop.buy.monitor.a();
    }

    static /* synthetic */ void a(a r0, com.yy.hiyo.wallet.prop.buy.proto.param.a r1, e r2) {
        r0.k(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.wallet.prop.buy.monitor.a b(a r0) {
        return r0.a;
    }

    static /* synthetic */ void c(a r0, String r1, int r2, RevenueProtoRes r3, e r4) {
        r0.h(r1, r2, r3, r4);
    }

    private String e(String r2) {
        return com.yy.base.utils.json.a.f(r2).optString("confirmUrl");
    L4:
        e = move-exception;
        m.e("FTGiftBuyPropRequest", e);
        return "";
    }

    private int f(d r1) {
        if (i(r1) == false) goto L6;
        return 1042;
    L6:
        return 1009;
    }

    private String g() {
        if (ServiceManagerProxy.d() != null) goto L5;
        return "";
    L5:
        UserInfoKS r0 = ((g0) ServiceManagerProxy.d().U(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r0 != null) goto L8;
        return "";
    L8:
        return r0.nick;
    }

    @WorkerThread
    private void h(String r4, int r5, RevenueProtoRes r6, e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r7) {
        v r0 = new v(r6.jsonMsg);
        if (r0.l() == 1) goto L16;
        int r8 = r0.l() + 21000;
        if (r8 != 20990) goto L8;
        String r9 = e(r6.jsonMsg);
    L14:
        this.a.c(r4, r8, r9);
        c.b(r7, r8, r9);
        return;
    L8:
        if (r8 != 20928) goto L10;
    L13:
        r9 = r0.f();
        goto L14
    L10:
        if (r8 == 20982) goto L13;
        r9 = "result of jsonMsg error return from service with code: " + r0.l() + "； msg: " + r0.f();
        goto L14
    L16:
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r1 = null;
        if (TextUtils.isEmpty(r0.e()) == true) goto L19;
        r1 = c.s(r0.e());
    L19:
        com.yy.hiyo.wallet.base.revenue.prop.bean.d r10 = j(r5, r0, r1);
        r10.i = r6.jsonMsg;
        this.a.i(r4);
        c.c(r7, r10);
    }

    private boolean i(d r3) {
        if (r3.g() != null) goto L5;
    L7:
        return false;
    L5:
        if (r3.g().size() <= 1) goto L7;
        return true;
    }

    private com.yy.hiyo.wallet.base.revenue.prop.bean.d j(int r14, v r15, com.yy.hiyo.wallet.base.revenue.prop.bean.c r16) {
        if (r15.m() > 0) goto L5;
        long r0 = r15.p();
    L6:
        int r4 = r15.g();
        int r5 = r15.d();
        return new com.yy.hiyo.wallet.base.revenue.prop.bean.d(r14, r4, r5, r0, r15.n(), r15.k(), r15.j(), r16);
    L5:
        r0 = r15.m();
        goto L6
    }

    private void k(com.yy.hiyo.wallet.prop.buy.proto.param.a r21, e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r22) {
        d r1 = r21.b();
        com.yy.hiyo.wallet.base.pay.bean.d r2 = r21.c();
        f r3 = com.yy.hiyo.wallet.base.revenue.proto.a.b();
        f r4 = f.e();
        if (r2 == null) goto L6;
    L4:
        int r5 = f(r1);
    L9:
        com.yy.hiyo.wallet.base.revenue.proto.b.C2467b r8 = com.yy.hiyo.wallet.base.revenue.proto.b.g();
        r8.i(1802);
        r8.n(0);
        r8.k(r5);
        r8.l(com.yy.appbase.account.b.v());
        String r10 = com.yy.hiyo.wallet.base.revenue.proto.a.f();
        r3.f("seq", r10);
        r3.f("cmd", Integer.valueOf(r5));
        r3.f("usedChannel", Integer.valueOf(r21.d()));
        r3.f("propsId", Integer.valueOf(r1.f()));
        r3.f("count", Integer.valueOf(r1.c()));
        r3.f("currencyType", 1805);
        if (i(r1) == false) goto L16;
        JSONArray r0 = new JSONArray();
        Iterator<com.yy.hiyo.wallet.prop.data.bean.c> r16 = r1.g().iterator();
    L12:
        int r18 = r5;
        if (r16.hasNext() == false) goto L15;
        com.yy.hiyo.wallet.prop.data.bean.c r17 = r16.next();
        String r19 = r10;
        f r11 = f.e();
        r11.f("uid", r17.b());
        r11.f("yyno", r17.d());
        r11.f("nickName", r17.a());
        r11.f("userType", Integer.valueOf(r17.c()));
        r0.put(r11.b());
        r5 = r18;
        r10 = r19;
        goto L12
    L15:
        String r110 = r10;
        f r6 = f.e();
        r6.f("uid", Long.valueOf(com.yy.appbase.account.b.n()));
        r6.f("yyno", 0);
        r6.f("nickName", g());
        r3.f("senderUserInfo", r6.b());
        r3.f("recverUserInfos", r0);
        r4.f("playType", "1");
    L23:
        if (r1.j() == true) goto L31;
        int r7 = 29;
        if (r21.c() != null) goto L27;
    L29:
        r3.f("payWay", Integer.valueOf(r7));
        goto L31
    L27:
        if (r21.c().l() <= 0) goto L29;
        r7 = r21.c().l();
    L31:
        if (r2 == null) goto L33;
    L126:
        if (r2 == null) goto L129;
        r4.f("quantity", String.valueOf(r2.o()));
        r4.f("unitPrice", Double.valueOf(r2.s()));
        r4.f("product_id", r2.m());
    L129:
        if (TextUtils.isEmpty(r21.a()) == true) goto L132;
        r4.c(r21.a());
    L132:
        if (com.yy.base.env.a.c() == true) goto L134;
        r4.f("appCode", 3);
    L134:
        Object r9 = com.yy.framework.core.v.r().i(com.yy.appbase.a.d.l);
        if ((r9 instanceof Boolean) == true) goto L137;
    L139:
        r3.f("expand", r4.a());
        r8.m(r3.b());
        com.yy.hiyo.wallet.base.revenue.proto.b r12 = r8.j();
        String r13 = com.yy.hiyo.wallet.base.revenue.proto.a.d("api", r12.d());
        m.l("FTGiftBuyPropRequest", "sendGift url: %s", new Object[]{r13});
        String r14 = r110;
        this.a.h(r14, r18, r21.e, r21);
        com.yy.hiyo.wallet.base.revenue.proto.a.e(r13, r12, new b(this, r13, r14, r22, r21));
        return;
    L137:
        if (((Boolean) r9).booleanValue() == false) goto L139;
        r4.f("paidLive", 1);
        goto L139
    L33:
        if (r1.d() == null) goto L126;
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r15 = r1.d();
        r4.f("senderHeaderUrl", r15.a);
        r4.f("receiverHeaderUrl", r15.b);
        r4.f("bid", r15.c);
        r4.f("roomOwnerUid", Long.valueOf(r15.d));
        if (TextUtils.isEmpty(r15.f) == true) goto L38;
        r4.f("gameId", r15.f);
    L38:
        if (TextUtils.isEmpty(r15.g) == true) goto L41;
        r4.f("giftSlogan", r15.g);
    L41:
        if (TextUtils.isEmpty(r15.h) == true) goto L44;
        r4.f("topId", r15.h);
    L44:
        if (TextUtils.isEmpty(r15.i) == true) goto L47;
        r4.f("subId", r15.i);
    L47:
        if (TextUtils.isEmpty(r15.t) == true) goto L49;
        r4.f("vcid", r15.t);
    L49:
        r4.f("giftLevel", Integer.valueOf(r15.j));
        int r20 = r15.l;
        if (r20 == 0) goto L58;
        r4.f("mode", Integer.valueOf(r20));
        int r23 = r15.m;
        if (r23 == 0) goto L54;
        r4.f("sub_mode", Integer.valueOf(r23));
    L54:
        int r24 = r15.r;
        if (r24 == 0) goto L58;
        r4.f("videoMode", Integer.valueOf(r24));
    L58:
        if (TextUtils.isEmpty(r15.y) == true) goto L60;
        r4.f("pkId", r15.y);
    L60:
        r4.f("pkFinishTime", Long.valueOf(r15.w));
        if (TextUtils.isEmpty(r15.o) == true) goto L68;
        String r25 = com.yy.base.utils.json.a.f(r15.o).optString("dispatch_id");     // Catch: JSONException -> L64
    L66:
        r4.f("pushToken", r25);
    L64:
        e = move-exception;
        m.d("FTGiftBuyPropRequest", "parse recommendToken error, " + e.getMessage(), new Object[0]);
        r25 = "";
    L68:
        if (TextUtils.isEmpty(r15.s) == true) goto L71;
        r4.f("round_id", r15.s);
    L71:
        if (r15.q > 0) goto L73;
    L80:
        int r26 = r15.x;
        if (r26 <= 0) goto L83;
        r4.f("modePlay", Integer.valueOf(r26));
    L83:
        r4.f("minCharm", Integer.valueOf(r15.z));
        if (TextUtils.isEmpty(r15.u) == true) goto L87;
        r4.f("familyName", r15.u);
    L87:
        if (TextUtils.isEmpty(r15.v) == true) goto L90;
        r4.f("familyLvIcon", r15.v);
    L90:
        if (TextUtils.isEmpty(r15.A) == true) goto L93;
        r4.f("songId", r15.A);
    L93:
        if (TextUtils.isEmpty(r15.B) == true) goto L96;
        r4.f("songName", r15.B);
    L96:
        if (r.e(r15.C) == true) goto L98;
        r4.f("vipSign", r15.C);
    L98:
        int r27 = r15.D;
        if (r27 <= 0) goto L102;
        r4.f("theme_id", Integer.valueOf(r27));
    L102:
        if (TextUtils.isEmpty(r15.E) == true) goto L104;
        r4.f("gift_trans_token", r15.E);
    L104:
        int r28 = r15.F;
        if (r28 <= 0) goto L107;
        r4.f("from_type", Integer.valueOf(r28));
    L107:
        int r29 = r15.G;
        if (r29 <= 0) goto L110;
        r4.f("virtual_scene_version", Integer.valueOf(r29));
    L110:
        int r30 = r15.H;
        if (r30 <= 0) goto L114;
        r4.f("in_seat", Integer.valueOf(r30));
    L114:
        if (TextUtils.isEmpty(r15.I) == true) goto L117;
        r4.f("sessionId", r15.I);
    L117:
        if (TextUtils.isEmpty(r15.L) == true) goto L119;
        r4.f("partIds", r15.L);
        r4.f("diyContent", r15.M);
    L119:
        int r31 = r15.O;
        if (r31 <= 0) goto L122;
        r4.f("lookRoom", Integer.valueOf(r31));
    L122:
        int r32 = r15.P;
        if (r32 <= 0) goto L125;
        r4.f("recvPlatform", Integer.valueOf(r32));
    L125:
        r4.f("needSign", Boolean.valueOf(r15.S));
        goto L126
    L73:
        if (i(r1) == false) goto L79;
        m.d("FTGiftBuyPropRequest", "全麦和pk同时存在？", new Object[0]);
        if (com.yy.base.g.f == false) goto L79;
        throw new IllegalArgumentException("全麦和pk同时存在？");
    L79:
        r4.f("playType", "" + r15.q);
        goto L80
    L16:
        r18 = r5;
        r110 = r10;
        r3.f("uid", Long.valueOf(com.yy.appbase.account.b.n()));
        r3.f("senderuid", Long.valueOf(com.yy.appbase.account.b.n()));
        r3.f("sendernickname", g());
        r3.f("anchorUid", Long.valueOf(r1.a()));
        r3.f("bid", r1.h());
        if (r1.g() != null) goto L19;
    L21:
        r3.f("recveruid", 0);
        r3.f("recvernickname", "");
        goto L23
    L19:
        if (r1.g().isEmpty() == true) goto L21;
        com.yy.hiyo.wallet.prop.data.bean.c r33 = r1.g().get(0);
        r3.f("recveruid", r33.b());
        r3.f("recvernickname", r33.a());
        r3.f("userType", Integer.valueOf(r33.c()));
        goto L23
    L6:
        if (r1.i() == true) goto L4;
        r5 = 1007;
        goto L9
    }

    public void d(com.yy.hiyo.wallet.prop.buy.proto.param.a r2, e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r3) {
        if (r2 != null) goto L4;
    L16:
        int r4 = 10001;
        String r0 = "param is null";
    L9:
        c.b(r3, r4, r0);
        return;
    L4:
        if (r2.b() == null) goto L16;
        if (com.yy.hiyo.login.base.utils.a.a(8) == false) goto L12;
        r4 = RequestManager.NOTIFY_CONNECT_FAILED;
        r0 = "guest can not buy prop";
        goto L9
    L12:
        if (u.O() == false) goto L14;
        u.q(new RunnableC2501a(this, r2, r3));
        return;
    L14:
        k(r2, r3);
    }
}
