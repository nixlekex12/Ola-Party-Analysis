package com.yy.game.gamemodule.pkgame;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class c extends com.yy.hiyo.game.framework.a {
    private final HashMap<Integer, com.yy.hiyo.game.framework.match.a> n;
    private final HashMap<Integer, com.yy.hiyo.game.framework.core.player.s> o;

    public c(com.yy.framework.core.m r1, int r2) {
        super(r1, r2);
        this.n = new HashMap();
        this.o = new HashMap();
    }

    @Override // com.yy.hiyo.game.framework.a
    protected void CO(com.yy.hiyo.game.service.bean.j r1, int r2) {
        super.CO(r1, r2);
    }

    @Override // com.yy.hiyo.game.framework.a
    public int Yx(GameInfo r1, com.yy.hiyo.game.service.bean.j r2) {
        return super.Yx(r1, r2);
    }

    @Override // com.yy.hiyo.game.framework.a
    public synchronized com.yy.hiyo.game.framework.match.a tO(com.yy.hiyo.game.service.protocol.d r4) {
        monitor-enter(this);
        com.yy.hiyo.game.framework.match.a r0 = this.n.get(Integer.valueOf(this.k));     // Catch: Throwable -> L19
        if (r0 == null) goto L7;
        monitor-exit(this);
        return r0;
    L7:
        int r1 = this.k;     // Catch: Throwable -> L19
        if (r1 != 1) goto L11;
        r0 = new com.yy.game.gamemodule.pkgame.match.g(getEnvironment(), r4);     // Catch: Throwable -> L19
    L16:
        this.n.put(Integer.valueOf(this.k), r0);     // Catch: Throwable -> L19
        monitor-exit(this);
        return r0;
    L11:
        if (r1 != 5) goto L14;
        r0 = new com.yy.game.gamemodule.pkgame.match.a(getEnvironment(), r4);     // Catch: Throwable -> L19
        goto L16
    L14:
        if (r1 != 7) goto L16;
        r0 = new com.yy.game.gamemodule.pkgame.match.h(getEnvironment(), r4);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.game.framework.a
    public synchronized com.yy.hiyo.game.framework.core.player.s uO(com.yy.hiyo.game.service.protocol.c r3) {
        monitor-enter(this);
        com.yy.hiyo.game.framework.core.player.s r0 = this.o.get(Integer.valueOf(this.k));     // Catch: Throwable -> L15
        this.a = r0;     // Catch: Throwable -> L15
        if (r0 == null) goto L8;
        monitor-exit(this);
        return r0;
    L8:
        if (this.k != 7) goto L11;
        com.yy.hiyo.game.framework.core.player.s r1 = new a(getEnvironment(), r3);     // Catch: Throwable -> L15
    L10:
        this.a = r1;     // Catch: Throwable -> L15
        this.o.put(Integer.valueOf(this.k), this.a);     // Catch: Throwable -> L15
        com.yy.hiyo.game.framework.core.player.s r4 = this.a;     // Catch: Throwable -> L15
        monitor-exit(this);
        return r4;
    L11:
        r1 = new PkGamePlayer(getEnvironment(), r3);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.game.framework.a
    public com.yy.hiyo.game.framework.b vO(com.yy.hiyo.game.service.protocol.e r1) {
        return null;
    }

    @Override // com.yy.hiyo.game.framework.a
    public void yO(GameInfo r6, com.yy.hiyo.game.service.bean.i r7, int r8) {
        super.yO(r6, r7, r8);
        if (((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).isPlaying() == false) goto L7;
        String r9 = "pkGame匹配成功后有游戏运行中异常";
    L5:
        com.yy.hiyo.game.framework.k.b("baseGame", r9);
        return;
    L7:
        if (r8 == 0) goto L9;
        return;
    L9:
        if (r6.getGameMode() != 1) goto L11;
    L22:
        UserInfoKS r10 = r7.c();
        UserInfoKS r1 = r7.d();
        if (r10 == null) goto L30;
        if (r1 == null) goto L30;
        com.yy.hiyo.game.service.bean.pkgame.a r2 = new com.yy.hiyo.game.service.bean.pkgame.a(r7.getFrom());
        r2.setPkMatchContext(r7);
        r2.setGameUrl(r7.f());
        r2.setGameInfo(r6);
        r2.setPlayerSessionId(r7.e());
        r2.updateUserInfo(r10.uid, r10);
        r2.updateUserInfo(r1.uid, r1);
        if (r7.getExtendData() == null) goto L29;
        r2.addAllExtendValue(r7.getExtendData());
    L29:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r6, r2);
        return;
    L30:
        r9 = "pkGame匹配成功后读取我的或对方的信息为空";
        goto L5
    L11:
        if (r6.getGameMode() == 5) goto L22;
        if (r6.getGameMode() != 7) goto L32;
        com.yy.hiyo.game.service.bean.e r11 = new com.yy.hiyo.game.service.bean.e(r7.getFrom());
        r11.setPkMatchContext(r7);
        if ((r7 instanceof com.yy.hiyo.game.service.bean.d) == false) goto L18;
        com.yy.hiyo.game.service.bean.d r3 = (com.yy.hiyo.game.service.bean.d) r7;
        r11.c(r3.q());
        r11.d(r3.r());
    L18:
        r11.setGameUrl(r7.f());
        r11.setGameInfo(r6);
        r11.setPlayerSessionId(r7.e());
        if (r7.getExtendData() == null) goto L21;
        r11.addAllExtendValue(r7.getExtendData());
    L21:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r6, r11);
        return;
    }
}
