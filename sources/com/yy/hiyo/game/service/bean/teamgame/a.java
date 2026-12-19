package com.yy.hiyo.game.service.bean.teamgame;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.bean.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class a extends j {
    private int a;
    private String b;

    public a(GameContextDef$JoinFrom r1) {
        super(r1);
    }

    public int a() {
        return this.a;
    }

    public List<UserInfoKS> b() {
        ArrayList r0 = new ArrayList();
        Map<Long, UserInfoKS> r1 = this.userInfoKSMap;
        if (r1 == null) goto L5;
        r0.addAll(r1.values());
    L5:
        return r0;
    }

    public void c(int r1) {
        this.a = r1;
    }

    public void d(String r1) {
        this.b = r1;
    }

    public void e(List<UserInfoKS> r5) {
        this.userInfoKSMap.clear();
        Iterator<UserInfoKS> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        UserInfoKS r0 = r6.next();
        this.userInfoKSMap.put(Long.valueOf(r0.uid), r0);
        goto L4
    }

    @Override // com.yy.hiyo.game.service.bean.j
    protected UserInfoKS getOtherUserInfos() {
        return null;
    }
}
