package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3460Mb extends LinearLayout {
    public static String[] A07;
    public static final int A08 = 0;
    public static final int A09 = 0;
    public static final int A0A = 0;
    public int A00;
    public boolean A01;
    public final ImageView A02;
    public final LinearLayout A03;
    public final TextView A04;
    public final C3780Yn A05;
    public final C3504Nt A06;

    static {
        A07 = new String[]{"RdKbZKE5ShqjtspsYuId0BpVT", "jFs6Ox2yxsj", "", "O0DGVMIkWcl", "ZjYxtVw01iwSMNXN0b17Jtyc9gHU9Z2d", "b1LSaO6GQJOSELIr8C99", "", "wukZGaaSm"};
        A08 = (int) (LD.A02 * 15.0f);
        A09 = (int) (LD.A02 * 10.0f);
        A0A = (int) (LD.A02 * 44.0f);
    }

    public C3460Mb(C3780Yn r5, int r6) {
        super(r5);
        this.A01 = false;
        this.A05 = r5;
        ImageView r0 = new ImageView(r5);
        this.A02 = r0;
        int r2 = A09;
        r0.setPadding(r2, r2, r2, r2);
        C3504Nt r1 = new C3504Nt(r5);
        this.A06 = r1;
        r1.setProgress(0.0f);
        r1.setPadding(r2, r2, r2, r2);
        this.A04 = new TextView(r5);
        setOrientation(0);
        this.A03 = new LinearLayout(r5);
        this.A00 = r6;
        A00();
    }

    private void A00() {
        setToolbarActionMode(this.A00);
        ViewGroup.LayoutParams r5 = new LinearLayout.LayoutParams(-2, -2);
        setGravity(17);
        int r0 = A0A;
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(r0, r0);
        AbstractC3447Lo.A0X(this.A04, true, 16);
        this.A04.setTextColor(-1);
        this.A04.setVisibility(8);
        this.A03.addView(this.A02, r6);
        this.A03.addView(this.A06, r6);
        addView(this.A03, r5);
        LinearLayout.LayoutParams actionTextLayoutParams = new LinearLayout.LayoutParams(-2, -2);
        actionTextLayoutParams.gravity = 17;
        addView(this.A04, actionTextLayoutParams);
    }

    private void A01() {
        C3504Nt r1 = this.A06;
        int r0 = this.A00;
        int r5 = 8;
        if (r0 == 2) goto L6;
        if (r0 == 6) goto L6;
        int r2 = 8;
    L8:
        r1.setVisibility(r2);
        ImageView r3 = this.A02;
        int r4 = this.A00;
        if (r4 != 5) goto L13;
        r5 = 4;
    L11:
        r3.setVisibility(r5);
        return;
    L13:
        if (r4 == 2) goto L11;
        if (r4 == 6) goto L11;
        r5 = 0;
    L6:
        if (this.A01 == false) goto L17;
        r2 = 4;
        goto L8
    L17:
        r2 = 0;
        goto L8
    }

    public final void A02(C1P r5, boolean r6, boolean r7) {
        int r3 = r5.A04(r6);
        C3504Nt r1 = this.A06;
        int accentColor = AbstractC29962p.A01(r3, 77);
        r1.A02(accentColor, r3, 110);
        this.A02.setColorFilter(r3);
        if (r7 == false) goto L6;
        TextView r2 = this.A04;
        int accentColor2 = AbstractC29962p.A01(-1, 110);
        r2.setTextColor(accentColor2);
        return;
    L6:
        this.A04.setTextColor(r3);
    }

    public final boolean A03() {
        return !this.A04.getText().toString().isEmpty();
    }

    public final boolean A04() {
        int r1 = this.A00;
        if (r1 != 2) goto L5;
    L8:
        return false;
    L5:
        if (r1 == 4) goto L8;
        return true;
    }

    public int getToolbarActionMode() {
        return this.A00;
    }

    public void setActionClickListener(View.OnClickListener r1) {
        setOnClickListener(r1);
    }

    public void setInitialUnskippableSeconds(int r2) {
        if (r2 <= 0) goto L5;
        setToolbarActionMode(2);
        return;
    }

    public void setProgress(float r2) {
        this.A06.setProgressWithAnimation(r2);
    }

    public void setProgressClickListener(View.OnClickListener r2) {
        this.A06.setOnClickListener(r2);
    }

    public void setProgressImage(EnumC3455Lw r2) {
        this.A06.setImage(r2);
    }

    public void setProgressImmediate(float r2) {
        this.A06.clearAnimation();
        this.A06.setProgress(r2);
    }

    public void setProgressSpinnerInvisible(boolean r1) {
        this.A01 = r1;
        A01();
    }

    public void setToolbarActionMode(int r6) {
        this.A05.A0E().ADK(r6);
        this.A00 = r6;
        A01();
        setVisibility(0);
        if (Build.VERSION.SDK_INT < 16) goto L5;
        this.A02.setImageAlpha(255);
    L5:
        ImageView r1 = this.A02;
        int r0 = A09;
        r1.setPadding(r0, r0, r0, r0);
        switch(r6) {
            case 0: goto L24;
            case 1: goto L23;
            case 2: goto L7;
            case 3: goto L22;
            case 4: goto L21;
            case 5: goto L20;
            case 6: goto L19;
            case 7: goto L13;
            default: goto L7;
        };
    L7:
        EnumC3455Lw r4 = EnumC3455Lw.A0F;
    L8:
        this.A02.setImageBitmap(AbstractC3456Lx.A01(r4));
        if (r6 != 1) goto L12;
        AbstractC3447Lo.A0G(1005, this.A02);
        return;
    L12:
        AbstractC3447Lo.A0G(1002, this.A02);
        return;
    L13:
        r4 = EnumC3455Lw.A0F;
        if (Build.VERSION.SDK_INT < 16) goto L16;
        this.A02.setImageAlpha(110);
    L16:
        ImageView r3 = this.A02;
        if (A07[4].charAt(13) == 'C') goto L26;
        String[] r2 = A07;
        r2[6] = "";
        r2[2] = "";
        int r5 = A08;
        r3.setPadding(r5, r5, r5, r5);
        goto L8
    L26:
        throw new RuntimeException();
    L19:
        r4 = EnumC3455Lw.A0F;
        goto L8
    L20:
        r4 = EnumC3455Lw.A0F;
        goto L8
    L21:
        r4 = EnumC3455Lw.A0F;
        this.A02.setVisibility(8);
        setVisibility(8);
        goto L8
    L22:
        r4 = EnumC3455Lw.A0O;
        goto L8
    L23:
        r4 = EnumC3455Lw.A0V;
        goto L8
    L24:
        r4 = EnumC3455Lw.A0F;
        goto L8
    }

    public void setToolbarMessage(String r3) {
        this.A04.setText(r3);
        TextView r1 = this.A04;
        if (TextUtils.isEmpty(r3) == false) goto L7;
        int r0 = 8;
    L5:
        r1.setVisibility(r0);
        return;
    L7:
        r0 = 0;
        goto L5
    }

    public void setToolbarMessageEnabled(boolean r3) {
        TextView r1 = this.A04;
        if (r3 == false) goto L7;
        int r0 = 0;
    L5:
        r1.setVisibility(r0);
        return;
    L7:
        r0 = 4;
        goto L5
    }
}
