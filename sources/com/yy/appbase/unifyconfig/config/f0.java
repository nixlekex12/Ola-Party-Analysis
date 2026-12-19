package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class f0 extends com.yy.appbase.unifyconfig.config.a {
    private boolean a;
    private final CopyOnWriteArrayList<Long> b;
    private final CopyOnWriteArrayList<String> c;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ f0 b;

        a(f0 r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            f0.a(this.b, this.a);
        }
    }

    public f0() {
        this.a = true;
        this.b = new CopyOnWriteArrayList();
        this.c = new CopyOnWriteArrayList();
    }

    static /* synthetic */ void a(f0 r0, String r1) {
        r0.e(r1);
    }

    private void e(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L15;
        return;
    L15:
        JSONObject r5 = com.yy.base.utils.json.a.f(r4);     // Catch: JSONException -> L12
        boolean r2 = true;
        if (r5.optInt("switch", 0) == 1) goto L10;
        r2 = false;
    L10:
        this.a = r2;     // Catch: JSONException -> L12
        JSONObject r6 = r5.optJSONObject("blackList");     // Catch: JSONException -> L12
        g(r6.optJSONArray("uid"));     // Catch: JSONException -> L12
        f(r6.optJSONArray("device"));     // Catch: JSONException -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.c("AudioRecordConfig", "parseConfigAsync", e, new Object[0]);
    }

    private void f(JSONArray r5) {
        this.c.clear();
        if (r5 != null) goto L5;
        return;
    L5:
        int r0 = r5.length();
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L8;
        this.c.add(r5.optString(r1));
        r1 = r1 + 1;
        goto L6
    }

    private void g(JSONArray r6) {
        this.b.clear();
        if (r6 != null) goto L5;
        return;
    L5:
        int r0 = r6.length();
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L8;
        this.b.add(Long.valueOf(r6.optLong(r1)));
        r1 = r1 + 1;
        goto L6
    }

    public boolean b() {
        return this.a;
    }

    public boolean c(long r2) {
        return this.b.contains(Long.valueOf(r2));
    }

    public boolean d(String r2) {
        return this.c.contains(r2);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.AUDIO_RECORD_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r2) {
        com.yy.base.logger.m.o();
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        com.yy.base.taskexecutor.u.q(new a(this, r2));
        return;
    L5:
        e(r2);
    }
}
