package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ee implements aa<JSONObject> {

    @NotNull
    public final he a;

    @NotNull
    public final Set<InMobiUnifiedIdInterface> b;

    public ee(@NotNull he r2, @NotNull Set<InMobiUnifiedIdInterface> r3) {
        Intrinsics.checkNotNullParameter(r2, "networkRequest");
        Intrinsics.checkNotNullParameter(r3, "inMobiUnifiedIdInterfaceSet");
        this.a = r2;
        this.b = r3;
    }

    @Override // com.inmobi.media.aa
    public void a() {
    }

    @Override // com.inmobi.media.aa
    public void a(@Nullable ca r6) {
        monitor-enter(de.class);
        if (r6 != null) goto L38;
        g4 r3 = null;
    L8:
        Intrinsics.o("ErrorCode = ", r3);     // Catch: Throwable -> L33
        if (r6 != null) goto L11;
        g4 r4 = null;
    L12:
        Intrinsics.o("ErrorMessage = ", r4);     // Catch: Throwable -> L33
        LinkedHashMap r1 = new LinkedHashMap();     // Catch: Throwable -> L33
        if (r6 == null) goto L19;
        g4 r5 = r6.a;     // Catch: Throwable -> L33
        if (r5 == null) goto L19;
        r1.put("errorCode", r5);     // Catch: Throwable -> L33
    L19:
        fd.a("UnifiedIdNetworkResponseFailure", r1, null, 4);     // Catch: Throwable -> L33
        if (this.a.B.get() == false) goto L23;
        monitor-exit(de.class);
        return;
    L23:
        JSONObject r2 = de.b;     // Catch: Throwable -> L33
        monitor-enter(r2);     // Catch: Throwable -> L33
        de.d = null;     // Catch: Throwable -> L30
        Unit r7 = Unit.a;     // Catch: Throwable -> L30
        monitor-exit(r2);     // Catch: Throwable -> L33
        b(r6);     // Catch: Throwable -> L33
        monitor-exit(de.class);
        return;
    L30:
        th = move-exception;
        throw th;     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        throw th;
    L11:
        r4 = r6.a;     // Catch: Throwable -> L33
        goto L12
    L38:
        r3 = r6.a;     // Catch: Throwable -> L33
        goto L8
    }

    public final void b(ca r14) {
        JSONObject r0 = u5.b();
        JSONObject r1 = new JSONObject();
        JSONArray r2 = new JSONArray();
        int r3 = 0;
        boolean r4 = true;
        String r5 = null;
        if (r0 != null) goto L55;
    L8:
        r4 = false;
    L9:
        if (r4 == false) goto L19;
        JSONArray r6 = r0.getJSONArray("ufids");     // Catch: JSONException -> L22
        int r7 = r6.length();     // Catch: JSONException -> L22
        if (r7 <= 0) goto L19;
    L12:
        int r8 = r3 + 1;     // Catch: JSONException -> L22
        JSONObject r9 = r6.getJSONObject(r3);     // Catch: JSONException -> L22
        if (System.currentTimeMillis() >= r9.getLong("expiry")) goto L15;
        r2.put(r9);     // Catch: JSONException -> L22
    L15:
        if (r8 >= r7) goto L19;
        r3 = r8;
    L19:
        if (r2.length() <= 0) goto L24;
        r1.put("ufids", r2);     // Catch: JSONException -> L22
    L25:
        if (r1 != null) goto L52;
    L34:
        Iterator<InMobiUnifiedIdInterface> r10 = this.b.iterator();     // Catch: Throwable -> L44 JSONException -> L46
    L36:
        if (r10.hasNext() == false) goto L39;
        fe.a.a(r10.next(), null, new Error("Fetching the unifiedIds from ID Service has failed and there are no unified ids present in cache"));     // Catch: Throwable -> L44 JSONException -> L46
    L39:
        if (r14 == null) goto L42;
        r5 = r14.b;     // Catch: Throwable -> L44 JSONException -> L46
    L42:
        Intrinsics.o("Ad fetch failed: ", r5);     // Catch: Throwable -> L44 JSONException -> L46
    L48:
        this.b.clear();
        return;
    L46:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L44
    L44:
        th = move-exception;
        this.b.clear();
        throw th;
    L52:
        if (r1.has("ufids") == false) goto L34;
        if (r1.getJSONArray("ufids").length() <= 0) goto L34;
        Iterator<InMobiUnifiedIdInterface> r11 = this.b.iterator();     // Catch: Throwable -> L44 JSONException -> L46
    L32:
        if (r11.hasNext() == false) goto L39;
        fe.a.a(r11.next(), r1, null);     // Catch: Throwable -> L44 JSONException -> L46
    L22:
        e = move-exception;
        Intrinsics.o(" Error in looping through ID Service provided unif ids ", e.getMessage());
    L24:
        r1 = null;
        goto L25
    L55:
        if (r0.has("ufids") != true) goto L8;
        goto L8
    }

    @Override // com.inmobi.media.aa
    public void onSuccess(JSONObject r8) {
        JSONObject r9 = r8;
        monitor-enter(de.class);
    L25:
        th = move-exception;
        throw th;
    L5:
        if (this.a.B.get() == false) goto L8;
    L6:
        monitor-exit(de.class);
        return;
    L8:
        JSONObject r1 = de.b;     // Catch: Throwable -> L25
        monitor-enter(r1);     // Catch: Throwable -> L25
        de.d = null;     // Catch: Throwable -> L22
        Unit r3 = Unit.a;     // Catch: Throwable -> L22
        monitor-exit(r1);     // Catch: Throwable -> L25
        fe r2 = fe.a;     // Catch: Throwable -> L25
        u5.b(r2.a(r9, u5.b()));     // Catch: Throwable -> L25
        JSONObject r10 = r2.a(u5.b());     // Catch: Throwable -> L25
        Iterator<InMobiUnifiedIdInterface> r4 = this.b.iterator();     // Catch: Throwable -> L25
    L15:
        if (r4.hasNext() == false) goto L20;
        InMobiUnifiedIdInterface r5 = r4.next();     // Catch: Throwable -> L25
        if (r10 == null) goto L18;
        fe.a.a(r5, r10, null);     // Catch: Throwable -> L25
        goto L15
    L18:
        fe.a.a(r5, null, new Error("No local data present"));     // Catch: Throwable -> L25
        goto L15
    L20:
        this.b.clear();     // Catch: Throwable -> L25
        Unit r11 = Unit.a;     // Catch: Throwable -> L25
        goto L6
    L22:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    }
}
