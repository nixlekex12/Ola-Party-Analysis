package com.yy.hiidostatis.defs.controller;

import android.content.Context;
import com.yy.hiidostatis.inner.util.n;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class l {
    private static boolean b;
    private com.yy.hiidostatis.defs.interf.b a;

    class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ l b;

        a(l r1, Context r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r6 = l.a(this.b).b(this.a, true);     // Catch: Throwable -> L26
            if (r6 != null) goto L7;
            return;
        L7:
            String r8 = "";
            if (r6.has("isUpdate") == false) goto L10;
            String r2 = r6.getString("isUpdate");     // Catch: Throwable -> L26
        L12:
            if ("1".equals(r2) == true) goto L14;
            return;
        L14:
            if (r6.has("ver") == false) goto L16;
            String r1 = r6.getString("ver");     // Catch: Throwable -> L26
        L18:
            if (r6.has("changeLog") == false) goto L21;
            r8 = r6.getString("changeLog");     // Catch: Throwable -> L26
        L21:
            if (n.c(r1) == false) goto L23;
            return;
        L23:
            if (n.c(r8) == true) goto L33;
            com.yy.hiidostatis.inner.util.log.c.m(l.class, "统计SDK有新版本啦，欢迎使用新版本：V%s 。\n更新日志：\n%s", new Object[]{r1, r8});     // Catch: Throwable -> L26
            return;
        L33:
            return;
        L16:
            r1 = "";
            goto L18
        L10:
            r2 = "";
        L26:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(l.class, "get startSdkVerCheck exception: %s", new Object[]{th});
        }
    }

    static {
    }

    public l(com.yy.hiidostatis.defs.interf.b r1) {
        this.a = r1;
    }

    static /* synthetic */ com.yy.hiidostatis.defs.interf.b a(l r0) {
        return r0.a;
    }

    public void b(Context r2) {
        if (b == false) goto L5;
        return;
    L5:
        if (com.yy.hiidostatis.inner.util.log.c.p() == false) goto L7;
        a r0 = new a(this, r2);
        com.yy.hiidostatis.inner.util.l.d().a(r0);
    L7:
        b = true;
    }
}
