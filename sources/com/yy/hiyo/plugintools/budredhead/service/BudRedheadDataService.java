package com.yy.hiyo.plugintools.budredhead.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.plugintools.base.budredhead.BudRedheadModuleData;
import com.yy.hiyo.plugintools.base.budredhead.BudRedheadPunishmentData;
import com.yy.hiyo.plugintools.base.budredhead.STATUS;
import com.yy.hiyo.proto.RoomPluginType;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.truthordare.EGameNotifyURI;
import net.ihago.money.api.truthordare.EGameType;
import net.ihago.money.api.truthordare.GameData;
import net.ihago.money.api.truthordare.GameNotifyInfo;
import net.ihago.money.api.truthordare.GetGameInfoReq;
import net.ihago.money.api.truthordare.GetGameInfoRsp;
import net.ihago.money.api.truthordare.PlayGameReq;
import net.ihago.money.api.truthordare.PlayGameRsp;
import net.ihago.money.api.truthordare.ReportEndReq;
import net.ihago.money.api.truthordare.ReportEndRsp;
import net.ihago.money.api.truthordare.SetSeatsReq;
import net.ihago.money.api.truthordare.SetSeatsRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BudRedheadDataService extends com.yy.hiyo.plugintools.budredhead.service.a {

    @NotNull
    public static final a i = null;

    @NotNull
    private final j d;

    @NotNull
    private final BudRedheadModuleData f;

    @Nullable
    private com.yy.hiyo.plugintools.base.budredhead.a g;

    @NotNull
    private final b h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements f<GameNotifyInfo> {
        final /* synthetic */ BudRedheadDataService a;

        b(BudRedheadDataService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull GameNotifyInfo r11) {
            Intrinsics.checkNotNullParameter(r11, "notify");
            boolean r2 = false;
            m.l("BudRedheadDataService", "onNotify uri = " + r11.uri, new Object[0]);
            Integer r1 = r11.uri;
            int r3 = EGameNotifyURI.URI_GAME_CLOSE.getValue();
            boolean r5 = true;
            if (r1 != null) goto L6;
        L14:
            int r4 = EGameNotifyURI.URI_GAME_RESULT.getValue();
            if (r1 != null) goto L18;
        L27:
            int r6 = EGameNotifyURI.URI_GAME_START.getValue();
            if (r1 != null) goto L31;
        L39:
            int r12 = EGameNotifyURI.URI_PROMPT_PLAY_GAME.getValue();
            if (r1 != null) goto L43;
            return;
        L43:
            if (r1.intValue() != r12) goto L51;
            com.yy.hiyo.plugintools.base.budredhead.a r13 = BudRedheadDataService.gi(this.a);
            if (r13 == null) goto L52;
            r13.a();
            return;
        L52:
            return;
        L51:
            return;
        L31:
            if (r1.intValue() != r6) goto L39;
            BudRedheadModuleData r7 = BudRedheadDataService.ki(this.a);
            Long r14 = r11.owner;
            long r8 = com.yy.appbase.account.b.n();
            if (r14 != null) goto L36;
        L38:
            r7.setManager(r2);
            BudRedheadDataService.ki(this.a).setStatus(STATUS.START.getValue());
            ((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).iG(RoomPluginType.RPT_TRUTHORDARE.getValue());
            return;
        L36:
            if (r14.longValue() != r8) goto L38;
            r2 = true;
            goto L38
        L18:
            if (r1.intValue() != r4) goto L27;
            BudRedheadModuleData r0 = BudRedheadDataService.ki(this.a);
            Long r9 = r11.owner;
            long r10 = com.yy.appbase.account.b.n();
            if (r9 != null) goto L23;
        L25:
            r5 = false;
        L26:
            r0.setManager(r5);
            BudRedheadDataService.oi(this.a, r11.result);
            BudRedheadDataService.ki(this.a).setStatus(STATUS.PLAYING.getValue());
            m.l("BudRedheadDataService", "onNotify data = " + BudRedheadDataService.ki(this.a), new Object[0]);
            return;
        L23:
            if (r9.longValue() != r10) goto L25;
        L6:
            if (r1.intValue() != r3) goto L14;
            BudRedheadModuleData r15 = BudRedheadDataService.ki(this.a);
            Long r16 = r11.owner;
            long r17 = com.yy.appbase.account.b.n();
            if (r16 != null) goto L11;
        L13:
            r15.setManager(r2);
            BudRedheadDataService.ki(this.a).setStatus(STATUS.END.getValue());
            ((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).fm(RoomPluginType.RPT_TRUTHORDARE.getValue());
            ToastUtils.n(g.b, x0.k(R.string.tips_toast_game_over));
            return;
        L11:
            if (r16.longValue() != r17) goto L13;
            r2 = true;
            goto L13
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.truthordare";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((GameNotifyInfo) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        i = new a(null);
    }

    public BudRedheadDataService(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.d = k.b(BudRedheadDataService$rpcService$2.INSTANCE);
        this.f = new BudRedheadModuleData();
        b r3 = new b(this);
        this.h = r3;
        r.o().B(r3);
        com.yy.hiyo.plugintools.budredhead.service.a.Wh(this, null, 1, null);
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.base.budredhead.a gi(BudRedheadDataService r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j hi(BudRedheadDataService r0) {
        return r0.a;
    }

    public static final /* synthetic */ BudRedheadModuleData ki(BudRedheadDataService r0) {
        return r0.f;
    }

    public static final /* synthetic */ void oi(BudRedheadDataService r0, GameData r1) {
        r0.ui(r1);
    }

    private final net.ihago.money.api.truthordare.a si() {
        return (net.ihago.money.api.truthordare.a) this.d.getValue();
    }

    private final void ui(GameData r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        ArrayList r0 = new ArrayList();
        List<Long> r1 = r5.selected_seats;
        Intrinsics.checkNotNullExpressionValue(r1, "it.selected_seats");
        Iterator<T> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L8;
        r0.add(Integer.valueOf((int) ((Long) r2.next()).longValue()));
        goto L6
    L8:
        this.f.getSeatData().getSelectSeatList().clear();
        this.f.getSeatData().getSelectSeatList().addAll(r0);
        BudRedheadModuleData r3 = this.f;
        Integer r4 = r5.game_type;
        int r6 = EGameType.GT_COUPLE.getValue();
        if (r4 != null) goto L12;
    L14:
        boolean r7 = false;
    L15:
        r3.setCpType(r7);
        this.f.getPunishmentData().setUser(r5.last_punish.user);
        BudRedheadPunishmentData r8 = this.f.getPunishmentData();
        Integer r9 = r5.last_punish.info.tp;
        Intrinsics.checkNotNullExpressionValue(r9, "it.last_punish.info.tp");
        r8.setPunishmentType(r9.intValue());
        BudRedheadPunishmentData r10 = this.f.getPunishmentData();
        String r11 = r5.last_punish.info.content;
        Intrinsics.checkNotNullExpressionValue(r11, "it.last_punish.info.content");
        r10.setContent(r11);
        return;
    L12:
        if (r4.intValue() != r6) goto L14;
        r7 = true;
        goto L15
    }

    @Override // com.yy.hiyo.plugintools.budredhead.service.a
    @NotNull
    public BudRedheadModuleData Nh() {
        return this.f;
    }

    @Override // com.yy.hiyo.plugintools.budredhead.service.a
    public void Th(@Nullable final com.yy.appbase.push.pushhiido.a<GetGameInfoRsp> r3) {
        si().a(new GetGameInfoReq()).d(this.a.e()).a().a(new BudRedheadDataService$getGameStatus$1(this, r3)).a(BudRedheadDataService$getGameStatus$2.INSTANCE);
    }

    @Override // com.yy.hiyo.plugintools.budredhead.service.a
    public void Zh(@Nullable final com.yy.appbase.push.pushhiido.a<PlayGameRsp> r4) {
        si().b(new PlayGameReq(-1)).d(this.a.e()).a().a(new BudRedheadDataService$playAgain$1(this, r4)).a(new BudRedheadDataService$playAgain$2(this, r4));
    }

    @Override // com.yy.hiyo.plugintools.budredhead.service.a
    public void bi(@Nullable final com.yy.appbase.push.pushhiido.a<ReportEndRsp> r3) {
        si().c(new ReportEndReq()).d(this.a.e()).a().a(new BudRedheadDataService$reportEnd$1(this, r3)).a(new BudRedheadDataService$reportEnd$2(this, r3));
    }

    @Override // com.yy.hiyo.plugintools.budredhead.service.a
    public void ci(@NotNull List<Long> r4, @Nullable final com.yy.appbase.push.pushhiido.a<SetSeatsRsp> r5) {
        Intrinsics.checkNotNullParameter(r4, "seatIndexList");
        if (this.f.isCpType() == false) goto L5;
        EGameType r0 = EGameType.GT_COUPLE;
    L6:
        si().d(new SetSeatsReq(r4, Integer.valueOf(r0.getValue()))).d(this.a.e()).a().a(new BudRedheadDataService$reportStart$1(this, r5)).a(new BudRedheadDataService$reportStart$2(this, r5));
        return;
    L5:
        r0 = EGameType.GT_NORMAL;
        goto L6
    }

    @Override // com.yy.hiyo.plugintools.budredhead.service.a
    public void fi(@Nullable com.yy.hiyo.plugintools.base.budredhead.a r1) {
        this.g = r1;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void sh(boolean r2, @NotNull ChannelDetailInfo r3, @NotNull x r4) {
        Intrinsics.checkNotNullParameter(r3, "info");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.sh(r2, r3, r4);
        r.o().B(this.h);
        com.yy.hiyo.plugintools.budredhead.service.a.Wh(this, null, 1, null);
    }

    @Override // com.yy.hiyo.channel.service.a
    public void xh() {
        super.xh();
        this.f.reset();
        r.o().S(this.h);
    }
}
