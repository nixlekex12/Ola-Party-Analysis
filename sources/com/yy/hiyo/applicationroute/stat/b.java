package com.yy.hiyo.applicationroute.stat;

import android.content.Context;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.n0;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.HiidoSDK;
import com.yy.yylite.commonbase.hiido.i;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static boolean a;

    static {
    }

    public static /* synthetic */ void a(boolean r0) {
        e(r0);
    }

    private static boolean b() {
        Context r0 = g.b;
        if (l.F() == false) goto L5;
        int r1 = R.string.default_string_d;
    L6:
        String r2 = r0.getString(r1);
        boolean r3 = p1.n(n0.g(d()), r2);
        a = r3;
        return r3;
    L5:
        r1 = R.string.default_string;
        goto L6
    }

    private static String c() {
        String r0 = com.yy.appbase.account.b.v();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        r0 = SystemUtils.e();
    L5:
        if (r0 != null) goto L9;
        return "";
    L9:
        return r0.toUpperCase(Locale.US);
    }

    private static String d() {
        List<String> r1 = com.yy.hiyo.applicationroute.l.a(new File(g.b.getPackageResourcePath()));     // Catch: IOException -> L12
        if (r1 != null) goto L6;
        return "";
    L6:
        if (r1.size() <= 0) goto L21;
        String r2 = r1.get(0);     // Catch: IOException -> L12
        return r2 + "a1b32qwr";
    L10:
        IOException e = e;
    L14:
        e.printStackTrace();
        return r2;
    L21:
        return "";
    L12:
        e = move-exception;
        r2 = "";
        e = e;
        goto L14
    }

    private static /* synthetic */ void e(boolean r0) {
        h(r0);
    }

    public static void f() {
        g(false);
    }

    public static void g(final boolean r3) {
        u.r(new a(r3), 5000);
    }

    private static void h(boolean r5) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20035569").p("function_id", "app_alive").p("nation", c()).p("sysmem", com.yy.base.utils.memory.b.a() + "").p("phone_type", g.e + "");
        String r1 = "1";
        if (r5 == false) goto L5;
        String r3 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("start_app", r3);
        if (g.t == false) goto L9;
        String r4 = "1";
    L10:
        com.yy.yylite.commonbase.hiido.a r6 = r2.p("foreground", r4).p("abi_ver", com.yy.base.utils.u.e()).p("apk_api_ver", "abi32");
        if (r5 == false) goto L19;
        a = b();
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("pn", g.b.getPackageName());
        if (a == true) goto L16;
        r1 = "0";
    L16:
        r7.p("is_official", r1);
        if (a == true) goto L19;
        i.O(i("599", "resigned"));
    L19:
        i.O(r6);
        return;
    L9:
        r4 = "0";
        goto L10
    L5:
        r3 = "0";
        goto L6
    }

    private static com.yy.yylite.commonbase.hiido.a i(String r3, String r4) {
        return com.yy.yylite.commonbase.hiido.a.o().d("20040169").p("function_id", "app_encrypt").p("pn", g.b.getPackageName()).p("nation", c()).p("err_code", r3).p("err_msg", r4).p("other_hdid", HiidoSDK.o().k(g.b));
    }
}
