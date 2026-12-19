package com.yy.hiyo.module.yyuri;

import android.net.Uri;

/* JADX INFO: loaded from: classes8.dex */
public class a implements com.yy.appbase.service.i0 {

    /* JADX INFO: renamed from: com.yy.hiyo.module.yyuri.a$a, reason: collision with other inner class name */
    private static final class C2172a {
        private static final a a = null;

        static {
            a = new a();
        }

        static /* synthetic */ a a() {
            return a;
        }
    }

    public a() {
    }

    public static a b() {
        return C2172a.a();
    }

    @Override // com.yy.appbase.service.i0
    public int FI(Uri r2) {
        return Wb(r2, null);
    }

    @Override // com.yy.appbase.service.i0
    public int Wb(Uri r5, Object r6) {
        Object r7 = com.yy.framework.core.v.r().m(com.yy.hiyo.main.msg.a.Q, new Object[]{r5, r6});
        if ((r7 instanceof Integer) == true) goto L5;
        return -1;
    L5:
        return ((Integer) r7).intValue();
    }

    @Override // com.yy.appbase.service.i0
    public int bC(Uri r3) {
        Object r4 = com.yy.framework.core.v.r().m(com.yy.hiyo.main.msg.a.R, r3);
        if ((r4 instanceof Integer) == true) goto L5;
        return -1;
    L5:
        return ((Integer) r4).intValue();
    }

    @Override // com.yy.appbase.service.i0
    public int nO(String r2) {
        return oe(r2, null);
    }

    @Override // com.yy.appbase.service.i0
    public int oe(String r5, Object r6) {
        Object r7 = com.yy.framework.core.v.r().m(com.yy.hiyo.main.msg.a.S, new Object[]{r5, r6});
        if ((r7 instanceof Integer) == true) goto L5;
        return -1;
    L5:
        return ((Integer) r7).intValue();
    }

    @Override // com.yy.appbase.service.i0
    public int py(String r3) {
        Object r4 = com.yy.framework.core.v.r().m(com.yy.hiyo.main.msg.a.R, r3);
        if ((r4 instanceof Integer) == true) goto L5;
        return -1;
    L5:
        return ((Integer) r4).intValue();
    }
}
