package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3505Nu extends RelativeLayout {
    public static String[] A06;
    public final int A00;
    public final LinearLayout A01;
    public final C3881b3 A02;
    public final C3780Yn A03;
    public final J2 A04;
    public final MC A05;

    static {
        A06 = new String[]{"GfXFZtEZk1NZfob7Kzf1xTq0EESlD7si", "ewzI1iE8tF5Z2B86REyPWWZDw7DKLBH9", "kOyZSgqEibXIKTIW7tLvn8rBuxcmsyDd", "XpDxTY", "v6DhXkGtrQWw75h", "XA27k4WXBENWs2k6KViFhCSGxV0pMN8g", "cLUj8uWE8C4NOcjwK2waVMiWyPuWQVsm", ""};
    }

    public C3505Nu(C3780Yn r4, C3881b3 r5, J2 r6, MC r7, int r8, int r9) {
        super(r4);
        this.A03 = r4;
        this.A02 = r5;
        this.A04 = r6;
        this.A05 = r7;
        this.A00 = r8;
        LinearLayout r2 = new LinearLayout(r4);
        this.A01 = r2;
        A00();
        addView(r2, new FrameLayout.LayoutParams(-1, -1));
        setLayoutOrientation(r9);
    }

    private void A00() {
        int r5 = 0;
    L3:
        C3881b3 r3 = this.A02;
        if (A06[4].length() != 15) goto L6;
        String[] r2 = A06;
        r2[6] = "6kBjYVyQvbEVjVKJKeawSG2VEKMXDcJL";
        r2[5] = "aQimcOJmMOk7TFcbK4Cqi1kaRliNN4Qj";
        int i = r3.A0s();
        if (r5 >= i) goto L10;
        C3656Tp r6 = new C3656Tp(this.A03, this.A02.A0v(r5), this.A04, this.A05);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-1, -1);
        r4.weight = 1.0f;
        int r7 = C3656Tp.A0B;
        int r8 = C3656Tp.A0B;
        int r1 = C3656Tp.A0B;
        int i2 = C3656Tp.A0B;
        r4.setMargins(r7, r8, r1, i2);
        r6.setLayoutParams(r4);
        this.A01.addView(r6);
        r5 = r5 + 1;
        goto L3
    L10:
        return;
    L6:
        throw new RuntimeException();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration r2) {
        super.onConfigurationChanged(r2);
        setLayoutOrientation(r2.orientation);
    }

    private void setLayoutOrientation(int r8) {
        if (r8 != 1) goto L6;
        this.A01.setOrientation(1);
        LinearLayout r5 = this.A01;
        int r4 = this.A00;
        r5.setPadding(0, (int) (((double) r4) * 1.5d), 0, r4);
        return;
    L6:
        this.A01.setOrientation(0);
        LinearLayout r6 = this.A01;
        int r7 = this.A00;
        r6.setPadding(0, r7, 0, (int) (((double) r7) * 0.25d));
    }
}
