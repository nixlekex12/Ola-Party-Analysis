package com.yy.appbase.user;

import com.yy.appbase.data.p;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.i;
import com.yy.appbase.service.g0;
import com.yy.base.utils.p1;
import com.yy.socialplatformbase.data.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    class a implements i {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ com.yy.appbase.user.a b;

        a(ArrayList r1, com.yy.appbase.user.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.i
        public void b(HashMap<String, UserInfoKS> r2) {
            ArrayList<p> r3 = b.a(this.a, r2);
            com.yy.appbase.user.a r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(r3);
            return;
        }

        @Override // com.yy.appbase.service.callback.i
        public void c(String r2, Exception r3) {
            com.yy.appbase.user.a r0 = this.b;
            if (r0 == null) goto L6;
            r0.c(r2, r3);
            return;
        }
    }

    static /* synthetic */ ArrayList a(ArrayList r0, HashMap r1) {
        return b(r0, r1);
    }

    private static ArrayList<p> b(ArrayList<f> r4, HashMap<String, UserInfoKS> r5) {
        if (r4 != null) goto L5;
    L18:
        return null;
    L5:
        if (r4.size() <= 0) goto L18;
        ArrayList<p> r1 = new ArrayList(r4.size());
        Iterator<f> r6 = r4.iterator();
    L9:
        if (r6.hasNext() == false) goto L17;
        f r2 = r6.next();
        if (r2 == null) goto L9;
        p r3 = new p();
        r3.a = r2;
        if (r5 == null) goto L15;
        r3.b = r5.get(r2.c());
    L16:
        r1.add(r3);
        goto L9
    L15:
        r3.b = null;
        goto L16
    L17:
        return r1;
    }

    public static void c(g0 r4, ArrayList<f> r5, com.yy.appbase.user.a r6) {
        if (r4 == null) goto L17;
        if (r5 == null) goto L17;
        if (r5.size() <= 0) goto L17;
        ArrayList<String> r0 = new ArrayList();
        Iterator<f> r1 = r5.iterator();
    L9:
        if (r1.hasNext() == false) goto L15;
        f r2 = r1.next();
        if (r2 == null) goto L9;
        if (p1.G(r2.c()) == false) goto L9;
        r0.add(r2.c());
        goto L9
    L15:
        r4.AF(r0, new a(r5, r6));
        return;
    L17:
        if (r6 == null) goto L27;
        r6.c("11113", new RuntimeException());
        return;
    }
}
