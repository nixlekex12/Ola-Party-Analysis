package com.huawei.hms.hatool;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class l0 implements n0 {
    public String a;
    public String b;
    public String c;
    public List<q> d;

    public l0(List<q> r1, String r2, String r3, String r4) {
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r1;
    }

    public final void a() {
        String r0 = u0.a(this.a, this.c, this.b);
        g0.a(b.i(), "backup_event", new String[]{r0});
    }

    @Override // java.lang.Runnable
    public void run() {
        List<q> r0 = this.d;
        if (r0 != null) goto L5;
    L29:
        y.d("hmsSdk", "failed events is empty");
        return;
    L5:
        if (r0.size() == 0) goto L29;
        if (q0.a(b.i(), "cached_v2_1", b.k() * 1048576) == false) goto L11;
        y.e("hmsSdk", "The cacheFile is full,Can not writing data! reqID:" + this.b);
        return;
    L11:
        String r1 = u0.a(this.a, this.c);
        List<q> r2 = w.b(b.i(), "cached_v2_1", r1).get(r1);
        if (r2 != null) goto L14;
    L16:
        JSONArray r3 = new JSONArray();
        Iterator<q> r5 = this.d.iterator();
    L18:
        if (r5.hasNext() == false) goto L23;
        r3.put(r5.next().d());     // Catch: JSONException -> L22
    L22:
        y.e("hmsSdk", "event to json error");
        goto L18
    L23:
        String r4 = r3.toString();
        if (r4.length() <= (b.h() * 1048576)) goto L27;
        y.e("hmsSdk", "this failed data is too long,can not writing it");
        this.d = null;
        return;
    L27:
        y.d("hmsSdk", "data send failed, write to cache file...reqID:" + this.b);
        g0.b(b.i(), "cached_v2_1", r1, r4);
        a();
        return;
    L14:
        if (r2.size() == 0) goto L16;
        this.d.addAll(r2);
        goto L16
    }
}
