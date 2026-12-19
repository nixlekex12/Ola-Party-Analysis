package com.yy.hiyo.im.session.localpush;

import android.net.Uri;
import com.yy.appbase.abtest.l;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.i0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h6;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.im.base.data.f;
import com.yy.hiyo.im.v;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class c {
    private boolean a;

    class a implements com.yy.hiyo.im.session.interfaces.d {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(a r0, h6.b r1) {
            r0.c(r1);
        }

        private /* synthetic */ void c(h6.b r3) {
            c.a(this.a, r3, false);
        }

        @Override // com.yy.hiyo.im.session.interfaces.d
        public void a(final h6.b r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            u.W(new com.yy.hiyo.im.session.localpush.b(this, r2));
        }
    }

    class b implements l {
        final /* synthetic */ h6.b a;
        final /* synthetic */ long b;
        final /* synthetic */ com.yy.hiyo.im.session.interfaces.d c;
        final /* synthetic */ c d;

        b(c r1, h6.b r2, long r3, com.yy.hiyo.im.session.interfaces.d r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // com.yy.appbase.abtest.l
        public void a(JSONObject r8, int r9) {
            int r1 = 0;
            if (r8 == null) goto L33;
            if (r9 != 0) goto L33;
            m.l("ImCommonMsgPresenter", "filterSendCommonMsg getABTestValueByKey jumpUrl: %s  json: %s  error: %s  ABValue: %s", new Object[]{this.a.c, r8.toString(), Integer.valueOf(r9), this.a.g});
            if (p1.n(r8.optString("action"), this.a.g) == true) goto L10;
            return;
        L10:
            if (e.i(com.yy.appbase.kvomodule.module.c.class) == null) goto L14;
            UserInfoKS r10 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
            if (r10 == null) goto L14;
            int r11 = com.yy.base.utils.m.e(r10.birthday);
        L15:
            int r12 = com.yy.base.env.l.y();
            m.l("ImCommonMsgPresenter", "todayOpenTimes: %s, currUserAge: %d", new Object[]{Integer.valueOf(r12), Integer.valueOf(r11)});
        L17:
            if (r1 >= this.a.i.size()) goto L32;
            h6.a r0 = this.a.i.get(r1);
            if (r0 == null) goto L31;
            if (c.b(this.d, this.b, r0.a) == false) goto L31;
            if (c.c(this.d, r12, r0.b) == false) goto L31;
            if (c.d(this.d, r11, r0.c) == false) goto L31;
            com.yy.hiyo.im.session.interfaces.d r13 = this.c;
            if (r13 == null) goto L41;
            r13.a(this.a);
            return;
        L41:
            return;
        L31:
            r1 = r1 + 1;
            goto L17
        L32:
            return;
        L14:
            r11 = 0;
        L33:
            m.d("ImCommonMsgPresenter", "ABTestManager.getInstance().getABTestValueByKey, json ==null", new Object[0]);
        }
    }

    public c() {
    }

    static /* synthetic */ void a(c r0, h6.b r1, boolean r2) {
        r0.k(r1, r2);
    }

    static /* synthetic */ boolean b(c r0, long r1, int r3) {
        return r0.j(r1, r3);
    }

    static /* synthetic */ boolean c(c r0, int r1, int r2) {
        return r0.i(r1, r2);
    }

    static /* synthetic */ boolean d(c r0, int r1, int[] r2) {
        return r0.h(r1, r2);
    }

    private void e(h6.b r10, com.yy.hiyo.im.session.interfaces.d r11) {
        long r3 = com.yy.appbase.account.b.l();
        m.l("ImCommonMsgPresenter", "filterSendCommonMsg registerTime: %s", new Object[]{Long.valueOf(r3)});
        if (r3 > 0) goto L6;
        m.l("ImCommonMsgPresenter", "filterSendCommonMsg registerTime is empty!!!!!", new Object[0]);
        return;
    L6:
        if (r10 != null) goto L8;
        return;
    L8:
        if (r.e(r10.c) == false) goto L14;
        if (r.e(r10.j) == false) goto L14;
        if (r.f(r10.k) == false) goto L14;
        return;
    L14:
        if (r.f(r10.i) == false) goto L16;
        return;
    L16:
        if (r.e(r10.f) == false) goto L18;
        return;
    L18:
        if (r.e(r10.g) == true) goto L26;
        com.yy.appbase.abtest.b.s().q(r10.f, new b(this, r10, r3, r11));
        return;
    }

    private String f(String r2) {
        return Uri.parse(r2).getQueryParameter("gameId");
    }

    private boolean h(int r4, int[] r5) {
        if (r4 == 0) goto L15;
        if (r5 != null) goto L6;
        return true;
    L6:
        if (r5.length >= 2) goto L9;
        return true;
    L9:
        if (r4 >= r5[0]) goto L11;
    L13:
        return false;
    L11:
        if (r4 > r5[1]) goto L13;
        return true;
    L15:
        return true;
    }

    private boolean i(int r2, int r3) {
        if (r3 != 0) goto L5;
        return true;
    L5:
        if (r2 == r3) goto L9;
        return false;
    L9:
        return true;
    }

    private boolean j(long r6, int r8) {
        if (r8 != 0) goto L6;
        return true;
    L6:
        if (((System.currentTimeMillis() / 86400000) - (r6 / 86400000)) != (r8 - 1)) goto L8;
        return true;
    L8:
        return false;
    }

    private void k(h6.b r14, boolean r15) {
        String r0 = r14.c;
        if (r.e(r14.j) == false) goto L5;
    L9:
        int r1 = ((i0) ServiceManagerProxy.d().U(i0.class)).py(r0);
        String r5 = "s_10_" + com.yy.appbase.account.b.n();
        f r6 = f.F();
        String r8 = "false";
        if (r1 != com.yy.appbase.yyuri.a.r) goto L15;
        String r2 = f(r0);
        m.l("ImCommonMsgPresenter", "judgeAndSendCommonMsg get gameId: %s", new Object[]{r2});
        if (r.e(r2) == false) goto L14;
        return;
    L14:
        f r3 = r6.k(r14.b).j(System.currentTimeMillis()).z0(System.currentTimeMillis()).y0(false).D(System.currentTimeMillis()).B0(v.a(r5, r2)).q(1).s(r14.d).E(47).K0(10).k0(r2).g0(r14.a).j0("false");
    L16:
        r3.h0(String.valueOf(r14.h)).i0(String.valueOf(r14.e));
        if (r15 == false) goto L19;
        r8 = "true";
    L19:
        r6.n0(r8);
        z.i().l(y.b(com.yy.hiyo.im.session.constant.b.c, r6.g()));
        return;
    L15:
        r3 = r6.k(r14.b).j(System.currentTimeMillis()).z0(System.currentTimeMillis()).y0(false).D(System.currentTimeMillis()).s(r14.d).B0(v.a(r5, r14.c)).E(48).K0(10).k0(r0).g0(r14.a);
        goto L16
    L5:
        if (r.f(r14.k) == true) goto L9;
        String r4 = r14.k.get(new Random().nextInt(r14.k.size()));
        String r7 = p1.p(r14.j, new Object[]{r4});
        m.l("ImCommonMsgPresenter", "placeUrl:%s, random:%s, result:%s", new Object[]{r14.j, r4, r7});
        if (p1.G(r7) == false) goto L9;
        r0 = r7;
        goto L9
    }

    public void g() {
        if (this.a == false) goto L5;
        return;
    L5:
        this.a = true;
        h6 r0 = (h6) UnifyConfig.INSTANCE.getConfigData(BssCode.IM_COMMON_PUSH);
        int r1 = 0;
        if (r0 != null) goto L8;
    L18:
        m.l("ImCommonMsgPresenter", "judgeNeedSendCommonMsg config is empty!!!", new Object[0]);
        return;
    L8:
        if (r.f(r0.a()) == true) goto L18;
    L11:
        if (r1 >= r0.a().size()) goto L17;
        h6.b r2 = r0.a().get(r1);
        if (r2 == null) goto L16;
        e(r2, new a(this));
    L16:
        r1 = r1 + 1;
        goto L11
    }
}
