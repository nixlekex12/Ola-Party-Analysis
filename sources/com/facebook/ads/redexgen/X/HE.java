package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HE implements InterfaceC3966cc {
    public static boolean A06;
    public static byte[] A07;
    public static String[] A08;
    public final Rect A00;
    public final Rect A01;
    public final InterfaceC3968ce A02;
    public final WeakReference<View> A03;
    public final List<Rect> A04;
    public final List<Rect> A05;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 64);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A07 = new byte[]{-50, -52, -37, -86, -45, -48, -41, -71, -52, -54, -37};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final void A02(List<Rect> r6) {
        r6.clear();
        this.A04.clear();
        View r1 = this.A03.get();
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.getGlobalVisibleRect(this.A01) == true) goto L7;
        return;
    L7:
        if (this.A01.isEmpty() == true) goto L20;
        List<Rect> r4 = this.A04;
        Rect r3 = this.A01;
        String[] r2 = A08;
        String r5 = r2[2];
        String r0 = r2[6];
        if (r5.length() == r0.length()) goto L18;
        A08[4] = "LbYMkqiRG6i19Q3hsX";
        r4.add(r3);
        Iterator<InterfaceC3606Rr> r7 = this.A02.iterator();
        if (r7.hasNext() == false) goto L15;
        r7.next();
        throw new NullPointerException(A00(0, 11, 39));
    L15:
        r6.addAll(this.A04);
        return;
    L18:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final void A03(List<Rect> r5) {
        r5.clear();
        this.A05.clear();
        View r1 = this.A03.get();
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.getGlobalVisibleRect(this.A01) == true) goto L7;
        return;
    L7:
        if (this.A01.isEmpty() == true) goto L20;
        this.A05.add(this.A01);
        if (0 >= this.A02.size()) goto L13;
        this.A02.A5q(0);
        throw new NullPointerException(A00(0, 11, 39));
    L13:
        List<Rect> r3 = this.A05;
        String[] r2 = A08;
        String r4 = r2[2];
        String r0 = r2[6];
        if (r4.length() == r0.length()) goto L18;
        String[] r6 = A08;
        r6[2] = "LXhIn0ySVvfbhvFPsQzIW8Ps";
        r6[6] = "";
        r5.addAll(r3);
        return;
    L18:
        throw new RuntimeException();
    }

    static {
        A08 = new String[]{"IEiXcTkMIl1ap8Zf6qOVAjQ1rvSIicom", "QYAiQp9VSKIcO10LfC8C0oMZ52KCP", "5FnqVZjKRiUcCEiMettDGQkf", "eIcxxbRAXAOJgXUDruK", "Xqq5h503ORagU11Zkm", "kVW5mdc93LjiLmP7jOmm8EZ9ikbuw", "", "Pup9EGwYSaPQ0jjcMKTOfwULbNi8Bcjo"};
        A01();
    }

    public HE(View r2, InterfaceC3968ce r3) {
        this.A04 = new LinkedList();
        this.A05 = new ArrayList();
        this.A01 = new Rect();
        this.A00 = new Rect();
        this.A03 = new WeakReference(r2);
        this.A02 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3966cc
    public final void A8O(List<Rect> outList) {
        if (A06 == false) goto L6;
        A03(outList);
        return;
    L6:
        A02(outList);
    }
}
