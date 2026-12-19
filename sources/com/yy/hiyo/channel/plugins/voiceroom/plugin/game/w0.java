package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class w0 extends com.yy.hiyo.channel.plugins.voiceroom.base.model.a implements com.yy.hiyo.channel.plugins.voiceroom.common.game.c {
    private ChannelPluginData b;
    private final HashMap<String, Boolean> c;
    private com.yy.hiyo.channel.plugins.voiceroom.plugin.game.load.a d;
    private final com.yy.hiyo.channel.base.service.plugin.a e;

    @Nullable
    private com.yy.hiyo.channel.plugins.voiceroom.common.game.a f;

    class a implements com.yy.hiyo.channel.plugins.voiceroom.common.game.a {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ w0 b;

        a(w0 r1, GameInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.a
        public void a(@NonNull GameInfo r7, long r8, long r10) {
            if (w0.e(this.b) == null) goto L6;
            w0.e(this.b).a(this.a, r8, r10);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.a
        public void b(@NonNull GameInfo r4) {
            com.yy.base.logger.m.l("RoomGameService", "onDownloadGameStart %s", new Object[]{r4});
            if (Boolean.TRUE.equals(w0.d(this.b).get(r4.gid)) == true) goto L6;
            w0.d(this.b).put(r4.gid, Boolean.FALSE);
        L6:
            if (w0.e(this.b) == null) goto L9;
            w0.e(this.b).b(r4);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.a
        public void c(@Nullable GameInfo r7, int r8, String r9) {
            boolean r2 = false;
            com.yy.base.logger.m.l("RoomGameService", "loadGame onFinished code %s, msg %s，gameInfo %s", new Object[]{Integer.valueOf(r8), r9, r7});
            if (r7 == null) goto L17;
            if (com.yy.base.utils.r.e(r7.gid) == true) goto L17;
            if (Boolean.TRUE.equals(w0.d(this.b).get(r7.gid)) == true) goto L17;
            Object[] r0 = new Object[1];
            if (r8 != 1) goto L11;
            boolean r4 = true;
        L12:
            r0[0] = Boolean.valueOf(r4);
            com.yy.base.logger.m.l("RoomGameService", "oadGame onFinished setDownloaded %b", r0);
            HashMap r1 = w0.d(this.b);
            String r3 = r7.gid;
            if (r8 != 1) goto L15;
            r2 = true;
        L15:
            r1.put(r3, Boolean.valueOf(r2));
            goto L17
        L11:
            r4 = false;
        L17:
            if (w0.e(this.b) == null) goto L20;
            w0.e(this.b).c(r7, r8, r9);
            w0.f(this.b, null);
            return;
        }
    }

    public w0(@NonNull com.yy.hiyo.channel.base.service.plugin.a r2) {
        this.c = new HashMap();
        this.e = r2;
    }

    static /* synthetic */ HashMap d(w0 r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.common.game.a e(w0 r0) {
        return r0.f;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.common.game.a f(w0 r0, com.yy.hiyo.channel.plugins.voiceroom.common.game.a r1) {
        r0.f = r1;
        return r1;
    }

    private void g(GameInfo r4) {
        if (this.d != null) goto L6;
        com.yy.hiyo.channel.plugins.voiceroom.plugin.game.load.a r0 = new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.load.a();
        this.d = r0;
        r0.m(h(), new a(this, r4));
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.c
    public void a(String r5, @Nullable com.yy.hiyo.channel.plugins.voiceroom.common.game.a r6) {
        this.f = r6;
        GameInfo r7 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getVoiceRoomGameInfoByGid(r5);
        com.yy.base.logger.m.l("RoomGameService", "loadGame %s, getRoomGame %s, gameInfo %s", new Object[]{this.d, h(), r7});
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L7;
        if (r6 == null) goto L15;
        r6.c(r7, 4, "");
        return;
    L15:
        return;
    L7:
        if (this.c.containsKey(this.b.getPluginId()) == true) goto L9;
    L13:
        com.yy.framework.core.v.r().a(com.yy.hiyo.channel.cbase.d.a);
        g(r7);
        return;
    L9:
        if (this.c.get(this.b.getPluginId()).booleanValue() == false) goto L13;
        if (r6 == null) goto L17;
        r6.c(r7, 1, "");
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.c
    public boolean b() {
        String r1 = this.b.getPluginId();
        if (com.yy.base.utils.r.e(r1) == false) goto L6;
        return false;
    L6:
        if (ServiceManagerProxy.d() != null) goto L8;
    L13:
        return true;
    L8:
        if (ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class) == null) goto L13;
        if (((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getVoiceRoomGameInfoByGid(r1) == null) goto L14;
        return true;
    L14:
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.model.a
    public void c(RoomData r1, com.yy.hiyo.mvp.base.b<com.yy.hiyo.channel.base.bean.q> r2) {
        super.c(r1, r2);
        this.b = r1.getGameInfo();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.c
    public void changeReady(boolean r4, com.yy.base.callback.a<Boolean> r5) {
        com.yy.base.logger.m.l("RoomGameService", "changeReady isReady %s", new Object[]{Boolean.valueOf(r4)});
        this.e.kf(r4, r5);
    }

    public ChannelPluginData h() {
        return this.b;
    }

    public void i() {
        com.yy.base.logger.m.l("RoomGameService", "stopLoadGame %s", new Object[]{this.d});
        com.yy.hiyo.channel.plugins.voiceroom.plugin.game.load.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.h();
        this.d = null;
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.model.a, com.yy.hiyo.channel.plugins.voiceroom.common.game.c
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.logger.m.l("RoomGameService", "onDestroy", new Object[0]);
        i();
        this.f = null;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.c
    public void startPlay(com.yy.base.callback.a<Boolean> r4) {
        com.yy.base.logger.m.l("RoomGameService", "startPlay", new Object[0]);
        this.e.v0(r4);
    }
}
