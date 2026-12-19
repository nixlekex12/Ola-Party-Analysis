package com.facebook.ads.internal.view;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.AbstractC3447Lo;
import com.facebook.ads.redexgen.X.C1P;
import com.facebook.ads.redexgen.X.C29551a;
import com.facebook.ads.redexgen.X.C29611g;
import com.facebook.ads.redexgen.X.C3460Mb;
import com.facebook.ads.redexgen.X.C3551Po;
import com.facebook.ads.redexgen.X.C3780Yn;
import com.facebook.ads.redexgen.X.EnumC3455Lw;
import com.facebook.ads.redexgen.X.JA;
import com.facebook.ads.redexgen.X.LD;
import com.facebook.ads.redexgen.X.M9;
import com.facebook.ads.redexgen.X.MA;
import com.facebook.ads.redexgen.X.MB;
import com.facebook.ads.redexgen.X.MC;
import com.facebook.ads.redexgen.X.ML;
import com.facebook.ads.redexgen.X.OI;
import com.facebook.ads.redexgen.X.ViewOnClickListenerC3652Tl;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FullScreenAdToolbar extends MB {
    public static byte[] A09;
    public static String[] A0A;
    public static final int A0B = 0;
    public static final int A0C = 0;
    public static final int A0D = 0;
    public static final int A0E = 0;
    public static final int A0F = 0;
    public M9 A00;
    public MA A01;
    public MA A02;
    public boolean A03;
    public final RelativeLayout A04;
    public final JA A05;
    public final MC A06;
    public final C3460Mb A07;
    public final C3551Po A08;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A09, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 113);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A09 = new byte[]{-26, 15, 18, 22, 8, -61, -28, 7, 56, 75, 86, 85, 88, 90, 6, 39, 74, 77, 72, 72, 69, 59, 58, 75};
    }

    static {
        A0A = new String[]{"elaUgpg", "xyZ5KhWZZkOCw26QnbyRE89VYXYHkT38", "j2Hg99bd5kkvFLrtwtqoGvtE7T", "FtK0h2Y990QReQxCoMrwn7Y", "09p430KvfvIa5D7TMMbG57be7BWhVuc0", "4K9Dg6G4rdQDm1ubILJxRl9GbBVTjarc", "MQsbPX4", "ODYsITK"};
        A03();
        int r2 = (int) (LD.A02 * 10.0f);
        A0B = r2;
        int r1 = (int) (LD.A02 * 16.0f);
        A0F = r1;
        A0D = r1 - r2;
        A0E = (r1 * 2) - r2;
        A0C = (int) (LD.A02 * 4.0f);
    }

    public FullScreenAdToolbar(C3780Yn r7, MC r8, JA r9, int r10) {
        super(r7);
        this.A01 = null;
        this.A03 = true;
        this.A06 = r8;
        this.A05 = r9;
        setGravity(16);
        C3460Mb r3 = new C3460Mb(r7, r10);
        this.A07 = r3;
        r3.setContentDescription(A02(0, 8, 50));
        r3.setActionClickListener(new ML(this));
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-2, -2);
        int r1 = A0D;
        r2.setMargins(r1, r1, A0E, r1);
        addView(r3, r2);
        RelativeLayout r4 = new RelativeLayout(r7);
        this.A04 = r4;
        LinearLayout.LayoutParams containerParams = new LinearLayout.LayoutParams(0, -2);
        containerParams.weight = 1.0f;
        C3551Po r5 = new C3551Po(r7);
        this.A08 = r5;
        AbstractC3447Lo.A0G(1006, r5);
        LinearLayout.LayoutParams toolbarActionViewParams = new LinearLayout.LayoutParams(-2, -2);
        toolbarActionViewParams.gravity = 17;
        r5.setLayoutParams(toolbarActionViewParams);
        r4.addView(r5);
        addView(r4, containerParams);
    }

    public FullScreenAdToolbar(C3780Yn r1, MC r2, JA r3, int r4, int r5) {
        this(r1, r2, r3, r4);
        A09(r1, r5);
    }

    public static /* synthetic */ MA A00(FullScreenAdToolbar r0) {
        return r0.A02;
    }

    public static /* synthetic */ C3460Mb A01(FullScreenAdToolbar r0) {
        return r0.A07;
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public final void A04() {
        MA r0 = this.A01;
        if (r0 == null) goto L6;
        this.A02 = r0;
        return;
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public final void A05() {
        this.A01 = getToolbarListener();
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public final void A06(C1P r6, boolean r7) {
        boolean r4 = this.A03;
        int r2 = r6.A04(r4);
        this.A08.A02(r6.A0A(r4), r2);
        this.A00.setIconColors(r2);
        this.A00.setContentDescription(A02(8, 9, 117));
        this.A07.A02(r6, r4, r7);
        if (r4 == false) goto L6;
        GradientDrawable r1 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1778384896, 0});
        r1.setCornerRadius(0.0f);
        AbstractC3447Lo.A0S(this, r1);
        AbstractC3447Lo.A0Q(this.A00, 0, -16777216, A0C);
        return;
    L6:
        AbstractC3447Lo.A0M(this, 0);
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public final boolean A07() {
        return this.A07.A03();
    }

    public final void A08(C29551a r4, String r5, int r6) {
        this.A07.setInitialUnskippableSeconds(r6);
        M9 r2 = this.A00;
        if (r2 == null) goto L6;
        r2.setAdDetails(r4, r5, this.A05, this.A06);
        return;
    }

    public final void A09(C3780Yn r6, int r7) {
        M9 r0 = this.A00;
        if (r0 == null) goto L5;
        AbstractC3447Lo.A0J(r0);
        this.A00.removeAllViews();
    L5:
        this.A00 = new M9(r6, r7);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-2, -1);
        int r1 = A0F;
        r4.setMargins(0, r1 / 2, r1 / 2, r1 / 2);
        addView(this.A00, r4);
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public View getDetailsContainer() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public int getToolbarActionMode() {
        return this.A07.getToolbarActionMode();
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public int getToolbarHeight() {
        return MB.A00;
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public MA getToolbarListener() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public void setAdReportingVisible(boolean r3) {
        M9 r1 = this.A00;
        if (r3 == false) goto L7;
        int r0 = 0;
    L5:
        r1.setVisibility(r0);
        return;
    L7:
        r0 = 8;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public void setCTAClickListener(View.OnClickListener r2) {
        this.A08.setOnClickListener(r2);
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public void setCTAClickListener(ViewOnClickListenerC3652Tl r5) {
        this.A08.setOnClickListener(OI.A03(r5, A02(17, 7, LocationRequest.PRIORITY_LOW_POWER)));
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public void setFullscreen(boolean r1) {
        this.A03 = r1;
    }

    public void setOnlyPageDetails(C29551a r2) {
        if (r2 == null) goto L5;
        this.A08.setPageDetails(r2);
        return;
    L5:
        this.A08.A01();
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public void setPageDetails(C29551a r4, String r5, int r6, C29611g r7) {
        this.A07.setInitialUnskippableSeconds(r6);
        this.A08.setPageDetails(r4);
        M9 r2 = this.A00;
        if (r2 == null) goto L6;
        r2.setAdDetails(r4, r5, this.A05, this.A06);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public void setPageDetailsVisible(boolean r6) {
        this.A04.removeAllViews();
        if (r6 == false) goto L9;
        RelativeLayout r4 = this.A04;
        C3551Po r3 = this.A08;
        if (A0A[4].charAt(4) != '3') goto L7;
        String[] r2 = A0A;
        r2[2] = "uYrc95dj4mq6YR3RipRhNZPjST";
        r2[3] = "ufyXPPKrvmASdIniU0CJIS9";
        r4.addView(r3);
        goto L9
    L7:
        throw new RuntimeException();
    L9:
        C3460Mb r5 = this.A07;
        String[] r7 = A0A;
        if (r7[2].length() == r7[3].length()) goto L13;
        A0A[1] = "RoBBOPMqmB8G6B1FErbRchWOJuWn3pgq";
        r5.setToolbarMessageEnabled(!r6);
        return;
    L13:
        r5.setToolbarMessageEnabled(!r6);
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public void setProgress(float r2) {
        this.A07.setProgress(r2);
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public void setProgressClickListener(View.OnClickListener r2) {
        this.A07.setProgressClickListener(r2);
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public void setProgressImage(EnumC3455Lw r2) {
        this.A07.setProgressImage(r2);
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public void setProgressImmediate(float r2) {
        this.A07.setProgressImmediate(r2);
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public void setProgressSpinnerInvisible(boolean r2) {
        this.A07.setProgressSpinnerInvisible(r2);
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public void setToolbarActionMessage(String r2) {
        this.A07.setToolbarMessage(r2);
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public void setToolbarActionMode(int r2) {
        this.A07.setToolbarActionMode(r2);
    }

    @Override // com.facebook.ads.redexgen.X.MB
    public void setToolbarListener(MA r1) {
        this.A02 = r1;
    }
}
