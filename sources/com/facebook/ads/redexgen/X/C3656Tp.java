package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3656Tp extends AbstractC29852e {
    public static byte[] A07;
    public static final int A08 = 0;
    public static final int A09 = 0;
    public static final int A0A = 0;
    public static final int A0B = 0;
    public static final int A0C = 0;
    public final LinearLayout A00;
    public final RelativeLayout A01;
    public final AbstractC3883b5 A02;
    public final C3780Yn A03;
    public final J2 A04;
    public final C3439Lg A05;
    public final MC A06;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 50);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A05() {
        RelativeLayout r5 = new RelativeLayout(this.A03);
        O3 r10 = new O3(this.A03);
        AsyncTaskC3657Tq r0 = new AsyncTaskC3657Tq(r10, this.A03);
        int r3 = A0C;
        r0.A05(r3, r3).A07(this.A02.A10().A01());
        r10.setFullCircleCorners(true);
        AbstractC3447Lo.A0M(r10, 0);
        AbstractC3447Lo.A0K(r10);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(r3, r3);
        int r4 = A0B;
        r1.setMargins(r4, r4, r4, r4);
        r1.addRule(14);
        r5.addView(r10, r1);
        TextView r11 = new TextView(this.A03);
        AbstractC3447Lo.A0K(r11);
        r11.setTextColor(this.A02.A0w().A01().A06(true));
        r11.setText(this.A02.A0x().A0E().A06());
        r11.setGravity(17);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, -2);
        r6.addRule(14);
        r6.addRule(3, r10.getId());
        r5.addView(r11, r6);
        LinearLayout r7 = new LinearLayout(this.A03);
        AbstractC3447Lo.A0K(r7);
        r7.setOrientation(0);
        r7.setGravity(17);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-1, -2);
        r9.setMargins(r4, 0, r4, r4);
        r9.addRule(14);
        r9.addRule(3, r11.getId());
        r5.addView(r7, r9);
        O5 r12 = new O5(this.A03, A0A, 5, A09, -1);
        r12.setGravity(16);
        r7.addView(r12, new LinearLayout.LayoutParams(-2, -1));
        TextView r8 = new TextView(this.A03);
        r8.setTextColor(this.A02.A0w().A01().A06(true));
        r8.setGravity(16);
        r8.setIncludeFontPadding(false);
        AbstractC3447Lo.A0X(r8, false, 14);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-2, -1);
        r2.leftMargin = A08;
        r7.addView(r8, r2);
        if (TextUtils.isEmpty(this.A02.A0x().A0E().A03()) == false) goto L7;
        r7.setVisibility(8);
    L5:
        TextView r13 = new TextView(this.A03);
        r13.setTextColor(this.A02.A0w().A01().A06(true));
        r13.setText(this.A02.A0x().A0E().A01());
        r13.setGravity(17);
        r13.setPadding(r4, r4, r4, r4);
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-1, -2);
        r14.addRule(14);
        r14.addRule(3, r7.getId());
        r5.addView(r13, r14);
        LinearLayout.LayoutParams r15 = new LinearLayout.LayoutParams(-1, -1);
        r15.gravity = 4;
        r15.weight = 0.8f;
        this.A00.addView(r5, r15);
        return;
    L7:
        r7.setVisibility(0);
        r12.setRating(Float.parseFloat(this.A02.A0x().A0E().A03()));
        if (this.A02.A0x().A0E().A02() == null) goto L5;
        r8.setText(A03(0, 1, 20) + NumberFormat.getNumberInstance().format(Integer.parseInt(this.A02.A0x().A0E().A02())) + A03(1, 1, 41));
        goto L5
    }

    public static void A06() {
        A07 = new byte[]{110, -124};
    }

    static {
        A06();
        A0B = (int) (AbstractC29852e.A08 * 12.0f);
        A0C = (int) (AbstractC29852e.A08 * 84.0f);
        A0A = (int) (AbstractC29852e.A08 * 14.0f);
        A08 = (int) (AbstractC29852e.A08 * 8.0f);
        A09 = AbstractC29962p.A01(-1, 77);
    }

    public C3656Tp(C3780Yn r5, AbstractC3883b5 r6, J2 r7, MC r8) {
        super(r5);
        C3439Lg r0 = new C3439Lg();
        this.A05 = r0;
        this.A03 = r5;
        this.A02 = r6;
        this.A04 = r7;
        this.A06 = r8;
        r0.A05();
        setRadius(20.0f);
        setMaxCardElevation(75.0f);
        RelativeLayout r3 = new RelativeLayout(r5);
        this.A01 = r3;
        OA.A00(r5, r3, r6.A0x().A0D().A07());
        LinearLayout r2 = new LinearLayout(r5);
        this.A00 = r2;
        r2.setOrientation(1);
        A05();
        A04();
        r3.addView(r2, new RelativeLayout.LayoutParams(-1, -1));
        addView(r3, new FrameLayout.LayoutParams(-1, -1));
    }

    private void A04() {
        ViewOnClickListenerC3652Tl r4 = new ViewOnClickListenerC3652Tl(this.A03, QP.A04.A02(), this.A02.A0w().A01(), this.A02.A0x().A0F().A06(), this.A04, this.A06, null, this.A05, this.A02.A0y());
        r4.setViewShowsOverMedia(true);
        AbstractC3447Lo.A0G(1001, r4);
        r4.setCta(this.A02.A0x().A0F(), this.A02.A12(), new HashMap(), null);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-1, -2);
        int r1 = A0B;
        r4.setPadding(r1, r1, r1, r1);
        r2.setMargins(r1, r1, r1, r1 * 2);
        this.A00.addView(r4, r2);
    }
}
