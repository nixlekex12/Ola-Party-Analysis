package com.duowan.hiyo.virtualscene.gamevirtual.ad;

import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import com.yy.hiyo.wallet.base.revenue.ad.Seat3dExpandData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class f extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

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

        public final int a() {
            return this.a;
        }
    }

    public final class c {

        @SerializedName("status")
        private int a;
        final /* synthetic */ f b;

        public c(f r1) {
            this.b = r1;
            this.a = -1;
        }

        public final void a(int r1) {
            this.a = r1;
        }
    }

    static {
        c = new a(null);
    }

    public f(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r5, @NotNull IComGameCallAppCallBack r6) {
        Intrinsics.checkNotNullParameter(r5, "reqJson");
        Intrinsics.checkNotNullParameter(r6, "callback");
        m.l("GetSeatStatusHandler", "callApp  reqJson " + r5, new Object[0]);
        b r7 = (b) com.yy.base.utils.json.a.j(r5, b.class);
        if (r7.a() >= 0) goto L6;
        r6.callGame(JsonParam.Companion.b(-1, "seatId param error"));
        return;
    L6:
        Seat3dExpandData r8 = ((com.yy.hiyo.wallet.base.revenue.ad.c) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.revenue.ad.c.class)).E6(r7.a());
        if (r8 != null) goto L10;
        r6.callGame(JsonParam.Companion.b(-1, "not has param error"));
        return;
    L10:
        c r0 = new c(this);
        r0.a(r8.getStatus());
        r6.callGame(r0);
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
        return "hg.getSeatStatus";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.getSeatStatus.callback";
    }
}
