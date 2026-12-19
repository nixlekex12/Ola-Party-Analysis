package com.yy.hiyo.plugintools.bomb;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import com.yy.hiyo.plugintools.base.bomb.STATUS;
import com.yy.hiyo.proto.RoomPluginType;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.hitbymouth.CloseGameReq;
import net.ihago.money.api.hitbymouth.CloseGameRes;
import net.ihago.money.api.hitbymouth.EGameNotifyURI;
import net.ihago.money.api.hitbymouth.GameInfo;
import net.ihago.money.api.hitbymouth.GameNotifyInfo;
import net.ihago.money.api.hitbymouth.GameStatus;
import net.ihago.money.api.hitbymouth.GetGameConfigReq;
import net.ihago.money.api.hitbymouth.GetGameInfoReq;
import net.ihago.money.api.hitbymouth.GetRankReq;
import net.ihago.money.api.hitbymouth.GetRankRes;
import net.ihago.money.api.hitbymouth.PlayType;
import net.ihago.money.api.hitbymouth.PublishAnswerReq;
import net.ihago.money.api.hitbymouth.PublishAnswerRes;
import net.ihago.money.api.hitbymouth.RandomWordReq;
import net.ihago.money.api.hitbymouth.RandomWordRes;
import net.ihago.money.api.hitbymouth.StartGameReq;
import net.ihago.money.api.hitbymouth.StartGameRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BombService extends d {

    @NotNull
    private static final a i = null;

    @NotNull
    private final j d;

    @NotNull
    private final List<com.yy.appbase.push.pushhiido.a<GameNotifyInfo>> f;

    @NotNull
    private final j g;

    @NotNull
    private final b h;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements f<GameNotifyInfo> {
        final /* synthetic */ BombService a;

        b(BombService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull GameNotifyInfo r7) {
            Intrinsics.checkNotNullParameter(r7, "notify");
            m.l("BombService", "onNotify uri = " + r7.uri, new Object[0]);
            Integer r1 = r7.uri;
            int r2 = EGameNotifyURI.URI_GAME_CLOSE.getValue();
            if (r1 != null) goto L6;
        L8:
            int r3 = EGameNotifyURI.URI_GAME_RESULT.getValue();
            if (r1 != null) goto L12;
        L20:
            int r4 = EGameNotifyURI.URI_GAME_START.getValue();
            if (r1 != null) goto L24;
            return;
        L24:
            if (r1.intValue() != r4) goto L32;
            BombService r5 = this.a;
            GameInfo r6 = r7.info;
            Intrinsics.checkNotNullExpressionValue(r6, "notify.info");
            BombService.Fi(r5, r6);
            GameInfo r8 = r7.info;
            if (r8 == null) goto L28;
            BombService r9 = this.a;
            Integer r10 = r8.status;
            Intrinsics.checkNotNullExpressionValue(r10, "it.status");
            BombService.Hi(r9, r10.intValue());
        L28:
            ((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).iG(RoomPluginType.RPT_KAIKOUZHONG.getValue());
            return;
        L32:
            return;
        L12:
            if (r1.intValue() != r3) goto L20;
            BombService r0 = this.a;
            GameInfo r11 = r7.info;
            Intrinsics.checkNotNullExpressionValue(r11, "notify.info");
            BombService.Fi(r0, r11);
            GameInfo r12 = r7.info;
            if (r12 == null) goto L16;
            BombService r13 = this.a;
            Integer r14 = r12.status;
            Intrinsics.checkNotNullExpressionValue(r14, "it.status");
            BombService.Hi(r13, r14.intValue());
        L16:
            Iterator r15 = BombService.ui(this.a).iterator();
        L18:
            if (r15.hasNext() == false) goto L34;
            ((com.yy.appbase.push.pushhiido.a) r15.next()).onSuccess(r7);
            goto L18
        L34:
            return;
        L6:
            if (r1.intValue() != r2) goto L8;
            ((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).fm(RoomPluginType.RPT_KAIKOUZHONG.getValue());
            ToastUtils.n(g.b, x0.k(R.string.tips_toast_game_over));
            this.a.Zh().setStatus(STATUS.END.getValue());
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.hitbymouth";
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

    public BombService(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.d = k.b(BombService$rpcService$2.INSTANCE);
        this.f = new ArrayList();
        this.g = k.b(BombService$moduleData$2.INSTANCE);
        this.h = new b(this);
        G();
    }

    public static final /* synthetic */ List Bi(BombService r0, List r1) {
        return r0.Qi(r1);
    }

    public static final /* synthetic */ void Fi(BombService r0, GameInfo r1) {
        r0.Vi(r1);
    }

    private final void G() {
        Mi();
        r.o().B(this.h);
    }

    public static final /* synthetic */ void Hi(BombService r0, int r1) {
        r0.Yi(r1);
    }

    private final void Mi() {
        Ni().c(new GetGameInfoReq()).d(this.a.e()).a().a(new BombService$getCurPlayToolsInfo$1(this));
    }

    private final net.ihago.money.api.hitbymouth.a Ni() {
        return (net.ihago.money.api.hitbymouth.a) this.d.getValue();
    }

    private final com.yy.hiyo.plugintools.base.bomb.a Pi(GetRankRes r4) {
        com.yy.hiyo.plugintools.base.bomb.a r0 = new com.yy.hiyo.plugintools.base.bomb.a();
        Integer r1 = r4.my_rank;
        Intrinsics.checkNotNullExpressionValue(r1, "rep.my_rank");
        r0.h(r1.intValue());
        Long r5 = r4.my_score;
        Intrinsics.checkNotNullExpressionValue(r5, "rep.my_score");
        r0.i(r5.longValue());
        return r0;
    }

    private final List<com.yy.hiyo.plugintools.base.bomb.a> Qi(List<GetRankRes.Item> r8) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
        int r1 = 0;
    L4:
        if (r9.hasNext() == false) goto L17;
        Object r2 = r9.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        GetRankRes.Item r4 = (GetRankRes.Item) r2;
        com.yy.hiyo.plugintools.base.bomb.a r5 = new com.yy.hiyo.plugintools.base.bomb.a();
        Integer r6 = r4.rank;
        Intrinsics.checkNotNullExpressionValue(r6, "item.rank");
        r5.h(r6.intValue());
        Long r7 = r4.score;
        Intrinsics.checkNotNullExpressionValue(r7, "item.score");
        r5.i(r7.longValue());
        String r10 = r4.user.avatar;
        String r11 = "";
        if (r10 != null) goto L11;
        r10 = "";
    L12:
        r5.f(r10);
        String r12 = r4.user.nick;
        if (r12 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue(r12, "item.user.nick ?: \"\"");
        r11 = r12;
    L16:
        r5.g(r11);
        Long r13 = r4.user.uid;
        Intrinsics.checkNotNullExpressionValue(r13, "item.user.uid");
        r5.j(r13.longValue());
        r0.add(r5);
        r1 = r3;
        goto L4
    L11:
        Intrinsics.checkNotNullExpressionValue(r10, "item.user.avatar ?: \"\"");
        goto L12
    L17:
        return r0;
    }

    private final void Ri(int r11, List<Long> r12, long r13, long r15, String r17, String r18, final com.yy.appbase.push.pushhiido.a<StartGameRes> r19) {
        Ni().g(new StartGameReq(Integer.valueOf(r11), r12, Long.valueOf(r13), Long.valueOf(r15), r17, r18)).d(this.a.e()).a().a(new BombService$startGame$1(r19)).a(new BombService$startGame$2(r19));
    }

    static /* synthetic */ void Ui(BombService r13, int r14, List r15, long r16, long r18, String r20, String r21, com.yy.appbase.push.pushhiido.a r22, int r23, Object r24) {
        if ((r23 & 4) == 0) goto L5;
        long r6 = -1;
    L7:
        if ((r23 & 8) == 0) goto L9;
        long r8 = -1;
    L11:
        if ((r23 & 16) == 0) goto L13;
        String r10 = "";
    L15:
        if ((r23 & 32) == 0) goto L17;
        String r11 = "";
    L18:
        r13.Ri(r14, r15, r6, r8, r10, r11, r22);
        return;
    L17:
        r11 = r21;
        goto L18
    L13:
        r10 = r20;
        goto L15
    L9:
        r8 = r18;
        goto L11
    L5:
        r6 = r16;
        goto L7
    }

    private final void Vi(GameInfo r9) {
        BombModuleData r0 = Zh();
        String r1 = r9.group_text;
        Intrinsics.checkNotNullExpressionValue(r1, "group_text");
        r0.setGroupText(r1);
        BombModuleData r2 = Zh();
        Integer r3 = r9.type;
        Intrinsics.checkNotNullExpressionValue(r3, "type");
        r2.setType(r3.intValue());
        BombModuleData r4 = Zh();
        String r5 = r9.punishment;
        Intrinsics.checkNotNullExpressionValue(r5, "punishment");
        r4.setPunishment(r5);
        Zh().setHitUser(r9.hit_user);
        BombModuleData r6 = Zh();
        Long r7 = r9.number_max;
        Intrinsics.checkNotNullExpressionValue(r7, "number_max");
        r6.setNumberMax(r7.longValue());
        BombModuleData r8 = Zh();
        Long r10 = r9.number_min;
        Intrinsics.checkNotNullExpressionValue(r10, "number_min");
        r8.setNumberMin(r10.longValue());
        BombModuleData r11 = Zh();
        Long r12 = r9.number;
        Intrinsics.checkNotNullExpressionValue(r12, "number");
        r11.setNumber(r12.longValue());
        BombModuleData r13 = Zh();
        String r14 = r9.word;
        Intrinsics.checkNotNullExpressionValue(r14, "word");
        r13.setWord(r14);
        BombModuleData r15 = Zh();
        Long r16 = r9.first_seat;
        Intrinsics.checkNotNullExpressionValue(r16, "first_seat");
        r15.setFirstSeatUid(r16.longValue());
        BombModuleData r17 = Zh();
        Long r18 = r9.owner;
        long r19 = com.yy.appbase.account.b.n();
        if (r18 != null) goto L6;
    L8:
        boolean r20 = false;
    L9:
        r17.setManager(r20);
        com.yy.base.event.kvo.list.a<Integer> r21 = Zh().getSeatData().getSelectSeatList();
        r21.clear();
        List<Long> r22 = r9.seats;
        Intrinsics.checkNotNullExpressionValue(r22, "seats");
        if ((!r22.isEmpty()) == false) goto L16;
        List<Long> r23 = r9.seats;
        Intrinsics.checkNotNullExpressionValue(r23, "seats");
        ArrayList r24 = new ArrayList(kotlin.collections.r.w(r23, 10));
        Iterator<T> r25 = r23.iterator();
    L13:
        if (r25.hasNext() == false) goto L15;
        r24.add(Integer.valueOf((int) ((Long) r25.next()).longValue()));
        goto L13
    L15:
        r21.addAll(r24);
    L16:
        m.l("BombService", "updateCurBombInfo moduleData: " + Zh(), new Object[0]);
        return;
    L6:
        if (r18.longValue() != r19) goto L8;
        r20 = true;
        goto L9
    }

    private final void Yi(int r3) {
        if (r3 != GameStatus.GS_CLOSED.getValue()) goto L6;
        Zh().setStatus(STATUS.END.getValue());
        ((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).fm(RoomPluginType.RPT_KAIKOUZHONG.getValue());
        return;
    L6:
        if (r3 != GameStatus.GS_ONGOING.getValue()) goto L10;
        BombModuleData r4 = Zh();
        STATUS r1 = STATUS.START;
    L8:
        r4.setStatus(r1.getValue());
        ((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).iG(RoomPluginType.RPT_KAIKOUZHONG.getValue());
        return;
    L10:
        if (r3 != GameStatus.GS_PUBLISHED.getValue()) goto L14;
        r4 = Zh();
        r1 = STATUS.RESULT;
        goto L8
    }

    private final void getConfig() {
        m.l("BombService", "getConfig", new Object[0]);
        Ni().b(new GetGameConfigReq()).d(this.a.e()).a().a(new AnonymousClass1(this)).a(AnonymousClass2.INSTANCE);
    }

    public static final /* synthetic */ List ui(BombService r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.base.bomb.a vi(BombService r0, GetRankRes r1) {
        return r0.Pi(r1);
    }

    @Override // com.yy.hiyo.plugintools.bomb.d
    public void A1() {
        getConfig();
    }

    @Override // com.yy.hiyo.plugintools.bomb.d
    public void Nh(@NotNull com.yy.appbase.push.pushhiido.a<GameNotifyInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (this.f.contains(r2) == false) goto L5;
        return;
    L5:
        this.f.add(r2);
    }

    @Override // com.yy.hiyo.plugintools.bomb.d
    public void Th(@Nullable final com.yy.appbase.push.pushhiido.a<CloseGameRes> r3) {
        Ni().a(new CloseGameReq()).d(this.a.e()).a().a(new BombService$closeGame$1(r3, this)).a(new BombService$closeGame$2(r3));
    }

    @Override // com.yy.hiyo.plugintools.bomb.d
    @NotNull
    public BombModuleData Zh() {
        return (BombModuleData) this.g.getValue();
    }

    @Override // com.yy.hiyo.plugintools.bomb.d
    public void bi(long r3) {
        m.l("BombService", "getRankList", new Object[0]);
        Page r4 = new Page.Builder().limit(100L).build();
        Ni().d(new GetRankReq(r4)).d(this.a.e()).a().a(new BombService$getRankList$1(this)).a(BombService$getRankList$2.INSTANCE);
    }

    @Override // com.yy.hiyo.plugintools.bomb.d
    public void ci(@Nullable com.yy.appbase.push.pushhiido.a<StartGameRes> r14) {
        int r2 = Zh().getType();
        com.yy.base.event.kvo.list.a<Integer> r0 = Zh().getSeatData().getSelectSeatList();
        ArrayList r3 = new ArrayList(kotlin.collections.r.w(r0, 10));
        Iterator<Integer> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r3.add(Long.valueOf(r1.next().intValue()));
        goto L4
    L6:
        Ui(this, r2, r3, Zh().getNumberMin(), Zh().getNumberMax(), null, null, r14, 48, null);
    }

    @Override // com.yy.hiyo.plugintools.bomb.d
    public void gi(long r3, long r5, @Nullable final com.yy.appbase.push.pushhiido.a<PublishAnswerRes> r7) {
        Ni().e(new PublishAnswerReq(Long.valueOf(r3), Long.valueOf(r5))).d(this.a.e()).a().a(new BombService$publishAnswer$1(r7)).a(new BombService$publishAnswer$2(r7));
    }

    @Override // com.yy.hiyo.plugintools.bomb.d
    public void hi(@NotNull String r9, @Nullable final com.yy.appbase.push.pushhiido.a<RandomWordRes> r10) {
        Intrinsics.checkNotNullParameter(r9, "groupKey");
        j0.a.a(Ni().f(new RandomWordReq(r9)).d(this.a.e()), false, com.yy.hiyo.proto.d.b.a, 0, 5, null).a().a(new BombService$randomWord$1(r10)).a(new BombService$randomWord$2(r10));
    }

    @Override // com.yy.hiyo.plugintools.bomb.d
    public void ki(@NotNull com.yy.appbase.push.pushhiido.a<GameNotifyInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.f.remove(r2);
    }

    @Override // com.yy.hiyo.plugintools.bomb.d
    public void oi(@NotNull List<Long> r14, long r15, long r17, @Nullable com.yy.appbase.push.pushhiido.a<StartGameRes> r19) {
        Intrinsics.checkNotNullParameter(r14, "selectSeat");
        Ui(this, PlayType.PT_NUMBER.getValue(), r14, r15, r17, null, null, r19, 48, null);
    }

    @Override // com.yy.hiyo.channel.service.a
    public void sh(boolean r2, @NotNull ChannelDetailInfo r3, @NotNull x r4) {
        Intrinsics.checkNotNullParameter(r3, "info");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.sh(r2, r3, r4);
        G();
    }

    @Override // com.yy.hiyo.plugintools.bomb.d
    public void si(@NotNull List<Long> r14, @NotNull String r15, @NotNull String r16, @Nullable com.yy.appbase.push.pushhiido.a<StartGameRes> r17) {
        Intrinsics.checkNotNullParameter(r14, "selectSeat");
        Intrinsics.checkNotNullParameter(r15, "groupKey");
        Intrinsics.checkNotNullParameter(r16, "word");
        Ui(this, PlayType.PT_WORD.getValue(), r14, 0, 0, r15, r16, r17, 12, null);
    }

    @Override // com.yy.hiyo.channel.service.a
    public void xh() {
        super.xh();
        this.f.clear();
        Zh().clean();
        r.o().S(this.h);
    }
}
