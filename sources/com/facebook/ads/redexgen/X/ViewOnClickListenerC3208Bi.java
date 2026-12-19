package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ViewOnClickListenerC3208Bi extends UT implements View.OnClickListener, View.OnTouchListener {
    public static int A09;
    public static int A0A;
    public static int A0B;
    public static int A0C;
    public static int A0D;
    public static byte[] A0E;
    public static String[] A0F;
    public int A00;
    public int A01;
    public JA A02;
    public boolean A03;
    public final int A04;
    public final Handler A05;
    public final InputMethodManager A06;
    public final Runnable A07;
    public final String A08;

    public static String A05(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0E, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 39);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A09() {
        A0E = new byte[]{18, 29, 24, 18, 26, 46, 2, 30, 4, 3, 18, 20, 50, 62, 60, 127, 55, 48, 50, 52, 51, 62, 62, 58, 127, 48, 53, 34, 127, 51, 48, Utf8.REPLACEMENT_BYTE, Utf8.REPLACEMENT_BYTE, 52, 35, 127, 50, 61, 56, 50, 58, 52, 53, 46, 34, 32, 99, 43, 44, 46, 40, 47, 34, 34, 38, 99, 44, 41, 62, 99, 36, 35, 57, 40, Utf8.REPLACEMENT_BYTE, 62, 57, 36, 57, 36, 44, 33, 99, 46, 33, 36, 46, 38, 40, 41, 91, 87, 85, 22, 94, 89, 91, 93, 90, 87, 87, 83, 22, 89, 92, 75, 22, 86, 89, 76, 81, 78, 93, 22, 89, 92, 103, 91, 84, 81, 91, 83, 88, 95, 65, 68, 69, 110, 92, 84, 69, 89, 94, 85, 4, 2, 20, 3, 46, 19, 4, 23, 23, 20, 3, 20, 21, 46, 18, 29, 24, 18, 26, 46, 24, 16, 19, 46, 18, 29, 24, 18, 26, 2, 20, 18, 4, 19, 62, 3, 20, 7, 7, 4, 19, 4, 5, 62, 2, 13, 8, 2, 10, 62, 8, 0, 3, 62, 21, 24, 17, 8, 15, 6};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.UT
    public final void A0F() {
        AbstractC3447Lo.A0M(this, 1610612736);
        setPadding(getResources().getConfiguration().orientation);
        GradientDrawable r5 = new GradientDrawable();
        int r4 = A0A;
        r5.setCornerRadii(new float[]{r4, r4, r4, r4, 0.0f, 0.0f, 0.0f, 0.0f});
        r5.setColor(-1);
        this.A0B.setBackground(r5);
        this.A0B.setOnTouchListener(new ME());
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -2);
        r1.addRule(10);
        addView(this.A0B, r1);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -2);
        r2.addRule(3, this.A0B.getId());
        r2.addRule(12);
        this.A0E.setBackgroundColor(-1);
        addView(this.A0E, r2);
        this.A0E.setOnTouchListener(this);
        setOnClickListener(this);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, (int) (LD.A02 * 2.0f));
        r3.addRule(3, this.A0B.getId());
        this.A0C.setProgress(0);
        addView(this.A0C, r3);
        A06();
        this.A0A.A3U(this, new RelativeLayout.LayoutParams(-1, -1));
    }

    static {
        A0F = new String[]{"vfTLnFhfSR04yeCwpvXggcuo0R5", "ZWqkUfXAT4shJrSnLwE7AR", "uDvCFU1cpeIDU20c5XpSWP5NsJK", "LZCc6xsCgIvsqlWtLYm2xpoo9wVjlUK6", "XWtwisYBczvYKAmZU1o9rLXCsVE6mj6U", "L5HF9ROWNN8fhzCl", "opMnHAf4pzNwIHSRqseTLBuOcV2JnA3E", "J4YnYXEx7z1RD4kZFuYo5ZRCwoH6qkZ0"};
        A09();
        A0B = 450;
        A09 = 500;
        A0A = 50;
        A0D = 450;
        A0C = 150;
    }

    public ViewOnClickListenerC3208Bi(C5V r4, C3780Yn r5, J2 r6, MC r7, String r8, int r9) {
        super(r4, r5, r6, r7);
        this.A00 = 0;
        this.A01 = 0;
        this.A03 = false;
        this.A07 = new MF(this);
        this.A08 = r8;
        this.A05 = new Handler(Looper.getMainLooper());
        this.A06 = (InputMethodManager) r5.getSystemService(A05(112, 12, 22));
        this.A04 = r9;
    }

    public static /* synthetic */ int A00(ViewOnClickListenerC3208Bi r0) {
        return r0.A04;
    }

    public static /* synthetic */ int A01(ViewOnClickListenerC3208Bi r0) {
        return r0.A00;
    }

    public static /* synthetic */ int A02(ViewOnClickListenerC3208Bi r2) {
        int r1 = r2.A00;
        r2.A00 = r1 + 1;
        return r1;
    }

    public static /* synthetic */ Handler A03(ViewOnClickListenerC3208Bi r0) {
        return r0.A05;
    }

    public static /* synthetic */ Runnable A04(ViewOnClickListenerC3208Bi r0) {
        return r0.A07;
    }

    private void A06() {
        AbstractC3447Lo.A0M(this, 1610612736);
    }

    private void A07() {
        if (this.A08 != null) goto L6;
        return;
    L6:
        if (AdPlacementType.BANNER.name().equals(this.A08) == false) goto L10;
        this.A07.A0P(A05(12, 31, 118), null);
        return;
    L10:
        if (AdPlacementType.NATIVE.name().equals(this.A08) == false) goto L12;
        this.A07.A0P(A05(80, 32, 31), null);
        return;
    L12:
        String r5 = AdPlacementType.INTERSTITIAL.name();
        String r4 = this.A08;
        if (A0F[4].charAt(16) == 's') goto L26;
        String[] r2 = A0F;
        r2[2] = "8IzRIUJb9efYPKAtJhwGPycbwOZ";
        r2[0] = "TYtUym7r2NCZhHy5XAtvyYbKtYz";
        if (r5.equals(r4) == false) goto L17;
        this.A07.A0P(A05(43, 37, 106), null);
        return;
    L17:
        AdPlacementType r6 = AdPlacementType.REWARDED_VIDEO;
        if (A0F[1].length() == 22) goto L22;
        A0F[4] = "SFf1ftnlqD0kN47UujIaTMcIpRdH9pNa";
        if (r6.name().equals(this.A08) == false) goto L29;
    L21:
        this.A07.A0P(QP.A04.A02(), null);
        return;
    L29:
        return;
    L22:
        A0F[5] = "xl3LAAZMJtlBjKhfgYaNvWZdB";
        if (r6.name().equals(this.A08) == true) goto L21;
        return;
    L26:
        throw new RuntimeException();
    }

    private void A08() {
        AbstractC3447Lo.A0M(this, 0);
    }

    public static /* synthetic */ void A0A(ViewOnClickListenerC3208Bi r0) {
        r0.A06();
    }

    public static /* synthetic */ boolean A0B(View r0, MotionEvent r1) {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.UT
    public final NS A0E() {
        return new UX(this);
    }

    @Override // com.facebook.ads.redexgen.X.UT
    public final void A0G() {
        A08();
        this.A07.A0J().overridePendingTransition(0, 0);
        TranslateAnimation r2 = new TranslateAnimation(0.0f, 0.0f, 0.0f, Resources.getSystem().getDisplayMetrics().heightPixels);
        r2.setDuration(A09);
        r2.setFillAfter(true);
        r2.setAnimationListener(new MH(this));
        startAnimation(r2);
    }

    @Override // com.facebook.ads.redexgen.X.UT
    public final void A0H(String r5) {
        if (this.A04 > 0) goto L5;
        return;
    L5:
        if (this.A03 == true) goto L14;
        this.A03 = true;
        this.A05.removeCallbacksAndMessages(null);
        Map<String, String> r3 = new C3493Ni().A03(null).A02(null).A05();
        r3.put(A05(0, 12, 86), r5);
        JA r1 = this.A02;
        if (r1 == null) goto L9;
        r1.A04(J9.A0J, r3);
    L9:
        A07();
        this.A09.A9j(this.A04, r3);
        if (C3369Ih.A20(this.A08) == false) goto L15;
        HashMap r2 = new HashMap();
        r2.put(AbstractC3913bZ.A03, Boolean.TRUE.toString());
        r2.put(AbstractC3913bZ.A04, Boolean.TRUE.toString());
        r2.put(AbstractC3913bZ.A05, Boolean.TRUE.toString());
        this.A09.A9s(this.A04, r2);
        return;
    L15:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.UT, com.facebook.ads.redexgen.X.MD
    public final void A9Q(Intent r4, Bundle r5, C5V r6) {
        super.A9Q(r4, r5, r6);
        this.A02 = new JA(this.A04, this.A09);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        A08();
        TranslateAnimation r2 = new TranslateAnimation(0.0f, 0.0f, Resources.getSystem().getDisplayMetrics().heightPixels, 0.0f);
        r2.setDuration(A0B);
        r2.setFillAfter(true);
        r2.setAnimationListener(new MG(this));
        startAnimation(r2);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        A0G();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        KL.A00(th, this);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration r2) {
        super.onConfigurationChanged(r2);
        setPadding(r2.orientation);
    }

    @Override // com.facebook.ads.redexgen.X.UT, com.facebook.ads.redexgen.X.MD
    public final void onDestroy() {
        super.onDestroy();
        this.A05.removeCallbacksAndMessages(null);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r5, MotionEvent r6) {
        switch(r6.getActionMasked()) {
            case 0: goto L13;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        int r3 = this.A01;
        String[] r2 = A0F;
        String r1 = r2[7];
        String r4 = r2[6];
        if (r1.charAt(9) != r4.charAt(9)) goto L9;
        A0F[4] = "Huh8TFUZudwEPF459QqvFaUogfM154L9";
        int r7 = r3 + 1;
        this.A01 = r7;
        if (r7 < 5) goto L27;
        A0H(A05(124, 30, 86));
        return false;
    L27:
        return false;
    L9:
        throw new RuntimeException();
    L13:
        InputMethodManager r8 = this.A06;
        if (A0F[3].charAt(27) == 'j') goto L21;
        A0F[3] = "Hgev4doSvbcbElmdNlOVsn7Rf5RjbGzx";
        if (r8 == null) goto L29;
    L17:
        boolean r9 = r8.isAcceptingText();
        if (A0F[1].length() != 22) goto L20;
        A0F[4] = "madM7u7tjAexKCWlkxQmLTMOJOLS0YZT";
        if (r9 == false) goto L31;
        A0H(A05(154, 30, 70));
        return false;
    L31:
        return false;
    L20:
        throw new RuntimeException();
    L29:
        return false;
    L21:
        String[] r10 = A0F;
        r10[2] = "qGqyMKbBFDFRjfgCXxgALDISrIL";
        r10[0] = "EN7i1IUPYbUCnP9fW5N1h9YqXh6";
        if (r8 != null) goto L17;
        return false;
    }

    private void setPadding(int r3) {
        if (r3 != 2) goto L6;
        setPadding(0, A0C, 0, 0);
        return;
    L6:
        setPadding(0, A0D, 0, 0);
    }
}
