package com.yy.hiyo.game.framework.net.proxy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.joyy.hagorpc.WsStatus;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.callback.h;
import com.yy.hiyo.proto.r;
import common.Header;
import ikxd.gameproxy.GameDataNotify;
import ikxd.gameproxy.GameDataReq;
import ikxd.gameproxy.GameProxy;
import ikxd.gameproxy.Uri;
import okio.ByteString;

/* JADX INFO: loaded from: classes8.dex */
public final enum GameProxyModel extends Enum<GameProxyModel> {
    private static final /* synthetic */ GameProxyModel[] $VALUES = null;
    public static final GameProxyModel instance = null;
    int connectId;
    com.yy.hiyo.game.framework.net.moitor.a mNetMetricsMonitor;
    f notify;
    String roomId;
    h socketStateChangeListener;

    class a extends com.yy.hiyo.proto.callback.d<GameProxy> {
        final /* synthetic */ Header d;
        final /* synthetic */ GameProxyModel f;

        a(GameProxyModel r1, Header r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GameProxy) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            m.d("GameProxyModel", "proxySend retryWhenError", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.d("GameProxyModel", "proxySend retryWhenTimeout : %s ,seqId = %s", new Object[]{Boolean.valueOf(r4), this.d.seqid});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 0;
        }

        public void m(@Nullable GameProxy r1) {
        }
    }

    class b implements f<GameProxy> {
        final /* synthetic */ GameProxyModel a;

