package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lkotlin/annotation/AnnotationTarget;", "", "(Ljava/lang/String;I)V", "CLASS", "ANNOTATION_CLASS", "TYPE_PARAMETER", "PROPERTY", "FIELD", "LOCAL_VARIABLE", "VALUE_PARAMETER", "CONSTRUCTOR", "FUNCTION", "PROPERTY_GETTER", "PROPERTY_SETTER", "TYPE", "EXPRESSION", "FILE", "TYPEALIAS", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final enum EnumC3941c5 extends Enum<EnumC3941c5> {
    public static byte[] A00;
    public static final /* synthetic */ InterfaceC3312Ga A01 = null;
    public static final /* synthetic */ EnumC3941c5[] A02 = null;
    public static final EnumC3941c5 A03 = null;
    public static final EnumC3941c5 A04 = null;
    public static final EnumC3941c5 A05 = null;
    public static final EnumC3941c5 A06 = null;
    public static final EnumC3941c5 A07 = null;
    public static final EnumC3941c5 A08 = null;
    public static final EnumC3941c5 A09 = null;
    public static final EnumC3941c5 A0A = null;
    public static final EnumC3941c5 A0B = null;
    public static final EnumC3941c5 A0C = null;
    public static final EnumC3941c5 A0D = null;
    public static final EnumC3941c5 A0E = null;
    public static final EnumC3941c5 A0F = null;
    public static final EnumC3941c5 A0G = null;
    public static final EnumC3941c5 A0H = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 7);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{-99, -86, -86, -85, -80, -99, -80, -91, -85, -86, -69, -97, -88, -99, -81, -81, -64, -55, -66, -48, -48, -64, -52, -53, -48, -47, -49, -46, -64, -47, -52, -49, 76, 95, 87, 89, 76, 90, 90, 80, 86, 85, 120, 123, 119, 126, 118, -113, -110, -107, -114, -69, -54, -61, -72, -55, -66, -60, -61, 118, 121, 109, 107, 118, -119, -128, 107, 124, 115, 107, 108, 118, 111, -57, -55, -58, -57, -68, -55, -53, -48, 95, 97, 94, 95, 84, 97, 99, 104, 110, 86, 84, 99, 99, 84, 97, -80, -78, -81, -80, -91, -78, -76, -71, -65, -77, -91, -76, -76, -91, -78, 116, 121, 112, 101, 110, 115, 106, 95, 91, 102, 99, 91, 109, -41, -36, -45, -56, -30, -45, -60, -43, -60, -48, -56, -41, -56, -43, -40, -61, -50, -41, -57, -31, -46, -61, -44, -61, -49, -57, -42, -57, -44};
    }

    public static final /* synthetic */ EnumC3941c5[] A02() {
        return new EnumC3941c5[]{A04, A03, A0G, A0B, A07, A0A, A0H, A05, A09, A0C, A0D, A0E, A06, A08, A0F};
    }

    public static EnumC3941c5 valueOf(String r1) {
        return (EnumC3941c5) Enum.valueOf(EnumC3941c5.class, r1);
    }

    public static EnumC3941c5[] values() {
        return (EnumC3941c5[]) A02.clone();
    }

    static {
        A01();
        A04 = new EnumC3941c5(A00(16, 5, 118), 0);
        A03 = new EnumC3941c5(A00(0, 16, 85), 1);
        A0G = new EnumC3941c5(A00(124, 14, 124), 2);
        A0B = new EnumC3941c5(A00(73, 8, 112), 3);
        A07 = new EnumC3941c5(A00(42, 5, 43), 4);
        A0A = new EnumC3941c5(A00(59, 14, 35), 5);
        A0H = new EnumC3941c5(A00(138, 15, 123), 6);
        A05 = new EnumC3941c5(A00(21, 11, 118), 7);
        A09 = new EnumC3941c5(A00(51, 8, 110), 8);
        A0C = new EnumC3941c5(A00(81, 15, 8), 9);
        A0D = new EnumC3941c5(A00(96, 15, 89), 10);
        A0E = new EnumC3941c5(A00(111, 4, 25), 11);
        A06 = new EnumC3941c5(A00(32, 10, 0), 12);
        A08 = new EnumC3941c5(A00(47, 4, 66), 13);
        A0F = new EnumC3941c5(A00(115, 9, 19), 14);
        EnumC3941c5[] r0 = A02();
        A02 = r0;
        A01 = AbstractC3937by.A01(r0);
    }

    public EnumC3941c5(String r1, int r2) {
        super(r1, r2);
    }
}
