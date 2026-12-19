package com.yy.hiyo.me.drawer;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.me.base.ola.MineWalletData;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class DrawerItemDataService implements com.yy.hiyo.me.base.ola.a {

    @NotNull
    private static final a d = null;

    @NotNull
    private MineWalletData a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @NotNull
    private final kotlin.j c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public DrawerItemDataService() {
        this.a = new MineWalletData();
        this.b = new com.yy.base.event.kvo.helper.a(this);
        this.c = kotlin.k.b(new DrawerItemDataService$balanceInfo$2(this));
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a b(DrawerItemDataService r0) {
        return r0.b;
    }

    private final BalanceKvoInfo c() {
        return (BalanceKvoInfo) this.c.getValue();
    }

    @Override // com.yy.hiyo.me.base.ola.a
    public void Rg() {
        com.yy.base.logger.m.l("DrawerService", "accountChange", new Object[0]);
        this.a.setValue(RemoteMessageConst.DATA, null);
        this.a.setValue("amount", 0);
        this.a.notifyKvoEvent("amount");
    }

    @Override // com.yy.hiyo.me.base.ola.a
    @NotNull
    public MineWalletData k3() {
        return this.a;
    }

    @KvoMethodAnnotation(name = "kvo_game_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateBalance(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        long r0 = c().getDiamondAmount();
        com.yy.base.logger.m.l("DrawerService", "requestBalance success " + r0, new Object[0]);
        this.a.setValue("amount", Long.valueOf(r0));
    }
}
