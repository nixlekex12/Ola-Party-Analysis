package com.duowan.hiyo.virtualscene.gamevirtual.ad;

import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.wallet.base.revenue.ad.Seat3dExpandData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.ad3d.SeatStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class e extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final VirtualSceneMvpContext b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public final class b {

        @SerializedName("seatId")
        private int a;

        @SerializedName(RemoteMessageConst.Notification.CONTENT)
        @NotNull
        private String b;

        @SerializedName("confirmBt")
        @NotNull
        private String c;

        @NotNull
        public final String a() {
            return this.c;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        public final int c() {
            return this.a;
        }
    }

    static {
        c = new a(null);
    }

    public e(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r7, @NotNull IComGameCallAppCallBack r8) {
        Intrinsics.checkNotNullParameter(r7, "reqJson");
        Intrinsics.checkNotNullParameter(r8, "callback");
        m.l("AdSeatDialogHandler", "callApp  reqJson " + r7, new Object[0]);
        b r2 = (b) com.yy.base.utils.json.a.j(r7, b.class);
        if (r2 != null) goto L7;
        m.l("AdSeatDialogHandler", "callApp  error return " + r7, new Object[0]);
        com.yy.hiyo.wallet.base.revenue.ad.b r9 = new com.yy.hiyo.wallet.base.revenue.ad.b();
        r9.a(-1);
        r8.callGame(r9);
        return;
    L7:
        if (r2.c() >= 0) goto L10;
        com.yy.hiyo.wallet.base.revenue.ad.b r10 = new com.yy.hiyo.wallet.base.revenue.ad.b();
        r10.a(-1);
        r8.callGame(r10);
        return;
    L10:
        Seat3dExpandData r11 = ((com.yy.hiyo.wallet.base.revenue.ad.c) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.revenue.ad.c.class)).E6(r2.c());
        if (r11 != null) goto L14;
        com.yy.hiyo.game.service.bean.g r12 = new com.yy.hiyo.game.service.bean.g();
        r12.k(r2.b());
        r12.j(r2.a());
        ((com.yy.hiyo.game.service.g) ServiceManagerProxy.getService(com.yy.hiyo.game.service.g.class)).J9(r12, r8);
        return;
    L14:
        int r3 = r11.getStatus();
        if (r3 != SeatStatus.SEAT_STATUS_LOCK.getValue()) goto L18;
        ((com.yy.hiyo.wallet.base.revenue.ad.c) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.revenue.ad.c.class)).UL(r2.b(), r11, r8);
        return;
    L18:
        if (r3 != SeatStatus.SEAT_STATUS_UNLOCK.getValue()) goto L20;
        com.yy.hiyo.wallet.base.revenue.ad.b r13 = new com.yy.hiyo.wallet.base.revenue.ad.b();
        r13.a(2);
        r8.callGame(r13);
        return;
    L20:
        com.yy.hiyo.game.service.bean.g r14 = new com.yy.hiyo.game.service.bean.g();
        r14.k(r2.b());
        r14.j(r2.a());
        ((com.yy.hiyo.game.service.g) ServiceManagerProxy.getService(com.yy.hiyo.game.service.g.class)).J9(r14, r8);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.showAdSeatDialog";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.showAdSeatDialog.callback";
    }
}
