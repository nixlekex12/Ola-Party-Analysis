package com.yy.sdk.crashreport;

import android.content.Context;
import android.content.SharedPreferences;
import com.yy.sdk.crashreport.ReportInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class g<T extends ReportInfo> {
    private final SharedPreferences a;

    public g(Context r2, String r3) {
        this.a = r2.getSharedPreferences(r3, 0);
    }

    public String a(T r8) {
        if (r8 != null) goto L5;
        return "anr info is null";
    L5:
        f.d("ReportDB", "add info: " + r8.crashId + "fileList:" + r8.fileList);
        List<T> r0 = d();     // Catch: IOException -> L13
        int r2 = r0.size();     // Catch: IOException -> L13
        SharedPreferences.Editor r3 = this.a.edit();     // Catch: IOException -> L13
        int r4 = 0;
    L8:
        if (r4 > (r2 - 30)) goto L10;
        T r5 = r0.get(r4);     // Catch: IOException -> L13
        r5.clearFiles(r5.fileList);     // Catch: IOException -> L13
        r3.remove(r5.crashId);     // Catch: IOException -> L13
        r4 = r4 + 1;     // Catch: IOException -> L13
        goto L8
    L10:
        r3.putString(r8.crashId, r8.serialize()).commit();     // Catch: IOException -> L13
        return null;
    L13:
        e = move-exception;
        String r1 = i.E(e);
        f.c("ReportDB", r1, e);
        return r1;
    }

    public void b() {
        this.a.edit().clear().commit();
    }

    public void c(String r3) {
        f.d("ReportDB", "delete info: " + r3);
        if (this.a.contains(r3) == false) goto L6;
        this.a.edit().remove(r3).commit();
        return;
    }

    public List<T> d() {
        ArrayList r0 = new ArrayList();
        Map<String, ?> r1 = this.a.getAll();
        if (r1 != null) goto L5;
    L16:
        return r0;
    L5:
        if (r1.isEmpty() == true) goto L16;
        Iterator<Map.Entry<String, ?>> r2 = r1.entrySet().iterator();
    L9:
        if (r2.hasNext() == false) goto L15;
        Map.Entry<String, ?> r3 = r2.next();
        r0.add((ReportInfo) ReportInfo.deserialize((String) r3.getValue()));     // Catch: Exception -> L13
        f.d("ReportDB", String.format("read info:%s", new Object[]{r3.getKey()}));     // Catch: Exception -> L13
    L13:
        e = move-exception;
        c(r3.getKey());
        f.b("ReportDB", String.format("read info error:[%s] %s", new Object[]{r3.getKey(), i.E(e)}));
        goto L9
    L15:
        f.d("ReportDB", "get all size: " + r0.size());
        goto L16
    }
}
