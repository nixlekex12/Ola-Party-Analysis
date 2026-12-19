package com.yy.hiyo.game.service.bean;

import com.yy.appbase.kvo.UserInfoKS;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class e extends com.yy.hiyo.game.service.bean.pkgame.a {
    protected LinkedHashMap<Long, UserInfoKS> a;
    protected LinkedHashMap<Long, UserInfoKS> b;

    public e(GameContextDef$JoinFrom r1) {
        super(r1);
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
    }

    public LinkedHashMap<Long, UserInfoKS> a() {
        return this.a;
    }

    public LinkedHashMap<Long, UserInfoKS> b() {
        return this.b;
    }

    public void c(Map<Long, UserInfoKS> r2) {
        this.a = new LinkedHashMap(r2);
        this.userInfoKSMap.putAll(r2);
    }

    public void d(Map<Long, UserInfoKS> r2) {
        this.b = new LinkedHashMap(r2);
        this.userInfoKSMap.putAll(r2);
    }

    @Override // com.yy.hiyo.game.service.bean.j
    protected UserInfoKS getMyUserInfo() {
        return this.a.get(Long.valueOf(com.yy.appbase.account.b.n()));
    }

    @Override // com.yy.hiyo.game.service.bean.j
    protected UserInfoKS getOtherUserInfos() {
        LinkedHashMap<Long, UserInfoKS> r0 = this.a;
        if (r0 == null) goto L11;
        Iterator<Map.Entry<Long, UserInfoKS>> r1 = r0.entrySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        Map.Entry<Long, UserInfoKS> r2 = r1.next();
        if (r2.getKey().longValue() == com.yy.appbase.account.b.n()) goto L6;
        return r2.getValue();
    L16:
        return null;
    L11:
        return null;
    }
}
