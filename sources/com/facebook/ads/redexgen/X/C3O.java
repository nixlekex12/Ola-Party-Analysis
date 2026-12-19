package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3O, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002 \u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "E", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class C3O<E> extends AbstractC30956o implements GV<E, CharSequence> {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ H0<E> A00;

    /* JADX WARN: Multi-variable type inference failed */
    public C3O(H0<? extends E> r2) {
        this.A00 = r2;
        super(1);
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 36);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{-66, 10, -2, -1, 9, -74, -39, 5, 2, 2, -5, -7, 10, -1, 5, 4, -65};
    }

    static {
        A02 = new String[]{"7n1nul8w2EAb09s1AdqamdfeGaXd5gmH", "GpiebuOGsEEpf3DqUf1vnefMt5fmLinC", "3DtaQpmEzd1vh6Dd0xbolmU65YZw1ev5", "PMz", "vDQxIfOJeMhAe5Bpktym5ncbe5w1slwK", "y6FPsneRxMisShL3HlOfhNVNBNHqoJdE", "9VnujNnVPcpXZRfqqPawBWWI7m", "6ZE8cL4JQOiVQwXvGO4YLo0pGNYShbf4"};
        A02();
    }

    private final CharSequence A00(E r5) {
        if (r5 != this.A00) goto L9;
        String r3 = A01(0, 17, 114);
    L5:
        String r4 = r3;
        String[] r2 = A02;
        String r1 = r2[4];
        String r6 = r2[1];
        if (r1.charAt(4) == r6.charAt(4)) goto L11;
        A02[6] = "J9NkCD6vznRVQZjZ9Dx0ZPV";
        return r4;
    L11:
        throw new RuntimeException();
    L9:
        r3 = String.valueOf(r5);
        goto L5
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.ads.redexgen.X.GV
    public final /* bridge */ /* synthetic */ CharSequence A8v(Object r2) {
        return A00(r2);
    }
}
