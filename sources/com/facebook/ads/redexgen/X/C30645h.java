package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.ads.MediaViewVideoRenderer;
import com.facebook.ads.NativeAd;
import com.facebook.ads.VideoAutoplayBehavior;
import com.facebook.ads.VideoStartReason;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.AdViewConstructorParams;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5h, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30645h implements MediaViewVideoRendererApi {
    public static byte[] A0G;
    public static String[] A0H;
    public static final String A0I = null;
    public MediaViewVideoRenderer A00;
    public VideoAutoplayBehavior A01;
    public C30575a A02;
    public C3780Yn A03;
    public JM A04;
    public C3200Ba A05;
    public boolean A06;
    public boolean A07;
    public NativeAd A08;
    public final AbstractC3557Pu A09;
    public final AbstractC3555Ps A0A;
    public final AbstractC3524On A0B;
    public final O7 A0C;
    public final NX A0D;
    public final AbstractC3465Mg A0E;
    public final MV A0F;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0G, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 124);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A0G = new byte[]{-30, 7, 15, -6, 5, 2, -3, -71, -17, 2, -2, 16, -71, -4, 8, 7, 12, 13, 11, 14, -4, 13, 8, 11, -71, 9, -6, 11, -6, 6, 12, -71, 13, 18, 9, -2, -57, -34, -16, -16, -10, -12, -7, -14, -85, -8, 0, -2, -1, -85, -19, -16, -85, -5, -3, -16, -18, -16, -17, -16, -17, -85, -19, 4, -85, -20, -85, -18, -20, -9, -9, -85, -1, -6, -85, -16, -7, -14, -20, -14, -16, -34, -16, -16, -10, -73, -85, -20, -7, -17, -85, -15, -6, -9, -9, -6, 2, -16, -17, -85, -19, 4, -85, -20, -85, -18, -20, -9, -9, -85, -1, -6, -85, -17, -12, -2, -16, -7, -14, -20, -14, -16, -34, -16, -16, -10, -71, -27, -22, -12, -26, -17, -24, -30, -24, -26, -44, -26, -26, -20, -95, -28, -30, -19, -19, -26, -27, -95, -8, -22, -11, -23, -16, -10, -11, -95, -26, -17, -24, -30, -24, -26, -44, -26, -26, -20, -81, 74, 83, 76, 70, 76, 74, 56, 74, 74, 80, 5, 72, 70, 81, 81, 74, 73, 5, 92, 78, 89, 77, 84, 90, 89, 5, 73, 78, 88, 74, 83, 76, 70, 76, 74, 56, 74, 74, 80, 19};
    }

    static {
        A0H = new String[]{"Ds1OlE9QLNwB", "aoTFD1mdY9qS2iG1b6xBMIzf9BXXSrYm", "osndMvDCAJCV1YpU", "nBivoQhUG9UhcV9idWewaYAmGQw5UcJS", "JB025Vwse6xgHKaH4PdlPsgjNbTaZijW", "Rr8Hg5ZtJOltbAd8rryGswWrdJNm13cq", "EfdUYpEvlCzoAxPYZB8PQhxNy", "DXUiKhR"};
        A02();
        A0I = MediaViewVideoRenderer.class.getSimpleName();
    }

    public C30645h() {
        this.A0D = new EY(this);
        this.A0C = new EX(this);
        this.A0B = new EW(this);
        this.A0E = new EV(this);
        this.A09 = new EU(this);
        this.A0F = new ET(this);
        this.A0A = new ES(this);
        this.A02 = new C30575a();
    }

    public static /* synthetic */ MediaViewVideoRenderer A00(C30645h r0) {
        return r0.A00;
    }

    public final void A03() {
        this.A00.pause(false);
        this.A05.setClientToken(null);
        this.A05.setVideoMPD(null);
        this.A05.setVideoURI(null);
        this.A05.setVideoCTA(null);
        this.A05.setNativeAd(null);
        this.A01 = VideoAutoplayBehavior.DEFAULT;
        NativeAd r0 = this.A08;
        if (r0 == null) goto L5;
        V2.A0L(r0.getInternalNativeAd()).A1c(false, false);
    L5:
        this.A08 = null;
        JM r1 = this.A04;
        if (r1 == null) goto L9;
        r1.AGn();
        return;
    }

    public final void A04(NativeAd r4) {
        this.A08 = r4;
        C3780Yn r1 = ((V2) r4.getInternalNativeAd()).A11();
        C3780Yn adObjectContext = this.A03;
        adObjectContext.A0K(r1);
        C30655i r2 = (C30655i) r4.getNativeAdApi();
        this.A05.setClientToken(V2.A0L(r4.getInternalNativeAd()).A1B());
        this.A05.setVideoMPD(r2.A01());
        this.A05.setVideoURI(r2.A02());
        C3898bK r0 = V2.A0L(r4.getInternalNativeAd()).A0y();
        if (r0 == null) goto L5;
        this.A05.setVideoProgressReportIntervalMs(r0.A0B());
    L5:
        this.A05.setVideoCTA(r4.getAdCallToAction());
        this.A05.setNativeAd(r4);
        this.A01 = r2.getVideoAutoplayBehavior();
        JM r3 = this.A04;
        if (r3 == null) goto L9;
        r3.AG8(r4);
        return;
    }

    public final void A05(J2 r2) {
        this.A05.setAdEventManager(r2);
    }

    public final void A06(JM r1) {
        this.A04 = r1;
    }

    public final void A07(MP r2) {
        this.A05.setListener(r2);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void destroy() {
        this.A05.A0V();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void disengageSeek(VideoStartReason r5) {
        if (this.A06 == true) goto L12;
        boolean r3 = AdInternalSettings.isDebugBuild();
        if (A0H[6].length() != 25) goto L7;
        String[] r2 = A0H;
        r2[0] = "WtsbSHtQErqq";
        r2[2] = "XLMSbaKAMNULMDv3";
        if (r3 == false) goto L17;
        Log.w(A0I, A01(127, 40, 5));
        return;
    L17:
        return;
    L7:
        throw new RuntimeException();
    L12:
        this.A06 = false;
        if (this.A07 == false) goto L15;
        this.A05.A0b(AbstractC3443Lk.A00(r5), 3);
    L15:
        this.A00.onSeekDisengaged();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void engageSeek() {
        if (this.A06 == true) goto L5;
        this.A06 = true;
        this.A07 = RB.A0A.equals(this.A05.getState());
        this.A05.A0e(false, 1);
        this.A00.onSeekEngaged();
        return;
    L5:
        if (AdInternalSettings.isDebugBuild() == false) goto L10;
        Log.w(A0I, A01(167, 40, LocationRequest.PRIORITY_NO_POWER));
        return;
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewApiProvider
    public final AdComponentViewApi getAdComponentViewApi() {
        return this.A02;
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final int getCurrentTimeMs() {
        return this.A05.getCurrentPositionInMillis();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final int getDuration() {
        return this.A05.getDuration();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final View getVideoView() {
        return this.A05.getVideoView();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final float getVolume() {
        return this.A05.getVolume();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void initialize(AdViewConstructorParams r5, MediaViewVideoRenderer r6) {
        this.A00 = r6;
        Context r3 = r5.getContext();
        if ((r3 instanceof C3780Yn) == false) goto L9;
        C3780Yn r4 = (C3780Yn) r3;
    L5:
        this.A03 = r4;
        switch(r5.getInitializationType()) {
            case 0: goto L13;
            case 1: goto L12;
            case 2: goto L11;
            case 3: goto L10;
            default: goto L8;
        };
    L10:
        this.A05 = new C3200Ba(r4, r5.getAttributeSet(), r5.getDefStyleRes());
    L14:
        this.A05.setEnableBackgroundVideo(r6.shouldAllowBackgroundPlayback());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        this.A05.setLayoutParams(layoutParams);
        this.A02.addView(this.A05, -1, layoutParams);
        LI.A04(this.A05, LI.A0A);
        this.A05.getEventBus().A03(new AbstractC31428s[]{this.A0D, this.A0C, this.A0B, this.A0E, this.A09, this.A0F, this.A0A});
        return;
    L11:
        this.A05 = new C3200Ba(r4, r5.getAttributeSet(), r5.getDefStyleAttr());
        goto L14
    L12:
        this.A05 = new C3200Ba(r4, r5.getAttributeSet());
        goto L14
    L13:
        this.A05 = new C3200Ba(r4);
        goto L14
    L8:
        throw new IllegalArgumentException(A01(0, 37, 29));
    L9:
        r4 = C30595c.A03(r3);
        goto L5
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void pause(boolean r3) {
        this.A05.A0e(r3, 2);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void play(VideoStartReason r4) {
        this.A05.A0b(AbstractC3443Lk.A00(r4), 2);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void seekTo(int r5) {
        if (this.A06 == false) goto L5;
        this.A05.A0Y(r5);
        return;
    L5:
        if (AdInternalSettings.isDebugBuild() == false) goto L10;
        Log.w(A0I, A01(37, 90, 15));
        return;
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void setVolume(float r2) {
        this.A05.setVolume(r2);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final boolean shouldAutoplay() {
        C3200Ba r0 = this.A05;
        if (r0 != null) goto L5;
    L6:
        return false;
    L5:
        if (r0.getState() == RB.A06) goto L6;
        if (this.A01 != VideoAutoplayBehavior.ON) goto L10;
    L11:
        return true;
    L10:
        if (this.A01 == VideoAutoplayBehavior.DEFAULT) goto L11;
        return false;
    }
}
