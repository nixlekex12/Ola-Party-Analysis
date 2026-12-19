package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3607Rs extends Enum<EnumC3607Rs> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ EnumC3607Rs[] A03 = null;
    public static final EnumC3607Rs A04 = null;
    public static final EnumC3607Rs A05 = null;
    public String A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 28);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{90, 91, 75, 87, 92, 85, 90, 83, 81, 71, 19, 17, 12, 21, 10, 7, 6, 86, 87, 21, 91, 80, 89, 86, 95, 93, 75, 62, 60, 33, 56, 39, 42, 43};
    }

    static {
        A02 = new String[]{"eivXn7WqkaVyJ2amCalRVsu1nM81zzOL", "IY1PhTJan2YjTy3m27KNizUeB7qtWqJm", "bXOqwPMBCrH3s0bMCsL", "ZrI87R5JnQfkseZsVS85jpDDhrZappEb", "OQXnNqOlJnUzzklcWSYX2hAjXl5kV5w8", "Z35xfMoNmr9cRx2xWokc9BX7TfFFuzqW", "OPmwzWKlqSIpSWAXYRalqZxxZOaDZn32", "DtHbWGOE2Bmy5zeMr4BSgc5m3XVIvhqE"};
        A01();
        EnumC3607Rs r4 = new EnumC3607Rs(A00(10, 7, 95), 0, A00(27, 7, 82));
        A05 = r4;
        EnumC3607Rs r1 = new EnumC3607Rs(A00(0, 10, 8), 1, A00(17, 10, 36));
        A04 = r1;
        A03 = new EnumC3607Rs[]{r4, r1};
    }

    public EnumC3607Rs(String r1, int r2, String r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public final String A02() {
        return this.A00;
    }

    public static EnumC3607Rs valueOf(String r1) {
        return (EnumC3607Rs) Enum.valueOf(EnumC3607Rs.class, r1);
    }

    public static EnumC3607Rs[] values() {
        Object r3 = A03.clone();
        if (A02[0].charAt(13) == 'T') goto L7;
        A02[5] = "jZZ0FxASmyF6MQQ2nA29dubjFSBlMvOs";
        return (EnumC3607Rs[]) r3;
    L7:
        throw new RuntimeException();
    }
}
