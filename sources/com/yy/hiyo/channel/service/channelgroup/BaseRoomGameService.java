package com.yy.hiyo.channel.service.channelgroup;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.BaseRoomGameContext;
import com.yy.hiyo.channel.base.bean.BaseRoomGameData;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.proto.callback.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.chatroom.srv.gameplugin.ChatRoomEndGameReq;
import net.ihago.chatroom.srv.gameplugin.ChatRoomEndGameRes;
import net.ihago.chatroom.srv.gameplugin.ChatRoomGameStatusInfoReq;
import net.ihago.chatroom.srv.gameplugin.ChatRoomGameStatusInfoRes;
import net.ihago.chatroom.srv.gameplugin.ChatRoomStartGameReq;
import net.ihago.chatroom.srv.gameplugin.ChatRoomStartGameRes;
import net.ihago.chatroom.srv.gameplugin.GameContext;
import net.ihago.chatroom.srv.gameplugin.Notify;
import net.ihago.chatroom.srv.gameplugin.NotifyGameFinish;
import net.ihago.chatroom.srv.gameplugin.NotifyStartGame;
import net.ihago.chatroom.srv.gameplugin.Uri;
import net.ihago.rec.srv.home.GameExtIcons;
import net.ihago.rec.srv.home.GetGameExtIconReq;
import net.ihago.rec.srv.home.GetGameExtIconRes;
import net.ihago.rec.srv.home.GetGameListByChatReq;
import net.ihago.rec.srv.home.GetGameListByChatRes;
import net.ihago.rec.srv.home.HomeEntranceStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class BaseRoomGameService extends com.yy.hiyo.channel.service.a implements com.yy.hiyo.channel.base.service.c {

    @NotNull
    public static final a h = null;

    @NotNull
    private static final ArrayList<String> i = null;

    @Nullable
    private b d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public final class b implements com.yy.hiyo.proto.callback.f<Notify> {
        final /* synthetic */ BaseRoomGameService a;

        public b(BaseRoomGameService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull Notify r12) {
            Intrinsics.checkNotNullParameter(r12, "notify");
            m.l("BaseRoomGameService", "onNotify cid:" + r12.cid + ", cur:" + BaseRoomGameService.Nh(this.a).e(), new Object[0]);
            if (Intrinsics.c(r12.cid, BaseRoomGameService.Nh(this.a).e()) == true) goto L7;
            m.d("BaseRoomGameService", "notify error", new Object[0]);
            return;
        L7:
            if (r12.uris.contains(Integer.valueOf(Uri.UriGameFinish.getValue())) == false) goto L17;
            NotifyGameFinish r0 = r12.game_finish;
            if (r0 == null) goto L17;
            if (r0.__isDefaultInstance() == true) goto L17;
            m.l("BaseRoomGameService", "receive game finish gid:" + r12.game_finish.gameid + ", cur:" + BaseRoomGameService.Wh(this.a).getGameId(), new Object[0]);
            if (Intrinsics.c(r12.game_finish.gameid, BaseRoomGameService.Wh(this.a).getGameId()) == false) goto L15;
            BaseRoomGameService.Zh(this.a, false, "", "", "", false);
            return;
        L15:
            m.d("BaseRoomGameService", "game id not equal!!!", new Object[0]);
            return;
        L17:
            if (r12.uris.contains(Integer.valueOf(Uri.UriStartGame.getValue())) == false) goto L35;
            NotifyStartGame r1 = r12.start_game;
            if (r1 != null) goto L21;
            return;
        L21:
            if (r1.__isDefaultInstance() == true) goto L37;
            GameContext r2 = r12.start_game.join_game_ctx;
            if (r2 != null) goto L25;
            return;
        L25:
            if (r2.__isDefaultInstance() == true) goto L39;
            m.l("BaseRoomGameService", "receive game start:" + r12.start_game.join_game_ctx.gameid + ", cur:" + BaseRoomGameService.Wh(this.a).getGameId(), new Object[0]);
            if (p1.E(BaseRoomGameService.Wh(this.a).getGameId()) == true) goto L29;
        L31:
            m.d("BaseRoomGameService", "cache game id not empty or start game id empty!!!", new Object[0]);
            return;
        L29:
            if (p1.G(r12.start_game.join_game_ctx.gameid) == false) goto L31;
            GameContext r13 = r12.start_game.join_game_ctx;
            BaseRoomGameService r3 = this.a;
            Boolean r4 = r13.start;
            Intrinsics.checkNotNullExpressionValue(r4, "start");
            boolean r5 = r4.booleanValue();
            String r6 = r13.gameid;
            Intrinsics.checkNotNullExpressionValue(r6, "gameid");
            String r7 = r13.url;
            Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.Notification.URL);
            String r8 = r13.ctx;
            Intrinsics.checkNotNullExpressionValue(r8, "ctx");
            BaseRoomGameService.Zh(r3, r5, r6, r7, r8, true);
            return;
        L39:
            return;
        L37:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.chatroom.srv.gameplugin";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((Notify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    @SourceDebugExtension
    public static final class c extends k<GetGameExtIconRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Map<String, String>> g;
        final /* synthetic */ BaseRoomGameService h;

        c(com.yy.appbase.callback.b<Map<String, String>> r1, BaseRoomGameService r2) {
            this.g = r1;
            this.h = r2;
            super("BaseRoomGameServicefetchAssistGameBg");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetGameExtIconRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.appbase.callback.b<Map<String, String>> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetGameExtIconRes) r1, r2, r4);
        }

        public void x(@NotNull GetGameExtIconRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (q(r4) == false) goto L8;
            Map<String, GameExtIcons> r5 = r3.extIconsMap;
            Intrinsics.checkNotNullExpressionValue(r5, "res.extIconsMap");
            BaseRoomGameService r7 = this.h;
            Iterator<Map.Entry<String, GameExtIcons>> r8 = r5.entrySet().iterator();
        L6:
            if (r8.hasNext() == false) goto L8;
            Map.Entry<String, GameExtIcons> r9 = r8.next();
            Map<String, String> r10 = BaseRoomGameService.Th(r7).getBgMap();
            String r0 = r9.getKey();
            Intrinsics.checkNotNullExpressionValue(r0, "it.key");
            String r11 = r9.getValue().channelPubScreenCardBGI;
            Intrinsics.checkNotNullExpressionValue(r11, "it.value.channelPubScreenCardBGI");
            r10.put(r0, r11);
        L8:
            com.yy.appbase.callback.b<Map<String, String>> r12 = this.g;
            if (r12 == null) goto L13;
            r12.O1(BaseRoomGameService.Th(this.h).getBgMap(), new Object[0]);
            return;
        }
    }

    public static final class d extends k<ChatRoomGameStatusInfoRes> {
        final /* synthetic */ String g;
        final /* synthetic */ BaseRoomGameService h;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> i;

        d(String r1, BaseRoomGameService r2, com.yy.appbase.callback.b<Boolean> r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            super("BaseRoomGameServicefetchGamePlayInfo");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ChatRoomGameStatusInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.appbase.callback.b<Boolean> r0 = this.i;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ChatRoomGameStatusInfoRes) r1, r2, r4);
        }

        public void x(@NotNull ChatRoomGameStatusInfoRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, "res");
            super.w(r7, r8, r10);
            boolean r9 = q(r8);
            StringBuilder r11 = new StringBuilder();
            r11.append(this.g);
            r11.append(" onResponse success:");
            r11.append(r9);
            r11.append(", msg:");
            r11.append(r10);
            r11.append(", res:");
            r11.append(!r7.__isDefaultInstance());
            r11.append(", context:");
            r11.append(r7.game_ctx);
            r11.append(", contextValid:");
            r11.append(!r7.game_ctx.__isDefaultInstance());
            m.l("BaseRoomGameService", r11.toString(), new Object[0]);
            if (r9 == true) goto L5;
        L11:
            com.yy.appbase.callback.b<Boolean> r12 = this.i;
            if (r12 == null) goto L15;
            r12.O1(Boolean.valueOf(r9), new Object[0]);
            return;
        L15:
            return;
        L5:
            if (r7.__isDefaultInstance() == true) goto L11;
            GameContext r13 = r7.game_ctx;
            if (r13 == null) goto L11;
            if (r13.__isDefaultInstance() == true) goto L11;
            BaseRoomGameService r0 = this.h;
            Boolean r14 = r7.game_ctx.start;
            Intrinsics.checkNotNullExpressionValue(r14, "res.game_ctx.start");
            boolean r1 = r14.booleanValue();
            String r2 = r7.game_ctx.gameid;
            Intrinsics.checkNotNullExpressionValue(r2, "res.game_ctx.gameid");
            String r3 = r7.game_ctx.url;
            Intrinsics.checkNotNullExpressionValue(r3, "res.game_ctx\n                            .url");
            String r4 = r7.game_ctx.ctx;
            Intrinsics.checkNotNullExpressionValue(r4, "res.game_ctx.ctx");
            BaseRoomGameService.Zh(r0, r1, r2, r3, r4, p1.G(r7.game_ctx.gameid));
            goto L11
        }
    }

    @SourceDebugExtension
    public static final class e extends k<GetGameListByChatRes> {
        final /* synthetic */ BaseRoomGameService g;
        final /* synthetic */ com.yy.appbase.callback.b<BaseRoomGameData> h;

        e(BaseRoomGameService r1, com.yy.appbase.callback.b<BaseRoomGameData> r2) {
            this.g = r1;
            this.h = r2;
            super("BaseRoomGameServicerealRequestData");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetGameListByChatRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.appbase.callback.b<BaseRoomGameData> r0 = this.h;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetGameListByChatRes) r1, r2, r4);
        }

        public void x(@NotNull GetGameListByChatRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            if (q(r5) == false) goto L13;
            i r6 = (i) ServiceManagerProxy.getService(i.class);
            List<HomeEntranceStatic> r8 = r4.games;
            Intrinsics.checkNotNullExpressionValue(r8, "res.games");
            ArrayList r9 = new ArrayList(r.w(r8, 10));
            Iterator<T> r10 = r8.iterator();
        L6:
            if (r10.hasNext() == false) goto L8;
            HomeEntranceStatic r11 = (HomeEntranceStatic) r10.next();
            GameInfo r1 = r6.getGameInfoByGid(r11.GID);
            String r12 = r11.ChatIconURL;
            Intrinsics.checkNotNullExpressionValue(r12, "it.ChatIconURL");
            r9.add(new BaseRoomGameData.b(r1, r12));
            goto L6
        L8:
            BaseRoomGameService.Th(this.g).getMGameList().d(r9);
            com.yy.appbase.callback.b<BaseRoomGameData> r13 = this.h;
            if (r13 == null) goto L14;
            r13.O1(BaseRoomGameService.Th(this.g), new Object[0]);
            return;
        L14:
            return;
        }
    }

    public static final class f extends k<ChatRoomStartGameRes> {
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> h;

        f(String r1, com.yy.appbase.callback.b<Boolean> r2) {
            this.g = r1;
            this.h = r2;
            super("BaseRoomGameServicestartGame");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ChatRoomStartGameRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.appbase.callback.b<Boolean> r0 = this.h;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ChatRoomStartGameRes) r1, r2, r4);
        }

        public void x(@NotNull ChatRoomStartGameRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            boolean r4 = q(r3);
            StringBuilder r6 = new StringBuilder();
            r6.append(this.g);
            r6.append(" onResponse success:");
            r6.append(r4);
            r6.append(", msg:");
            r6.append(r5);
            r6.append(", res:");
            r6.append(!r2.__isDefaultInstance());
            m.l("BaseRoomGameService", r6.toString(), new Object[0]);
            com.yy.appbase.callback.b<Boolean> r7 = this.h;
            if (r7 == null) goto L6;
            r7.O1(Boolean.valueOf(r4), new Object[0]);
            return;
        }
    }

    public static final class g extends k<ChatRoomEndGameRes> {
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> h;

        g(String r1, com.yy.appbase.callback.b<Boolean> r2) {
            this.g = r1;
            this.h = r2;
            super("BaseRoomGameServicestopGame");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ChatRoomEndGameRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.appbase.callback.b<Boolean> r0 = this.h;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ChatRoomEndGameRes) r1, r2, r4);
        }

        public void x(@NotNull ChatRoomEndGameRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            boolean r4 = q(r3);
            StringBuilder r6 = new StringBuilder();
            r6.append(this.g);
            r6.append(" onResponse success:");
            r6.append(r4);
            r6.append(", msg:");
            r6.append(r5);
            r6.append(", res:");
            r6.append(!r2.__isDefaultInstance());
            m.l("BaseRoomGameService", r6.toString(), new Object[0]);
            com.yy.appbase.callback.b<Boolean> r7 = this.h;
            if (r7 == null) goto L6;
            r7.O1(Boolean.valueOf(r4), new Object[0]);
            return;
        }
    }

    static {
        h = new a(null);
        i = r.g(new String[]{"ludoyuyinfang", "nihuawocai_yn"});
    }

    public BaseRoomGameService(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.f = kotlin.k.b(BaseRoomGameService$data$2.INSTANCE);
        this.g = kotlin.k.b(BaseRoomGameService$gameData$2.INSTANCE);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j Nh(BaseRoomGameService r0) {
        return r0.a;
    }

    public static final /* synthetic */ BaseRoomGameData Th(BaseRoomGameService r0) {
        return r0.fi();
    }

    public static final /* synthetic */ BaseRoomGameContext Wh(BaseRoomGameService r0) {
        return r0.gi();
    }

    public static final /* synthetic */ void Zh(BaseRoomGameService r0, boolean r1, String r2, String r3, String r4, boolean r5) {
        r0.ki(r1, r2, r3, r4, r5);
    }

    private final void bi() {
        if (this.d == null) goto L6;
        com.yy.hiyo.proto.r.o().S(this.d);
        this.d = null;
        return;
    }

    private final BaseRoomGameData fi() {
        return (BaseRoomGameData) this.f.getValue();
    }

    private final BaseRoomGameContext gi() {
        return (BaseRoomGameContext) this.g.getValue();
    }

    private final void hi(com.yy.appbase.callback.b<BaseRoomGameData> r4) {
        m.l("BaseRoomGameService", "realRequestData", new Object[0]);
        com.yy.hiyo.proto.r.o().H(new GetGameListByChatReq.Builder().build(), new e(this, r4));
    }

    private final void ki(boolean r4, String r5, String r6, String r7, boolean r8) {
        m.l("BaseRoomGameService", "updateGamePlayingData start:" + r4 + ", gid:" + r5 + ", url:" + r6 + ", ctx:" + r7 + ", playing:" + r8, new Object[0]);
        BaseRoomGameContext r0 = gi();
        r0.setValue("start", Boolean.valueOf(r4));
        r0.setValue("game_id", r5);
        r0.setValue(RemoteMessageConst.Notification.URL, r6);
        r0.setValue("game_join_ctx", r7);
        r0.setValue("game_playing", Boolean.valueOf(r8));
    }

    @Override // com.yy.hiyo.channel.base.service.c
    @Nullable
    public BaseRoomGameData Ac() {
        return fi();
    }

    @Override // com.yy.hiyo.channel.base.service.c
    @Nullable
    public BaseRoomGameContext B6() {
        return gi();
    }

    @Override // com.yy.hiyo.channel.base.service.c
    @Nullable
    public BaseRoomGameData Pf(@Nullable com.yy.appbase.callback.b<BaseRoomGameData> r1) {
        hi(r1);
        return fi();
    }

    @Override // com.yy.hiyo.channel.base.service.c
    @Nullable
    public BaseRoomGameContext T(@Nullable String r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        String r0 = "startGame gid:" + r4;
        m.l("BaseRoomGameService", r0, new Object[0]);
        ChatRoomStartGameReq.Builder r1 = new ChatRoomStartGameReq.Builder().cid(this.a.e());
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        com.yy.hiyo.proto.r.o().H(r1.gameid(r4).build(), new f(r0, r5));
        return gi();
    }

    @Override // com.yy.hiyo.channel.base.service.c
    public void X2(@NotNull List<String> r6, @Nullable com.yy.appbase.callback.b<Map<String, String>> r7) {
        Intrinsics.checkNotNullParameter(r6, "list");
        Iterator<T> r0 = r6.iterator();
        boolean r1 = true;
    L4:
        if (r0.hasNext() == false) goto L8;
        String r2 = (String) r0.next();
        if (fi().getBgMap().containsKey(r2) == true) goto L4;
        r1 = false;
        goto L4
    L8:
        if (r1 == false) goto L12;
        if (r7 == null) goto L19;
        r7.O1(fi().getBgMap(), new Object[0]);
        return;
    L19:
        return;
    L12:
        GetGameExtIconReq r8 = new GetGameExtIconReq.Builder().gids(r6).gameExtIcons(new GameExtIcons("1")).build();
        com.yy.hiyo.proto.r.o().H(r8, new c(r7, this));
    }

    @Nullable
    public BaseRoomGameContext ci(@Nullable String r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        String r0 = "fetchGamePlayInfo channelId:" + r4 + ", cur:" + this.a.e();
        m.l("BaseRoomGameService", r0, new Object[0]);
        com.yy.hiyo.proto.r.o().H(new ChatRoomGameStatusInfoReq.Builder().cid(r4).build(), new d(r0, this, r5));
        return gi();
    }

    @Override // com.yy.hiyo.channel.base.service.c
    public void n() {
        m.l("BaseRoomGameService", "onJoin cie:" + this.a.e(), new Object[0]);
        bi();
        this.d = new b(this);
        com.yy.hiyo.proto.r.o().B(this.d);
        ci(this.a.e(), null);
    }

    @Override // com.yy.hiyo.channel.service.a, com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        super.onDestroy();
        m.l("BaseRoomGameService", "onDestroy room game service", new Object[0]);
        bi();
        gi().reset();
        fi().reset();
    }

    @Override // com.yy.hiyo.channel.base.service.c
    public void onLeave() {
        m.l("BaseRoomGameService", "onLeave", new Object[0]);
        bi();
        gi().reset();
        fi().reset();
    }

    @Override // com.yy.hiyo.channel.base.service.c
    @Nullable
    public BaseRoomGameContext s4(@Nullable String r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        String r0 = "stopGame gid:" + r4;
        m.l("BaseRoomGameService", r0, new Object[0]);
        ChatRoomEndGameReq.Builder r1 = new ChatRoomEndGameReq.Builder().cid(this.a.e());
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        com.yy.hiyo.proto.r.o().H(r1.gameid(r4).build(), new g(r0, r5));
        return gi();
    }
}
