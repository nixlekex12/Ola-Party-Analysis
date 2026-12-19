package com.applovin.impl.sdk.network;

import android.text.TextUtils;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.t;
import com.applovin.impl.xl;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c extends xl {
    private final b h;
    private final t i;
    private AtomicBoolean j;
    private boolean k;

    c(b r2, k r3) {
        super("PersistentPostbackQueueSaveTask", r3);
        this.j = new AtomicBoolean();
        this.k = false;
        this.h = r2;
        this.i = r3.L();
    }

    private void a(List r9) {
        if (this.k == false) goto L8;
        if (r9.isEmpty() == false) goto L8;
        return;
    L8:
        if (this.j.compareAndSet(false, true) == true) goto L10;
        return;
    L10:
        JSONArray r0 = new JSONArray();
        Iterator r10 = r9.iterator();
    L12:
        if (r10.hasNext() == false) goto L32;
        d r3 = (d) r10.next();
        r0.put(r3.q());     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        t.c("PersistentPostbackQueueSaveTask", "Unable to serialize postback to JSON: " + r3, th);
        this.a.B().a("PersistentPostbackQueueSaveTask", "serializePostback", th);
        goto L12
    L32:
        JSONObject r11 = new JSONObject();     // Catch: Throwable -> L27
        r11.put("pb", r0);     // Catch: Throwable -> L27
        ByteArrayInputStream r4 = new ByteArrayInputStream(r11.toString().getBytes("UTF-8"));     // Catch: Throwable -> L27
        p r12 = this.a.D();     // Catch: Throwable -> L27
        if (r12.a(r4, r12.a("persistent_postback_cache.json", k.k()), true) == false) goto L24;
        if (t.a() == false) goto L31;
        this.i.a("PersistentPostbackQueueSaveTask", "Exported postback queue to disk.");     // Catch: Throwable -> L27
    L31:
    L29:
        this.j.set(false);
        return;
    L24:
        if (t.a() == false) goto L31;
        this.i.b("PersistentPostbackQueueSaveTask", "Unable to export postback queue to disk.");     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        t.c("PersistentPostbackQueueSaveTask", "Unable to export postbacks to disk: " + r0, th);
        this.a.B().a("PersistentPostbackQueueSaveTask", "serializePostbackQueue", th);
        goto L29
    }

    public List a(int r14) {
        ArrayList r1 = new ArrayList();
        p r2 = this.a.D();
        if (r2.b("persistent_postback_cache.json", k.k()) == true) goto L6;
        t.h("PersistentPostbackQueueSaveTask", "Postbacks queue file does not exist.");
        return r1;
    L6:
        File r3 = r2.a("persistent_postback_cache.json", k.k());
        String r4 = r2.e(r3);
        if (TextUtils.isEmpty(r4) == false) goto L10;
        t.h("PersistentPostbackQueueSaveTask", "Postbacks queue file has no content.");
        return r1;
    L10:
        boolean r6 = false;
        JSONArray r5 = new JSONObject(r4).getJSONArray("pb");     // Catch: Throwable -> L31
        if (t.a() == false) goto L14;
        this.i.a("PersistentPostbackQueueSaveTask", "Deserializing " + r5.length() + " postback(s)...");     // Catch: Throwable -> L31
    L14:
        r1.ensureCapacity(Math.max(1, r5.length()));     // Catch: Throwable -> L31
        Integer r8 = (Integer) this.a.a(oj.V2);     // Catch: Throwable -> L31
        int r9 = 0;
    L16:
        if (r9 >= r5.length()) goto L28;
        if (r1.size() >= r14) goto L28;
        d r11 = new d(r5.getJSONObject(r9), this.a);     // Catch: Throwable -> L24
        if (r11.c() >= r8.intValue()) goto L22;
        r1.add(r11);     // Catch: Throwable -> L24
    L26:
        r9 = r9 + 1;     // Catch: Throwable -> L31
        goto L16
    L22:
        t.h("PersistentPostbackQueueSaveTask", "Skipping deserialization because maximum attempt count exceeded for postback: " + r11);     // Catch: Throwable -> L24
        goto L26
    L24:
        th = move-exception;
        t.c("PersistentPostbackQueueSaveTask", "Unable to deserialize postback from json", th);     // Catch: Throwable -> L31
        this.a.B().a("PersistentPostbackQueueSaveTask", "deserializePostback", th);     // Catch: Throwable -> L31
    L28:
        if (t.a() == false) goto L37;
        this.i.a("PersistentPostbackQueueSaveTask", "Successfully loaded postback queue with " + r1.size() + " postback(s).");     // Catch: Throwable -> L31
    L37:
        this.k = r1.isEmpty();
        return r1;
    L31:
        th = move-exception;
        t.c("PersistentPostbackQueueSaveTask", "Failed to load postback queue", th);     // Catch: Throwable -> L41
        this.a.B().a("PersistentPostbackQueueSaveTask", "deserializePostbackQueue", th);     // Catch: Throwable -> L39
        if (((Boolean) this.a.a(oj.h1)).booleanValue() == false) goto L37;
        r2.a(r3, "removeAfterDeserializationFail");
    L39:
        th = th;
        r6 = true;
    L42:
        if (r6 == true) goto L44;
    L46:
        throw th;
    L44:
        if (((Boolean) this.a.a(oj.h1)).booleanValue() == false) goto L46;
        r2.a(r3, "removeAfterDeserializationFail");
    L41:
        th = th;
        goto L42
    }

    @Override // java.lang.Runnable
    public void run() {
        a(this.h.d());
    }
}
