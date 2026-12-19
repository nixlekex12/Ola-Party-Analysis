package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/DeprecationLevel;", "", "(Ljava/lang/String;I)V", "WARNING", "ERROR", "HIDDEN", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final enum EnumC3943c9 extends Enum<EnumC3943c9> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ InterfaceC3312Ga A02 = null;
    public static final /* synthetic */ EnumC3943c9[] A03 = null;
    public static final EnumC3943c9 A04 = null;
    public static final EnumC3943c9 A05 = null;
    public static final EnumC3943c9 A06 = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] ^ r6) ^ 71);
        String[] r2 = A01;
        String r1 = r2[6];
        String r0 = r2[3];
        if (r1.length() != r0.length()) goto L8;
        String[] r9 = A01;
        r9[6] = "DA30Z9K3Cvr4";
        r9[3] = "j8lODtrdRLA8";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A00 = new byte[]{109, 122, 122, 103, 122, 64, 65, 76, 76, 77, 70, 83, 69, 86, 74, 77, 74, 67};
    }

    public static final /* synthetic */ EnumC3943c9[] A02() {
        return new EnumC3943c9[]{A06, A04, A05};
    }

    public static EnumC3943c9 valueOf(String r1) {
        return (EnumC3943c9) Enum.valueOf(EnumC3943c9.class, r1);
    }

    public static EnumC3943c9[] values() {
        return (EnumC3943c9[]) A03.clone();
    }

    static {
        A01 = new String[]{"api0z4PLINI5PK7LagBELyWT8AU4BGgW", "tmHanTUUlVK2", "u8tbQk2LTcb9GIJamNGwL98U9aG3b", "uEM1KGpibvzV", "W9EVcNIUBQlzdv120ZbDMEhAMhQyYGpr", "AlTJn44OR47d", "gBWp24bWtYCd", "71PlBcC0MYbUetiTqoYfalKEMb7tn"};
        A01();
        A06 = new EnumC3943c9(A00(11, 7, 67), 0);
        A04 = new EnumC3943c9(A00(0, 5, 111), 1);
        A05 = new EnumC3943c9(A00(5, 6, 79), 2);
        EnumC3943c9[] r0 = A02();
        A03 = r0;
        A02 = AbstractC3937by.A01(r0);
    }

    public EnumC3943c9(String r1, int r2) {
        super(r1, r2);
    }
}
