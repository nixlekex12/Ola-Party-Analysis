package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.ads.DefaultMediaViewVideoRenderer;
import com.facebook.ads.MediaView;
import com.facebook.ads.MediaViewListener;
import com.facebook.ads.MediaViewVideoRenderer;
import com.facebook.ads.NativeAd;
import com.facebook.ads.internal.api.AdComponentView;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.AdComponentViewParentApi;
import com.facebook.ads.internal.api.AdViewConstructorParams;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.api.MediaViewApi;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ZH extends C30575a implements MediaViewApi, Repairable, InterfaceC31047b {
    public static byte[] A0E;
    public static String[] A0F;
    public static final String A0G = null;
    public View A00;
    public View A01;
    public ImageView A02;
    public MediaView A03;
    public MediaViewListener A04;
    public MediaViewVideoRenderer A05;
    public AdComponentViewParentApi A06;
    public C3780Yn A07;
    public C3C A08;
    public C3490Nf A09;
    public B0 A0A;
    public C3560Px A0B;
    public boolean A0C;
    public boolean A0D;

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0E, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 47);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A08() {
        A0E = new byte[]{56, 26, 9, 20, 14, 8, 30, 23, 91, 9, 30, 21, 31, 30, 9, 30, 9, 91, 22, 14, 8, 15, 91, 25, 30, 91, 8, 30, 15, 91, 25, 30, 29, 20, 9, 30, 91, 21, 26, 15, 18, 13, 30, 58, 31, 85, 26, 30, 29, 41, 56, 53, 57, 50, Utf8.REPLACEMENT_BYTE, 57, 18, 57, 40, 43, 51, 46, 55, 64, 100, 104, 110, 108, 41, 123, 108, 103, 109, 108, 123, 108, 123, 41, 100, 124, 122, 125, 41, 107, 108, 41, 122, 108, 125, 41, 107, 108, 111, 102, 123, 108, 41, 103, 104, 125, 96, 127, 108, 72, 109, 39, 96, 68, 72, 78, 76, 9, 91, 76, 71, 77, 76, 91, 76, 91, 9, 68, 92, 90, 93, 9, 75, 76, 9, 90, 76, 93, 9, 75, 76, 79, 70, 91, 76, 9, 71, 72, 93, 64, 95, 76, 107, 72, 71, 71, 76, 91, 104, 77, 7, 18, 53, 45, 58, 55, 50, Utf8.REPLACEMENT_BYTE, 123, 13, 50, 62, 44, 123, 56, 52, 53, 40, 47, 41, 46, 56, 47, 52, 41, 123, 43, 58, 41, 58, 54, 40, 123, 47, 34, 43, 62, 117, 1, 46, 59, 38, 57, 42, 111, 14, 43, 111, 6, 44, 32, 33, 111, 38, 60, 111, 33, 58, 35, 35, 97, 11, 52, 57, 56, 50, 125, 47, 56, 51, 57, 56, 47, 56, 47, 125, 48, 40, 46, 41, 125, Utf8.REPLACEMENT_BYTE, 56, 125, 46, 56, 41, 125, Utf8.REPLACEMENT_BYTE, 56, 59, 50, 47, 56, 125, 51, 60, 41, 52, 43, 56, 28, 57, 115, 26, 11, 18, 96, 108, 110, 45, 101, 98, 96, 102, 97, 108, 108, 104, 45, 98, 103, 112, 45, 109, 98, 119, 106, 117, 102, 45, 96, 111, 106, 96, 104, 102, 103, 117, 106, 103, 102, 108, 86, 113, 111, 62};
    }

    static {
        A0F = new String[]{"5egxRyJvv3hsImr6xVPVZGZzS", "S92E58UIdGCmPOb4LYA51SRur0tU5vPU", "gB2LJBWgacco1yi3dwEv6yCRJyLib4yq", "IRYDxixZynQ1VjnPzR0JfxvjieAE", "Yx6PPUM30uHFy3rHO75LIsUaVykI", "YSQgGTlHzzB", "fqdcFq1cD4m6uZ0nLvDLKOa7nCA9CaYH", "MqJIv4BM2hfR6AMSoGkEEGT8SPZgcE8o"};
        A08();
        A0G = MediaView.class.getSimpleName();
    }

    public ZH() {
    }

    public static /* synthetic */ MediaView A00(ZH r0) {
        return r0.A03;
    }

    public static /* synthetic */ MediaViewVideoRenderer A01(ZH r0) {
        return r0.A05;
    }

    public static /* synthetic */ C3780Yn A02(ZH r0) {
        return r0.A07;
    }

    public static /* synthetic */ B0 A03(ZH r0) {
        return r0.A0A;
    }

    private void A05() {
        B0 r1 = this.A0A;
        if (r1 == null) goto L6;
        r1.setVisibility(8);
        C3T.A0A(this.A0A.getDynamicWebViewController().A0O(), new ColorDrawable(0));
        this.A03.removeView(this.A0A);
        this.A0A = null;
        return;
    }

    private void A06() {
        if (this.A0D == true) goto L14;
        View r3 = this.A01;
        String[] r2 = A0F;
        String r1 = r2[4];
        String r0 = r2[3];
        if (r1.length() != r0.length()) goto L7;
        String[] r4 = A0F;
        r4[5] = "HiqmuX4YAHl";
        r4[0] = "JtgDxExoVYEb5OmxUIRsQ7gjV";
        if (r3 == null) goto L11;
        AbstractC3447Lo.A0J(this.A08);
    L11:
        float r5 = LD.A02;
        float density = 4.0f * r5;
        int hPadding = Math.round(density);
        float density2 = 12.0f * r5;
        int vPadding = Math.round(density2);
        this.A08.setChildSpacing(hPadding);
        this.A08.setPadding(0, vPadding, 0, vPadding);
        this.A08.setVisibility(8);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, -1);
        r6.addRule(13);
        C3C r7 = this.A08;
        this.A01 = r7;
        this.A03.addView(r7, r6);
        return;
    L7:
        throw new RuntimeException();
    L14:
        throw new IllegalStateException(A04(0, 46, 84));
    }

    private void A07() {
        LI.A04(this.A03, LI.A0A);
        LI.A04(this.A09, LI.A0A);
        LI.A04(this.A05, LI.A0A);
        LI.A04(this.A01, LI.A0A);
    }

    private final void A09(View r2, ViewGroup.LayoutParams r3) {
        A01(false);
        this.A03.addView(r2, r3);
        A01(true);
    }

    private void A0A(View r6, V2 r7) {
        C3560Px r4 = this.A0B;
        if (r4 == null) goto L8;
        MediaView r3 = this.A03;
        String[] r2 = A0F;
        String r1 = r2[5];
        String r0 = r2[0];
        if (r1.length() == r0.length()) goto L30;
        String[] r5 = A0F;
        r5[6] = "tYahJlzELN2bWoIKGOvNb4V2q4om3tal";
        r5[2] = "knO8IZUpKtredd0Q2IkvjJrJQGpJW1Qq";
        r3.removeView(r4);
        goto L8
    L30:
        throw new RuntimeException();
    L8:
        if (r7.A1d() == true) goto L10;
        return;
    L10:
        String r8 = r7.A1C();
        Context r9 = this.A03.getContext();
        String[] r10 = A0F;
        String r11 = r10[5];
        String mediationData = r10[0];
        if (r11.length() == mediationData.length()) goto L15;
        String[] r12 = A0F;
        r12[4] = "LedcnhOkj71a4gNr9a9uwwPVwkpS";
        r12[3] = "bOPNktfa058vxRDYU7HJ2aiUk3a2";
        if (r9 != null) goto L17;
        return;
    L17:
        C3560Px r13 = AbstractC3559Pw.A01(this.A07, r8);
        if (A0F[7].charAt(21) == 'L') goto L26;
        A0F[1] = "IBU68ioTGuVBWJ1dkmCJ7UK76Osi7EVF";
        this.A0B = r13;
        if (r13 == null) goto L32;
    L21:
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-1, -1);
        r14.addRule(5, r6.getId());
        r14.addRule(7, r6.getId());
        r14.addRule(6, r6.getId());
        r14.addRule(8, r6.getId());
        if (Build.VERSION.SDK_INT < 17) goto L24;
        r14.addRule(16, r6.getId());
        r14.addRule(17, r6.getId());
    L24:
        A09(this.A0B, r14);
        this.A06.bringChildToFront(this.A0B);
        return;
    L32:
        return;
    L26:
        this.A0B = r13;
        if (r13 != null) goto L21;
        return;
    L15:
        if (r9 != null) goto L17;
    }

    private void A0B(ImageView r5) {
        if (this.A0D == true) goto L14;
        ImageView r3 = this.A02;
        String[] r2 = A0F;
        String r1 = r2[5];
        String r0 = r2[0];
        if (r1.length() == r0.length()) goto L12;
        String[] r4 = A0F;
        r4[6] = "9onWrVOda1qlu0pAvyXYf5LKITz29A5r";
        r4[2] = "G6pev0JETY7bhqmEZOziJsmCoQM1bBBX";
        if (r3 == null) goto L9;
        AbstractC3447Lo.A0J(r3);
    L9:
        r5.setVisibility(8);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, -1);
        r6.addRule(13);
        this.A03.addView(r5, r6);
        r5.setId(AbstractC3447Lo.A00());
        this.A02 = r5;
        return;
    L12:
        throw new RuntimeException();
    L14:
        throw new IllegalStateException(A04(106, 49, 6));
    }

    private final void A0C(C3780Yn r2, AttributeSet r3, int r4, int r5, MediaView r6) {
        this.A03 = r6;
        A0B(new ImageView(r2, r3, r4, r5));
        A0H(new C3490Nf(r2, r3, r4, r5));
        this.A08 = new C3C(r2, r3, r4);
        A06();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(r2, r3, r4, r5));
        A07();
    }

    private final void A0D(C3780Yn r2, AttributeSet r3, int r4, MediaView r5) {
        this.A03 = r5;
        A0B(new ImageView(r2, r3, r4));
        A0H(new C3490Nf(r2, r3, r4));
        this.A08 = new C3C(r2, r3, r4);
        A06();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(r2, r3, r4));
        A07();
    }

    private final void A0E(C3780Yn r2, AttributeSet r3, MediaView r4) {
        this.A03 = r4;
        A0B(new ImageView(r2, r3));
        A0H(new C3490Nf(r2, r3));
        this.A08 = new C3C(r2, r3);
        A06();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(r2, r3));
        A07();
    }

    private final void A0F(C3780Yn r2, MediaView r3) {
        this.A03 = r3;
        A0B(new ImageView(r2));
        A0H(new C3490Nf(r2));
        this.A08 = new C3C(r2);
        A06();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(r2));
        A07();
    }

    private void A0G(V2 r4, boolean r5, JP r6) {
        AsyncTaskC3657Tq r1 = new AsyncTaskC3657Tq(this.A02, this.A07).A04();
        if (r5 == false) goto L5;
        r1.A06(new ZO(this, r4));
    L5:
        r1.A07(r6.getUrl());
    }

    private void A0H(C3490Nf r4) {
        if (this.A0D == true) goto L10;
        C3490Nf r1 = this.A09;
        if (r1 == null) goto L7;
        this.A03.removeView(r1);
    L7:
        r4.setVisibility(8);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -1);
        r2.addRule(13);
        this.A03.addView(r4, r2);
        this.A09 = r4;
        return;
    L10:
        throw new IllegalStateException(A04(63, 43, 38));
    }

    private boolean A0I(NativeAd r4) {
        List<NativeAd> carousel = ((C30655i) r4.getNativeAdApi()).A03();
        if (carousel != null) goto L5;
        return false;
    L5:
        Iterator<NativeAd> r1 = carousel.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        if (r1.next().getAdCoverImage() != null) goto L7;
        return false;
    L11:
        return true;
    }

    private boolean A0J(NativeAd r3) {
        if (Build.VERSION.SDK_INT >= 14) goto L5;
    L8:
        return false;
    L5:
        if (TextUtils.isEmpty(((C30655i) r3.getNativeAdApi()).A02()) == true) goto L8;
        return true;
    }

    public static /* synthetic */ boolean A0K(ZH r0, NativeAd r1) {
        return r0.A0J(r1);
    }

    public final void A0L(NativeAd r18) {
        C3780Yn adObjectContext = ((V2) r18.getInternalNativeAd()).A11();
        adObjectContext.A0L(this);
        this.A07.A0K(adObjectContext);
        this.A07.A0J(adObjectContext.A0E());
        this.A0D = true;
        V2 r3 = V2.A0L(r18.getInternalNativeAd());
        r3.A1Q(this.A03);
        this.A02.setVisibility(8);
        this.A02.setImageDrawable(null);
        if (r3.A0z() == null) goto L24;
        boolean r12 = r3.A0z().A0m();
        if (A0F[7].charAt(21) == 'L') goto L73;
        String[] r10 = A0F;
        r10[4] = "CvXrj9TTP1W52m7bIbynzmDbx8Ql";
        r10[3] = "OGerX4RrBYJpkLXwbXTHIjvyoHPN";
        if (r12 == false) goto L24;
        if (TextUtils.isEmpty(r3.A0z().A0x().A0D().A08()) == true) goto L22;
        r3.A11().A0E().AGG(EnumC29340e.A09);
    L11:
        A05();
        this.A09.setVisibility(8);
        this.A09.setImage(null, null);
        this.A05.setVisibility(8);
        this.A05.unsetNativeAd();
        ((C30645h) this.A05.getMediaViewVideoRendererApi()).A03();
        View r0 = this.A01;
        if (r0 == null) goto L18;
        r0.setVisibility(8);
        View r11 = this.A01;
        if ((r11 instanceof NW) == false) goto L21;
        NW r13 = (NW) r11;
        if (A0F[1].charAt(24) == 't') goto L20;
        String[] r8 = A0F;
        r8[4] = "rVZQRbya12lyykx5Eq2uFJ3JGH4l";
        r8[3] = "XRSLHysRpGcYp4QaXPRJ4K4uNDdg";
        r13.A04();
        goto L18
    L20:
        r13.A04();
        goto L18
    L21:
        ((C3263Eb) r11).setAdapter(null);
    L18:
        A01(false);
        ZM r14 = new ZM(this, r3, r18);
        C3780Yn r15 = this.A07;
        B0 r9 = new B0(r15, r15.A09(), r14, r3.A0z(), A04(261, 31, 44), 4, r3.A19());
        this.A0A = r9;
        LI.A04(r9, LI.A0A);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, -2);
        r6.addRule(13);
        this.A03.addView(this.A0A, r6);
        B0 r1 = this.A0A;
        this.A00 = r1;
        bringChildToFront(r1);
        this.A0A.setVisibility(0);
        A0A(this.A0A, r3);
        A01(true);
        return;
    L22:
        r3.A11().A0E().AGG(EnumC29340e.A08);
        goto L11
    L73:
        throw new RuntimeException();
    L24:
        if (A0I(r18) == false) goto L44;
        r3.A11().A0E().AGG(EnumC29340e.A03);
        if (r3.A17() != JS.A0B) goto L35;
        boolean r16 = true;
    L29:
        if (C3369Ih.A2M(this.A07) == false) goto L37;
        if (r16 == true) goto L37;
        A01(false);
        int r17 = this.A03.getWidth();
        ViewGroup r2 = (ViewGroup) this.A03.getParent();
    L32:
        if (r17 != 0) goto L36;
        if (r2 == null) goto L36;
        r17 = r2.getWidth();
        r2 = (ViewGroup) r2.getParent();
    L36:
        AbstractC3447Lo.A0J(this.A01);
        RelativeLayout.LayoutParams r19 = new RelativeLayout.LayoutParams(-1, -1);
        r19.addRule(13);
        NW r4 = new NW(this.A07);
        this.A01 = r4;
        this.A03.addView(r4, r19);
        ((NW) this.A01).A05(r3, r17);
        AbstractC3447Lo.A0K(this.A01);
        A01(true);
    L41:
        this.A00 = this.A01;
        A05();
        this.A09.setVisibility(8);
        this.A09.setImage(null, null);
        this.A05.setVisibility(8);
        this.A05.unsetNativeAd();
        ((C30645h) this.A05.getMediaViewVideoRendererApi()).A03();
        bringChildToFront(this.A01);
        this.A01.setVisibility(0);
        A0A(this.A01, r3);
        return;
    L37:
        C3C r5 = this.A08;
        this.A01 = r5;
        r5.setCurrentPosition(0);
        ((C3C) this.A01).setShowTextInCarousel(r16);
        if (r16 == false) goto L42;
        AbstractC3884b6 r7 = new FX(this.A07, (C3C) this.A01, r3.A1H(), r3.A16());
    L40:
        r7.A0G(new ZL(this, r3));
        ((C3263Eb) this.A01).setAdapter(r7);
        goto L41
    L42:
        r7 = new FW((C3C) this.A01, r3.A1H(), this.A07);
        goto L40
    L35:
        r16 = false;
        goto L29
    L44:
        if (A0J(r18) == false) goto L59;
        r3.A11().A0E().AGG(EnumC29340e.A0C);
        r3.A1b(this.A0C);
        this.A00 = this.A05.getMediaViewVideoRendererApi().getVideoView();
        A05();
        this.A09.setVisibility(8);
        this.A09.setImage(null, null);
        View r20 = this.A01;
        if (r20 == null) goto L50;
        r20.setVisibility(8);
        View r21 = this.A01;
        if ((r21 instanceof NW) == false) goto L57;
        ((NW) r21).A04();
        goto L50
    L57:
        ((C3263Eb) r21).setAdapter(null);
    L50:
        bringChildToFront(this.A05);
        this.A05.setNativeAd(r18);
        ((C30645h) this.A05.getMediaViewVideoRendererApi()).A04(r18);
        this.A05.setVisibility(0);
        if (r3.A13() == null) goto L54;
        new AsyncTaskC3657Tq(this.A03, this.A07).A05(this.A03.getHeight(), this.A03.getWidth()).A06(new ZK(this, r3)).A07(r3.A13().getUrl());
    L54:
        if (BuildConfigApi.isDebug() == false) goto L56;
        Log.i(A0G, A04(292, 9, 44) + ((C30655i) r18.getNativeAdApi()).A02());
    L56:
        A0A(this.A05, r3);
        return;
    L59:
        if (r18.getAdCoverImage() == null) goto L78;
        r3.A11().A0E().AGG(EnumC29340e.A0A);
        this.A00 = this.A09.getBodyImageView();
        A05();
        this.A05.setVisibility(8);
        this.A05.unsetNativeAd();
        ((C30645h) this.A05.getMediaViewVideoRendererApi()).A03();
        View r22 = this.A01;
        if (r22 == null) goto L67;
        r22.setVisibility(8);
        String[] r23 = A0F;
        if (r23[6].charAt(12) == r23[2].charAt(12)) goto L68;
        A0F[7] = "Dgm0JyWXySbfCdb16XoSe7MN32Vp1QVj";
        View r24 = this.A01;
        if ((r24 instanceof NW) == false) goto L71;
    L66:
        ((NW) r24).A04();
    L71:
        ((C3263Eb) r24).setAdapter(null);
        goto L67
    L68:
        String[] r25 = A0F;
        r25[6] = "D0GPDFfrMR6XieFyYC2vHynCiCjpaNUA";
        r25[2] = "H5HDOQyqBcm6nNekaOStoZQ6HlGjXfWv";
        r24 = this.A01;
        if ((r24 instanceof NW) == false) goto L71;
    L67:
        bringChildToFront(this.A09);
        this.A09.setVisibility(0);
        new AsyncTaskC3657Tq(this.A09, this.A07).A05(this.A03.getHeight(), this.A03.getWidth()).A06(new ZJ(this, r3)).A07(r3.A13().getUrl());
        A0A(this.A09, r3);
        return;
    }

    public final void A0M(NativeAdBaseApi r9, boolean r10) {
        C3780Yn r3 = ((V2) r9).A11();
        C3780Yn adObjectContext = this.A07;
        adObjectContext.A0K(r3);
        r3.A0L(this);
        this.A0D = true;
        V2 r6 = V2.A0L(r9);
        r6.A1P(this.A03);
        this.A09.setVisibility(8);
        this.A09.setImage(null, null);
        this.A05.setVisibility(8);
        this.A05.unsetNativeAd();
        ((C30645h) this.A05.getMediaViewVideoRendererApi()).A03();
        View r0 = this.A01;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
        View r1 = this.A01;
        if ((r1 instanceof NW) == false) goto L23;
        ((NW) r1).A04();
        goto L7
    L23:
        ((C3263Eb) r1).setAdapter(null);
    L7:
        this.A02.setVisibility(0);
        bringChildToFront(this.A02);
        this.A00 = this.A02;
        JP adIcon = r6.A14();
        if (adIcon == null) goto L17;
        Bitmap r2 = r6.A10().A0M(adIcon.getUrl());
        if (r2 == null) goto L16;
        this.A02.setImageBitmap(r2);
        if (r10 == false) goto L14;
        this.A03.post(new ZP(this, r6));
    L14:
        A0A(this.A02, r6);
        return;
    L16:
        A0G(r6, r10, adIcon);
        goto L14
    L17:
        V1 r7 = r6.A15();
        AdErrorType r5 = AdErrorType.NATIVE_AD_IS_NOT_LOADED;
        r3.A0E().A2m(r6.A0x(), r5.getErrorCode(), r5.getDefaultErrorMessage());
        if (r7 == null) goto L20;
        r7.ABR(C3386Jb.A00(r5));
    L20:
        Log.e(A04(46, 17, 115), r5.getDefaultErrorMessage());
        if (r9.isAdLoaded() == false) goto L14;
        C3780Yn adObjectContext2 = this.A07;
        AnonymousClass89 r8 = adObjectContext2.A07();
        int r4 = C8A.A0W;
        C8B r11 = new C8B(A04(192, 23, 96));
        r8.A9a(A04(258, 3, 84), r4, r11);
        goto L14
    }

    public final boolean A0N() {
        View r0 = this.A01;
        if (r0 != null) goto L5;
    L8:
        return false;
    L5:
        if (r0.getVisibility() != 0) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31047b
    public final C3780Yn A5t() {
        return this.A07;
    }

    @Override // com.facebook.ads.redexgen.X.C30575a, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void bringChildToFront(View r3) {
        if (r3 != this.A01) goto L5;
    L10:
        this.A06.bringChildToFront(r3);
        C3560Px r1 = this.A0B;
        if (r1 == null) goto L15;
        this.A06.bringChildToFront(r1);
        return;
    L15:
        return;
    L5:
        if (r3 == this.A05) goto L10;
        if (r3 == this.A09) goto L10;
        if (r3 == this.A02) goto L10;
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final void destroy() {
        this.A05.pause(false);
        this.A05.getMediaViewVideoRendererApi().destroy();
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewApiProvider
    public final AdComponentViewApi getAdComponentViewApi() {
        return this;
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final View getAdContentsView() {
        return this.A00;
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final int getMediaHeight() {
        if (this.A09.getVisibility() != 0) goto L7;
        return this.A09.getImageHeight();
    L7:
        if (this.A05.getVisibility() != 0) goto L11;
        return this.A05.getMediaViewVideoRendererApi().getVideoView().getHeight();
    L11:
        if (this.A03.getVisibility() != 0) goto L15;
        return this.A03.getHeight();
    L15:
        if (A0F[1].charAt(24) == 't') goto L19;
        A0F[7] = "3C5Zne3gt6SFfa7y1AnuQltffgpI3Oh8";
        return 0;
    L19:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final int getMediaWidth() {
        if (this.A09.getVisibility() != 0) goto L7;
        return this.A09.getImageWidth();
    L7:
        if (this.A05.getVisibility() != 0) goto L11;
        return this.A05.getMediaViewVideoRendererApi().getVideoView().getWidth();
    L11:
        if (this.A03.getVisibility() == 0) goto L13;
        String[] r2 = A0F;
        String r1 = r2[6];
        String r3 = r2[2];
        if (r1.charAt(12) == r3.charAt(12)) goto L19;
        String[] r4 = A0F;
        r4[5] = "pFreRfYdfw1";
        r4[0] = "pVUprXCJsnglf8IlGtX2XFBaJ";
        return 0;
    L19:
        throw new RuntimeException();
    L13:
        return this.A03.getWidth();
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final void initialize(AdViewConstructorParams r7, MediaView r8) {
        Context r1 = r7.getContext();
        if ((r1 instanceof C3780Yn) == false) goto L9;
        this.A07 = (C3780Yn) r1;
    L5:
        this.A07.A0L(this);
        switch(r7.getInitializationType()) {
            case 0: goto L13;
            case 1: goto L12;
            case 2: goto L11;
            case 3: goto L10;
            default: goto L8;
        };
    L10:
        A0C(this.A07, r7.getAttributeSet(), r7.getDefStyleAttr(), r7.getDefStyleRes(), r8);
    L14:
        A01(true);
        return;
    L11:
        A0D(this.A07, r7.getAttributeSet(), r7.getDefStyleAttr(), r8);
        goto L14
    L12:
        A0E(this.A07, r7.getAttributeSet(), r8);
        goto L14
    L13:
        A0F(this.A07, r8);
        goto L14
    L8:
        throw new IllegalArgumentException(A04(155, 37, 116));
    L9:
        this.A07 = C30595c.A03(r1);
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.C30575a, com.facebook.ads.internal.api.AdComponentViewApi
    public final void onAttachedToView(AdComponentView r1, AdComponentViewParentApi r2) {
        super.onAttachedToView(r1, r2);
        this.A06 = r2;
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable r6) {
        int currentHeight = this.A03.getWidth();
        int r4 = this.A03.getHeight();
        if (currentHeight <= 0) goto L9;
        if (r4 <= 0) goto L9;
        this.A03.repair(r6);
        this.A03.getLayoutParams().width = currentHeight;
        MediaView r3 = this.A03;
        if (A0F[1].charAt(24) == 116) goto L11;
        String[] r2 = A0F;
        r2[5] = "Mgb6bOJjyiN";
        r2[0] = "MTEeDXbdwkPsq4eW7ABfM3WBi";
        r3.getLayoutParams().height = r4;
        this.A03.setBackgroundColor(-3355444);
        return;
    L11:
        throw new RuntimeException();
    L9:
        this.A03.repair(r6);
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final void setListener(MediaViewListener r3) {
        this.A04 = r3;
        if (r3 != null) goto L6;
        ((C30645h) this.A05.getMediaViewVideoRendererApi()).A07(null);
        return;
    L6:
        ((C30645h) this.A05.getMediaViewVideoRendererApi()).A07(new ZI(this, r3));
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final void setVideoRenderer(MediaViewVideoRenderer r5) {
        if (this.A0D == true) goto L14;
        MediaViewVideoRenderer r3 = this.A05;
        if (A0F[7].charAt(21) == 'L') goto L12;
        String[] r2 = A0F;
        r2[6] = "ifAS5bhxfK6Gg4eu5Yemnhg9EBEfp9jT";
        r2[2] = "R5YDbsM1msNnvJcIFydw3DY2O0brJ9d9";
        if (r3 == null) goto L9;
        this.A03.removeView(r3);
        this.A05.getMediaViewVideoRendererApi().destroy();
    L9:
        ((C30645h) r5.getMediaViewVideoRendererApi()).A05(this.A07.A09());
        r5.setVisibility(8);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        r1.addRule(13);
        ((ZH) this.A03.getMediaViewApi()).A09(r5, r1);
        this.A05 = r5;
        this.A0C = !(r5 instanceof DefaultMediaViewVideoRenderer);
        r5.setId(AbstractC3447Lo.A00());
        return;
    L12:
        throw new RuntimeException();
    L14:
        throw new IllegalStateException(A04(215, 43, 114));
    }
}
