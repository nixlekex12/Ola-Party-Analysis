package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0v, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C29500v {
    public static byte[] A03;
    public JSONObject A00;
    public final LinkedHashSet<String> A01;
    public final AtomicReference<String> A02;

    static {
        A02();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 79);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A03 = new byte[]{13, 11, 56, 58, 43, 74, 65, 76, 93, 86, 95, 91, 74, 75, 112, 78, 75, 112, 70, 75, 112, 64, 93, 70, 72, 70, 65, 78, 67, 94, 85, 88, 73, 66, 75, 79, 94, 95, 100, 82, 95, 114, 126, 103, 64, 124, 126, 111, 111, 122, 123, 64, 126, 109, 109, 126, 102, 64, 115, 122, 113, 120, 107, 119, 12, 0, 0, 22, 17, 17, 6, 13, 0, 6, 16, 30, 11, 28, 7, 1, 10, 97, 118, 108, 109, 70, 118, 122, 122, 108, 107, 107, 124, 119, 122, 124, 70, 106, 124, 122, 106, 108, 123, 97, 96, 75, 100, 113, 102, 125, 123, 112};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0A(String r6) throws JSONException, C8B {
        monitor-enter(this);
        if (r6 != null) goto L24;
    L22:
        monitor-exit(this);
        return;
    L24:
    L19:
        th = move-exception;
        throw th;
    L5:
        if (r6.trim().isEmpty() == true) goto L22;
        this.A00 = new JSONObject(r6);     // Catch: Throwable -> L19
        HashMap r4 = new HashMap();     // Catch: Throwable -> L19
        Iterator<String> r3 = this.A00.keys();     // Catch: Throwable -> L19
    L9:
        if (r3.hasNext() == false) goto L13;
        String r2 = r3.next();     // Catch: Throwable -> L19
        if ((this.A00.get(r2) instanceof String) == false) goto L9;
        r4.put(r2, A00(r2, new JSONObject((String) this.A00.get(r2))));     // Catch: Throwable -> L19
        goto L9
    L13:
        Iterator r5 = r4.entrySet().iterator();     // Catch: Throwable -> L19
    L14:
        if (r5.hasNext() == false) goto L17;
        Map.Entry r0 = (Map.Entry) r5.next();     // Catch: Throwable -> L19
        this.A00.put((String) r0.getKey(), r0.getValue());     // Catch: Throwable -> L19
        goto L14
    L17:
        monitor-exit(this);
    }

    public C29500v() {
        this.A01 = new LinkedHashSet();
        this.A00 = new JSONObject();
        this.A02 = new AtomicReference(A01(0, 2, 25));
    }

    private final synchronized C1T A00(String r5, JSONObject r6) throws JSONException, C8B {
        monitor-enter(this);
    L10:
        debugLogEvent = move-exception;
        throw debugLogEvent;
    L4:
        if (r5.equals(r6.optString(A01(29, 12, 116), null)) == false) goto L8;
        C1T frequencyCappingData = new C1T(r5);     // Catch: Throwable -> L10
        A03(frequencyCappingData, r6);     // Catch: Throwable -> L10
        monitor-exit(this);
        return frequencyCappingData;
    L8:
        C8B r1 = new C8B(new IllegalArgumentException());     // Catch: Throwable -> L10
        r6.put(A01(5, 24, 96), r5);     // Catch: Throwable -> L10
        r1.A07(r6);     // Catch: Throwable -> L10
        r1.A05(1);     // Catch: Throwable -> L10
        throw r1;     // Catch: Throwable -> L10
    }

    private void A03(C1T r10, JSONObject r11) throws JSONException {
        int r4 = r11.optInt(A01(75, 6, 33));
        int r5 = r11.optInt(A01(101, 11, 91));
        int maxCappedArrayLength = r11.optInt(A01(41, 23, 80), 50);
        long r6 = r11.optLong(A01(2, 3, 20));
        String r1 = A01(64, 11, 44);
        if (r11.has(r1) == false) goto L5;
        r10.A06((JSONArray) r11.get(r1));
    L5:
        String r2 = A01(81, 20, 86);
        if (r11.has(r2) == false) goto L8;
        int cappingTimeSecs = r11.optInt(r2);
        r10.A04(cappingTimeSecs);
    L8:
        r10.A05(r4, r5, r6, maxCappedArrayLength);
    }

    public final String A04() {
        String list = this.A02.get();
        if (list == null) goto L5;
        return list;
    L5:
        return A01(0, 2, 25);
    }

    public final synchronized JSONObject A05() {
        monitor-enter(this);
        JSONObject r0 = this.A00;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void A06() {
        monitor-enter(this);
        JSONArray r2 = new JSONArray();     // Catch: Throwable -> L10
        Iterator<String> r1 = this.A01.iterator();     // Catch: Throwable -> L10
    L5:
        if (r1.hasNext() == false) goto L7;
        r2.put(r1.next());     // Catch: Throwable -> L10
        goto L5
    L7:
        this.A02.set(r2.toString());     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void A07(String r4) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.A01.size() < C1T.A00()) goto L8;
        Iterator<String> r2 = this.A01.iterator();     // Catch: Throwable -> L11
        if (r2.hasNext() == false) goto L8;
        this.A01.remove(r2.next());     // Catch: Throwable -> L11
    L8:
        this.A01.add(r4);     // Catch: Throwable -> L11
        C6T.A03();     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    public final synchronized void A08(String r5) throws JSONException {
        monitor-enter(this);
        if (r5 != null) goto L21;
    L19:
        monitor-exit(this);
        return;
    L21:
    L16:
        th = move-exception;
        throw th;
    L5:
        if (r5.trim().isEmpty() == true) goto L19;
        JSONArray r3 = new JSONArray(r5);     // Catch: Throwable -> L16
        int r2 = 0;
    L9:
        if (r2 >= r3.length()) goto L14;
        if (r2 >= C1T.A00()) goto L14;
        this.A01.add(r3.getString(r2));     // Catch: Throwable -> L16
        r2 = r2 + 1;     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
    }

    public final synchronized void A09(String r2) {
        monitor-enter(this);
        this.A01.remove(r2);     // Catch: Throwable -> L6
        C6T.A03();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void A0B(JSONObject r4) throws JSONException {
        monitor-enter(this);
        String r2 = r4.optString(A01(29, 12, 116), null);     // Catch: Throwable -> L16
        if (r2 != null) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.A00.has(r2) == true) goto L10;
    L13:
        C1T frequencyCappingData = new C1T(r2);     // Catch: Throwable -> L16
    L12:
        A03(frequencyCappingData, r4);     // Catch: Throwable -> L16
        this.A00.put(r2, frequencyCappingData);     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L10:
        if ((this.A00.get(r2) instanceof C1T) == false) goto L13;
        frequencyCappingData = (C1T) this.A00.get(r2);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }
}
