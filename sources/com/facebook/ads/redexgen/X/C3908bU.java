package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3908bU extends KT {
    public static byte[] A02;
    public static String[] A03;
    public final /* synthetic */ C29510w A00;
    public final /* synthetic */ String A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] - r6) - 47;
        if (A03[6].charAt(27) != 'c') goto L8;
        String[] r2 = A03;
        r2[5] = "CuQnTMvQt2iEBPylhK7T15";
        r2[1] = "FSZFy24WJ9CShZHmahty6u";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A02() {
        if (A03[6].charAt(27) != 'c') goto L5;
        A03[3] = "LuOw";
        A02 = new byte[]{-99, -87, -100, -88, -84, -100, -91, -102, -80, -106, -102, -104, -89, -89, -96, -91, -98};
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A03 = new String[]{"CdCLIQRd", "Gozok8EGiq89CC7S8QZsNr", "pl5lQHAXyLio1ost", "M44cRouQCRL7K0vypo2P04DU", "Y2GzUIW8g3L", "Bs9wehYqNd3BdGUVOwkaAN", "ajmsB695tQiR2xtfKUGvlSwazulcZzs7", "Sy9bhDNhoUd7kDt0yrvFBLns12VVbk64"};
        A02();
    }

    public C3908bU(C29510w r1, String r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        C29510w.A06(this.A00).await();     // Catch: JSONException -> L16 InterruptedException -> L18
        C29500v r5 = C29510w.A00(this.A00);     // Catch: JSONException -> L16 InterruptedException -> L18
        monitor-enter(r5);     // Catch: JSONException -> L16 InterruptedException -> L18
        Iterator<String> r4 = C29510w.A00(this.A00).A05().keys();     // Catch: Throwable -> L13
    L6:
        if (r4.hasNext() == false) goto L10;
        String r3 = r4.next();     // Catch: Throwable -> L13
        if (C29510w.A0I(this.A00, this.A01) == false) goto L6;
        C29510w r2 = this.A00;     // Catch: Throwable -> L13
        C29510w.A0D(r2, (C1T) C29510w.A00(r2).A05().get(r3), r3, r3.equals(this.A01));     // Catch: Throwable -> L13
        goto L6
    L10:
        C29510w.A00(this.A00).A06();     // Catch: Throwable -> L13
        C29510w.A0C(this.A00);     // Catch: Throwable -> L13
        monitor-exit(r5);     // Catch: Throwable -> L13
    L30:
        return;
    L13:
        th = move-exception;
        throw th;     // Catch: JSONException -> L16 InterruptedException -> L18
    L18:
        e = move-exception;
        AnonymousClass89 r6 = C29510w.A02(this.A00).A07();
        String encryptedId = A00(0, 17, 8);
        r6.A9a(encryptedId, C8A.A1B, new C8B(e));
        return;
    L16:
        e = move-exception;
        this.A00.A0M();
        AnonymousClass89 r7 = C29510w.A02(this.A00).A07();
        String encryptedId2 = A00(0, 17, 8);
        r7.A9a(encryptedId2, C8A.A1A, new C8B(e));
    }
}
