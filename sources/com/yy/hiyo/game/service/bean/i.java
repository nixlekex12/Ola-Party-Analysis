package com.yy.hiyo.game.service.bean;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.MatchPoolInviteNotifyRes;

/* JADX INFO: loaded from: classes8.dex */
public class i extends a {
    private k a;
    String b;
    String c;
    UserInfoKS d;
    UserInfoKS e;
    MatchPoolInviteNotifyRes f;
    String g;
    boolean h;

    public i(GameContextDef$JoinFrom r1) {
        super(r1);
    }

    public String a() {
        return this.g;
    }

    public MatchPoolInviteNotifyRes b() {
        return this.f;
    }

    public UserInfoKS c() {
        return this.d;
    }

    public UserInfoKS d() {
        return this.e;
    }

    public String e() {
        return this.c;
    }

    public String f() {
        return this.b;
    }

    public boolean g() {
        return this.h;
    }

    public void h(String r1) {
        this.g = r1;
    }

    public void i(MatchPoolInviteNotifyRes r1) {
        this.f = r1;
    }

    public void j(UserInfoKS r1) {
        this.d = r1;
    }

    public void k(UserInfoKS r1) {
        this.e = r1;
    }

    public void l(String r1) {
        this.c = r1;
    }

    public void m(String r1) {
        this.b = r1;
    }

    public GameModel n(GameInfo r2) {
        GameModel.Builder r0 = GameModel.newBuilder();
        if (r2 == null) goto L5;
        r0.gameInfo(r2);
    L5:
        UserInfoKS r3 = this.e;
        if (r3 == null) goto L9;
        r0.otherInfo(r3);
    L9:
        return r0.roomid(this.c).game_url(this.b).myUserInfo(this.d).build();
    }

    public String toString() {
        return "GameMatchContext{mSelectContext=" + this.a + ", url='" + this.b + "', roomId='" + this.c + "', mFrom=" + this.mFrom + '}';
    }
}
