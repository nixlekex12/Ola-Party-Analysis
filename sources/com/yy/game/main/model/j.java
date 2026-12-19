package com.yy.game.main.model;

import androidx.annotation.Nullable;
import com.hiyo.grace.v1;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.game.base.GameDataBean;
import com.yy.hiyo.game.base.bean.GameCategory;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.channelgame.IChannelGameListModel;
import com.yy.hiyo.game.base.channelgame.IRoomGameListCallback;
import com.yy.hiyo.game.base.helper.ModifyJsGameHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class j implements IChannelGameListModel {

    class a extends com.google.gson.reflect.a<BaseResponseBean<RoomGameListRsp>> {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }
    }

    class b implements INetRespCallback<RoomGameListRsp> {
        final /* synthetic */ IRoomGameListCallback a;
        final /* synthetic */ String b;
        final /* synthetic */ List c;
        final /* synthetic */ j d;

        b(j r1, IRoomGameListCallback r2, String r3, List r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r2, Exception r3, int r4) {
            com.yy.base.featurelog.d.b("FTVoiceRoom GameListModel", "requestGameList 获取游戏列表出错:%s", new Object[]{r3});
            IRoomGameListCallback r5 = this.a;
            if (r5 == null) goto L6;
            r5.onSuccess(0);
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r9, BaseResponseBean<RoomGameListRsp> r10, int r11) {
            if (com.yy.base.env.l.E() == false) goto L5;
            com.yy.base.featurelog.d.b("FTVoiceRoom GameListModel", "requestGameList onResponse: %s", new Object[]{r9});
        L5:
            j.g(this.d, r9, r10, this.b, this.c, this.a);
        }
    }

    class c extends com.google.gson.reflect.a<BaseResponseBean<RoomGameListRsp>> {
        final /* synthetic */ j a;

        c(j r1) {
            this.a = r1;
        }
    }

    class d implements INetRespCallback<RoomGameListRsp> {
        final /* synthetic */ IRoomGameListCallback a;
        final /* synthetic */ List b;
        final /* synthetic */ List c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ j f;

        d(j r1, IRoomGameListCallback r2, List r3, List r4, String r5, String r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r2, Exception r3, int r4) {
            com.yy.base.featurelog.d.b("FTVoiceRoom GameListModel", "requestInVoiceRoomGameList 获取游戏列表出错:%s", new Object[]{r3});
            IRoomGameListCallback r5 = this.a;
            if (r5 == null) goto L6;
            r5.onSuccess(0);
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r12, BaseResponseBean<RoomGameListRsp> r13, int r14) {
            if (com.yy.base.g.f == false) goto L20;
            if (r13 != null) goto L6;
        L7:
            com.yy.base.featurelog.d.b("FTVoiceRoom GameListModel", "requestInVoiceRoomGameList onResponse: res.data is null", new Object[]{r12});
        L8:
            if (r13 == null) goto L14;
            RoomGameListRsp r15 = r13.data;
            if (r15 == null) goto L14;
            if (r15.roomCatGames != null) goto L14;
            com.yy.base.featurelog.d.b("FTVoiceRoom GameListModel", "requestInVoiceRoomGameList onResponse: res.roomCatGames is null", new Object[]{r12});
        L14:
            if (r13 == null) goto L20;
            RoomGameListRsp r16 = r13.data;
            if (r16 == null) goto L20;
            if (r16.roomCatGames == null) goto L20;
            com.yy.base.featurelog.d.b("FTVoiceRoom GameListModel", "requestInVoiceRoomGameList onResponse: res.roomCatGames size:" + r13.data.roomCatGames.size(), new Object[]{r12});
            goto L20
        L6:
            if (r13.data != null) goto L8;
        L20:
            com.yy.base.featurelog.d.b("FTVoiceRoom GameListModel", "requestInVoiceRoomGameList onResponse: %s", new Object[]{r12});
            j.f(this.f, r12, r13, this.b, this.c, this.a, this.d, this.e);
        }
    }

    public j() {
    }

    public static /* synthetic */ void a(j r0, IRoomGameListCallback r1) {
        r0.o(r1);
    }

    public static /* synthetic */ void b(j r0, IRoomGameListCallback r1) {
        r0.q(r1);
    }

    public static /* synthetic */ void c(String r0) {
        m(r0);
    }

    public static /* synthetic */ void d(IRoomGameListCallback r0) {
        p(r0);
    }

    public static /* synthetic */ void e(String r0, String r1) {
        n(r0, r1);
    }

    static /* synthetic */ void f(j r0, String r1, BaseResponseBean r2, List r3, List r4, IRoomGameListCallback r5, String r6, String r7) {
        r0.w(r1, r2, r3, r4, r5, r6, r7);
    }

    static /* synthetic */ void g(j r0, String r1, BaseResponseBean r2, String r3, List r4, IRoomGameListCallback r5) {
        r0.v(r1, r2, r3, r4, r5);
    }

    @NotNull
    private List<GameInfo> h(String r13, List<n> r14, GameInfoSource r15) {
        ArrayList r0 = new ArrayList();
        if (r.f(r14) == false) goto L5;
        return r0;
    L5:
        Iterator<n> r16 = r14.iterator();
        GameInfo r4 = null;
        boolean r3 = false;
    L6:
        String r6 = "";
        if (r16.hasNext() == false) goto L24;
        n r5 = r16.next();
        int r9 = -1;
        RedDotFlag r10 = r5.d;
        if (r10 == null) goto L12;
        r9 = r10.getFlag();
    L12:
        if (r5.c == null) goto L14;
        r0.add(GameInfo.newBuilder(r15).gid(r5.c.a).gname(r5.c.b).iconUrl(r5.c.l).imIconUrl(r5.c.c).quickJoin(Boolean.valueOf(r5.c.d)).minPlayerCount(r5.c.e).gameRule(r5.c.f).gameRuleBgUrl(r5.c.g).gamePrepareBgUrl(r5.c.h).hide(r5.c.i).moduleGray(r5.c.j).chanGameDesc(r5.c.k).gameMode(8).voiceRoomFlag(r9).isOutterGame(r5.c.m).voiceGameMode(r5.c.n).build());
    L14:
        GameDataBean r7 = r5.a;
        if (r7 == null) goto L6;
        r4 = GameDataBean.toGameInfo(r7, r15, r9);     // Catch: Throwable -> L18
    L23:
        r0.add(r4);
    L18:
        th = move-exception;
        String r11 = th.toString() + " Flag:" + r9;
        StringBuilder r12 = new StringBuilder();
        r12.append(r11);
        r12.append(" source:");
        if (r15 == null) goto L22;
        r6 = r15.getSource();
    L22:
        r12.append(r6);
        String r8 = r12.toString() + " item:" + r7.getId() + ", " + r7.getTitle();
        com.yy.appbase.constant.a.a(th, r8, null);
        com.yy.base.logger.m.d("FTVoiceRoom GameListModel", r8, new Object[0]);
        r3 = true;
        goto L23
    L24:
        if (r3 == false) goto L30;
        Object[] r17 = new Object[1];
        if (r13 != null) goto L29;
        r13 = "";
    L29:
        r17[0] = r13;
        com.yy.base.logger.m.d("FTVoiceRoom GameListModel", "convertGameInfo happenExcep:%s", r17);
    L30:
        return r0;
    }

    private c0 i() {
        return ServiceManagerProxy.d();
    }

    private boolean j() {
        if (i() != null) goto L5;
        return false;
    L5:
        if (i().U(com.yy.hiyo.game.service.i.class) != null) goto L8;
        return false;
    L8:
        return !r.f(((com.yy.hiyo.game.service.i) i().U(com.yy.hiyo.game.service.i.class)).getInVoiceRoomGameInfoList());
    }

    private boolean k() {
        if (i() != null) goto L5;
        return false;
    L5:
        if (i().U(com.yy.hiyo.game.service.i.class) != null) goto L8;
        return false;
    L8:
        return !r.f(((com.yy.hiyo.game.service.i) i().U(com.yy.hiyo.game.service.i.class)).getVoiceRoomGameInfoList());
    }

    private void l(List<m> r8) {
        if (r8 == null) goto L10;
        ArrayList r0 = new ArrayList();
        Iterator<m> r9 = r8.iterator();
    L5:
        if (r9.hasNext() == false) goto L7;
        m r1 = r9.next();
        r0.add(new GameCategory(r1.b(), r1.c(), Boolean.TRUE.equals(r1.d()), r1.a()));
        goto L5
    L7:
        ((com.yy.hiyo.game.service.i) i().U(com.yy.hiyo.game.service.i.class)).updateVoiceRoomGameCateInfo(r0);
        return;
    }

    private static /* synthetic */ void m(String r3) {
        com.yy.base.utils.filestorage.b.l().D(true, r3, "VoiceRoomGameList");
    }

    private static /* synthetic */ void n(String r2, String r3) {
        com.yy.base.utils.filestorage.b.l().D(true, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void o(IRoomGameListCallback r10) {
        String r0 = com.yy.base.utils.filestorage.b.l().t(true, "VoiceRoomGameList");
        String r3 = "";
        if (p1.G(r0) == false) goto L15;
        BaseResponseBean r2 = (BaseResponseBean) com.yy.base.utils.json.a.k(r0, new a(this).getType());
        if (r2 == null) goto L15;
        if (r2.isSuccess() == false) goto L15;
        T r4 = r2.data;
        if (r4 == 0) goto L15;
        if (((RoomGameListRsp) r4).list == null) goto L15;
        List<n> r5 = ((RoomGameListRsp) r4).list;
        if (r5.size() <= 0) goto L17;
        r3 = ((RoomGameListRsp) r2.data).version;
    L17:
        if (com.yy.base.env.l.E() == false) goto L19;
        com.yy.base.featurelog.d.b("FTVoiceRoom GameListModel", "requestGameList get local ver: %s data: %s", new Object[]{r3, r0});
    L22:
        if (r.f(r5) == true) goto L24;
        com.yy.base.logger.m.l("FTVoiceRoom GameListModel", "requestGameList 先设置本地缓存数据", new Object[0]);
        u(r0, r5);
        ((com.yy.hiyo.game.service.i) i().U(com.yy.hiyo.game.service.i.class)).setRoomGameLoaded();
    L24:
        HashMap r1 = new HashMap(2);
        r1.put("version", r3);
        r1.put("entryType", String.valueOf(0));
        HttpUtil.httpReq(UriProvider.y1(), r1, 1, new b(this, r10, r3, r5));
        return;
    L19:
        if (r0 == null) goto L22;
        com.yy.base.featurelog.d.b("FTVoiceRoom GameListModel", "requestGameList get local ver: %s dataSize: %s", new Object[]{r3, Integer.valueOf(r0.length())});
    L15:
        r5 = null;
        goto L17
    }

    private static /* synthetic */ void p(IRoomGameListCallback r1) {
        r1.onSuccess(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void q(final IRoomGameListCallback r17) {
        boolean r0 = j();
        com.yy.base.featurelog.d.b("FTVoiceRoom GameListModel", "requestInVoiceRoomGameList hadVoiceGameList: %b", new Object[]{Boolean.valueOf(r0)});
        if (r0 == false) goto L7;
        if (r17 == null) goto L39;
        u.W(new g(r17));
        return;
    L39:
        return;
    L7:
        String r5 = com.yy.appbase.account.b.n() + "aec76199ed9c79a27632e4fb8706a69e";
        String r9 = com.yy.base.utils.filestorage.b.l().t(true, r5);
        String r1 = "";
        List<n> r6 = null;
        if (p1.G(r9) == false) goto L28;
        BaseResponseBean r2 = (BaseResponseBean) com.yy.base.utils.json.a.k(r9, new c(this).getType());
        if (r2 == null) goto L28;
        if (r2.isSuccess() == false) goto L28;
        T r8 = r2.data;
        if (r8 == 0) goto L28;
        if (((RoomGameListRsp) r8).list == null) goto L28;
        r6 = ((RoomGameListRsp) r8).list;
        List<n> r10 = ((RoomGameListRsp) r8).popupList;
        List<m> r11 = ((RoomGameListRsp) r8).roomCatGames;
        if (r6.size() <= 0) goto L20;
        r1 = ((RoomGameListRsp) r2.data).version;
    L20:
        T r3 = r2.data;
        if (((RoomGameListRsp) r3).isradio != null) goto L23;
    L25:
        boolean r4 = false;
    L26:
        List<m> r12 = r11;
        List<n> r15 = r10;
    L29:
        Object[] r13 = new Object[2];
        r13[0] = r1;
        if (r9 == null) goto L32;
        int r14 = r9.length();
    L33:
        r13[1] = Integer.valueOf(r14);
        com.yy.base.featurelog.d.b("FTVoiceRoom GameListModel", "requestInVoiceRoomGameList get local version: %s data: %s", r13);
        if (r.f(r6) == true) goto L36;
        com.yy.base.logger.m.l("FTVoiceRoom GameListModel", "requestInVoiceRoomGameList 先设置本地缓存数据", new Object[0]);
        int r7 = 2;
        t(r9, r6, r15, r12, Boolean.valueOf(r4));
        ((com.yy.hiyo.game.service.i) i().U(com.yy.hiyo.game.service.i.class)).setRoomInGameLoaded();
    L37:
        HashMap r16 = new HashMap(r7);
        r16.put("version", r1);
        r16.put("entryType", String.valueOf(1));
        HttpUtil.httpReq(UriProvider.y1(), r16, 1, new d(this, r17, r6, r15, r5, r1));
        return;
    L36:
        r7 = 2;
        goto L37
    L32:
        r14 = 0;
        goto L33
    L23:
        if (((RoomGameListRsp) r3).isradio.booleanValue() == false) goto L25;
        r4 = true;
    L28:
        r12 = null;
        r15 = null;
        r4 = false;
        goto L29
    }

    private List<n> r(List<n> r6) {
        ArrayList r0 = new ArrayList(r6);
        CopyOnWriteArrayList r7 = new CopyOnWriteArrayList();
        Iterator r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L13;
        n r2 = (n) r1.next();
        l r3 = r2.c;
        if (r3 == null) goto L12;
        if ("ktv".equals(r3.a) == false) goto L10;
    L11:
        GameDataBean r4 = new GameDataBean();
        r4.setId(r2.c.a);
        r4.setIconUrl(r2.c.l);
        r4.setImIconUrl(r2.c.c);
        r4.setTitle(r2.c.b);
        r4.setQuickJoin(r2.c.d);
        r4.setGameMode(8);
        r4.setMinPlayerCount(r2.c.e);
        r4.setGameRule(r2.c.f);
        r4.setGameRuleBgUrl(r2.c.g);
        r4.setGamePrepareBgUrl(r2.c.h);
        r7.add(r4);
        goto L12
    L10:
        if ("micup".equals(r2.c.a) == true) goto L11;
    L12:
        r7.add(r2.a);
        goto L4
    L13:
        ModifyJsGameHelper.Companion.modifyJsGame(r7, r0);
        return r0;
    }

    private List<n> s(List<n> r6) {
        ArrayList r0 = new ArrayList(r6);
        CopyOnWriteArrayList r7 = new CopyOnWriteArrayList();
        Iterator r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L13;
        n r2 = (n) r1.next();
        l r3 = r2.c;
        if (r3 == null) goto L12;
        if ("ktv".equals(r3.a) == false) goto L10;
    L11:
        GameDataBean r4 = new GameDataBean();
        r4.setId(r2.c.a);
        r4.setIconUrl(r2.c.l);
        r4.setImIconUrl(r2.c.c);
        r4.setTitle(r2.c.b);
        r4.setQuickJoin(r2.c.d);
        r4.setGameMode(8);
        r4.setMinPlayerCount(r2.c.e);
        r4.setGameRule(r2.c.f);
        r4.setGameRuleBgUrl(r2.c.g);
        r4.setGamePrepareBgUrl(r2.c.h);
        r4.setIsOutterGame(r2.c.m);
        r4.setVoiceGameMode(r2.c.n);
        r7.add(r4);
        goto L12
    L10:
        if ("micup".equals(r2.c.a) == true) goto L11;
    L12:
        r7.add(r2.a);
        goto L4
    L13:
        ModifyJsGameHelper.Companion.modifyJsGame(r7, r0);
        return r0;
    }

    private void t(String r8, @Nullable List<n> r9, @Nullable List<n> r10, @Nullable List<m> r11, Boolean r12) {
        com.yy.base.logger.m.l("FTVoiceRoom GameListModel", "onFetchInVoiceRoomListSuccess %d, %d", new Object[]{Integer.valueOf(r.t(r9)), Integer.valueOf(r.t(r10))});
        List<GameInfo> r0 = new ArrayList();
        List<GameInfo> r1 = new ArrayList();
        if (r.f(r9) == true) goto L16;
        r0 = h(r8, s(r9), GameInfoSource.IN_VOICE_ROOM);
        Iterator<GameInfo> r13 = r0.iterator();
    L6:
        if (r13.hasNext() == false) goto L16;
        GameInfo r4 = r13.next();
        if ("radio".equals(r4.gid) == false) goto L6;
        if (r12 != null) goto L11;
    L13:
        boolean r5 = false;
    L14:
        r4.setOnlyOwnerShowRadio(r5);
        goto L6
    L11:
        if (r12.booleanValue() == false) goto L13;
        r5 = true;
    L16:
        if (r.f(r10) == true) goto L18;
        r1 = h(r8, r10, GameInfoSource.FLOAT_PLAY);
    L18:
        l(r11);
        ((com.yy.hiyo.game.service.i) i().U(com.yy.hiyo.game.service.i.class)).updateInVoiceRoomGameInfo(r0, r1);
    }

    private void u(String r5, @Nullable List<n> r6) {
        com.yy.base.logger.m.l("FTVoiceRoom GameListModel", "onFetchListSuccess %d", new Object[]{Integer.valueOf(r.t(r6))});
        if (r.f(r6) == true) goto L5;
        ((com.yy.hiyo.game.service.i) i().U(com.yy.hiyo.game.service.i.class)).updateVoiceRoomGameInfo(h(r5, r(r6), GameInfoSource.VOICE_ROOM));
        return;
    L5:
        ((com.yy.hiyo.game.service.i) i().U(com.yy.hiyo.game.service.i.class)).updateVoiceRoomGameInfo(Collections.emptyList());
    }

    private void v(final String r4, BaseResponseBean<RoomGameListRsp> r5, String r6, List<n> r7, @Nullable IRoomGameListCallback r8) {
        if (r5.isSuccess() == true) goto L5;
    L17:
        if (r8 == null) goto L23;
        r8.onSuccess(0);
        return;
    L23:
        return;
    L5:
        if (r5.data == null) goto L17;
        if (p1.G(r6) == true) goto L9;
    L14:
        u(r4, r5.data.list);
        ((com.yy.hiyo.game.service.i) i().U(com.yy.hiyo.game.service.i.class)).setRoomGameLoaded();
        u.q(new h(r4));
        if (r8 == null) goto L21;
        r8.onSuccess(1);
        return;
    L21:
        return;
    L9:
        if (r6.equals(r5.data.version) == false) goto L14;
        com.yy.base.featurelog.d.b("FTVoiceRoom GameListModel", " onGameListResponse version 一样，使用缓存：%d", new Object[]{Integer.valueOf(r.t(r7))});
        if (r8 == null) goto L20;
        r8.onSuccess(1);
        return;
    }

    private void w(final String r12, BaseResponseBean<RoomGameListRsp> r13, List<n> r14, List<n> r15, @Nullable IRoomGameListCallback r16, final String r17, String r18) {
        if (r13.isSuccess() == true) goto L5;
    L17:
        if (r16 == null) goto L23;
        r16.onSuccess(0);
        return;
    L23:
        return;
    L5:
        if (r13.data == null) goto L17;
        if (p1.G(r18) == true) goto L9;
    L14:
        RoomGameListRsp r0 = r13.data;
        t(r12, r0.list, r0.popupList, r0.roomCatGames, r0.isradio);
        ((com.yy.hiyo.game.service.i) i().U(com.yy.hiyo.game.service.i.class)).setRoomInGameLoaded();
        u.q(new i(r12, r17));
        if (r16 == null) goto L21;
        r16.onSuccess(1);
        return;
    L21:
        return;
    L9:
        if (r18.equals(r13.data.version) == false) goto L14;
        com.yy.base.featurelog.d.b("FTVoiceRoom GameListModel", " onInVoiceRoomGameListResponse version 一样，使用缓存：%d, %d", new Object[]{Integer.valueOf(r.t(r14)), Integer.valueOf(r.t(r15))});
        if (r16 == null) goto L20;
        r16.onSuccess(1);
        return;
    }

    @Override // com.yy.hiyo.game.base.channelgame.IChannelGameListModel
    public void requestGameList(@Nullable final IRoomGameListCallback r5) {
        boolean r0 = k();
        com.yy.base.featurelog.d.b("FTVoiceRoom GameListModel", "requestGameList hadVoiceGameList: %b", new Object[]{Boolean.valueOf(r0)});
        if (r0 == false) goto L9;
        ((com.yy.hiyo.game.service.i) i().U(com.yy.hiyo.game.service.i.class)).setRoomGameLoaded();
        if (r5 == null) goto L15;
        r5.onSuccess(2);
        return;
    L15:
        return;
    L9:
        if (com.yy.base.utils.g.e() == true) goto L11;
    L13:
        u.q(new e(this, r5));
        return;
    L11:
        if (com.yy.base.env.m.e == true) goto L13;
        com.yy.base.logger.m.e("FTVoiceRoom GameListModel", new RuntimeException());
        goto L13
    }

    @Override // com.yy.hiyo.game.base.channelgame.IChannelGameListModel
    public void requestInVoiceRoomGameList(@Nullable final IRoomGameListCallback r2) {
        u.q(new f(this, r2));
    }
}
