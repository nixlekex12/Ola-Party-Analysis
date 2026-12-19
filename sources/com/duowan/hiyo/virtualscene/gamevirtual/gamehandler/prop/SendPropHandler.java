package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop;

import android.text.TextUtils;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.google.android.gms.location.LocationRequest;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.network.g;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.event.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class SendPropHandler extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    @NotNull
    private final String c;

    @NotNull
    private final j d;

    @NotNull
    private final j e;

    public final class a {

        @SerializedName("propsId")
        private int a;

        @SerializedName("count")
        private int b;

        @SerializedName("uids")
        @NotNull
        private List<Long> c;

        @SerializedName(RemoteMessageConst.FROM)
        private int d;

        @SerializedName("actId")
        @NotNull
        private String e;

        @SerializedName("isShowCombo")
        private boolean f;

        @SerializedName("currencyType")
        private int g;

        @SerializedName("giftChannel")
        private int h;

        @NotNull
        public final String a() {
            return this.e;
        }

        public final int b() {
            return this.b;
        }

        public final int c() {
            return this.g;
        }

        public final int d() {
            return this.d;
        }

        public final int e() {
            return this.h;
        }

        public final int f() {
            return this.a;
        }

        @NotNull
        public final List<Long> g() {
            return this.c;
        }

        public final void h(int r1) {
            this.g = r1;
        }

        public final void i(int r1) {
            this.d = r1;
        }

        public final void j(int r1) {
            this.h = r1;
        }
    }

    public final class b {

        @SerializedName("code")
        private int a;

        @SerializedName(RemoteMessageConst.MessageBody.MSG)
        @NotNull
        private String b;
        final /* synthetic */ SendPropHandler c;

        public b(SendPropHandler r1) {
            this.c = r1;
            this.b = "";
        }

        public final void a(int r1) {
            this.a = r1;
        }

        public final void b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }
    }

    public static final class c implements e<List<? extends GiftItemInfo>> {
        final /* synthetic */ SendPropHandler a;
        final /* synthetic */ a b;
        final /* synthetic */ IComGameCallAppCallBack c;

        c(SendPropHandler r1, a r2, IComGameCallAppCallBack r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable List<? extends GiftItemInfo> r4) {
            SendPropHandler r0 = this.a;
            a r1 = this.b;
            Intrinsics.checkNotNullExpressionValue(r1, "sendGiftParam");
            if (r4 == null) goto L5;
            GiftItemInfo r5 = (GiftItemInfo) r.j0(r4);
        L6:
            SendPropHandler.b(r0, r1, r5, this.c);
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r3, @Nullable String r4) {
            SendPropHandler r5 = this.a;
            a r6 = this.b;
            Intrinsics.checkNotNullExpressionValue(r6, "sendGiftParam");
            SendPropHandler.b(r5, r6, null, this.c);
        }
    }

    public static final class d implements e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> {
        final /* synthetic */ b a;
        final /* synthetic */ SendPropHandler b;
        final /* synthetic */ IComGameCallAppCallBack c;

        d(b r1, SendPropHandler r2, IComGameCallAppCallBack r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable com.yy.hiyo.wallet.base.revenue.prop.bean.d r2) {
            this.a.a(0);
            this.a.b("send gift successfully");
            if (this.b.d().isDestroy() == true) goto L6;
            this.c.callGame(com.yy.base.utils.json.a.o(this.a));
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.prop.bean.d r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, @Nullable String r3) {
            this.a.a(r2);
            b r4 = this.a;
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            r4.b(r3);
            if (this.b.d().isDestroy() == true) goto L9;
            this.c.callGame(com.yy.base.utils.json.a.o(this.a));
            return;
        }
    }

    public SendPropHandler(@NotNull VirtualSceneMvpContext r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r2);
        this.b = r2;
        this.c = r3;
        this.d = k.a(LazyThreadSafetyMode.NONE, SendPropHandler$giftService$2.INSTANCE);
        this.e = k.b(SendPropHandler$userInfoService$2.INSTANCE);
    }

    public static final /* synthetic */ void b(SendPropHandler r0, a r1, GiftItemInfo r2, IComGameCallAppCallBack r3) {
        r0.f(r1, r2, r3);
    }

    private final com.yy.hiyo.wallet.base.k c() {
        return (com.yy.hiyo.wallet.base.k) this.d.getValue();
    }

    private final g0 e() {
        return (g0) this.e.getValue();
    }

    private final void f(a r17, GiftItemInfo r18, IComGameCallAppCallBack r19) {
        b r2 = new b(this);
        if (r18 != null) goto L7;
        m.l("SendPropHandler", "sendGift, giftInfo=null", new Object[0]);
    L5:
        r2.a(-3);
        r2.b("unknow error");
        r19.callGame(com.yy.base.utils.json.a.o(r2));
        return;
    L7:
        ArrayList r8 = new ArrayList();
        Iterator<T> r7 = r17.g().iterator();
        int r9 = 0;
    L9:
        if (r7.hasNext() == false) goto L14;
        Object r10 = r7.next();
        int r11 = r9 + 1;
        if (r9 >= 0) goto L13;
        r.v();
    L13:
        long r12 = ((Number) r10).longValue();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r13 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
        r13.n(e().u3(r12));
        r13.j(r9);
        r8.add(r13);
        r9 = r11;
        goto L9
    L14:
        com.yy.hiyo.wallet.base.revenue.prop.e r14 = null;
        if (TextUtils.isEmpty(this.c) == true) goto L17;
        String r15 = this.c;
    L23:
        com.yy.hiyo.wallet.base.k r16 = c();
        if (r16 == null) goto L26;
        r14 = r16.qm(r15);
    L26:
        com.yy.hiyo.wallet.base.revenue.prop.e r110 = r14;
        if (r110 != null) goto L29;
        m.l("SendPropHandler", "sendGift, handler=null", new Object[0]);
        goto L5
    L29:
        com.yy.hiyo.wallet.base.revenue.prop.bean.e r3 = new com.yy.hiyo.wallet.base.revenue.prop.bean.e(r8, r18, r17.d(), r17.b(), false, "", new d(r2, this, r19));
        if (TextUtils.isEmpty(r17.a()) == true) goto L32;
        r3.o(r17.a());
    L32:
        r110.c(r3);
        return;
    L17:
        com.yy.hiyo.channel.base.service.j r20 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        if (r20 == null) goto L20;
        r15 = r20.e();
    L21:
        if (r15 != null) goto L23;
        r15 = "";
        goto L23
    L20:
        r15 = null;
        goto L21
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r9, @NotNull IComGameCallAppCallBack r10) {
        Intrinsics.checkNotNullParameter(r9, "reqJson");
        Intrinsics.checkNotNullParameter(r10, "callback");
        if (this.b.isDestroy() == false) goto L6;
        m.d("SendPropHandler", "send prop handle isDestroy", new Object[0]);
        return;
    L6:
        b r0 = new b(this);
        if (TextUtils.isEmpty(r9) == false) goto L11;
        r0.a(-1);
        r0.b("paramJson is empty");
        r10.callGame(com.yy.base.utils.json.a.o(r0));
        return;
    L11:
        if (g.N(com.yy.base.g.b) == true) goto L30;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.check_network_and_retry), 0);
        r0.a(-2);
        r0.b("network unavailable");
        r10.callGame(com.yy.base.utils.json.a.o(r0));
        return;
    L30:
        a r11 = (a) com.yy.base.utils.json.a.j(r9, a.class);     // Catch: Exception -> L27
        if (r11.e() > 0) goto L18;
        r11.j(GiftChannel.PARTY_3D_CHANNEL.getChannel());     // Catch: Exception -> L27
    L18:
        if (r11.c() > 0) goto L21;
        r11.h(1826);     // Catch: Exception -> L27
    L21:
        if (r11.d() > 0) goto L23;
        r11.i(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);     // Catch: Exception -> L27
    L23:
        com.yy.hiyo.wallet.base.k r3 = c();     // Catch: Exception -> L27
        if (r3 == null) goto L32;
        r3.Hz(r11.e(), r.r(new Integer[]{Integer.valueOf(r11.f())}), r11.c(), new c(this, r11, r10));     // Catch: Exception -> L27
        return;
    L32:
        return;
    L27:
        e = move-exception;
        StringBuilder r4 = new StringBuilder();
        r4.append("e: ");
        e.printStackTrace();
        r4.append(Unit.a);
        m.d("SendPropHandler", r4.toString(), new Object[0]);
        r0.a(-3);
        r0.b("unknow error");
        r10.callGame(com.yy.base.utils.json.a.o(r0));
    }

    @NotNull
    public final VirtualSceneMvpContext d() {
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
        return "hg.sendProp";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.sendProp.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
