package com.yy.hiyo.module.download;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.base.logger.m;
import com.yy.base.utils.c1;
import com.yy.base.utils.network.g;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    private static String a = "hagodownload";
    private static boolean b = true;

    static {
    }

    public static void a(Context r10, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r11, long r12, boolean r14) {
        if (r11 != null) goto L5;
        return;
    L5:
        if (b == true) goto L7;
        return;
    L7:
        HashMap r13 = new HashMap();
        String r1 = "0";
        r13.put("res", "0");
        r13.put("retry", String.valueOf(r11.e("crtimes")));
        r13.put("excex", "0");
        long r2 = System.currentTimeMillis() - r11.g("ctime");
        r13.put("tust", String.valueOf(r2));
        ArrayList r0 = null;
        Object r4 = r11.h().get("errorinfo");
        if ((r4 instanceof ArrayList) == false) goto L11;
        r0 = (ArrayList) r4;
    L11:
        if (r0 != null) goto L13;
    L25:
        r13.put("uid", String.valueOf(r12));
        int r15 = r11.e("dgroup");
        r13.put("dgroup", String.valueOf(r15));
        r13.put("subgroup", r11.d("subgroup"));
        if (r14 == false) goto L28;
        Object r16 = "1";
    L29:
        r13.put("remote", r16);
        r13.put("hynet", String.valueOf(g.G(com.yy.base.g.b)));
        if (r13.containsKey("filesize") == true) goto L36;
        File r3 = com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.e(r11);
        if (r3 == null) goto L36;
        if (r3.exists() == false) goto L36;
        r13.put("filesize", String.valueOf(r3.length()));
    L36:
        String r5 = r11.i(RemoteMessageConst.Notification.URL);
        if (p1.G(r5) == true) goto L39;
    L41:
        String r6 = r11.i("filename");
    L42:
        r13.put("name", r6);
        r13.put("httpcode", String.valueOf(r11.f("httpcode", CrashConfig.DEFAULT_MAX_NO_OF_LINES)));
        r13.put("errno", String.valueOf(r11.f("errno", 31)));
        r13.put("downloadtype", r11.d("download_type"));
        r13.put(RemoteMessageConst.Notification.URL, r11.d("real_host"));
        r13.put("netlib", r11.d("network_type"));
        if (g.N(com.yy.base.g.b) == false) goto L45;
        r1 = "1";
    L45:
        r13.put("netc", r1);
        c(r13);
        boolean r17 = com.yy.base.g.a;
        if (c1.d() == false) goto L59;
        if (r5 != null) goto L49;
    L51:
        String r18 = "hydl_" + DownloadBussinessGroup.a(r15);
        if (com.yy.base.g.f == false) goto L54;
        m.l("DownloadStatsHelper", "error uri = " + r18, new Object[0]);
    L54:
        i.I(r18, r2, String.valueOf(r11.f("errno", 31)));
        return;
    L49:
        if (r5.endsWith(".patch") == false) goto L51;
        i.I("hydl_patch/", r2, String.valueOf(r11.f("errno", 31)));
        return;
    L59:
        return;
    L39:
        if (r5.endsWith(".patch") == false) goto L41;
        r6 = d(r5, r11);
        goto L42
    L28:
        r16 = "0";
        goto L29
    L13:
        if (r0.size() <= 0) goto L25;
        HashMap r7 = (HashMap) r0.get(r0.size() - 1);
        if (r7 == null) goto L17;
        r13.putAll(r7);
    L17:
        StringBuilder r8 = new StringBuilder();
        int r9 = 0;
    L19:
        if (r9 >= (r0.size() - 1)) goto L24;
        HashMap r19 = (HashMap) r0.get(r9);
        if (r19 == null) goto L23;
        r8.append(r19.toString());
    L23:
        r9 = r9 + 1;
        goto L19
    L24:
        r13.put("relativeinfo", r8.toString());
        goto L25
    }

    static void b(Context r11, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r12, long r13, boolean r15) {
        if (r12 != null) goto L5;
        return;
    L5:
        if (b == true) goto L7;
        return;
    L7:
        HashMap r0 = new HashMap(12);
        r0.put("res", "1");
        r0.put("net", String.valueOf(g.G(r11)));
        r0.put("retry", String.valueOf(r12.e("crtimes")));
        r0.put("excex", "0");
        r0.put("tust", String.valueOf((int) (System.currentTimeMillis() - r12.g("ctime"))));
        if (r12.e("crtimes") <= 0) goto L23;
        Object r14 = r12.h().get("errorinfo");
        if ((r14 instanceof ArrayList) == false) goto L23;
        ArrayList r16 = (ArrayList) r14;
        StringBuilder r5 = new StringBuilder();
        int r6 = 0;
    L13:
        if (r6 >= r16.size()) goto L21;
        HashMap r7 = (HashMap) r16.get(r6);
        if (r7 == null) goto L19;
        if (p1.k("1", (String) r7.get("netc")) == false) goto L19;
        r5.append(r7.toString());
    L19:
        r6 = r6 + 1;
        goto L13
    L21:
        if (r5.length() <= 0) goto L23;
        r0.put("relativeinfo", r5.toString());
    L23:
        String r17 = r12.d("netusetime");
        String r8 = r12.d("contentlength");
        long r9 = p1.Q(r17, 0);
        int r10 = r12.e("dgroup");
        r0.put("contentlength", r8);
        r0.put("uid", String.valueOf(r13));
        r0.put("dgroup", String.valueOf(r10));
        if (p1.G(r17) == false) goto L26;
        r0.put("useuptime", r17);
    L26:
        r0.put("subgroup", r12.d("subgroup"));
        if (r15 == false) goto L29;
        Object r18 = "1";
    L30:
        r0.put("remote", r18);
        r0.put("hynet", String.valueOf(g.G(com.yy.base.g.b)));
        File r19 = com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.e(r12);
        if (r19 != null) goto L33;
    L35:
        String r110 = r12.i(RemoteMessageConst.Notification.URL);
        if (p1.G(r110) == true) goto L38;
    L40:
        String r111 = r12.i("filename");
    L41:
        r0.put("name", r111);
        r0.put("downloadtype", r12.d("download_type"));
        r0.put(RemoteMessageConst.Notification.URL, r12.d("real_host"));
        r0.put("netlib", r12.d("network_type"));
        r0.put("netc", "1");
        c(r0);
        boolean r112 = com.yy.base.g.a;
        if (c1.d() == false) goto L55;
        if (r110 != null) goto L45;
    L47:
        String r113 = "hydl_" + DownloadBussinessGroup.a(r10);
        i.I(r113, r9, "0");
        if (com.yy.base.g.f == false) goto L57;
        m.l("DownloadStatsHelper", "sucess uri = " + r113, new Object[0]);
        return;
    L57:
        return;
    L45:
        if (r110.endsWith(".patch") == false) goto L47;
        i.I("hydl_patch/", r9, "0");
        return;
    L55:
        return;
    L38:
        if (r110.endsWith(".patch") == false) goto L40;
        r111 = d(r110, r12);
        goto L41
    L33:
        if (r19.exists() == false) goto L35;
        r0.put("filesize", String.valueOf(r19.length()));
        goto L35
    L29:
        r18 = "0";
        goto L30
    }

    private static void c(Map<String, String> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.isEmpty() == true) goto L20;
        StatisContent r0 = new StatisContent();
        Iterator<Map.Entry<String, String>> r4 = r3.entrySet().iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        Map.Entry<String, String> r1 = r4.next();
        r0.h(r1.getKey(), r1.getValue());
        goto L8
    L10:
        r0.h("act", a);
        i.M(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        m.e("DownloadStatsHelper", th);
        return;
    }

    private static String d(String r1, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2) {
        String r3 = new URI(r1).getPath();     // Catch: URISyntaxException -> L4
    L7:
        if (p1.G(r3) == false) goto L10;
        return r3;
    L10:
        return r2.i("filename");
    L4:
        e = move-exception;
        e.printStackTrace();
        r3 = "";
        goto L7
    }

    public static void e(boolean r0) {
        b = r0;
    }
}
