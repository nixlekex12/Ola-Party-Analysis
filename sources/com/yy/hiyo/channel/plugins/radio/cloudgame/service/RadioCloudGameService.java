package com.yy.hiyo.channel.plugins.radio.cloudgame.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import common.Result;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.ymicro.srv.cloudgaming.CloseGameReq;
import net.ihago.ymicro.srv.cloudgaming.CloseGameRes;
import net.ihago.ymicro.srv.cloudgaming.CloudGamingNotify;
import net.ihago.ymicro.srv.cloudgaming.GetGiftConfReq;
import net.ihago.ymicro.srv.cloudgaming.GetRoomGameStatusReq;
import net.ihago.ymicro.srv.cloudgaming.GetRoomGameStatusRes;
import net.ihago.ymicro.srv.cloudgaming.LaunchGameReq;
import net.ihago.ymicro.srv.cloudgaming.LaunchGameRes;
import net.ihago.ymicro.srv.cloudgaming.NotifyUri;
import net.matrix.room.api.like.LikeReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RadioCloudGameService extends com.yy.hiyo.channel.plugins.radio.cloudgame.service.a {

    @NotNull
    private final j d;
    private boolean f;

    @NotNull
    private final RadioCloudGameData g;

    @NotNull
    private final a h;
    private volatile long i;
    private volatile boolean j;

    @NotNull
    private final Object k;

    public static final class a implements f<CloudGamingNotify> {
        final /* synthetic */ RadioCloudGameService a;

        a(RadioCloudGameService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull CloudGamingNotify r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            m.l("RadioCloudGameService", "onNotify " + r4.uri + ". " + r4.game.gid + ", " + r4.game.anchor_uid + ", " + r4.game.mix_stream_uid + ", " + r4.game.game_uid + ", " + r4.game.game_status + ", current game: " + RadioCloudGameService.ki(this.a), new Object[0]);
            Integer r5 = r4.uri;
            int r0 = NotifyUri.NotifyUriGameStatus.getValue();
            if (r5 != null) goto L6;
            return;
        L6:
            if (r5.intValue() != r0) goto L9;
            this.a.bi(null);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.ymicro.srv.cloudgaming";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((CloudGamingNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public RadioCloudGameService(@NotNull com.yy.hiyo.channel.base.service.j r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        super(r3);
        this.d = k.b(RadioCloudGameService$mRpcService$2.INSTANCE);
        this.g = new RadioCloudGameData();
        this.h = new a(this);
        m.l("RadioCloudGameService", "init channelId:" + r3.e(), new Object[0]);
        G();
        this.i = 1;
        this.k = new Object();
    }

    private final String Bi(Result r3) {
        return "Result(errcode=" + r3.errcode + ", errmsg=" + r3.errmsg + ')';
    }

    private final void G() {
        if (this.f == false) goto L5;
        return;
    L5:
        this.f = true;
        r.o().B(this.h);
    }

    public static /* synthetic */ void gi(RadioCloudGameService r0) {
        ui(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j hi(RadioCloudGameService r0) {
        return r0.a;
    }

    public static final /* synthetic */ RadioCloudGameData ki(RadioCloudGameService r0) {
        return r0.g;
    }

    public static final /* synthetic */ String oi(RadioCloudGameService r0, Result r1) {
        return r0.Bi(r1);
    }

    private final void release() {
        r.o().S(this.h);
        this.f = false;
        this.g.reset();
    }

    private final void si() {
        u.r(new b(this), 500);
    }

    private static final void ui(final RadioCloudGameService r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Object r0 = r6.k;
        monitor-enter(r0);
        long r1 = r6.i;     // Catch: Throwable -> L8
        r6.i = 1;     // Catch: Throwable -> L8
        r6.j = false;     // Catch: Throwable -> L8
        Unit r4 = Unit.a;     // Catch: Throwable -> L8
        monitor-exit(r0);
        m.l("RadioCloudGameService", "doLike waitingCount: " + r1, new Object[0]);
        p0.a r2 = p0.a;
        Object r3 = net.matrix.room.api.like.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r3, "T::class.java.newInstance()");
        LikeReq r5 = new LikeReq.Builder().room_id(r6.a.e()).like_num(Long.valueOf(r1)).build();
        Intrinsics.checkNotNullExpressionValue(r5, "Builder()\n              …num(waitingCount).build()");
        ((net.matrix.room.api.like.a) ((l) r3)).a(r5).a().a(new RadioCloudGameService$doLike$1$2(r6)).a(RadioCloudGameService$doLike$1$3.INSTANCE);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private final net.ihago.ymicro.srv.cloudgaming.a vi() {
        return (net.ihago.ymicro.srv.cloudgaming.a) this.d.getValue();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.cloudgame.service.a
    public void Nh(@Nullable final com.yy.hiyo.proto.callback.k<CloseGameRes> r4) {
        m.l("RadioCloudGameService", "closeGame current game: " + this.g, new Object[0]);
        vi().a(new CloseGameReq()).d(this.a.e()).a().a(new RadioCloudGameService$closeGame$1(this, r4)).a(new RadioCloudGameService$closeGame$2(r4));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.cloudgame.service.a
    public void Th(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        this.g.setStartInfo(new RadioCloudGameData.b(r5, com.yy.appbase.account.b.n()));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.cloudgame.service.a
    public void Wh() {
        Object r0 = this.k;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.j == false) goto L7;
        this.i++;     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);
        return;
    L7:
        this.j = true;     // Catch: Throwable -> L10
        si();     // Catch: Throwable -> L10
        Unit r1 = Unit.a;     // Catch: Throwable -> L10
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.radio.cloudgame.service.a
    @NotNull
    public RadioCloudGameData Zh() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.cloudgame.service.a
    public void bi(@Nullable final com.yy.hiyo.proto.callback.k<GetRoomGameStatusRes> r4) {
        m.l("RadioCloudGameService", "requestCurrentStatus current game: " + this.g, new Object[0]);
        vi().c(new GetRoomGameStatusReq()).d(this.a.e()).a().a(new RadioCloudGameService$requestCurrentStatus$1(this, r4)).a(new RadioCloudGameService$requestCurrentStatus$2(r4));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.cloudgame.service.a
    public void ci(@NotNull String r4, @NotNull final String r5, @NotNull final Function1<? super List<? extends GiftItemInfo>, Unit> r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "gid");
        Intrinsics.checkNotNullParameter(r6, "callback");
        m.l("RadioCloudGameService", "requestGiftList cid: " + r4 + ", gid: " + r5, new Object[0]);
        GetGiftConfReq r0 = new GetGiftConfReq.Builder().gid(r5).build();
        net.ihago.ymicro.srv.cloudgaming.a r1 = vi();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.b(r0).d(r4).a().a(new RadioCloudGameService$requestGiftList$1(this, r6, r5)).a(RadioCloudGameService$requestGiftList$2.INSTANCE);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.cloudgame.service.a
    public void fi(@NotNull String r11, @NotNull String r12, @NotNull final com.yy.hiyo.proto.callback.k<LaunchGameRes> r13) {
        Intrinsics.checkNotNullParameter(r11, "gid");
        Intrinsics.checkNotNullParameter(r12, "clientSession");
        Intrinsics.checkNotNullParameter(r13, "callback");
        m.l("RadioCloudGameService", "requestServerSession gid: " + r11, new Object[0]);
        j0.a.a(vi().d(new LaunchGameReq(r11, r12, Boolean.TRUE)), false, null, 15000, 3, null).d(this.a.e()).a().a(new RadioCloudGameService$requestServerSession$1(this, r13)).a(new RadioCloudGameService$requestServerSession$2(r13));
    }

    @Override // com.yy.hiyo.channel.service.a, com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        m.l("RadioCloudGameService", "onDestroy", new Object[0]);
        super.onDestroy();
        release();
    }

    @Override // com.yy.hiyo.channel.service.a
    public void sh(boolean r4, @NotNull ChannelDetailInfo r5, @NotNull x r6) {
        Intrinsics.checkNotNullParameter(r5, "info");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        m.l("RadioCloudGameService", "onJoined, rejoin: " + r4 + ", channelId: " + r5.baseInfo.getChannelId(), new Object[0]);
        super.sh(r4, r5, r6);
        G();
    }

    @Override // com.yy.hiyo.channel.service.a
    public void xh() {
        m.l("RadioCloudGameService", "onLeaved", new Object[0]);
        super.xh();
        release();
    }
}
