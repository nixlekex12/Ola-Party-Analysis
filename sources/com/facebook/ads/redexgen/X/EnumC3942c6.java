package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/annotation/AnnotationRetention;", "", "(Ljava/lang/String;I)V", "SOURCE", "BINARY", "RUNTIME", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final enum EnumC3942c6 extends Enum<EnumC3942c6> {
    public static byte[] A00;
    public static final /* synthetic */ InterfaceC3312Ga A01 = null;
    public static final /* synthetic */ EnumC3942c6[] A02 = null;
    public static final EnumC3942c6 A03 = null;
    public static final EnumC3942c6 A04 = null;
    public static final EnumC3942c6 A05 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 127);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{124, 119, 112, 127, 108, 103, 86, 81, 74, 80, 77, 73, 65, 23, 11, 17, 22, 7, 1};
    }

    public static final /* synthetic */ EnumC3942c6[] A02() {
        return new EnumC3942c6[]{A05, A03, A04};
    }

    public static EnumC3942c6 valueOf(String r1) {
        return (EnumC3942c6) Enum.valueOf(EnumC3942c6.class, r1);
    }

    public static EnumC3942c6[] values() {
        return (EnumC3942c6[]) A02.clone();
    }

    static {
        A01();
        A05 = new EnumC3942c6(A00(13, 6, 59), 0);
        A03 = new EnumC3942c6(A00(0, 6, 65), 1);
        A04 = new EnumC3942c6(A00(6, 7, 123), 2);
        EnumC3942c6[] r0 = A02();
        A02 = r0;
        A01 = AbstractC3937by.A01(r0);
    }

    public EnumC3942c6(String r1, int r2) {
        super(r1, r2);
    }
}
