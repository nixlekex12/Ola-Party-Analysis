package com.facebook.ads.redexgen.X;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RY implements Map<String, String> {
    public static byte[] A01;
    public static String[] A02;
    public Map<String, String> A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A02[0].charAt(17) == '0') goto L11;
        String[] r2 = A02;
        r2[6] = "S05lPw0aRgv2lts";
        r2[4] = "ULH8g1fEmmBcyVg";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 49);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A03() {
        A01 = new byte[]{-56, -63, -48, -49, -63, -88, -77};
    }

    static {
        A02 = new String[]{"PF87FPxaVTPso7PkqBpb9R8ptdrOrcnN", "LLxQm2Zb2cHXH3GFymsIhrLJVNNE7YVf", "GuFHMY1Ngi3Kc2EktfHyZFCwamvVcTYP", "RLQ8yg86xneBytoGnRzJJpBSehxbgMLw", "NMpoE2AaAPP7Vgv", "uWFt37UVBdA9eGMxe0FCLaB7SA4moHLj", "Z5zgjYqznpdx1Id", "YNAb6cApL15ElRgBdI6o6I27RW0RMDqg"};
        A03();
    }

    public RY() {
        this.A00 = new HashMap();
    }

    public RY(Map<String, String> map) {
        this.A00 = map;
    }

    private final String A01(Object r2) {
        return this.A00.get(r2);
    }

    private final String A02(Object r2) {
        return this.A00.remove(r2);
    }

    public final RY A04(String r2, String r3) {
        this.A00.put(r2, r3);
        return this;
    }

    public final RY A05(Map<? extends String, ? extends String> arg) {
        putAll(arg);
        return this;
    }

    public final String A06() {
        if (this.A00 == null) goto L5;
        StringBuilder r3 = new StringBuilder();
        Iterator<String> r8 = this.A00.keySet().iterator();
    L8:
        if (r8.hasNext() == false) goto L23;
        String r5 = r8.next();
        if (r3.length() <= 0) goto L16;
        String[] r2 = A02;
        String r1 = r2[5];
        String key = r2[2];
        if (r1.charAt(2) != key.charAt(2)) goto L14;
        A02[1] = "xulkP76phNp8oPrFkycOZ9oAWaaFvsfs";
        r3.append(A00(0, 1, 113));
        goto L16
    L14:
        throw new RuntimeException();
    L16:
        r3.append(r5);
        String r4 = this.A00.get(r5);
        if (r4 == null) goto L8;
        r3.append(A00(1, 1, 83));
        r3.append(URLEncoder.encode(r4, A00(2, 5, 74)));     // Catch: UnsupportedEncodingException -> L20
    L20:
        e = move-exception;
        e.printStackTrace();
        goto L8
    L23:
        return r3.toString();
    L5:
        return A00(0, 0, 66);
    }

    public final String A07(String r2, String r3) {
        return this.A00.put(r2, r3);
    }

    public final byte[] A08() {
        byte[] r1 = null;
        r1 = A06().getBytes(A00(2, 5, 74));     // Catch: UnsupportedEncodingException -> L4
        return r1;
    L4:
        e = move-exception;
        e.printStackTrace();
        return r1;
    }

    @Override // java.util.Map
    public final void clear() {
        this.A00.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object r2) {
        return this.A00.containsKey(r2);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object r2) {
        return this.A00.containsValue(r2);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, String>> entrySet() {
        return this.A00.entrySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ String get(Object r2) {
        return A01(r2);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.A00.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.A00.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ String put(String r2, String r3) {
        return A07(r2, r3);
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends String> arg) {
        this.A00.putAll(arg);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ String remove(Object r2) {
        return A02(r2);
    }

    @Override // java.util.Map
    public final int size() {
        return this.A00.size();
    }

    @Override // java.util.Map
    public final Collection<String> values() {
        return this.A00.values();
    }
}
