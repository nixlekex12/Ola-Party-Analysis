package com.yy.hiyo.url;

import com.yy.appbase.unifyconfig.config.BackupHostConfig;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private static HashMap<String, Boolean> a;

    /* JADX INFO: renamed from: com.yy.hiyo.url.a$a, reason: collision with other inner class name */
    class C2387a implements t1.a {
        C2387a() {
        }

        @Override // com.yy.base.utils.t1.a
        public boolean a(String r1) {
            return a.b(r1);
        }

        @Override // com.yy.base.utils.t1.a
        public String b(String r1, String r2) {
            return a.c(r1, r2);
        }

        @Override // com.yy.base.utils.t1.a
        public String c(String r2) {
            if (p1.E(r2) == false) goto L6;
            return r2;
        L6:
            return a.c(r2, a.g(r2));
        }

        @Override // com.yy.base.utils.t1.a
        public List<String> d() {
            ArrayList r0 = new ArrayList(5);
            r0.add(".ihago.net");
            r0.add(".kaixindou.net");
            r0.add(".moschat.com");
            r0.add(".olaparty.com");
            r0.add(".vparty.net");
            r0.add(".hiido.com");
            r0.add(".bclugu.com");
            List<String> r1 = BackupHostConfig.g();
            if (r1 != null) goto L5;
        L7:
            return r0;
        L5:
            if (r1.size() <= 0) goto L7;
            r0.addAll(r1);
            goto L7
        }

        @Override // com.yy.base.utils.t1.a
        public String e(String r3) {
            String r0 = BackupHostConfig.e(r3);
            if (p1.E(r0) == false) goto L6;
            return r3;
        L6:
            return r0;
        }

        @Override // com.yy.base.utils.t1.a
        public String f(String r4, String r5) {
            if (g.f == false) goto L13;
            String r0 = ".yy";
            if (com.yy.base.utils.g.e() == false) goto L8;
            r0 = ".yy.com";
        L8:
            if (r4.contains(r0) == false) goto L10;
        L11:
            ToastUtils.q(g.b, "包含yy域名" + r5, 1);
            m.d("去YY化", "replaceUrl url: %s, hostUrl: %s", new Object[]{r4, r5});
            goto L13
        L10:
            if (r5.contains(r0) == true) goto L11;
        L13:
            return a.e(r4, r5);
        }

        @Override // com.yy.base.utils.t1.a
        public String g(String r1) {
            return a.f(r1);
        }

        @Override // com.yy.base.utils.t1.a
        public boolean isOurHost(String r1) {
            return a.a(r1);
        }

        @Override // com.yy.base.utils.t1.a
        public String replaceUrl(String r1) {
            return a.d(r1);
        }
    }

    static {
        a = new HashMap();
    }

    static /* synthetic */ boolean a(String r0) {
        return j(r0);
    }

    static /* synthetic */ boolean b(String r0) {
        return i(r0);
    }

    static /* synthetic */ String c(String r0, String r1) {
        return l(r0, r1);
    }

    static /* synthetic */ String d(String r0) {
        return m(r0);
    }

    static /* synthetic */ String e(String r0, String r1) {
        return n(r0, r1);
    }

    static /* synthetic */ String f(String r0) {
        return k(r0);
    }

    public static String g(String r1) {
        return new URL(r1).getHost();
    L4:
        return "";
    }

    public static void h() {
        t1.r(new C2387a());
    }

    private static boolean i(String r1) {
        if (p1.E(r1) == false) goto L7;
        return false;
    L7:
        return j(g(r1));
    }

    private static boolean j(String r5) {
        if (p1.E(r5) == false) goto L6;
        return false;
    L6:
        if (r5.endsWith(".ihago.net") == false) goto L8;
    L41:
        return true;
    L8:
        if (r5.endsWith(".moschat.com") == true) goto L41;
        if (r5.endsWith(".ihago.cn") == true) goto L41;
        if (r5.endsWith(".kaixindou.net") == true) goto L41;
        if (r5.endsWith(".kaixindou.fun") == true) goto L41;
        if (r5.endsWith(".iyoco.net") == true) goto L41;
        if (r5.endsWith(".olaparty.com") == true) goto L41;
        if (r5.endsWith(".vparty.net") == true) goto L41;
        if (r5.endsWith("isoda-inforeceiver.duowan.com") == true) goto L41;
        if (r5.endsWith(".hiido.com") == true) goto L41;
        if (r5.endsWith(".bclugu.com") == true) goto L41;
        List<String> r0 = BackupHostConfig.g();
        if (r0 != null) goto L31;
    L40:
        return false;
    L31:
        if (r0.size() <= 0) goto L40;
        Iterator<String> r1 = r0.iterator();
    L34:
        if (r1.hasNext() == false) goto L40;
        String r3 = r1.next();
        if (r5.endsWith(r3) == false) goto L34;
        if (p1.G(r3) == false) goto L34;
        return true;
    }

    private static String k(String r2) {
        if (p1.E(r2) == false) goto L5;
        return r2;
    L5:
        String r0 = BackupHostConfig.c(r2);
        if (p1.E(r0) == false) goto L9;
        r0 = BackupHostConfig.d(r2);
    L9:
        if (p1.G(r0) == false) goto L11;
        return r0;
    L11:
        return r2;
    }

    private static String l(String r1, String r2) {
        if (BackupHostConfig.j == false) goto L7;
        return t1.n(r1);
    L7:
        if (BackupHostConfig.i == false) goto L13;
        if (j(r2) == false) goto L13;
        return t1.n(r1);
    L13:
        return BackupHostConfig.k(r1, r2);
    }

    private static String m(String r1) {
        if (p1.E(r1) == false) goto L6;
        return r1;
    L6:
        return n(r1, g(r1));
    }

    private static String n(String r2, String r3) {
        if (p1.E(r2) == false) goto L5;
        return r2;
    L5:
        String r0 = BackupHostConfig.c(r3);
        if (p1.E(r0) == false) goto L10;
        return BackupHostConfig.f(r2, r3);
    L10:
        if (p1.G(r0) == true) goto L12;
        return r2;
    L12:
        return r2.replaceFirst(r3, r0);
    }
}
