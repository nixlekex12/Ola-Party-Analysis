package com.yy.hiidostatis.message.module.sessionreport;

import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiidostatis.message.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class c implements i.c {
    private volatile Map<String, Map<String, b>> a;
    private volatile Map<String, Map<String, String>> b;

    public c() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override // com.yy.hiidostatis.message.i.c
    public List<StatisContent> a(String r12, String r13) {
        Map<String, Map<String, b>> r0 = this.a;
        Map<String, Map<String, String>> r1 = this.b;
        this.a = new HashMap();
        this.b = new HashMap();
        ArrayList r2 = new ArrayList();
        Iterator<Map.Entry<String, Map<String, b>>> r3 = r0.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L36;
        Map.Entry<String, Map<String, b>> r4 = r3.next();
        StatisContent r5 = new StatisContent(r12);     // Catch: Exception -> L34
        r5.h("eventid", r13);     // Catch: Exception -> L34
        if (r4.getKey().isEmpty() == true) goto L17;
        String[] r6 = r4.getKey().split(",");     // Catch: Exception -> L34
        int r7 = 0;
    L10:
        if (r7 >= r6.length) goto L17;
        String[] r8 = r6[r7].split(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Exception -> L34
        r5.h(r8[0], r8[1]);     // Catch: Exception -> L14
    L16:
        r7 = r7 + 1;     // Catch: Exception -> L34
    L14:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L34
    L17:
        Map<String, String> r9 = r1.get(r4.getKey());     // Catch: Exception -> L34
        if (r9 != null) goto L20;
    L25:
        Iterator<Map.Entry<String, b>> r10 = r4.getValue().entrySet().iterator();     // Catch: Exception -> L34
    L27:
        if (r10.hasNext() == false) goto L32;
        Map.Entry<String, b> r11 = r10.next();     // Catch: Exception -> L34
        if ((r11.getValue().b instanceof Long) == true) goto L30;
        r5.e(r11.getKey(), r11.getValue().b.doubleValue());     // Catch: Exception -> L34
        goto L27
    L30:
        r5.g(r11.getKey(), r11.getValue().b.longValue());     // Catch: Exception -> L34
        goto L27
    L32:
        r2.add(r5);     // Catch: Exception -> L34
        goto L4
    L20:
        if (r9.isEmpty() == true) goto L25;
        Iterator<Map.Entry<String, String>> r14 = r9.entrySet().iterator();     // Catch: Exception -> L34
    L23:
        if (r14.hasNext() == false) goto L25;
        Map.Entry<String, String> r15 = r14.next();     // Catch: Exception -> L34
        r5.h(r15.getKey(), r15.getValue());     // Catch: Exception -> L34
    L34:
        e = move-exception;
        e.printStackTrace();
        goto L4
    L36:
        return r2;
    }

    public b b(String r2, String r3) {
        Map<String, b> r4 = this.a.get(r2);
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.get(r3);
    }

    public void c(String r3, String r4, b r5, Map<String, String> r6) {
        Map<String, b> r0 = this.a.get(r3);
        if (r0 != null) goto L5;
        r0 = new HashMap();
        this.a.put(r3, r0);
    L5:
        r0.put(r4, r5);
        if (r6 != null) goto L8;
        return;
    L8:
        if (r6.isEmpty() == true) goto L12;
        this.b.put(r3, r6);
        return;
    }
}
