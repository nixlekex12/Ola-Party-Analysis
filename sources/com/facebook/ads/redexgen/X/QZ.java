package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum QZ extends Enum<QZ> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ QZ[] A02 = null;
    public static final QZ A03 = null;
    public static final QZ A04 = null;
    public static final QZ A05 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 53);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{66, 69, 64, 65, 91, 75, 81, 80, 91, 75, 74, 91, 84, 72, 69, 93, 101, 98, 122, 127, 101, 110, 96, 105, 5, 26, 0, 26, 17, 31, 22};
    }

    static {
        A01 = new String[]{"7GN8MrenydislHWBBPReIB", "P5", "QDtKUFo4Pv7jZ7qumv108KMzWf6HrSMn", "iim9AI0VqZedzbhMlrV0qDo4YMl61NlV", "LtGcJkDv8PpKzGxu4pknm0pyAahoAI9h", "Z7tecEc8tS2JrzNmQM0R9CjEnjCb6ksC", "JuvL09EyJViLP4nPFPxPBzJM00GhcqAu", "kQTCJlS50BSCbahTVqCDmy8LW1L9RVvG"};
        A01();
        QZ r5 = new QZ(A00(24, 7, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY), 0);
        A05 = r5;
        QZ r3 = new QZ(A00(16, 8, 25), 1);
        A04 = r3;
        QZ r1 = new QZ(A00(0, 16, 49), 2);
        A03 = r1;
        A02 = new QZ[]{r5, r3, r1};
    }

    public QZ(String r1, int r2) {
        super(r1, r2);
    }

    public static QZ valueOf(String r1) {
        return (QZ) Enum.valueOf(QZ.class, r1);
    }

    public static QZ[] values() {
        Object r3 = A02.clone();
        String[] r2 = A01;
        String r1 = r2[1];
        String r0 = r2[0];
        if (r1.length() == r0.length()) goto L7;
        A01[3] = "fXviZ9AMoZT5h2KBZwjslTMVyIobOTux";
        return (QZ[]) r3;
    L7:
        throw new RuntimeException();
    }
}
