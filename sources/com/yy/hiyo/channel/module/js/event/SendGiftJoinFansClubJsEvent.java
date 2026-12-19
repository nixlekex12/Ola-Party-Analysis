package com.yy.hiyo.channel.module.js.event;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class SendGiftJoinFansClubJsEvent implements JsEvent {

    @NotNull
    public static final a c = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final class b {

        @SerializedName("prizeId")
        private int a;

        @SerializedName("prizeNum")
        private int b;

        public b() {
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }
    }

    public static final class c implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ b a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> c;
        final /* synthetic */ String d;
        final /* synthetic */ Integer e;
        final /* synthetic */ SendGiftJoinFansClubJsEvent f;
        final /* synthetic */ long g;

        c(b r1, int r2, com.yy.appbase.callback.b<Boolean> r3, String r4, Integer r5, SendGiftJoinFansClubJsEvent r6, long r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
        }

        public void a(@Nullable GiftItemInfo r11) {
            if (r11 != null) goto L5;
            com.yy.base.logger.m.d("SendGiftJoinFansClubJsEvent", "not find gift info,id: " + this.a.a() + " usedChannel: " + this.b, new Object[0]);
            this.c.O1(Boolean.FALSE, new Object[0]);
            return;
        L5:
            String r2 = this.d;
            if (r2 != null) goto L8;
        L11:
            boolean r3 = true;
        L12:
            if (r3 == true) goto L24;
            Integer r4 = this.e;
            if (r4 == null) goto L24;
            if (r4.intValue() != 14) goto L24;
            ((com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.anchorfansclub.b.class)).I5(this.d, this.a.a(), false);
            com.yy.hiyo.wallet.base.revenue.gift.param.b r0 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
            r0.n(((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(this.g, null));
            r0.o(1);
            r0.j(0);
            com.yy.hiyo.wallet.base.k r5 = SendGiftJoinFansClubJsEvent.a(this.f);
            if (r5 == null) goto L23;
            com.yy.hiyo.wallet.base.revenue.prop.e r6 = r5.qm(this.d);
            if (r6 == null) goto L23;
            r6.c(new com.yy.hiyo.wallet.base.revenue.prop.bean.e(kotlin.collections.r.e(r0), r11, 14, this.a.b(), false));
        L23:
            this.c.O1(Boolean.TRUE, new Object[0]);
            return;
        L24:
            com.yy.base.logger.m.d("SendGiftJoinFansClubJsEvent", "data failed, channelId: " + this.d + ", mode: " + this.e + " anchorUid: " + this.g, new Object[0]);
            this.c.O1(Boolean.FALSE, new Object[0]);
            return;
        L8:
            if (r2.length() == 0) goto L11;
            r3 = false;
            goto L12
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, @Nullable String r3) {
            this.c.O1(Boolean.FALSE, new Object[0]);
        }
    }

    static {
        c = new a(null);
    }

    public SendGiftJoinFansClubJsEvent() {
        this.a = kotlin.k.a(LazyThreadSafetyMode.NONE, SendGiftJoinFansClubJsEvent$giftService$2.INSTANCE);
        this.b = kotlin.k.b(SendGiftJoinFansClubJsEvent$channelService$2.INSTANCE);
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.base.k a(SendGiftJoinFansClubJsEvent r0) {
        return r0.e();
    }

    public static final /* synthetic */ void b(SendGiftJoinFansClubJsEvent r0, long r1, b r3, com.yy.appbase.callback.b r4) {
        r0.g(r1, r3, r4);
    }

    private final Long c() {
        com.yy.hiyo.channel.base.l r0 = d();
        boolean r1 = false;
        if (r0 == null) goto L12;
        com.yy.hiyo.channel.base.service.j r2 = r0.T0();
        if (r2 == null) goto L12;
        d1 r3 = r2.t3();
        if (r3 == null) goto L12;
        if (r3.K() != 0) goto L12;
        r1 = true;
    L12:
        if (r1 == true) goto L21;
        com.yy.hiyo.channel.base.l r4 = d();
        if (r4 == null) goto L32;
        com.yy.hiyo.channel.base.service.j r5 = r4.T0();
        if (r5 == null) goto L33;
        d1 r6 = r5.t3();
        if (r6 == null) goto L34;
        long r7 = r6.K();
    L35:
        return Long.valueOf(r7);
    L34:
        return null;
    L33:
        return null;
    L32:
        return null;
    L21:
        com.yy.hiyo.channel.base.l r8 = d();
        if (r8 == null) goto L36;
        com.yy.hiyo.channel.base.service.j r9 = r8.T0();
        if (r9 == null) goto L37;
        com.yy.hiyo.channel.base.service.y r10 = r9.x();
        if (r10 == null) goto L38;
        ChannelDetailInfo r11 = r10.a1();
        if (r11 == null) goto L39;
        ChannelInfo r12 = r11.baseInfo;
        if (r12 == null) goto L40;
        r7 = r12.ownerUid;
        goto L35
    L40:
        return null;
    L39:
        return null;
    L38:
        return null;
    L37:
        return null;
    L36:
        return null;
    }

    private final com.yy.hiyo.channel.base.l d() {
        return (com.yy.hiyo.channel.base.l) this.b.getValue();
    }

    private final com.yy.hiyo.wallet.base.k e() {
        return (com.yy.hiyo.wallet.base.k) this.a.getValue();
    }

    private final void f(long r8, final Function1<? super Boolean, Unit> r10) {
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.zE(r8).isFollow() == false) goto L7;
        r10.invoke(Boolean.TRUE);
        return;
    L7:
        r1.Bd(r8, EPath.UNRECOGNIZED.getValue(), new SendGiftJoinFansClubJsEvent$requestFollow$1$1(r10), new SendGiftJoinFansClubJsEvent$requestFollow$1$2(r10));
    }

    private final void g(long r14, b r16, com.yy.appbase.callback.b<Boolean> r17) {
        com.yy.hiyo.channel.base.l r0 = d();
        Boolean r1 = null;
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r2 = r0.T0();
        if (r2 == null) goto L7;
        String r6 = r2.e();
    L8:
        com.yy.hiyo.channel.base.service.j r3 = d().T0();
        if (r3 == null) goto L15;
        com.yy.hiyo.channel.base.service.plugin.a r4 = r3.R2();
        if (r4 == null) goto L15;
        ChannelPluginData r5 = r4.yf();
        if (r5 == null) goto L15;
        Integer r7 = Integer.valueOf(r5.mode);
    L16:
        com.yy.hiyo.channel.base.service.j r8 = d().T0();
        if (r8 == null) goto L24;
        com.yy.hiyo.channel.base.service.plugin.a r9 = r8.R2();
        if (r9 == null) goto L24;
        ChannelPluginData r10 = r9.yf();
        if (r10 == null) goto L24;
        r1 = Boolean.valueOf(r10.isVideoMode());
    L24:
        if (Intrinsics.c(r1, Boolean.TRUE) == false) goto L26;
        GiftChannel r11 = GiftChannel.RADIO_VIDEO_USED_CHANNEL;
    L27:
        int r12 = r11.getChannel();
        com.yy.hiyo.wallet.base.k r13 = e();
        if (r13 == null) goto L31;
        r13.qM(r12, r16.a(), new c(r16, r12, r17, r6, r7, this, r14));
        return;
    L31:
        return;
    L26:
        r11 = GiftChannel.RADIO_ROOM_USED_CHANNEL;
    L15:
        r7 = null;
    L7:
        r6 = null;
        goto L8
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r5, @NotNull String r6, @Nullable IJsEventCallback r7) {
        Intrinsics.checkNotNullParameter(r5, "webHandler");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        if (TextUtils.isEmpty(r6) == false) goto L8;
        if (r7 == null) goto L25;
        r7.callJs(BaseJsParam.errorParam(0, "paramJson is empty"));
        return;
    L25:
        return;
    L8:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L23;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.check_network_and_retry), 0);
        if (r7 == null) goto L26;
        r7.callJs(BaseJsParam.errorParam(0, "network unavailable"));
        return;
    L26:
        return;
    L23:
        final b r8 = (b) com.yy.base.utils.json.a.j(r6, b.class);     // Catch: Exception -> L17
        final Long r9 = c();     // Catch: Exception -> L17
        if (r9 == null) goto L19;
        f(r9.longValue(), new AnonymousClass1(this, r9, r8));     // Catch: Exception -> L17
    L19:
        BaseJsParam r10 = BaseJsParam.errorParam(0, "");
        if (r7 == null) goto L27;
        r7.callJs(r10);
        return;
    L27:
        return;
    L17:
        e = move-exception;
        StringBuilder r11 = new StringBuilder();
        r11.append("e: ");
        e.printStackTrace();
        r11.append(Unit.a);
        com.yy.base.logger.m.d("SendGiftJoinFansClubJsEvent", r11.toString(), new Object[0]);
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_join_fans_club_failed), 0);
        goto L19
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.f;
        Intrinsics.checkNotNullExpressionValue(r0, "sendGiftJoinFansClub");
        return r0;
    }
}
