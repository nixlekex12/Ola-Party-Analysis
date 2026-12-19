package com.yy.hiidostatis.config;

import android.content.Context;
import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.hiidostatis.inner.util.l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private static a b;
    private static boolean c;
    private volatile Map<String, Integer> a;

    /* JADX INFO: renamed from: com.yy.hiidostatis.config.a$a, reason: collision with other inner class name */
    static class RunnableC1011a implements Runnable {
        final /* synthetic */ String[] a;
        final /* synthetic */ Context b;

        RunnableC1011a(String[] r1, Context r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap r0 = new HashMap();
            String[] r1 = this.a;
            int r2 = r1.length;
            int r3 = 0;
        L3:
            if (r3 >= r2) goto L20;
            JSONObject r5 = new JSONObject(r1[r3]);     // Catch: Exception -> L16
            Iterator<String> r4 = r5.keys();     // Catch: Exception -> L16
        L7:
            if (r4.hasNext() == false) goto L18;
            String r6 = r4.next();     // Catch: Exception -> L16
            if (r6.startsWith("hiido_") == false) goto L7;
            String r7 = a.b(r5.getJSONObject(r6));     // Catch: Exception -> L16
            if (r7 == null) goto L7;
            if (r7.isEmpty() == true) goto L7;
            r0.put(r6, r7);     // Catch: Exception -> L16
        L18:
            r3 = r3 + 1;
        L16:
            e = move-exception;
            e.printStackTrace();
            goto L18
        L20:
            if (r0.isEmpty() == true) goto L36;
            a.a(this.b, r0);
            return;
        }
    }

    static {
        b = new a();
        c = false;
    }

    private a() {
        this.a = new HashMap();
    }

    static /* synthetic */ void a(Context r0, Map r1) {
        g(r0, r1);
    }

    static /* synthetic */ String b(JSONObject r0) {
        return e(r0);
    }

    public static void c(Context r1) {
        b.d(r1);
    }

    private synchronized void d(Context r8) {
        monitor-enter(this);
        if (c == false) goto L27;
        monitor-exit(this);
        return;
    L27:
        String r9 = r8.getSharedPreferences("ab_test_config", 4).getString("ab_test_config", null);     // Catch: Throwable -> L24
        if (r9 == null) goto L17;
        String[] r10 = r9.split(";");     // Catch: Throwable -> L24
        int r1 = r10.length;     // Catch: Throwable -> L24
        int r3 = 0;
    L10:
        if (r3 >= r1) goto L17;
        String[] r4 = r10[r3].split(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Throwable -> L23
        if (r4.length != 2) goto L16;
        int r5 = Integer.parseInt(r4[1]);     // Catch: Throwable -> L23
        this.a.put(r4[0], Integer.valueOf(r5));     // Catch: Throwable -> L23
    L16:
        r3 = r3 + 1;
    L17:
        c = true;     // Catch: Throwable -> L24
    L18:
        monitor-exit(this);
        return;
    L20:
        th = move-exception;
        throw th;
    }

    private static String e(JSONObject r2) {
        if (r2 == null) goto L12;
        JSONObject r3 = r2.getJSONObject("val");     // Catch: Throwable -> L9
        if (r3 == null) goto L13;
        return r3.getString("action");
    L13:
        return null;
    L14:
        return null;
    L12:
        return null;
    }

    public static void f(Context r2, String[] r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length == 0) goto L9;
        l.d().a(new RunnableC1011a(r3, r2));
        return;
    }

    private static void g(Context r5, Map<String, String> r6) {
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.isEmpty() == true) goto L23;
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L14
        Iterator<Map.Entry<String, String>> r7 = r6.entrySet().iterator();     // Catch: Throwable -> L14
    L8:
        if (r7.hasNext() == false) goto L12;
        Map.Entry<String, String> r2 = r7.next();     // Catch: Throwable -> L14
        if (r2.getKey().startsWith("hiido_") == false) goto L8;
        String[] r3 = r2.getKey().split("_");     // Catch: Throwable -> L14
        r1.append(r3[r3.length - 1]);     // Catch: Throwable -> L14
        r1.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Throwable -> L14
        r1.append(r2.getValue());     // Catch: Throwable -> L14
        r1.append(";");     // Catch: Throwable -> L14
        goto L8
    L12:
        r1.setLength(r1.length() - 1);     // Catch: Throwable -> L14
        r5.getSharedPreferences("ab_test_config", 4).edit().putString("ab_test_config", r1.toString()).apply();     // Catch: Throwable -> L14
        return;
    L24:
        return;
    }
}
