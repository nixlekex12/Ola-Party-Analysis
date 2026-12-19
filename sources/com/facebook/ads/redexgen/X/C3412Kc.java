package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3412Kc {
    public static byte[] A05;
    public static String[] A06;
    public static final Object A07 = null;
    public static final Map<String, String> A08 = null;
    public static final AtomicBoolean A09 = null;
    public final SharedPreferences A00;
    public final C31087f A01;
    public final C8K A02;
    public final String A03;
    public final String A04;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 40);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        String[] r2 = A06;
        String r1 = r2[3];
        String r0 = r2[0];
        if (r1.length() == r0.length()) goto L7;
        A06[1] = "McQY2w52D3qLTV4IvOql";
        A05 = new byte[]{116, 114, 117, 99, 8, 92, 121, 119, 106, 121, 105, 80, 92, 94, 29, 82, 93, 87, 65, 92, 90, 87, 29, 69, 86, 93, 87, 90, 93, 84, 71, 87, 69, 84, 77, 82, 66, 93, 86, 82, 6, 4, 15, 4, 19, 8, 2};
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A06 = new String[]{"urwRhK0CK5UGRnO4iaICZFZb7qAlGy", "mzilr1wfe", "SZ9FDPGAkZBACw9tkVUtj7pHN9rS5abx", "dtKk7mnbAbd37arB17jMrf2UHdnm8GOF", "aS5", "gZFI9Tloea", "2aa2EaIeNK", "B3GaWiA9eOHa"};
        A04();
        A08 = new HashMap();
        A07 = new Object();
        A09 = new AtomicBoolean();
    }

    public C3412Kc(C31087f r6, String r7) {
        this.A01 = r6;
        this.A03 = r7;
        C8K r4 = new C8K(r6, r7);
        this.A02 = r4;
        this.A00 = KE.A00(r6);
        this.A04 = A01(1, 4, 27) + r7 + A01(0, 1, 103) + r4.A06();
    }

    private final String A00() {
        return this.A00.getString(this.A04, null);
    }

    public static String A02(C31087f r7, String r8) {
        PackageManager r0 = r7.getPackageManager();     // Catch: Exception -> L8
        if (r0 != null) goto L6;
        return null;
    L6:
        return LG.A03(r0.getApplicationInfo(r8, 0).sourceDir);
    L8:
        e = move-exception;
        if (A09.compareAndSet(false, true) == false) goto L12;
        AnonymousClass89 r5 = r7.A07();
        int r4 = C8A.A1P;
        C8B r3 = new C8B(e);
        r5.A9a(A01(40, 7, 73), r4, r3);
    L12:
        return null;
    }

    public static String A03(String r2) {
        Object r1 = A07;
        monitor-enter(r1);
        String r0 = A08.get(r2);     // Catch: Throwable -> L7
        monitor-exit(r1);     // Catch: Throwable -> L7
        return r0;
    L7:
        th = move-exception;
        throw th;
    }

    public final void A05() throws JSONException {
        String r4 = null;
        if (Build.VERSION.SDK_INT >= 31) goto L7;
        String r1 = A01(5, 1, 39);
        String checksumApiFingerprint = Build.VERSION.CODENAME;
        if (r1.equals(checksumApiFingerprint) == true) goto L7;
    L11:
        if (r4 != null) goto L17;
        C31087f r2 = this.A01;
        String checksumApiFingerprint2 = this.A03;
        r4 = A02(r2, checksumApiFingerprint2);
    L13:
        Object r3 = A07;
        monitor-enter(r3);
        Map<String, String> r5 = A08;     // Catch: Throwable -> L23
        String checksumApiFingerprint3 = this.A03;     // Catch: Throwable -> L23
        r5.put(checksumApiFingerprint3, r4);     // Catch: Throwable -> L23
        monitor-exit(r3);     // Catch: Throwable -> L23
        SharedPreferences.Editor r6 = this.A00.edit();
        String checksumApiFingerprint4 = this.A04;
        r6.putString(checksumApiFingerprint4, r4).apply();
        return;
    L23:
        th = move-exception;
        throw th;
    L17:
        if (C3369Ih.A1I(this.A01) == false) goto L13;
        C31087f r7 = this.A01;
        String checksumApiFingerprint5 = this.A03;
        String r8 = A02(r7, checksumApiFingerprint5);
        String checksumApiFingerprint6 = A01(6, 5, 50);
        C8B r9 = new C8B(checksumApiFingerprint6);
        r9.A05(1);
        r9.A06(1);
        r9.A0A(false);
        JSONObject checksumsJson = new JSONObject();
        String checksumApiFingerprint7 = A01(30, 5, 12);
        checksumsJson.put(checksumApiFingerprint7, r4);
        String checksumApiFingerprint8 = A01(35, 5, 25);
        checksumsJson.put(checksumApiFingerprint8, r8);
        r9.A07(checksumsJson);
        AnonymousClass89 r10 = this.A01.A07();
        String legacyMd5 = A01(40, 7, 73);
        r10.A9b(legacyMd5, C8A.A1I, r9);
    L7:
        if (C3369Ih.A2G(this.A01) == false) goto L11;
        String r11 = A01(11, 19, 27);
        String checksumApiFingerprint9 = this.A02.A0B();
        if (r11.equals(checksumApiFingerprint9) == false) goto L11;
        C31087f r12 = this.A01;
        String checksumApiFingerprint10 = this.A03;
        r4 = LG.A01(r12, checksumApiFingerprint10);
        goto L11
    }

    public final void A06() {
        String r3 = A00();
        Object r2 = A07;
        monitor-enter(r2);
        Map<String, String> r1 = A08;     // Catch: Throwable -> L7
        String storedFingerprint = this.A03;     // Catch: Throwable -> L7
        r1.put(storedFingerprint, r3);     // Catch: Throwable -> L7
        monitor-exit(r2);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
