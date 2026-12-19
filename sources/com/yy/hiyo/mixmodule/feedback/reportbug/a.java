package com.yy.hiyo.mixmodule.feedback.reportbug;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.e;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.VersionUtils;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private static volatile String r;
    private static volatile String s;
    private b a;
    private Map<Object, Object> b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private Map<String, String> g;
    private Map<String, String> h;
    private Map<String, String> i;
    private Map<String, String> j;
    private Map<String, String> k;
    private Map<String, String>[] l;
    private Map<String, String> m;
    private Map<String, String> n;
    private Map<String, String> o;
    private Map<String, String> p;
    private Map<String, String> q;

    public a(b r2) {
        this.b = new HashMap();
        this.c = "fbyy";
        this.d = "zaq1XSW@";
        this.e = "“14737“";
        this.f = "3";
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new HashMap();
        this.j = new HashMap();
        this.k = new HashMap();
        this.l = new Map[1];
        this.m = new HashMap();
        this.n = new HashMap();
        this.o = new HashMap();
        this.p = new HashMap();
        this.q = new HashMap();
        this.a = r2;
    }

    private String a() {
        if (TextUtils.isEmpty(this.a.g) == false) goto L7;
        return "";
    L7:
        return "\n 客户端日志: " + this.a.g;
    }

    private String c(byte[] r3) throws UnsupportedEncodingException {
        return new String(Base64.encode(r3, 0), "UTF-8").replace('\n', ' ').trim();
    }

    private static String f(String r2) {
        if (r != null) goto L5;
        r = Build.MODEL + "(" + Build.SERIAL + "/) " + Build.VERSION.RELEASE + " " + j(r2) + "\n";
        return r;
    L5:
        return r;
    }

    private String g() {
        return VersionUtils.f();
    }

    private String h() {
        this.b.put("project", this.g);
        this.b.put("issuetype", this.h);
        this.b.put(RemoteMessageConst.Notification.PRIORITY, this.i);
        this.b.put("description", f(g.b.getPackageName()) + "\n问题详情：\n" + this.a.b.replace("\"", " ").replace("'", " ") + "\n用户id：" + com.yy.appbase.account.b.n() + a());
        this.b.put("reporter", this.j);
        this.b.put("assignee", this.k);
        this.b.put("components", this.l);
        this.b.put("customfield_10100", g());
        this.b.put("customfield_11101", this.m);
        this.b.put("customfield_10103", this.n);
        this.b.put("customfield_10803", this.q);
        this.b.put("customfield_10104", Build.MANUFACTURER + " " + Build.MODEL);
        this.b.put("customfield_10107", "Android " + Build.VERSION.RELEASE);
        HashMap r0 = new HashMap();
        r0.put("fields", this.b);
        m.l("BugJson", "[getJsonMap] objMap = %s", new Object[]{new e().u(r0)});
        return new e().u(r0);
    }

    private String i() {
        return VersionUtils.g();
    }

    private static String j(String r3) {
        if (s != null) goto L5;
        PackageManager r0 = g.b.getPackageManager();
        PackageInfo r4 = r0.getPackageInfo(r3, 16384);     // Catch: PackageManager.NameNotFoundException -> L10
        s = r4.applicationInfo.loadLabel(r0).toString() + " Version:" + r4.versionName + " ,buildno:" + r4.versionCode;
        m.o();
        return s;
    L11:
        return "find no application:" + r3;
    L5:
        return s;
    }

    private void k() {
        this.g.put("id", "“14737“");
        this.h.put("id", "1");
        this.i.put("id", "3");
        this.j.put("name", "fbyy");
        this.k.put("name", "huangqinquan");
        this.l[0] = new HashMap();
        this.l[0].put("name", "产品体验");
        this.m.put("name", i());
        this.n.put("name", i());
        this.o.put("value", "功能缺陷");
        this.p.put("value", "待验证");
        this.q.put("value", "开发");
        this.b.put("summary", this.a.a);
    }

    public void b(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        this.k.put("name", r3);
    }

    public String d() {
        k();
        return h();
    }

    public String e() {
        return "Basic " + c("fbyy:zaq1XSW@".getBytes());
    L4:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public void l(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        this.l[0].put("name", r3);
    }
}
