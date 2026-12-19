package com.yy.hiyo.user.profile.bbs;

import com.yy.framework.core.m;
import java.util.LinkedHashMap;
import java.util.Map;
import net.ihago.bbs.srv.mgr.GetUserPostInfoRes;

/* JADX INFO: loaded from: classes9.dex */
public class b extends com.yy.framework.core.k implements c {
    private Map<Long, GetUserPostInfoRes> a;

    public b(m r4) {
        super(r4);
        this.a = new LinkedHashMap(16, 0.75f, true);
    }

    @Override // com.yy.hiyo.user.profile.bbs.c
    public void Hs(Long r3, a r4) {
        if (Vn(r3.longValue()) == false) goto L6;
        r4.a(this.a.get(r3));
        return;
    }

    @Override // com.yy.hiyo.user.profile.bbs.c
    public boolean No(long r5) {
        GetUserPostInfoRes r1 = this.a.get(Long.valueOf(r5));     // Catch: Exception -> L10
        if (r1 == null) goto L12;
        if (r1.extra_user_data.music_count.longValue() <= 0) goto L12;
        return true;
    L12:
        return false;
    L10:
        e = move-exception;
        com.yy.base.logger.m.d("BBsPostDbService", "isMusicPerson uid: " + r5 + ", error: " + e.toString(), new Object[0]);
        goto L12
    }

    @Override // com.yy.hiyo.user.profile.bbs.c
    public boolean Vn(long r5) {
        GetUserPostInfoRes r1 = this.a.get(Long.valueOf(r5));     // Catch: Exception -> L9
        if (r1 == null) goto L14;
        if (r1.posts.isEmpty() == true) goto L15;
        return true;
    L15:
        return false;
    L14:
        return false;
    L9:
        e = move-exception;
        com.yy.base.logger.m.d("BBsPostDbService", "containsPost uid: " + r5 + ", error: " + e.toString(), new Object[0]);
        return false;
    }

    @Override // com.yy.hiyo.user.profile.bbs.c
    public void eJ(GetUserPostInfoRes r2, Long r3) {
        this.a.put(r3, r2);
        if (this.a.size() < 9) goto L8;
        Long r4 = this.a.keySet().iterator().next();
        if (r4 == null) goto L9;
        this.a.remove(r4);
        return;
    L9:
        return;
    }
}
