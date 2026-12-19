package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3926bm implements C0B {
    public static byte[] A01;
    public static String[] A02;
    public static final String A03 = null;
    public final ExecutorService A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private long A02(List<File> r6) {
        long r3 = 0;
        Iterator<File> r2 = r6.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r3 = r3 + r2.next().length();
        goto L4
    L6:
        return r3;
    }

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 54);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A01 = new byte[]{-104, -34, -25, -22, -104, -20, -22, -31, -27, -27, -31, -26, -33, -104, -37, -39, -37, -32, -35, -50, 23, 33, -50, 18, 19, 26, 19, 34, 19, 18, -50, 16, 19, 17, 15, 35, 33, 19, -50, 23, 34, -50, 19, 38, 17, 19, 19, 18, 33, -50, 17, 15, 17, 22, 19, -50, 26, 23, 27, 23, 34, -125, -95, -93, -88, -91, 96, -90, -87, -84, -91, 96, -10, 35, 35, 32, 35, -47, 21, 22, 29, 22, 37, 26, 31, 24, -47, 23, 26, 29, 22, -47};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A07(List<File> r11) {
        long r1 = A02(r11);
        int r5 = r11.size();
        Iterator<File> r9 = r11.iterator();
    L4:
        if (r9.hasNext() == false) goto L15;
        File r6 = r9.next();
        String[] r4 = A02;
        if (r4[5].length() == r4[1].length()) goto L14;
        String[] r7 = A02;
        r7[0] = "0WEexOrIiLXDlCjHBxNry1dxuPi8TFF2";
        r7[3] = "0ARlW4XVdH4TDXa7R7a2wpH1vFPRrHRN";
        if (A08(r6, r1, r5) == true) goto L4;
        long r3 = r6.length();
        if (r6.delete() == true) goto L11;
        Log.e(A03, A03(72, 20, 123) + r6 + A03(0, 19, 66));
        goto L4
    L11:
        r5 = r5 - 1;
        r1 = r1 - r3;
        Log.i(A03, A03(61, 11, 10) + r6 + A03(19, 42, 120));
        goto L4
    L14:
        throw new RuntimeException();
    }

    public abstract boolean A08(File r1, long r2, int r4);

    static {
        A02 = new String[]{"0PvfoUFANCVNmnYZfPoejD6ohCtuxysE", "CTVBuEwwodohpQOP7b4j4", "9BgxiAbaVpMmFPJgyPUrG0VpyjL4diCu", "0p8mXLPxFyBv4phdqx8YrWMD1W9nJbZf", "G0yvPsPNC2vYmeMn8hYLEKyQ1tXXfhoe", "IW3zcZDApc8b2NyXBv", "Oqr2oLquorC4BSN9LXFNL8a9XNzmbM1Z", "n"};
        A04();
        A03 = AbstractC3926bm.class.getSimpleName();
    }

    public AbstractC3926bm() {
        this.A00 = Executors.newSingleThreadExecutor();
    }

    public static /* synthetic */ void A05(AbstractC3926bm r0, File r1) throws IOException {
        r0.A06(r1);
    }

    private void A06(File r2) throws IOException {
        C0E.A03(r2);
        List<File> files = C0E.A01(r2.getParentFile());
        A07(files);
    }

    @Override // com.facebook.ads.redexgen.X.C0B
    public void AGh(final File r3) throws IOException {
        this.A00.submit(new C0F(this, r3));
    }
}
