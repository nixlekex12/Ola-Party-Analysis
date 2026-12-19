package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.matchlist.MaskMatchService;
import com.yy.hiyo.matchlist.MatchListService;
import com.yy.hiyo.matchlist.record.MatchRecordService;

/* JADX INFO: loaded from: classes3.dex */
public class a2 implements com.hgrouter.service.e {

    private static class a {
        static final a2 a = null;

        static {
            a = new a2();
        }
    }

    public a2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.matchlistbase.a.class.equals(r2) == false) goto L6;
        return (T) new MaskMatchService();
    L6:
        if (com.yy.hiyo.matchlistbase.record.a.class.equals(r2) == false) goto L9;
        return (T) new MatchRecordService();
    L9:
        if (com.yy.hiyo.matchlistbase.tag.a.class.equals(r2) == false) goto L12;
        return (T) new com.yy.hiyo.matchlist.x();
    L12:
        if (com.yy.hiyo.matchlistbase.b.class.equals(r2) == true) goto L19;
        return null;
    L19:
        return (T) new MatchListService();
    }
}
