package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Iterator;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class N6 extends LinearLayout {
    public static final int A03 = 0;
    public static final int A04 = 0;
    public static final int A05 = 0;
    public final C2W A00;
    public final C3780Yn A01;
    public final InterfaceC3475Mq A02;

    static {
        A03 = (int) (LD.A02 * 40.0f);
        A04 = (int) (LD.A02 * 20.0f);
        A05 = (int) (LD.A02 * 10.0f);
    }

    public N6(C3780Yn r7, C2W r8, InterfaceC3475Mq r9, EnumC3455Lw r10) {
        this(r7, r8, r9, null, r10);
    }

    public N6(C3780Yn r8, C2W r9, InterfaceC3475Mq r10, String r11, EnumC3455Lw r12) {
        super(r8);
        this.A01 = r8;
        this.A00 = r9;
        this.A02 = r10;
        setOrientation(1);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, -2);
        if (TextUtils.isEmpty(r11) == true) goto L6;
        View r4 = A01(r11);
        r4.setPadding(0, 0, 0, 0);
        View r1 = new View(getContext());
        r1.setLayoutParams(new LinearLayout.LayoutParams(-1, 1));
        AbstractC3447Lo.A0M(r1, -10459280);
        addView(r4, r3);
        addView(r1);
    L6:
        if (TextUtils.isEmpty(r9.A03()) == true) goto L8;
        View r2 = A00(r12, r9.A03());
        int r0 = A05;
        r2.setPadding(0, r0, 0, r0);
        addView(r2, r3);
    L8:
        NC r5 = A03();
        r5.setPadding(0, A05, 0, 0);
        addView(r5, r3);
    }

    private View A00(EnumC3455Lw r9, String r10) {
        ImageView r7 = new ImageView(getContext());
        r7.setColorFilter(-10459280);
        int r0 = A04;
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(r0, r0);
        r6.gravity = 16;
        r7.setImageBitmap(AbstractC3456Lx.A01(r9));
        TextView r5 = new TextView(getContext());
        AbstractC3447Lo.A0X(r5, true, 14);
        r5.setTextColor(-10459280);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, -2);
        r5.setText(r10);
        r5.setPadding(A05, 0, 0, 0);
        r5.setFocusable(true);
        LinearLayout r1 = new LinearLayout(getContext());
        r1.setOrientation(0);
        r1.addView(r7, r6);
        r1.addView(r5, r3);
        return r1;
    }

    private View A01(String r10) {
        ImageView r7 = new ImageView(getContext());
        r7.setColorFilter(-10459280);
        r7.setImageBitmap(AbstractC3456Lx.A01(EnumC3455Lw.A09));
        int r1 = A05;
        r7.setPadding(0, r1, r1 * 2, r1);
        int r8 = A03;
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(r8, r8);
        r7.setOnClickListener(new N4(this));
        TextView titleView = new TextView(getContext());
        titleView.setGravity(17);
        titleView.setText(r10);
        AbstractC3447Lo.A0X(titleView, true, 16);
        titleView.setTextColor(-14934495);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-1, -2);
        r2.setMargins(0, 0, r8, 0);
        r2.gravity = 17;
        LinearLayout r0 = new LinearLayout(getContext());
        r0.setOrientation(0);
        r0.addView(r7, r5);
        r0.addView(titleView, r2);
        return r0;
    }

    public static /* synthetic */ InterfaceC3475Mq A02(N6 r0) {
        return r0.A02;
    }

    private NC A03() {
        NC r5 = new NC(this.A01);
        Iterator<C2W> r4 = this.A00.A05().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        C2W r3 = r4.next();
        C3477Ms r2 = new C3477Ms(this.A01);
        r2.setData(r3.A04(), null);
        r2.setOnClickListener(new N5(this, r2, r3));
        r5.addView(r2);
        goto L4
    L6:
        return r5;
    }
}
