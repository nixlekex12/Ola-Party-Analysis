package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop;

import android.text.TextUtils;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.duowan.hiyo.virtualscene.module.Prop3dPresenter;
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
import com.yy.hiyo.wallet.base.revenue.gift.bean.k;
import com.yy.hiyo.wallet.base.revenue.gift.event.e;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    /* JADX INFO: renamed from: com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.a$a, reason: collision with other inner class name */
    public final class C0289a {

        @SerializedName("code")
        private int a;

        @SerializedName(RemoteMessageConst.MessageBody.MSG)
        @Nullable
        private String b;

        @SerializedName(RemoteMessageConst.DATA)
        @Nullable
        private List<com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.bean.a> c;
        final /* synthetic */ a d;

        public C0289a(a r1) {
            this.d = r1;
        }

        public final void a(int r1) {
            this.a = r1;
        }

        public final void b(@Nullable List<com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.bean.a> r1) {
            this.c = r1;
        }

        public final void c(@Nullable String r1) {
            this.b = r1;
        }
    }

    public static final class b implements e<k> {
        final /* synthetic */ a a;
        final /* synthetic */ IComGameCallAppCallBack b;

        b(a r1, IComGameCallAppCallBack r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable k r5) {
            StringBuilder r0 = new StringBuilder();
            r0.append("load3dPropList callApp size: ");
            List<GiftItemInfo> r1 = null;
            if (r5 == null) goto L7;
            List<GiftItemInfo> r2 = r5.b();
            if (r2 == null) goto L7;
            Integer r3 = Integer.valueOf(r2.size());
        L8:
            r0.append(r3);
            m.l("Prop3dVirtualSceneHandler", r0.toString(), new Object[0]);
            if (this.a.f().isDestroy() == true) goto L15;
            a r4 = this.a;
            if (r5 == null) goto L13;
            r1 = r5.b();
        L13:
            a.c(r4, r1, this.b);
            return;
        L15:
            return;
        L7:
            r3 = null;
            goto L8
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(k r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r4, @Nullable String r5) {
            m.l("Prop3dVirtualSceneHandler", "load3dPropList callApp fail: " + r4 + ", msg:" + r5, new Object[0]);
            if (this.a.f().isDestroy() == true) goto L6;
            a.b(this.a, r4, r5, this.b);
            return;
        }
    }

    public a(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    public static final /* synthetic */ void b(a r0, int r1, String r2, IComGameCallAppCallBack r3) {
        r0.d(r1, r2, r3);
    }

    public static final /* synthetic */ void c(a r0, List r1, IComGameCallAppCallBack r2) {
        r0.e(r1, r2);
    }

    private final void d(int r2, String r3, IComGameCallAppCallBack r4) {
        C0289a r0 = new C0289a(this);
        r0.a(r2);
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        r0.c(r3);
        r4.callGame(com.yy.base.utils.json.a.o(r0));
    }

    private final void e(List<? extends GiftItemInfo> r3, IComGameCallAppCallBack r4) {
        C0289a r0 = new C0289a(this);
        r0.a(0);
        r0.b(com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.bean.a.i.b(r3));
        r4.callGame(com.yy.base.utils.json.a.o(r0));
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r10, @NotNull IComGameCallAppCallBack r11) {
        Intrinsics.checkNotNullParameter(r10, "reqJson");
        Intrinsics.checkNotNullParameter(r11, "callback");
        if (this.b.isDestroy() == false) goto L7;
        m.d("Prop3dVirtualSceneHandler", "load3dPropList isDestroy", new Object[0]);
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
        JSONObject r12 = com.yy.base.utils.json.a.f(r10);     // Catch: Exception -> L32
        if (r12.has(RemoteMessageConst.FROM) == false) goto L18;
        int r2 = r12.optInt(RemoteMessageConst.FROM, 0);     // Catch: Exception -> L32
    L19:
        int r8 = 1826;
        if (r12.has("currencyType") == false) goto L26;
        int r1 = r12.optInt("currencyType", 0);     // Catch: Exception -> L32
        if (r1 <= 0) goto L26;
        r8 = r1;
    L26:
        if (r12.has("giftChannel") == false) goto L30;
        r6 = r12.optInt("giftChannel", 0);     // Catch: Exception -> L32
        if (r6 > 0) goto L30;
        r6 = r3.getChannel();     // Catch: Exception -> L32
    L30:
        ((Prop3dPresenter) this.b.getPresenter(Prop3dPresenter.class)).bf(r2, r8, r6, new b(this, r11));
        return;
    L18:
        r2 = 0;
    L32:
        m.d("Prop3dVirtualSceneHandler", "load3dPropList param error", new Object[0]);
        d(-3, "unknow error", r11);
    }

    @NotNull
    public final VirtualSceneMvpContext f() {
        return this.b;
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
        return "hg.fetchPropList";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.fetchPropList.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
