package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FS extends AbstractC3883b5 implements Serializable {
    public static byte[] A00 = null;
    public static String[] A01 = null;
    public static final long serialVersionUID = 2751287062553772011L;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 1);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A00 = new byte[]{123, 108, 126, 104, 123, 109, 108, 109, 86, 127, 96, 109, 108, 102};
    }

    static {
        A01 = new String[]{"lNfLNH12lo092G91EOzeY1GmrD7sd3LT", "IfriMLumcJB6cDz8CdV53z8mw", "VqAXCxmiQObdbt99qEtF0Khtp", "Er74lg0w9IOdrBN2LYFe3VajafM65LKV", "PApxnlfYZYjRi2lMOUBi6X3WbwZz37rL", "HRTNeezFOCXWn2GXnxOdBfrunSk2O2aN", "VET24gqvkOE8n1LMNVzexbAvR8qySpIp", "2OknKa0ZFArae7oBhfBaswv35Z02O68Z"};
        A04();
    }

    public FS(List<C1G> r1) {
        super(r1);
    }

    public static FS A02(JSONObject r2, C3780Yn r3) {
        FS r4 = new FS(AbstractC3883b5.A08(r2, r3, new C3878b0()));
        r4.A16(r2);
        r4.A0b(A03(0, 14, 8));
        return r4;
    }

    @Override // com.facebook.ads.redexgen.X.C1F
    public final int A0F() {
        if (A0i() == false) goto L11;
        String[] r2 = A01;
        String r1 = r2[2];
        String r0 = r2[1];
        if (r1.length() != r0.length()) goto L7;
        A01[3] = "Avc54I4RohpfVXuEjhFSHVQISVBIYsCd";
        return 3;
    L7:
        throw new RuntimeException();
    L11:
        if (A0x().A0D().A06() == null) goto L14;
        return 1;
    L14:
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.C1F
    public final int A0G() {
        return A0x().A0D().A04();
    }
}
