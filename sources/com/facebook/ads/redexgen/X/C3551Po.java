package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Po, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3551Po extends LinearLayout {
    public static final int A04 = 0;
    public static final int A05 = 0;
    public TextView A00;
    public TextView A01;
    public O3 A02;
    public final C3780Yn A03;

    static {
        A04 = (int) (LD.A02 * 32.0f);
        A05 = (int) (LD.A02 * 8.0f);
    }

    public C3551Po(C3780Yn r1) {
        super(r1);
        this.A03 = r1;
        A00(r1);
    }

    private final void A00(C3780Yn r8) {
        setGravity(16);
        O3 r0 = new O3(r8);
        this.A02 = r0;
        r0.setFullCircleCorners(true);
        int r1 = A04;
        LinearLayout.LayoutParams pageImageViewParams = new LinearLayout.LayoutParams(r1, r1);
        pageImageViewParams.setMargins(0, 0, A05, 0);
        addView(this.A02, pageImageViewParams);
        LinearLayout pageInfoView = new LinearLayout(r8);
        pageInfoView.setOrientation(1);
        this.A00 = new TextView(r8);
        ViewGroup.LayoutParams r2 = new LinearLayout.LayoutParams(-1, -2);
        AbstractC3447Lo.A0X(this.A00, true, 16);
        this.A00.setEllipsize(TextUtils.TruncateAt.END);
        this.A00.setSingleLine(true);
        TextView r3 = new TextView(r8);
        this.A01 = r3;
        AbstractC3447Lo.A0X(r3, false, 14);
        pageInfoView.addView(this.A00);
        pageInfoView.addView(this.A01);
        addView(pageInfoView, r2);
    }

    public final void A01() {
        this.A02.setImageBitmap(null);
        this.A00.setText("");
        this.A01.setText("");
    }

    public final void A02(int r2, int r3) {
        this.A00.setTextColor(r2);
        this.A01.setTextColor(r3);
    }

    public void setPageDetails(C29551a r4) {
        AsyncTaskC3657Tq r1 = new AsyncTaskC3657Tq(this.A02, this.A03);
        int r0 = A04;
        r1.A05(r0, r0);
        r1.A07(r4.A01());
        this.A00.setText(r4.A02());
        this.A01.setText(r4.A03());
    }
}