        b(GameProxyModel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull GameProxy r6) {
            m.o();
            if (r6.uri != Uri.kUriGameDataNotify) goto L8;
            m.o();
            GameDataNotify r0 = r6.game_data_notify;
            if (r0 == null) goto L9;
            m.o();
            GameProxyModel.access$000(this.a, r6.header.roomid, new String(r0.header.toByteArray()), r0.body.toByteArray());
            com.yy.hiyo.game.framework.msg.gamemsgproxy.a.wO().vO(r6.header.roomid, r0.header.toByteArray(), r0.body.toByteArray());
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "ikxd_gameproxy_d";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((GameProxy) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class c implements h {
        final /* synthetic */ GameProxyModel a;

        c(GameProxyModel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.callback.h
        public void a(WsStatus r3, String r4, int r5, String r6) {
            m.d("GameProxyModel", "onSocketStateChanged status=%s", new Object[]{r3});
            if (r3 != WsStatus.CONNECT_SUCCESS) goto L7;
            com.yy.hiyo.game.framework.msg.gamemsgproxy.a r7 = com.yy.hiyo.game.framework.msg.gamemsgproxy.a.wO();
            long r8 = System.currentTimeMillis();
            int r0 = 2;
        L5:
            r7.uO("", r8, r0);
            return;
        L7:
            if (r3 != WsStatus.CONNECTING) goto L10;
            com.yy.hiyo.game.framework.msg.gamemsgproxy.a.wO().uO("", System.currentTimeMillis(), 1);
            return;
        L10:
            if (com.yy.hiyo.game.framework.msg.gamemsgproxy.a.wO() == null) goto L14;
            r7 = com.yy.hiyo.game.framework.msg.gamemsgproxy.a.wO();
            r8 = System.currentTimeMillis();
            r0 = 4;
            goto L5
        }
    }

    static class d {
        int a;
        int b;
        int c;
        String d;

        d() {
        }
    }

    static {
        GameProxyModel r0 = new GameProxyModel("instance", 0);
        instance = r0;
        $VALUES = new GameProxyModel[]{r0};
    }

    private GameProxyModel(String r1, int r2) {
        super(r1, r2);
        this.roomId = "";
        this.notify = new b(this);
        this.socketStateChangeListener = new c(this);
    }

    static /* synthetic */ void access$000(GameProxyModel r0, String r1, String r2, byte[] r3) {
        r0.onAppReceiveData(r1, r2, r3);
    }

    public static int isWSConnected() {
        if (d1.g("gameuseclientws", true) == true) goto L7;
        return 0;
    L7:
        return r.o().v() ? 1 : 0;
    }

    private void onAppReceiveData(String r6, String r7, byte[] r8) {
        d r0 = parseHeader(r7);
        if (r0 != null) goto L6;
        m.d("GameProxyModel", "appReceiveData, parseHeader failed, header: %s", new Object[]{r7});
        return;
    L6:
        int r9 = r0.a;
        if (this.mNetMetricsMonitor != null) goto L10;
        return;
    L10:
        if (this.roomId.equals(r6) == true) goto L12;
        return;
    L12:
        if (this.connectId != r0.b) goto L36;
        if (r9 != 1) goto L17;
        this.mNetMetricsMonitor.h(new com.yy.hiyo.game.framework.net.a());
        return;
    L17:
        if (r9 != 2) goto L23;
        if (r0.c != 1) goto L21;
        this.mNetMetricsMonitor.f(new String(r8));
        return;
    L21:
        this.mNetMetricsMonitor.g(r8);
        return;
    L23:
        if (r9 != 4) goto L26;
        this.mNetMetricsMonitor.e(null, -1001);
        return;
    L26:
        if (r9 != 3) goto L28;
        this.mNetMetricsMonitor.d(-1003);
        return;
    L28:
        m.d("GameProxyModel", "Invalid command: %d", new Object[]{Integer.valueOf(r9)});
        return;
    }

    private void onAppSendData(String r5, String r6, byte[] r7) {
        d r0 = parseHeader(r6);
        if (r0 != null) goto L6;
        m.d("GameProxyModel", "appReceiveData, parseHeader failed, header: %s", new Object[]{r6});
        return;
    L6:
        int r8 = r0.a;
        com.yy.hiyo.game.framework.net.moitor.a r3 = this.mNetMetricsMonitor;
        if (r3 != null) goto L9;
        return;
    L9:
        if (r8 != 1) goto L12;
        this.roomId = r5;
        this.connectId = r0.b;
        r3.l(r0.d);
    L12:
        if (this.roomId.equals(r5) == true) goto L14;
        return;
    L14:
        if (this.connectId == r0.b) goto L17;
        return;
    L17:
        if (r8 != 2) goto L20;
        this.mNetMetricsMonitor.k(r7);
        return;
    L20:
        if (r8 != 3) goto L25;
        this.mNetMetricsMonitor.d(0);
        return;
    }

    private d parseHeader(String r9) {
        String r0 = r9.trim();
        if (r0.charAt(0) == '[') goto L7;
        m.d("GameProxyModel", "trimmedHeader[0] is not [, header: " + r9, new Object[0]);
        return null;
    L7:
        if (r0.charAt(r0.length() - 1) == ']') goto L10;
        m.d("GameProxyModel", "trimmedHeader[' + (trimmedHeader.length-1) + '] is not ], header: " + r9, new Object[0]);
        return null;
    L10:
        String[] r1 = r0.substring(1, r0.length() - 1).split(",");
        if (r1.length != 2) goto L13;
    L16:
        d r10 = new d();
        r10.a = Integer.parseInt(r1[0].trim());
        r10.b = Integer.parseInt(r1[1].trim());
        if (r1.length == 3) goto L19;
        int r2 = -1;
    L23:
        r10.c = r2;
    L24:
        return r10;
    L19:
        if (r10.a != 1) goto L21;
        String r3 = r1[2].trim();
        r10.d = r3;
        r10.d = r3.replaceAll("\"", "");
        goto L24
    L21:
        r2 = Integer.parseInt(r1[2].trim());
        goto L23
    L13:
        if (r1.length == 3) goto L16;
        m.d("GameProxyModel", "Wrong element count: " + r1.length + ", header: " + r9, new Object[0]);
        return null;
    }

    public static GameProxyModel valueOf(String r1) {
        return (GameProxyModel) Enum.valueOf(GameProxyModel.class, r1);
    }

    public static GameProxyModel[] values() {
        return (GameProxyModel[]) $VALUES.clone();
    }

    public void proxySend(String r4, byte[] r5, byte[] r6, String r7) {
        m.o();
        GameDataReq r0 = new GameDataReq.Builder().header(ByteString.of(r5)).body(ByteString.of(r6)).build();
        Header.Builder r1 = r.o().m("ikxd_gameproxy_d").roomid(r4);
        if (r7 == null) goto L5;
        r1.gameid(r7);
    L5:
        Header r8 = r1.build();
        GameProxy r2 = new GameProxy.Builder().header(r8).uri(Uri.kUriGameDataReq).game_data_req(r0).build();
        onAppSendData(r4, new String(ByteString.of(r5).toByteArray()), r6);
        r.o().G(r2, new a(this, r8));
    }

    public void registerGameProxyNotify() {
        m.l("GameProxyModel", "registerGameProxyNotify", new Object[0]);
        r.o().B(this.notify);
        r.o().e(this.socketStateChangeListener);
    }

    public void setNetMetricsMonitor(com.yy.hiyo.game.framework.net.moitor.a r1) {
        this.mNetMetricsMonitor = r1;
    }

    public void unregisterGameProxyNotify() {
        m.l("GameProxyModel", "unregisterGameProxyNotify", new Object[0]);
        r.o().S(this.notify);
        r.o().F(this.socketStateChangeListener);
    }
}
