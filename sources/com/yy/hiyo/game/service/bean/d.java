package com.yy.hiyo.game.service.bean;

import com.yy.appbase.kvo.UserInfoKS;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class d extends i {
    UserInfoKS i;
    String j;
    protected Map<Long, UserInfoKS> k;
    protected Map<Long, UserInfoKS> l;

    public d(GameContextDef$JoinFrom r1) {
        super(r1);
        this.k = new HashMap();
        this.l = new HashMap();
    }

    public void o(i r2) {
        this.b = r2.b;
        this.c = r2.c;
        this.d = r2.d;
        this.e = r2.e;
    }

    public UserInfoKS p() {
        return this.i;
    }

    public Map<Long, UserInfoKS> q() {
        return this.k;
    }

    public Map<Long, UserInfoKS> r() {
        return this.l;
    }

    public String s() {
        return this.j;
    }

    public void t(UserInfoKS r1) {
        this.i = r1;
    }

    @Override // com.yy.hiyo.game.service.bean.i
    public String toString() {
        return "Game2V2MatchContext{friendUserInfo=" + this.i + ", pkId='" + this.j + "', mMineUserMap=" + this.k + ", mOtherUserMap=" + this.l + ", url='" + this.b + "', roomId='" + this.c + "', myUserInfoKS=" + this.d + ", otherUserInfoKs=" + this.e + ", mExtendData=" + this.mExtendData + '}';
    }

    public void u(Map<Long, UserInfoKS> r1) {
        this.k = r1;
    }

    public void v(Map<Long, UserInfoKS> r1) {
        this.l = r1;
    }

    public void w(String r1) {
        this.j = r1;
    }
}
