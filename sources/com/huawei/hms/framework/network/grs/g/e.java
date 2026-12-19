package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.framework.common.hianalytics.LinkedHashMapPack;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    static class a implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ ArrayList b;
        final /* synthetic */ JSONArray c;

        a(long r1, ArrayList r3, JSONArray r4) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.huawei.hms.framework.network.grs.g.k.a r0 = new com.huawei.hms.framework.network.grs.g.k.a();
            r0.put("total_time", this.a);
            Iterator r1 = this.b.iterator();
        L4:
            if (r1.hasNext() == false) goto L10;
            d r2 = (d) r1.next();
            if (r2.o() == true) goto L9;
            if (r2.m() == false) goto L4;
        L9:
            r0.put(e.a(r2));
            r1.remove();
            boolean r3 = true;
        L11:
            if (r3 == true) goto L16;
            if (this.b.size() <= 0) goto L16;
            ArrayList r4 = this.b;
            d r5 = (d) r4.get(r4.size() - 1);
            r0.put(e.a(r5));
            this.b.remove(r5);
        L16:
            if (this.b.size() <= 0) goto L22;
            Iterator r6 = this.b.iterator();
        L19:
            if (r6.hasNext() == false) goto L22;
            this.c.put(new JSONObject(e.a((d) r6.next())));
        L22:
            if (this.c.length() <= 0) goto L24;
            r0.put("failed_info", this.c.toString());
        L24:
            Logger.d("HaReportHelper", "grssdk report data to aiops is: %s", new Object[]{new JSONObject(r0.get())});
            HianalyticsHelper.getInstance().onEvent(r0.get(), "grs_request");
            return;
        L10:
            r3 = false;
            goto L11
        }
    }

    static /* synthetic */ LinkedHashMap a(d r0) {
        return b(r0);
    }

    public static void a(ArrayList<d> r1, long r2, JSONArray r4, Context r5) {
        if (r5 == null) goto L10;
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.size() > 0) goto L7;
        return;
    L7:
        if (HianalyticsHelper.getInstance().isEnableReportNoSeed(r5) == false) goto L13;
        HianalyticsHelper.getInstance().getReportExecutor().submit(new a(r2, r1, r4));
        return;
    L13:
        return;
    }

    private static LinkedHashMap<String, String> b(d r6) {
        LinkedHashMapPack r0 = new LinkedHashMapPack();
        Exception r1 = r6.d();
        if (r1 == null) goto L5;
        r0.put("error_code", ExceptionCode.getErrorCodeFromException(r1));
        r0.put(CrashHianalyticsData.EXCEPTION_NAME, r1.getClass().getSimpleName());
        r0.put(CrashHianalyticsData.MESSAGE, StringUtils.anonymizeMessage(r1.getMessage()));
    L13:
        r0.put("domain", new URL(r6.l()).getHost());     // Catch: MalformedURLException -> L9
    L11:
        r0.put("req_start_time", r6.h());
        r0.put("req_end_time", r6.g());
        r0.put("req_total_time", r6.i());
        return r0.getAll();
    L9:
        e = move-exception;
        Logger.w("HaReportHelper", "report host MalformedURLException", e);
        goto L11
    L5:
        r0.put("error_code", r6.b());
        r0.put(CrashHianalyticsData.EXCEPTION_NAME, r6.c());
        goto L13
    }
}
