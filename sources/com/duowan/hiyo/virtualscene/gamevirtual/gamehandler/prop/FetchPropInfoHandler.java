package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop;

import android.text.TextUtils;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.network.g;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.event.e;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class FetchPropInfoHandler extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    @NotNull
    private final j c;

    public final class a {

        @SerializedName("code")
        private int a;

        @SerializedName(RemoteMessageConst.MessageBody.MSG)
        @Nullable
        private String b;

        @SerializedName(RemoteMessageConst.DATA)
        @Nullable
        private com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.bean.a c;
        final /* synthetic */ FetchPropInfoHandler d;

        public a(FetchPropInfoHandler r1) {
            this.d = r1;
        }

        public final void a(int r1) {
            this.a = r1;
        }

        public final void b(@Nullable com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.bean.a r1) {
            this.c = r1;
        }

        public final void c(@Nullable String r1) {
            this.b = r1;
        }
    }

    public static final class b implements e<List<? extends GiftItemInfo>> {
        final /* synthetic */ FetchPropInfoHandler a;
        final /* synthetic */ IComGameCallAppCallBack b;

        b(FetchPropInfoHandler r1, IComGameCallAppCallBack r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable List<? extends GiftItemInfo> r4) {
            if (r4 == null) goto L4;
            GiftItemInfo r5 = (GiftItemInfo) r.j0(r4);
        L5:
            if (r5 == null) goto L7;
            FetchPropInfoHandler.c(this.a, r5, this.b);
            return;
        L7:
            FetchPropInfoHandler.b(this.a, -4, "props not exist", this.b);
            return;
        L4:
            r5 = null;
            goto L5
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r3, @Nullable String r4) {
            FetchPropInfoHandler.b(this.a, -4, "props not exist", this.b);
        }
    }

    public FetchPropInfoHandler(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
        this.c = k.a(LazyThreadSafetyMode.NONE, FetchPropInfoHandler$giftService$2.INSTANCE);
    }

    public static final /* synthetic */ void b(FetchPropInfoHandler r0, int r1, String r2, IComGameCallAppCallBack r3) {
        r0.d(r1, r2, r3);
    }

    public static final /* synthetic */ void c(FetchPropInfoHandler r0, GiftItemInfo r1, IComGameCallAppCallBack r2) {
        r0.e(r1, r2);
    }

    private final void d(int r2, String r3, IComGameCallAppCallBack r4) {
        a r0 = new a(this);
        r0.a(r2);
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        r0.c(r3);
        r4.callGame(com.yy.base.utils.json.a.o(r0));
    }

    private final void e(GiftItemInfo r3, IComGameCallAppCallBack r4) {
        a r0 = new a(this);
        r0.a(0);
        r0.b(com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.bean.a.i.a(r3));
        r4.callGame(com.yy.base.utils.json.a.o(r0));
    }

    private final com.yy.hiyo.wallet.base.k f() {
        return (com.yy.hiyo.wallet.base.k) this.c.getValue();
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r10, @NotNull IComGameCallAppCallBack r11) {
        Intrinsics.checkNotNullParameter(r10, "reqJson");
        Intrinsics.checkNotNullParameter(r11, "callback");
        if (this.b.isDestroy() == false) goto L7;
        m.d("Prop3dVirtualSceneHandler", "load3dProp isDestroy", new Object[0]);
        return;
    L7:
        if (TextUtils.isEmpty(r10) == false) goto L11;
        d(-1, "paramJson is empty", r11);
        return;
    L11:
        if (g.N(com.yy.base.g.b) == true) goto L14;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.check_network_and_retry), 0);
        d(-2, "network unavailable", r11);
        return;
    L14:
        GiftChannel r3 = GiftChannel.PARTY_3D_CHANNEL;
        int r6 = r3.getChannel();
        JSONObject r12 = com.yy.base.utils.json.a.f(r10);     // Catch: Exception -> L34
        if (r12.has("propsId") == false) goto L18;
        int r2 = r12.optInt("propsId", 0);     // Catch: Exception -> L34
    L19:
        int r8 = 1826;
        if (r12.has("currencyType") == false) goto L26;
        int r1 = r12.optInt("currencyType", 0);     // Catch: Exception -> L34
        if (r1 <= 0) goto L26;
        r8 = r1;
    L26:
        if (r12.has("giftChannel") == false) goto L30;
        r6 = r12.optInt("giftChannel", 0);     // Catch: Exception -> L34
        if (r6 > 0) goto L30;
        r6 = r3.getChannel();     // Catch: Exception -> L34
    L30:
        com.yy.hiyo.wallet.base.k r13 = f();
        if (r13 == null) goto L38;
        r13.Hz(r6, r.r(new Integer[]{Integer.valueOf(r2)}), r8, new b(this, r11));
        return;
    L38:
        return;
    L18:
        r2 = 0;
    L34:
        m.d("Prop3dVirtualSceneHandler", "load3dPropList param error", new Object[0]);
        d(-3, "unknow error", r11);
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
        return "hg.fetchPropById";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.fetchPropById.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
