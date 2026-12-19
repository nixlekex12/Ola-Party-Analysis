package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3784Yr implements C0L {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ C3779Ym A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = r7[r8];
        if (A02[3].charAt(2) == 'x') goto L9;
        A02[0] = "5v5qZEzKm5dZGLy7lyhruzHwv9U4ulwR";
        r7[r8] = (byte) ((r3 ^ r6) ^ 108);
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A01 = new byte[]{5, 1, 13, 11, 9};
    }

    static {
        A02 = new String[]{"aROWSCJTZ7USEA9NykDAgKPqU9Hz2yMC", "Zqbs868sBagHNlYScp55lXssWh10RIQa", "mbYc5GC1jhCg", "AuzesFDqytnerPl8cSxQvwaSTNgSXgGN", "J34OJh55Zf7CVcps1JZJSO0d6JwePACZ", "sgVYwbqUus7", "7dh0o4NaZc6u8WRc1KGfxvMUmypAWeMQ", "ZE0swazaf"};
        A01();
    }

    public C3784Yr(C3779Ym r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.C0L
    public final void A9U(Throwable r7) {
        AnonymousClass89 r5 = this.A00.A07();
        int r4 = C8A.A1e;
        C8B r3 = new C8B(r7);
        r5.A9a(A00(0, 5, 0), r4, r3);
    }

    @Override // com.facebook.ads.redexgen.X.C0L
    public final void A9f(Throwable r7) {
        AnonymousClass89 r5 = this.A00.A07();
        int r4 = C8A.A1g;
        C8B r3 = new C8B(r7);
        r5.A9a(A00(0, 5, 0), r4, r3);
    }

    @Override // com.facebook.ads.redexgen.X.C0L
    public final void AEP(String r13, int r14, String r15, Long r16, Long r17, AnonymousClass06 r18) {
        C30886f.A05(this.A00, r18.A06, r18.A08, r18.A09, r18.A07, r18.A03, r14, r15, r16, r17, null);
    }

    @Override // com.facebook.ads.redexgen.X.C0L
    public final void AEQ(String r8, boolean r9, AnonymousClass06 r10) {
        C30876e r1 = new C30876e(r10.A06, r10.A08, r10.A07, r10.A03, r8);
        C30886f.A04(this.A00, r1, r9);
    }
}
