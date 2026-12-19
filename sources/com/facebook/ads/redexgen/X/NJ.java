package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NJ extends LinearLayout {
    public static byte[] A0E;
    public static String[] A0F;
    public static final int A0G = 0;
    public static final int A0H = 0;
    public static final Uri A0I = null;
    public static final View.OnTouchListener A0J = null;
    public ImageView A00;
    public ImageView A01;
    public ImageView A02;
    public ImageView A03;
    public LinearLayout A04;
    public NI A05;
    public NP A06;
    public String A07;
    public boolean A08;
    public final float A09;
    public final WebView A0A;
    public final C3780Yn A0B;
    public final NT A0C;
    public final boolean A0D;

    public static String A06(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A0E, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] ^ r6) ^ 39);
        String[] r2 = A0F;
        String r1 = r2[3];
        String r9 = r2[1];
        if (r1.charAt(13) == r9.charAt(13)) goto L9;
        String[] r10 = A0F;
        r10[6] = "2vQcPj1ELj1bu";
        r10[0] = "7aOELiI6quiDs";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A0A() {
        A0E = new byte[]{80, 115, 113, 121, 27, 52, 55, 43, 61, 39, 14, 19, 22, 0, 19, 5, 14, 49, 36, 47, 97, 47, 32, 53, 40, 55, 36, 97, 35, 51, 46, 54, 50, 36, 51, 5, 6, 11, 17, 16, 94, 6, 8, 5, 10, 15, 18, 29, 23, 1, 28, 26, 23, 93, 26, 29, 7, 22, 29, 7, 93, 18, 16, 7, 26, 28, 29, 93, 37, 58, 54, 36, 27, 23, 21, 86, 25, 22, 28, 10, 23, 17, 28, 86, 27, 16, 10, 23, 21, 29, 80, 76, 76, 72, 2, 23, 23, 79, 79, 79, 22, 94, 89, 91, 93, 90, 87, 87, 83, 22, 91, 87, 85};
    }

    static {
        A0F = new String[]{"knq4crm7fvqQP", "POuWJNR6FFtqsTvB6KeDXgsqVDDrfXB5", "10LYd3PkBnL3JTlwXO74lkb8laVhyfxM", "yGvyB2PsIdOlgSHN7xWAdIyeKrkcUuSJ", "30OsfDGqNeLBXhmKwxFpv8WuoKRgKdOB", "v4mwmIuaROl", "LuFvPWZsJ2RrZ", "py7QobRXpH9AZVstdVJJOkEIejHuBaN9"};
        A0A();
        A0G = Color.rgb(224, 224, 224);
        A0I = AbstractC3431Ky.A00(A06(90, 23, 31));
        A0J = new ND();
        A0H = Color.argb(34, 0, 0, 0);
    }

    public NJ(C3780Yn r2, WebView r3) {
        this(r2, r3, false);
    }

    public NJ(C3780Yn r2, WebView r3, boolean r4) {
        super(r2);
        this.A09 = getResources().getDisplayMetrics().density;
        this.A0C = new U3(this);
        this.A0A = r3;
        this.A0B = r2;
        this.A08 = AbstractC3370Ii.A06(r2);
        this.A0D = r4;
        A08();
    }

    public static /* synthetic */ int A00() {
        return A0H;
    }

    public static /* synthetic */ WebView A01(NJ r0) {
        return r0.A0A;
    }

    public static /* synthetic */ ImageView A02(NJ r0) {
        return r0.A00;
    }

    public static /* synthetic */ ImageView A03(NJ r0) {
        return r0.A02;
    }

    public static /* synthetic */ C3780Yn A04(NJ r0) {
        return r0.A0B;
    }

    public static /* synthetic */ NI A05(NJ r0) {
        return r0.A05;
    }

    public static /* synthetic */ String A07(NJ r0) {
        return r0.A07;
    }

    private void A08() {
        int r2 = (int) (this.A09 * 50.0f);
        AbstractC3447Lo.A0M(this, -1);
        setGravity(16);
        ImageView r4 = new ImageView(this.A0B);
        this.A01 = r4;
        r4.setContentDescription(A06(4, 5, 127));
        ViewGroup.LayoutParams r3 = new LinearLayout.LayoutParams(r2, r2);
        this.A01.setScaleType(ImageView.ScaleType.CENTER);
        this.A01.setImageBitmap(AbstractC3456Lx.A01(EnumC3455Lw.A0A));
        ImageView r0 = this.A01;
        View.OnTouchListener r5 = A0J;
        r0.setOnTouchListener(r5);
        this.A01.setOnClickListener(new NE(this));
        addView(this.A01, r3);
        if (this.A08 == true) goto L5;
    L7:
        this.A06 = new NP(this.A0B);
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(0, -2);
        if (this.A08 == false) goto L10;
    L11:
        int buttonSizePx = 1056964608;
    L12:
        r11.weight = buttonSizePx;
        this.A06.setGravity(17);
        if (C3369Ih.A2N(this.A0B) == true) goto L15;
    L24:
        addView(this.A06, r11);
    L18:
        if (this.A08 == true) goto L20;
    L22:
        this.A03 = new ImageView(this.A0B);
        ViewGroup.LayoutParams r6 = new LinearLayout.LayoutParams(r2, r2);
        this.A03.setContentDescription(A06(16, 19, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY));
        this.A03.setScaleType(ImageView.ScaleType.CENTER);
        this.A03.setOnTouchListener(r5);
        this.A03.setOnClickListener(new NH(this));
        addView(this.A03, r6);
        A09();
        return;
    L20:
        if (C3369Ih.A2N(this.A0B) == true) goto L22;
        ImageView r1 = new ImageView(this.A0B);
        this.A02 = r1;
        r1.setEnabled(false);
        this.A02.setAlpha(0.3f);
        this.A02.setContentDescription(A06(9, 7, 70));
        ViewGroup.LayoutParams titleViewsParams = new LinearLayout.LayoutParams(r2, r2);
        this.A02.setScaleType(ImageView.ScaleType.CENTER);
        this.A02.setImageBitmap(AbstractC3456Lx.A02(EnumC3455Lw.A09));
        this.A02.setOnTouchListener(r5);
        this.A02.setOnClickListener(new NG(this));
        addView(this.A02, titleViewsParams);
        goto L22
    L15:
        if (this.A0D == true) goto L24;
        LinearLayout r7 = new LinearLayout(this.A0B);
        this.A04 = r7;
        r7.setOrientation(1);
        LinearLayout r10 = this.A04;
        float r8 = this.A09;
        int r9 = (int) (r8 * 2.0f);
        int buttonSizePx2 = (int) (r8 * 2.0f);
        r10.setPadding(0, r9, 0, buttonSizePx2);
        r11.setMarginStart(0);
        addView(this.A04, r11);
        ImageView r12 = new ImageView(this.A0B);
        r12.setScaleType(ImageView.ScaleType.CENTER);
        r12.setImageBitmap(AbstractC3456Lx.A01(EnumC3455Lw.A0K));
        float r13 = this.A09;
        int r14 = (int) (r13 * 4.0f);
        int buttonSizePx3 = (int) (r13 * 4.0f);
        r12.setPadding(0, r14, 0, buttonSizePx3);
        LinearLayout.LayoutParams r15 = new LinearLayout.LayoutParams(-1, -2);
        this.A04.addView(r12, r15);
        LinearLayout.LayoutParams titleViewsParams2 = new LinearLayout.LayoutParams(-1, -2);
        this.A04.addView(this.A06, titleViewsParams2);
        goto L18
    L10:
        if (C3369Ih.A2N(this.A0B) == true) goto L11;
        buttonSizePx = 1065353216;
        goto L12
    L5:
        if (C3369Ih.A2N(this.A0B) == true) goto L7;
        ImageView r16 = new ImageView(this.A0B);
        this.A00 = r16;
        r16.setEnabled(false);
        this.A00.setAlpha(0.3f);
        this.A00.setContentDescription(A06(0, 4, 53));
        ViewGroup.LayoutParams backButtonParams = new LinearLayout.LayoutParams(r2, r2);
        this.A00.setScaleType(ImageView.ScaleType.CENTER);
        this.A00.setImageBitmap(AbstractC3456Lx.A01(EnumC3455Lw.A09));
        this.A00.setOnTouchListener(r5);
        this.A00.setOnClickListener(new NF(this));
        addView(this.A00, backButtonParams);
        goto L7
    }

    private void A09() {
        PackageManager r3 = this.A0B.getPackageManager();
        Bitmap r5 = null;
        if (r3 == null) goto L8;
        List<ResolveInfo> r2 = r3.queryIntentActivities(new Intent(A06(46, 26, 84), A0I), 65536);
        if (r2.isEmpty() == false) goto L15;
        this.A03.setVisibility(8);
        goto L8
    L15:
        if (r2.size() == 1) goto L17;
    L21:
        r5 = AbstractC3456Lx.A01(EnumC3455Lw.A0C);
        goto L8
    L17:
        if (r2.get(0).activityInfo == null) goto L21;
        String r4 = r2.get(0).activityInfo.packageName;
        if (A06(72, 18, 95).equals(r4) == false) goto L21;
        r5 = AbstractC3456Lx.A01(EnumC3455Lw.A0B);
    L8:
        if (C3369Ih.A2N(this.A0B) == false) goto L10;
        this.A03.setVisibility(0);
        r5 = AbstractC3456Lx.A01(EnumC3455Lw.A0C);
    L10:
        ImageView r6 = this.A03;
        String[] r7 = A0F;
        String r1 = r7[6];
        String r0 = r7[0];
        if (r1.length() != r0.length()) goto L13;
        String[] r8 = A0F;
        r8[3] = "Ik1lUxwfUY0m3mLxiVim5pYdTJeAjco4";
        r8[1] = "FSuRgMaNDMwOoFjkuIBtKYf6vflm3uDf";
        r6.setImageBitmap(r5);
        return;
    L13:
        throw new RuntimeException();
    }

    public static /* synthetic */ boolean A0B(NJ r0) {
        return r0.A08;
    }

    public NT getBrowserNavigationListener() {
        return this.A0C;
    }

    public void setListener(NI r1) {
        this.A05 = r1;
    }

    public void setTitle(String r2) {
        this.A06.setTitle(r2);
    }

    public void setUrl(String r5) {
        this.A07 = r5;
        if (TextUtils.isEmpty(r5) == false) goto L5;
    L6:
        this.A06.setSubtitle(null);
        this.A03.setEnabled(false);
        this.A03.setColorFilter(new PorterDuffColorFilter(A0G, PorterDuff.Mode.SRC_IN));
        return;
    L5:
        if (A06(35, 11, 67).equals(this.A07) == true) goto L6;
        this.A06.setSubtitle(this.A07);
        this.A03.setEnabled(true);
        this.A03.setColorFilter(null);
    }
}
