package com.yy.hiyo.channel.component.invite.friend.behavior;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.hiyo.channel.base.bean.invite.InviteData;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.g0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.mvp.base.h;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements g {
    private h a;
    private InviteData b;
    private com.yy.hiyo.channel.component.invite.friend.share.f c;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.friend.behavior.a$a, reason: collision with other inner class name */
    class C1295a implements com.yy.appbase.callback.b<z> {
        final /* synthetic */ com.yy.appbase.common.e a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.friend.behavior.a$a$a, reason: collision with other inner class name */
        class C1296a implements d1.f {
            final /* synthetic */ j a;
            final /* synthetic */ C1295a b;

            C1296a(C1295a r1, j r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void a(String r1, int r2, String r3, Exception r4) {
                m.d("AbsFriendInviteBehavior", "getRole failed code: %s", new Object[]{Integer.valueOf(r2)});
                this.b.a.onResult(Boolean.FALSE);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void onSuccess(String r1, int r2) {
                if (r2 != 15) goto L5;
            L9:
                boolean r3 = false;
                g0 r4 = this.a.E3();
                if (r4 == null) goto L12;
                r3 = r4.k0().getFuncCall();
            L12:
                if (r3 == false) goto L7;
                com.yy.appbase.common.e r5 = this.b.a;
                Boolean r6 = Boolean.TRUE;
            L8:
                r5.onResult(r6);
                return;
            L7:
                r5 = this.b.a;
                r6 = Boolean.FALSE;
                goto L8
            L5:
                if (r2 != 10) goto L7;
                goto L7
            }
        }

        C1295a(a r1, com.yy.appbase.common.e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(z r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            m.d("AbsFriendInviteBehavior", "getFamily failed code: %s", new Object[]{Integer.valueOf(r1)});
            this.a.onResult(Boolean.FALSE);
        }

        public void a(z r2, Object... r3) {
            String r4 = r2.d();
            if (p1.E(r4) == false) goto L6;
            this.a.onResult(Boolean.FALSE);
            return;
        L6:
            j r5 = ((l) ServiceManagerProxy.getService(l.class)).tm(r4);
            if (r5 != null) goto L10;
            this.a.onResult(Boolean.FALSE);
            return;
        L10:
            r5.t3().wd(new C1296a(this, r5));
        }
    }

    public a(h r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void a(int r3) {
        if (k().i != null) goto L5;
    L7:
        k().o = r3;
        l().t(r3, k());
        return;
    L5:
        if (k().i.b() == true) goto L7;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void e(com.yy.appbase.common.e<Boolean> r5) {
        if (k() != null) goto L7;
        r5.onResult(Boolean.FALSE);
        return;
    L7:
        if (com.yy.hiyo.channel.component.familygroup.familycall.a.a.a() == true) goto L11;
        r5.onResult(Boolean.FALSE);
        return;
    L11:
        if ("base".equals(k().a) == false) goto L15;
        r5.onResult(Boolean.FALSE);
        return;
    L15:
        if ("multivideo".equals(k().a) == false) goto L18;
        r5.onResult(Boolean.FALSE);
        return;
    L18:
        g0 r0 = k().p;
        if (r0 != null) goto L22;
        r5.onResult(Boolean.FALSE);
        return;
    L22:
        r0.t6(com.yy.appbase.account.b.n(), new C1295a(this, r5));
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void g(String r3) {
        k().o = 16;
        l().v(k(), r3);
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void h(InviteData r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    public /* synthetic */ void i(String r1, String r2, com.yy.hiyo.channel.component.invite.callback.a r3) {
        f.a(this, r1, r2, r3);
    }

    public String j(String r4) {
        if (k() != null) goto L5;
    L12:
        return "";
    L5:
        if (k().n == false) goto L12;
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r0 instanceof q2) == false) goto L12;
        r2 r1 = ((q2) r0).a();
        if (r4 == null) goto L15;
        return t1.a(String.format(r1.H, new Object[]{r4}), "useNativeDetail", "true");
    L15:
        return r1.H;
    }

    public InviteData k() {
        return this.b;
    }

    public com.yy.hiyo.channel.component.invite.friend.share.f l() {
        if (this.c != null) goto L6;
        this.c = new com.yy.hiyo.channel.component.invite.friend.share.f(this.a, f());
    L6:
        return this.c;
    }
}
