package com.yy.hiyo.wallet.paylevel;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.wallet.base.l;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.rechargepage.RechargeScene;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class h implements l, t {

    @NotNull
    public static final h a = null;
    private static long b;

    public static final class a implements com.yy.hiyo.wallet.base.revenue.a {
        final /* synthetic */ long a;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.a b;

        a(long r1, com.yy.hiyo.wallet.base.revenue.a r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.a
        public void b(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            m.l("PayLevelService", "queryUserPayLevel fail, code:" + r4 + ", msg:" + r6, new Object[0]);
            this.b.b(r4, r6);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.a
        public void onSuccess(int r6) {
            m.l("PayLevelService", "queryUserPayLevel success,level:" + r6, new Object[0]);
            if (com.yy.appbase.account.b.n() != this.a) goto L5;
            d1.w("my_pay_level" + this.a, r6);
        L5:
            this.b.onSuccess(r6);
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.revenue.b {
        final /* synthetic */ long a;

        b(long r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.b
        public void a(boolean r3, @NotNull String r4, @NotNull String r5, long r6) {
            Intrinsics.checkNotNullParameter(r4, "rechargeUrl");
            Intrinsics.checkNotNullParameter(r5, "crysTalUrl");
            m.l("PayLevelService", "isWhite = " + r3 + ", rechargeUrl = " + r4 + ", refreshCacheSeconds = " + r6 + "， crysTalUrl= " + r5, new Object[0]);
            StringBuilder r7 = new StringBuilder();
            r7.append("key_wallet_url_res_time_new");
            r7.append(com.yy.appbase.account.b.n());
            d1.x(r7.toString(), this.a);
            h.b(r6);
            StringBuilder r8 = new StringBuilder();
            r8.append("key_wallet_cache_time");
            r8.append(com.yy.appbase.account.b.n());
            d1.x(r8.toString(), r6);
            d1.y("key_recharge_url" + com.yy.appbase.account.b.n(), r4);
            d1.y("key_crystal_url" + com.yy.appbase.account.b.n(), r5);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.b
        public void b(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            m.l("PayLevelService", "updateRechargeUrl fail code =" + r2, new Object[0]);
        }
    }

    static {
        h r0 = new h();
        a = r0;
        b = 3600;
        b = d1.n("key_wallet_cache_time" + com.yy.appbase.account.b.n(), b);
        z.i().p(com.yy.framework.core.e.s, r0);
    }

    private h() {
    }

    public static final /* synthetic */ void b(long r0) {
        b = r0;
    }

    private final void c(long r3, com.yy.hiyo.wallet.base.revenue.a r5) {
        e.a.i(r3, new a(r3, r5));
    }

    @Override // com.yy.hiyo.wallet.base.l
    public void Kw(@NotNull RechargeScene r14) {
        Intrinsics.checkNotNullParameter(r14, UserInfoKS.kvo_scene);
        m.l("PayLevelService", "updateRechargeUrl", new Object[0]);
        long r3 = System.currentTimeMillis();
        long r5 = d1.n("key_wallet_url_res_time_new" + com.yy.appbase.account.b.n(), 0);
        if ((r3 - r5) >= (b * ((long) 1000))) goto L6;
        m.l("PayLevelService", "updateRechargeUrl lastCurrentTime = %s", new Object[]{Long.valueOf(r5)});
        return;
    L6:
        e.a.f(r14, new b(r3));
    }

    @Override // com.yy.hiyo.wallet.base.l
    public void Rj(long r2, @NotNull com.yy.hiyo.wallet.base.revenue.a r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        c(r2, r4);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        Kw(RechargeScene.RechargeSceneStatusChangeRefreshPage);
        return;
    L10:
        return;
    L5:
        if (r3.a != com.yy.framework.core.e.s) goto L7;
        r0 = true;
        goto L7
    }
}
