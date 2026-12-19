package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.res.AssetFileDescriptor;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.MediaController;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.google.android.gms.location.LocationRequest;
import java.io.IOException;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ju, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class TextureViewSurfaceTextureListenerC3404Ju extends TextureView implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnSeekCompleteListener, TextureView.SurfaceTextureListener, R9 {
    public static byte[] A0O;
    public static String[] A0P;
    public static final String A0Q = null;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public MediaPlayer A06;
    public Uri A07;
    public Surface A08;
    public View A09;
    public MediaController A0A;
    public QM A0B;
    public RB A0C;
    public RB A0D;
    public RC A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public final long A0L;
    public final MediaController.MediaPlayerControl A0M;
    public final C3780Yn A0N;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0O, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 114);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A0O = new byte[]{89, 87, 91, 89, 30, 3, 15, 9, 26, 89, 91, 65, 91, 89, 57, 102, 105, 75, 68, 68, 69, 94, 10, 90, 88, 79, 90, 75, 88, 79, 10, 71, 79, 78, 67, 75, 10, 90, 70, 75, 83, 79, 88, 10, 93, 67, 94, 66, 10, 121, 95, 88, 76, 75, 73, 79, 126, 79, 82, 94, 95, 88, 79, 16, 10, 45, 1, 27, 2, 10, 0, 73, 26, 78, 28, 11, 26, 28, 7, 11, 24, 11, 78, 24, 7, 10, 11, 1, 78, 7, 0, 8, 1, 28, 3, 15, 26, 7, 1, 0, 93, 122, 114, 119, 126, 127, 59, 111, 116, 59, 116, 107, 126, 117, 59, 122, 104, 104, 126, 111, 104, 15, 39, 39, 47, 36, 45, 104, 41, 36, Utf8.REPLACEMENT_BYTE, 41, 49, 59, 104, 60, 32, 58, 39, Utf8.REPLACEMENT_BYTE, 104, 41, 38, 104, 45, 48, 43, 45, 56, 60, 33, 39, 38, 104, Utf8.REPLACEMENT_BYTE, 33, 60, 32, 104, 59, 45, 60, 10, 41, 43, 35, 47, 58, 39, 61, 38, 44, 12, 58, 41, Utf8.REPLACEMENT_BYTE, 41, 42, 36, 45, 104, 39, 38, 104, 6, 39, 61, 47, 41, 60, 104, 41, 42, 39, 62, 45, 102, 104, 59, 39, 104, Utf8.REPLACEMENT_BYTE, 45, 104, 59, 33, 36, 45, 38, 60, 36, 49, 104, 33, 47, 38, 39, 58, 45, 104, 33, 60, 102, 50, 26, 26, 18, 25, 16, 85, 20, 25, 2, 20, 12, 6, 85, 1, 29, 7, 26, 2, 85, 20, 27, 85, 16, 13, 22, 16, 5, 1, 28, 26, 27, 85, 2, 28, 1, 29, 85, 6, 16, 1, 51, 26, 7, 16, 18, 7, 26, 0, 27, 17, 85, 26, 27, 85, 59, 26, 0, 18, 20, 1, 85, 20, 23, 26, 3, 16, 91, 85, 6, 26, 85, 2, 16, 85, 6, 28, 25, 16, 27, 1, 25, 12, 85, 28, 18, 27, 26, 7, 16, 85, 28, 1, 91, 2, 57, 54, 53, 59, 50, 119, 35, 56, 119, 52, 59, 56, 36, 50, 22, 49, 42, 99, 48, 43, 44, 54, 47, 39, 99, 45, 44, 55, 99, 33, 38, 99, 38, 46, 51, 55, 58, 109, 53, 10, 7, 6, 12, 67, 16, 23, 2, 23, 6, 67, 0, 11, 2, 13, 4, 6, 7, 67, 23, 12, 67, 97, 115, 115, 101, 116, 83, 79, 66, 90, 70, 81, 126, 39, 114, 109, 100, 113, 39, 37, Utf8.REPLACEMENT_BYTE, 37, 39};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture r12) {
        if (C3369Ih.A1X(this.A0N) == true) goto L6;
        return;
    L6:
        if (this.A06 == null) goto L13;
        boolean r4 = A07();
        if (A0P[1].charAt(7) != 'q') goto L10;
        A0P[5] = "zsAx7U2aKSd2GPuux6v5Um4uWviEPJCj";
        if (r4 == true) goto L15;
        return;
    L15:
        if (this.A0I == true) goto L17;
        this.A0I = true;
        this.A0N.A0E().AFd();
    L17:
        long r5 = getCurrentPosition();
        long r6 = getCurrentPosition();
        long r8 = System.currentTimeMillis();
        float r10 = getVolume();
        RC r3 = this.A0E;
        String[] r2 = A0P;
        if (r2[3].charAt(29) == r2[6].charAt(29)) goto L26;
        String[] r7 = A0P;
        r7[3] = "TCNHct619CRWvR8yRaIVBXh7Z2mH2gE3";
        r7[6] = "2AsTeA1eT9kqgEVlM1kQIATZCRuMfgd6";
        if (r3 != null) goto L22;
        return;
    L22:
        if (A0P[7].length() == 4) goto L25;
        A0P[7] = "XlzlFYmLomexuVhEOMxg7o";
        r3.ABa(r5, r6, r8, r10);
        return;
    L25:
        r3.ABa(r5, r6, r8, r10);
        return;
    L26:
        A0P[1] = "C2QiQOSq51SG1WbfoUh9oMjPHCAt1Ywe";
        if (r3 != null) goto L22;
        return;
    L10:
        throw new RuntimeException();
    }

    static {
        A0P = new String[]{"w6W1Pn4pGSy1veXw7fNic4Q20vJelJ2", "acNB2lhq8cVPZLtYghlcj8euurSBcqdx", "I2BPPFoGG3lXsTKKPy2FKKasdsM", "uMMu8699SI696vicAGdUyhB1Kjcnsg5D", "S7aPtd9QGtmzyQ9VrNW20IwmaDF5p1Ml", "zS648UlhjTBJXulz7NmFsyAIwaw2iCpI", "ZyXsHo9oibpczWLkt42IpHWLTZevRgPI", "euMEykkwaXnS"};
        A04();
        A0Q = TextureViewSurfaceTextureListenerC3404Ju.class.getSimpleName();
    }

    public TextureViewSurfaceTextureListenerC3404Ju(C3780Yn r3) {
        super(r3);
        this.A0C = RB.A04;
        this.A0D = RB.A04;
        this.A0J = false;
        this.A03 = 0;
        this.A05 = 0;
        this.A04 = 0;
        this.A00 = 1.0f;
        this.A0H = false;
        this.A01 = 3;
        this.A0F = false;
        this.A0K = false;
        this.A02 = 0;
        this.A0G = false;
        this.A0B = QM.A03;
        this.A0M = new R6(this);
        this.A0I = false;
        this.A0N = r3;
    }

    public TextureViewSurfaceTextureListenerC3404Ju(C3780Yn r3, AttributeSet r4) {
        super(r3, r4);
        this.A0C = RB.A04;
        this.A0D = RB.A04;
        this.A0J = false;
        this.A03 = 0;
        this.A05 = 0;
        this.A04 = 0;
        this.A00 = 1.0f;
        this.A0H = false;
        this.A01 = 3;
        this.A0F = false;
        this.A0K = false;
        this.A02 = 0;
        this.A0G = false;
        this.A0B = QM.A03;
        this.A0M = new R6(this);
        this.A0I = false;
        this.A0N = r3;
    }

    public TextureViewSurfaceTextureListenerC3404Ju(C3780Yn r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.A0C = RB.A04;
        this.A0D = RB.A04;
        this.A0J = false;
        this.A03 = 0;
        this.A05 = 0;
        this.A04 = 0;
        this.A00 = 1.0f;
        this.A0H = false;
        this.A01 = 3;
        this.A0F = false;
        this.A0K = false;
        this.A02 = 0;
        this.A0G = false;
        this.A0B = QM.A03;
        this.A0M = new R6(this);
        this.A0I = false;
        this.A0N = r3;
    }

    public static /* synthetic */ MediaPlayer A00(TextureViewSurfaceTextureListenerC3404Ju r0) {
        return r0.A06;
    }

    public static /* synthetic */ MediaController A01(TextureViewSurfaceTextureListenerC3404Ju r0) {
        return r0.A0A;
    }

    public static /* synthetic */ RC A02(TextureViewSurfaceTextureListenerC3404Ju r0) {
        return r0.A0E;
    }

    private final void A05(MediaPlayer r15, Uri r16) {
        String r3 = A03(317, 15, 37);
        AssetFileDescriptor r7 = null;
        String uriPath = r16.getPath();     // Catch: IOException -> L10 Throwable -> L12 Throwable -> L19
        if (TextUtils.isEmpty(uriPath) == true) goto L9;
        AssetFileDescriptor r8 = getContext().getAssets().openFd(uriPath.substring(1));     // Catch: IOException -> L10 Throwable -> L12 Throwable -> L19
        long r10 = r8.getStartOffset();     // Catch: IOException -> L10 Throwable -> L12 Throwable -> L19
        long r12 = r8.getLength();     // Catch: IOException -> L10 Throwable -> L12 Throwable -> L19
        r15.setDataSource(r8.getFileDescriptor(), r10, r12);     // Catch: IOException -> L10 Throwable -> L12 Throwable -> L19
        if (r8 == null) goto L36;
        r8.close();     // Catch: IOException -> L16
    L29:
        return;
    L36:
        return;
    L9:
        throw new IOException(A03(332, 24, 49));     // Catch: IOException -> L10 Throwable -> L12 Throwable -> L19
    L16:
        e = move-exception;
        Log.w(A0Q, r3, e);
        return;
    L12:
        e = move-exception;
        Log.w(A0Q, A03(100, 21, LocationRequest.PRIORITY_NO_POWER), e);     // Catch: Throwable -> L19
        setVideoState(RB.A03);     // Catch: Throwable -> L19
        this.A0N.A0E().A37(2);     // Catch: Throwable -> L19
        if (0 == 0) goto L37;
        r7.close();     // Catch: IOException -> L16
        goto L29
    L37:
        return;
    L19:
        th = move-exception;
        if (0 != 0) goto L32;
    L26:
        throw th;
    L32:
        r7.close();     // Catch: IOException -> L22
    L22:
        e = move-exception;
        String r4 = A0Q;
        if (A0P[4].charAt(14) == '3') goto L28;
        A0P[4] = "5wOPn44R1hc3v6r9jW2gCadKB3w8Au79";
        Log.w(r4, r3, e);
        goto L26
    L28:
        throw new RuntimeException();
    }

    private boolean A06() {
        if (this.A0C != RB.A08) goto L5;
    L8:
        return false;
    L5:
        if (this.A0C == RB.A07) goto L8;
        return true;
    }

    private boolean A07() {
        if (this.A0C != RB.A07) goto L5;
    L10:
        return true;
    L5:
        if (this.A0C == RB.A0A) goto L10;
        if (this.A0C == RB.A05) goto L10;
        if (this.A0C == RB.A06) goto L10;
        return false;
    }

    private boolean A08() {
        if (this.A0C != RB.A08) goto L5;
    L8:
        return false;
    L5:
        if (this.A0C == RB.A07) goto L8;
        return true;
    }

    private boolean A09() {
        MediaPlayer r0 = this.A06;
        if (r0 != null) goto L11;
        return false;
    L11:
        r0.reset();     // Catch: IllegalStateException -> L6
        return true;
    L6:
        e = move-exception;
        AnonymousClass89 r5 = this.A0N.A07();
        int r4 = C8A.A2H;
        C8B r3 = new C8B(e);
        r5.A9a(A03(384, 6, 81), r4, r3);
        return false;
    }

    private boolean A0A(Surface r8) {
        MediaPlayer r0 = this.A06;
        if (r0 != null) goto L11;
        return false;
    L11:
        r0.setSurface(r8);     // Catch: IllegalStateException -> L6
        return true;
    L6:
        e = move-exception;
        AnonymousClass89 r5 = this.A0N.A07();
        int r4 = C8A.A2I;
        C8B r3 = new C8B(e);
        r5.A9a(A03(384, 6, 81), r4, r3);
        return false;
    }

    public static /* synthetic */ boolean A0B(TextureViewSurfaceTextureListenerC3404Ju r0) {
        return r0.A0G;
    }

    public final /* synthetic */ void A0C() {
        Activity activity = this.A0N.A0D();
        if (activity != null) goto L5;
    L7:
        A8Q();
        return;
    L5:
        if (activity.isInMultiWindowMode() == false) goto L7;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final void A8Q() {
        if (this.A0F == true) goto L6;
        ADu(false, 3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final boolean A8b() {
        if (this.A06 != null) goto L5;
    L6:
        return false;
    L5:
        if (Build.VERSION.SDK_INT < 16) goto L6;
        MediaPlayer.TrackInfo[] r7 = this.A06.getTrackInfo();     // Catch: RuntimeException -> L21
        int r6 = r7.length;     // Catch: RuntimeException -> L21
        int r5 = 0;
    L9:
        if (r5 >= r6) goto L20;
        int r4 = r7[r5].getTrackType();     // Catch: RuntimeException -> L21
        String[] r2 = A0P;
        String r1 = r2[3];
        String r3 = r2[6];
        if (r1.charAt(29) != r3.charAt(29)) goto L19;
        A0P[5] = "iSqF26gJBktCMb0RObgKl91oEThpz7Z0";
        if (r4 == 2) goto L16;
        r5 = r5 + 1;
        goto L9
    L16:
        return true;
    L19:
        throw new RuntimeException();
    L20:
        return false;
    L21:
        e = move-exception;
        Log.e(A0Q, A03(65, 35, 28), e);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final boolean A8c() {
        return this.A0K;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final boolean A9B() {
        return this.A0J;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final void ADu(boolean r3, int r4) {
        this.A0N.A0E().A33(r4);
        this.A0D = RB.A05;
        if (this.A06 != null) goto L5;
        setVideoState(RB.A04);
        return;
    L5:
        if (A06() == true) goto L7;
        return;
    L7:
        this.A0J = r3;
        this.A06.pause();
        if (this.A0C == RB.A06) goto L12;
        setVideoState(RB.A05);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final void AGN(int r2) {
        this.A0N.A0E().AAS(r2);
        setVideoState(RB.A09);
        AGZ(5);
        this.A03 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final void AGS(QM r6, int r7) {
        this.A0N.A0E().A3E(r7);
        this.A0J = false;
        this.A0D = RB.A0A;
        this.A0B = r6;
        if (this.A0C != RB.A0A) goto L5;
    L14:
        MediaPlayer r1 = this.A06;
        if (r1 != null) goto L24;
        setup(this.A07);
    L18:
        if (isAvailable() == false) goto L34;
        SurfaceTexture r4 = getSurfaceTexture();
        if (A0P[1].charAt(7) == 'q') goto L23;
        A0P[4] = "Wn6W9Nu3dNfA4pP49CdphRQGwehyl3Rd";
        onSurfaceTextureAvailable(r4, 0, 0);
        return;
    L23:
        A0P[7] = "pXleF17jKjib";
        onSurfaceTextureAvailable(r4, 0, 0);
        return;
    L34:
        return;
    L24:
        int r0 = this.A03;
        if (r0 <= 0) goto L27;
        r1.seekTo(r0);
    L27:
        this.A06.start();
        if (this.A0C == RB.A07) goto L30;
    L31:
        setVideoState(RB.A0A);
        goto L18
    L30:
        if (this.A0K == false) goto L18;
    L5:
        if (this.A0C == RB.A07) goto L14;
        RB r5 = this.A0C;
        if (A0P[7].length() == 4) goto L33;
        A0P[4] = "NTKGPTGyq7PSuZ6pDxSrkOD3BAS3oRMw";
        if (r5 == RB.A04) goto L14;
        if (this.A0C == RB.A05) goto L14;
        if (this.A0C != RB.A06) goto L18;
    L33:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final void AGZ(int r4) {
        this.A0N.A0E().A3G(r4);
        this.A0D = RB.A04;
        MediaPlayer r0 = this.A06;
        if (r0 == null) goto L12;
        int currentPosition = r0.getCurrentPosition();
        if (currentPosition <= 0) goto L7;
        this.A03 = currentPosition;
    L7:
        this.A06.stop();
        if (A0P[4].charAt(14) == '3') goto L15;
        A0P[5] = "KulxFUFqA4xnUTvaQLfyg7cstmOjzycv";
        A09();
        this.A06.release();
        this.A06 = null;
        MediaController r1 = this.A0A;
        if (r1 == null) goto L12;
        r1.hide();
        this.A0A.setEnabled(false);
        goto L12
    L15:
        throw new RuntimeException();
    L12:
        setVideoState(RB.A04);
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final void destroy() {
        if (this.A06 == null) goto L6;
        A0A(null);
        this.A06.setOnBufferingUpdateListener(null);
        this.A06.setOnCompletionListener(null);
        this.A06.setOnErrorListener(null);
        this.A06.setOnInfoListener(null);
        this.A06.setOnPreparedListener(null);
        this.A06.setOnVideoSizeChangedListener(null);
        this.A06.setOnSeekCompleteListener(null);
        A09();
        this.A06 = null;
        setVideoState(RB.A04);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public int getCurrentPosition() {
        if (this.A06 != null) goto L5;
        return 0;
    L5:
        if (A07() == true) goto L7;
        return 0;
    L7:
        return this.A06.getCurrentPosition();
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public int getDuration() {
        if (this.A06 == null) goto L10;
        boolean r3 = A07();
        String[] r2 = A0P;
        String r1 = r2[3];
        String r4 = r2[6];
        if (r1.charAt(29) != r4.charAt(29)) goto L7;
        A0P[1] = "tqb6wmVqQGZxPylUtz2fkCIx7Bf2WilJ";
        if (r3 == true) goto L13;
        return 0;
    L13:
        return this.A06.getDuration();
    L7:
        throw new RuntimeException();
    L10:
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public long getInitialBufferTime() {
        return this.A0L;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public QM getStartReason() {
        return this.A0B;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public RB getState() {
        return this.A0C;
    }

    public RB getTargetState() {
        return this.A0D;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public int getVideoHeight() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public int getVideoWidth() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public float getVolume() {
        return this.A00;
    }

    @Override // android.view.View
    public final boolean isHardwareAccelerated() {
        return super.isHardwareAccelerated();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isHardwareAccelerated() == true) goto L6;
        setVideoState(RB.A03);
        this.A0N.A0E().A37(5);
        AGZ(8);
        return;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer r1, int r2) {
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer r2) {
        MediaPlayer r0 = this.A06;
        if (r0 == null) goto L5;
        r0.pause();
    L5:
        setVideoState(RB.A06);
        seekTo(0);
        this.A03 = 0;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer r6, int r7, int r8) {
        this.A0N.A0E().AAR(A03(390, 11, 119) + r7 + A03(0, 14, 9) + r8 + A03(14, 2, LocationRequest.PRIORITY_NO_POWER));
        if (this.A01 > 0) goto L5;
    L8:
        setVideoState(RB.A03);
        this.A0N.A0E().A37(1);
        AGZ(7);
    L7:
        return true;
    L5:
        if (getState() != RB.A0A) goto L8;
        this.A01--;
        AGZ(6);
        AGS(this.A0B, 10);
        goto L7
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer r6, int r7, int r8) {
        switch(r7) {
            case 3: goto L13;
            case 701: goto L12;
            case 702: goto L6;
            default: goto L3;
        };
    L3:
        return false;
    L12:
        setVideoState(RB.A02);
        return false;
    L13:
        this.A0K = true;
        if (this.A0D != RB.A0A) goto L18;
        RB r3 = RB.A0A;
        if (A0P[4].charAt(14) == '3') goto L19;
        String[] r2 = A0P;
        r2[3] = "iL0L5EQxu2M5tvy2sZDjl5tOkB9wsg4Q";
        r2[6] = "qEr4cYtmjtQdjlZthk5xBRgssZbq5gW6";
        setVideoState(r3);
        goto L18
    L19:
        setVideoState(r3);
    L18:
        return true;
    L6:
        if (A08() == false) goto L20;
        RB r4 = RB.A0A;
        String[] r5 = A0P;
        String r1 = r5[3];
        String r9 = r5[6];
        if (r1.charAt(29) != r9.charAt(29)) goto L10;
        String[] r10 = A0P;
        r10[3] = "BctcOQJYgBcKf8RdBMRoW9O8jkER1gO3";
        r10[6] = "NFF5b4NOHp1wMQpQtAU8ibXMpYWuxgZg";
        setVideoState(r4);
        return false;
    L10:
        throw new RuntimeException();
    L20:
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer r6) {
        setVideoState(RB.A07);
        if (this.A0H == true) goto L5;
    L17:
        setRequestedVolume(this.A00);
        this.A05 = r6.getVideoWidth();
        this.A04 = r6.getVideoHeight();
        int r1 = this.A03;
        if (r1 > 0) goto L20;
    L23:
        RB r4 = this.A0D;
        RB r3 = RB.A0A;
        String[] r2 = A0P;
        String r5 = r2[2];
        String r0 = r2[0];
        if (r5.length() == r0.length()) goto L30;
        String[] r7 = A0P;
        r7[3] = "i4HMjCzdRtS7Zf5jyUfqsJgJBFC3Hgk3";
        r7[6] = "nPyigXhxANl12gOwrMulZJ84NGYQcgH1";
        if (r4 != r3) goto L31;
        AGS(this.A0B, 8);
        return;
    L31:
        return;
    L30:
        throw new RuntimeException();
    L20:
        if (r1 < this.A06.getDuration()) goto L22;
        this.A03 = 0;
    L22:
        this.A06.seekTo(this.A03);
        this.A03 = 0;
        goto L23
    L5:
        if (this.A0G == true) goto L17;
        Activity activityContext = this.A0N.A0D();
        if (activityContext == null) goto L15;
        MediaController r8 = new MediaController(activityContext);
        this.A0A = r8;
        View r9 = this.A09;
        if (r9 != null) goto L11;
        r9 = this;
    L11:
        r8.setAnchorView(r9);
        MediaController r10 = this.A0A;
        MediaController.MediaPlayerControl r11 = this.A0M;
        if (A0P[1].charAt(7) != 'q') goto L14;
        String[] r12 = A0P;
        r12[3] = "fPjFRSSzuUrY85KdwEQXHAUI7gq3zgJX";
        r12[6] = "QlnNj2Zi0n3XZkktRetea07zoE6PUgNL";
        r10.setMediaPlayer(r11);
        this.A0A.setEnabled(true);
        goto L17
    L14:
        throw new RuntimeException();
    L15:
        this.A0A = null;
        goto L17
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer r4) {
        RC r2 = this.A0E;
        if (r2 != null) goto L5;
        return;
    L5:
        r2.AD3(this.A02, this.A03);
        this.A03 = 0;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture r3, int r4, int r5) {
        if (this.A08 != null) goto L6;
        this.A08 = new Surface(r3);
    L6:
        if (A0A(this.A08) == true) goto L10;
        setVideoState(RB.A03);
        this.A0N.A0E().A37(4);
        destroy();
        return;
    L10:
        if (this.A0C == RB.A05) goto L12;
        return;
    L12:
        if (this.A0J == true) goto L16;
        AGS(this.A0B, 7);
        return;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture r5) {
        A0A(null);
        Surface r0 = this.A08;
        if (r0 == null) goto L6;
        r0.release();
        this.A08 = null;
    L6:
        if (this.A0C == RB.A05) goto L9;
        ADu(false, 5);
    L9:
        if (A0P[1].charAt(7) != 'q') goto L11;
        A0P[5] = "wJEag4Up5dB02EoPbWjrYUJlPYnnpJPt";
        return true;
    L11:
        throw new RuntimeException();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture r1, int r2, int r3) {
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer r3, int r4, int r5) {
        this.A05 = r3.getVideoWidth();
        int r1 = r3.getVideoHeight();
        this.A04 = r1;
        if (this.A05 == 0) goto L7;
        if (r1 == 0) goto L8;
        requestLayout();
        return;
    L8:
        return;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean r5) {
        super.onWindowFocusChanged(r5);
        if (this.A06 != null) goto L5;
        return;
    L5:
        MediaController r0 = this.A0A;
        if (r0 != null) goto L8;
    L10:
        if (r5 == true) goto L23;
        if (this.A0C != RB.A05) goto L14;
        return;
    L14:
        if (this.A0N.A0F().A01() == true) goto L18;
        if (C3369Ih.A1c(this.A0N) == true) goto L18;
    L21:
        A8Q();
        return;
    L18:
        if (Build.VERSION.SDK_INT < 24) goto L21;
        new Handler(Looper.getMainLooper()).postDelayed(new R5(this), 1000);
        return;
    L23:
        if (this.A0C == RB.A05) goto L25;
        return;
    L25:
        if (this.A0J == true) goto L30;
        AGS(this.A0B, 9);
        return;
    L30:
        return;
    L8:
        if (r0.isShowing() == false) goto L10;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final void seekTo(int r2) {
        if (this.A06 != null) goto L5;
    L11:
        this.A03 = r2;
        return;
    L5:
        if (A07() == false) goto L11;
        if (r2 >= getDuration()) goto L12;
        if (r2 <= 0) goto L13;
        this.A02 = getCurrentPosition();
        this.A03 = r2;
        this.A06.seekTo(r2);
        return;
    L13:
        return;
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable r5) {
        if (Build.VERSION.SDK_INT >= 24) goto L7;
        super.setBackgroundDrawable(r5);
        return;
    L7:
        if (AdInternalSettings.isDebugBuild() == false) goto L9;
        Log.w(A0Q, A03(121, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 58));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public void setBackgroundPlaybackEnabled(boolean r1) {
        this.A0F = r1;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public void setControlsAnchorView(View r2) {
        this.A09 = r2;
        r2.setOnTouchListener(new R8(this));
    }

    @Override // android.view.TextureView, android.view.View
    public void setForeground(Drawable r5) {
        if (Build.VERSION.SDK_INT >= 24) goto L7;
        super.setForeground(r5);
        return;
    L7:
        if (AdInternalSettings.isDebugBuild() == false) goto L9;
        Log.w(A0Q, A03(223, 94, 7));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public void setFullScreen(boolean r2) {
        this.A0H = r2;
        if (r2 == true) goto L5;
        return;
    L5:
        if (this.A0G == true) goto L9;
        setOnTouchListener(new R7(this));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public void setRequestedVolume(float r3) {
        this.A00 = r3;
        if (this.A06 != null) goto L5;
        return;
    L5:
        if (this.A0C != RB.A08) goto L7;
        return;
    L7:
        if (this.A0C == RB.A04) goto L12;
        this.A06.setVolume(r3, r3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public void setVideoMPD(String r1) {
    }

    private void setVideoState(RB r5) {
        if (r5 != this.A0C) goto L5;
        return;
    L5:
        if (this.A0N.A04().A8z() == false) goto L7;
        String r0 = A03(356, 23, 17) + r5;
    L7:
        this.A0C = r5;
        RC r1 = this.A0E;
        if (r1 == null) goto L12;
        r1.ADh(r5);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public void setVideoStateChangeListener(RC r1) {
        this.A0E = r1;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public void setup(Uri r8) {
        this.A0N.A0E().A36();
        this.A0K = false;
        this.A07 = r8;
        if (this.A06 == null) goto L5;
        A09();
        A0A(null);
        MediaPlayer r3 = this.A06;
        setVideoState(RB.A04);
    L17:
    L11:
        e = move-exception;
        setVideoState(RB.A03);
        this.A0N.A0E().A37(3);
        r3.release();
        Log.e(A0Q, A03(16, 49, 88) + e);
    L13:
        setSurfaceTextureListener(this);
        if (isAvailable() == false) goto L19;
        onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
        return;
    L19:
        return;
    L7:
        if (r8.getScheme().equals(A03(379, 5, 114)) == false) goto L10;
        A05(r3, r8);     // Catch: Exception -> L11
    L9:
        r3.setLooping(false);     // Catch: Exception -> L11
        r3.setOnBufferingUpdateListener(this);     // Catch: Exception -> L11
        r3.setOnCompletionListener(this);     // Catch: Exception -> L11
        r3.setOnErrorListener(this);     // Catch: Exception -> L11
        r3.setOnInfoListener(this);     // Catch: Exception -> L11
        r3.setOnPreparedListener(this);     // Catch: Exception -> L11
        r3.setOnVideoSizeChangedListener(this);     // Catch: Exception -> L11
        r3.setOnSeekCompleteListener(this);     // Catch: Exception -> L11
        r3.prepareAsync();     // Catch: Exception -> L11
        this.A06 = r3;     // Catch: Exception -> L11
        setVideoState(RB.A08);     // Catch: Exception -> L11
        goto L13
    L10:
        r3.setDataSource(r8.toString());     // Catch: Exception -> L11
        goto L9
    L5:
        r3 = new MediaPlayer();
        goto L17
    }
}
