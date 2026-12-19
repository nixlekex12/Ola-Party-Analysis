package com.inmobi.media;

import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import com.inmobi.unifiedId.InMobiUnifiedIdService;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class fe {

    @NotNull
    public static final fe a = null;

    static {
        a = new fe();
    }

    public fe() {
    }

    public static final void b(InMobiUnifiedIdInterface r0, JSONObject r1, Error r2) {
        if (r0 == null) goto L6;
        r0.onFetchCompleted(r1, r2);
        return;
    }

    @NotNull
    public final ge a() {
        if (c() == false) goto L7;
        return new ge(null, false, 3);
    L7:
        if (b() == true) goto L9;
        HashMap r5 = new HashMap();
        JSONObject r6 = u5.a();
        if (r6 != null) goto L13;
        Iterator<String> r7 = null;
    L15:
        if (r7 != null) goto L18;
    L24:
        JSONObject r0 = u5.b();
        if (r0 != null) goto L72;
    L58:
        boolean r11 = false;
    L60:
        if ((!r5.isEmpty()) == false) goto L68;
        JSONArray r1 = new JSONArray();
        Iterator r2 = r5.values().iterator();
    L63:
        if (r2.hasNext() == false) goto L66;
        r1.put((JSONObject) r2.next());
        goto L63
    L66:
        return new ge(r1.toString(), r11);
    L68:
        return new ge(null, false, 3);
    L72:
    L56:
        r11 = false;
    L57:
        r0.toString();
        goto L60
    L27:
        if (r0.has("ufids") == false) goto L58;
        JSONArray r3 = r0.getJSONArray("ufids");     // Catch: JSONException -> L56
        int r8 = r3.length();     // Catch: JSONException -> L56
        if (r8 <= 0) goto L52;
        int r9 = 0;
        r11 = false;
        boolean r12 = false;
    L31:
        int r13 = r9 + 1;
        if (r3.getJSONObject(r9).has("src") == false) goto L35;
        String r14 = r3.getJSONObject(r9).getString("src");     // Catch: JSONException -> L69
    L37:
        if (r3.getJSONObject(r9).has("envelope") == false) goto L39;
        String r15 = r3.getJSONObject(r9).getString("envelope");     // Catch: JSONException -> L69
    L41:
        if (System.currentTimeMillis() <= r3.getJSONObject(r9).getLong("expiry")) goto L43;
        boolean r4 = true;
    L44:
        if (r4 == false) goto L46;
        r12 = true;
    L49:
        if (r13 >= r8) goto L53;
        r9 = r13;
    L53:
        if (r12 == false) goto L60;
        InMobiUnifiedIdService.fetchUnifiedIdsInternal$media_release(null);     // Catch: JSONException -> L69
    L46:
        if (r14 == null) goto L49;
        if (r15 == null) goto L49;
        JSONObject r10 = new JSONObject();     // Catch: JSONException -> L69
        r10.put("src", r14);     // Catch: JSONException -> L69
        r10.put("envelope", r15);     // Catch: JSONException -> L69
        r5.put(r14, r10);     // Catch: JSONException -> L69
        r11 = true;
        goto L49
    L43:
        r4 = false;
        goto L44
    L39:
        r15 = null;
        goto L41
    L35:
        r14 = null;
        goto L37
    L52:
        r11 = false;
        r12 = false;
    L18:
        if (r7.hasNext() == false) goto L24;
        String r16 = r7.next();
        JSONObject r17 = new JSONObject();     // Catch: JSONException -> L22
        r17.put("src", r16);     // Catch: JSONException -> L22
        r17.put("envelope", r6.get(r16));     // Catch: JSONException -> L22
        Intrinsics.checkNotNullExpressionValue(r16, "key");     // Catch: JSONException -> L22
        r5.put(r16, r17);     // Catch: JSONException -> L22
    L22:
        e = move-exception;
        kotlin.text.h.h(" Error in looping through publisher provided unif id " + e.getMessage() + "  \n                                        " + r6.get(r16), null, 1, null);
        goto L18
    L13:
        r7 = r6.keys();
        goto L15
    L9:
        return new ge(null, false, 3);
    }

    @Nullable
    public final JSONObject a(@Nullable JSONObject r12) {
        JSONObject r0 = new JSONObject();
        JSONArray r1 = new JSONArray();
        int r2 = 0;
        boolean r3 = true;
        if (r12 != null) goto L26;
    L8:
        r3 = false;
    L9:
        if (r3 == false) goto L19;
        JSONArray r13 = r12.getJSONArray("ufids");     // Catch: JSONException -> L22
        int r4 = r13.length();     // Catch: JSONException -> L22
        if (r4 <= 0) goto L19;
    L12:
        int r5 = r2 + 1;     // Catch: JSONException -> L22
        JSONObject r6 = r13.getJSONObject(r2);     // Catch: JSONException -> L22
        if (System.currentTimeMillis() >= r6.getLong("expiry")) goto L15;
        r1.put(r6);     // Catch: JSONException -> L22
    L15:
        if (r5 >= r4) goto L19;
        r2 = r5;
    L19:
        if (r1.length() <= 0) goto L29;
        r0.put("ufids", r1);     // Catch: JSONException -> L22
        return r0;
    L22:
        e = move-exception;
        Intrinsics.o(" Error in looping through ID Service provided unif ids ", e.getMessage());
        return null;
    L29:
        return null;
    L26:
        if (r12.has("ufids") != true) goto L8;
        goto L8
    }

    @NotNull
    public final JSONObject a(@Nullable JSONObject r17, @Nullable JSONObject r18) {
        HashMap r2 = new HashMap();
        JSONObject r3 = new JSONObject();
        JSONArray r4 = new JSONArray();
        int r5 = 0;
        boolean r7 = true;
        if (r18 != null) goto L39;
    L8:
        boolean r8 = false;
    L10:
        if (r8 == false) goto L18;
        JSONArray r9 = r18.getJSONArray("ufids");     // Catch: JSONException -> L37
        int r12 = r9.length();     // Catch: JSONException -> L37
        if (r12 <= 0) goto L18;
        int r13 = 0;
    L14:
        int r14 = r13 + 1;     // Catch: JSONException -> L37
        String r15 = r9.getJSONObject(r13).getString("src");     // Catch: JSONException -> L37
        Intrinsics.checkNotNullExpressionValue(r15, "key");     // Catch: JSONException -> L37
        JSONObject r16 = r9.getJSONObject(r13);     // Catch: JSONException -> L37
        Intrinsics.checkNotNullExpressionValue(r16, "idServiceProvidedUnified…SONArray.getJSONObject(i)");     // Catch: JSONException -> L37
        r2.put(r15, r16);     // Catch: JSONException -> L37
        if (r14 >= r12) goto L18;
        r13 = r14;
    L18:
        if (r17 != null) goto L21;
    L23:
        r7 = false;
    L24:
        if (r7 == false) goto L31;
        JSONArray r10 = r17.getJSONArray("ufids");     // Catch: JSONException -> L37
        int r11 = r10.length();     // Catch: JSONException -> L37
        if (r11 <= 0) goto L31;
    L27:
        int r19 = r5 + 1;     // Catch: JSONException -> L37
        String r110 = r10.getJSONObject(r5).getString("src");     // Catch: JSONException -> L37
        Intrinsics.checkNotNullExpressionValue(r110, "key");     // Catch: JSONException -> L37
        JSONObject r6 = r10.getJSONObject(r5);     // Catch: JSONException -> L37
        Intrinsics.checkNotNullExpressionValue(r6, "idServiceProvidedUnified…SONArray.getJSONObject(i)");     // Catch: JSONException -> L37
        r2.put(r110, r6);     // Catch: JSONException -> L37
        if (r19 >= r11) goto L31;
        r5 = r19;
    L31:
        Collection r20 = r2.values();     // Catch: JSONException -> L37
        Intrinsics.checkNotNullExpressionValue(r20, "unifiedIdMap.values");     // Catch: JSONException -> L37
        Iterator r21 = r20.iterator();     // Catch: JSONException -> L37
    L33:
        if (r21.hasNext() == false) goto L35;
        r4.put((JSONObject) r21.next());     // Catch: JSONException -> L37
        goto L33
    L35:
        r3.put("ufids", r4);     // Catch: JSONException -> L37
    L38:
        return r3;
    L37:
        Objects.toString(r18);
        Objects.toString(r17);
        goto L38
    L21:
        if (r17.has("ufids") != true) goto L23;
    L39:
        if (r18.has("ufids") != true) goto L8;
        r8 = true;
        goto L10
    }

    public final void a(@Nullable final InMobiUnifiedIdInterface r5, @Nullable final JSONObject r6, @Nullable final Error r7) {
        if (r7 != null) goto L5;
        String r1 = null;
    L7:
        if (Intrinsics.c(r1, "Fetching the unifiedIds from ID Service has failed and there are no unified ids present in cache") == false) goto L10;
        short r2 = 93;
    L13:
        if (r2 < 0) goto L15;
        fd.a("FetchCallbackFailure", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", Short.valueOf(r2))}), null, 4);
    L15:
        ed.a(new pg(r5, r6, r7));
        return;
    L10:
        if (Intrinsics.c(r1, "No local data present") == false) goto L12;
        r2 = 94;
        goto L13
    L12:
        r2 = -1;
        goto L13
    L5:
        r1 = r7.getMessage();
        goto L7
    }

    public final boolean b() {
        Boolean r0 = be.a.c();
        if (r0 != null) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        InMobiUnifiedIdService.reset();
    L8:
        Intrinsics.o("isLimitAdTrackingEnabled ", Boolean.valueOf(r1));
        return r1;
    L5:
        r1 = r0.booleanValue();
        goto L6
    }

    public final boolean b(@Nullable JSONObject r5) {
        if (r5 != null) goto L5;
        return true;
    L5:
        JSONArray r2 = null;
        if (r5.has("ufids") == false) goto L9;
        r2 = r5.getJSONArray("ufids");     // Catch: JSONException -> L15
    L9:
        if (r2 != null) goto L11;
        return true;
    L11:
        if (r2.length() == 0) goto L19;
        return false;
    L19:
        return true;
    L20:
        return true;
    }

    public final boolean c() {
        yc r0 = yc.a;
        boolean r1 = !((SignalsConfig) u2.a.a("signals", vc.b(), null)).getUnifiedIdServiceConfig().isEnabled();
        if (r1 == false) goto L5;
        InMobiUnifiedIdService.reset();
    L5:
        return r1;
    }

    public final boolean c(@NotNull JSONObject r12) {
        Intrinsics.checkNotNullParameter(r12, "ufids");
    L19:
        boolean r5 = true;
    L20:
        Intrinsics.o(" Error in looping through ufids ", r12);
    L22:
        return !r5;
    L4:
        if (r12.has("ufids") == false) goto L18;
        JSONArray r0 = r12.getJSONArray("ufids");     // Catch: JSONException -> L19
        int r2 = r0.length();     // Catch: JSONException -> L19
        if (r2 <= 0) goto L18;
        int r4 = 0;
        r5 = true;
    L8:
        int r6 = r4 + 1;
        if (System.currentTimeMillis() > r0.getJSONObject(r4).getLong("expiry")) goto L13;
        boolean r7 = true;
    L14:
        r5 = r5 & r7;
        if (r6 >= r2) goto L22;
        r4 = r6;
        goto L8
    L13:
        r7 = false;
    L18:
        r5 = true;
        goto L22
    }
}
