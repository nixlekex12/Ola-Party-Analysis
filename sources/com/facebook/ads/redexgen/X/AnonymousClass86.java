package com.facebook.ads.redexgen.X;

import android.media.AudioManager;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.86, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass86 extends QQ {
    public static byte[] A04;
    public static String[] A05;
    public WeakReference<AudioManager.OnAudioFocusChangeListener> A00;
    public final AbstractC3557Pu A01;
    public final AbstractC3524On A02;
    public final O7 A03;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 96);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A04 = new byte[]{69, 81, 64, 77, 75};
    }

    static {
        A05 = new String[]{"1cdJmqZo5JmjBSz3V6iIBc", "b5mtsG63LfUTmVo", "v7pUKp70YLsspQnihAQa", "8RT4D0PvYsYuyNKYG0J", "LG3ePim6beoWq", "NyBn7Ghd81GFryl", "6ZzG2MB7DBeQL6nfhWDwO", "j693JmATHJpRsHF"};
        A05();
    }

    public AnonymousClass86(C3780Yn r2) {
        super(r2);
        this.A00 = null;
        this.A01 = new C8M(this);
        this.A02 = new C8L(this);
        this.A03 = new C8D(this);
    }

    public static /* synthetic */ SA A00(AnonymousClass86 r0) {
        return r0.getVideoView();
    }

    public static /* synthetic */ SA A01(AnonymousClass86 r0) {
        return r0.getVideoView();
    }

    public static /* synthetic */ WeakReference A03(AnonymousClass86 r0) {
        return r0.A00;
    }

    public static /* synthetic */ WeakReference A04(AnonymousClass86 r0, WeakReference r1) {
        r0.A00 = r1;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.QQ
    public final void A07() {
        super.A07();
        if (getVideoView() == null) goto L6;
        getVideoView().getEventBus().A03(new AbstractC31428s[]{this.A03, this.A01, this.A02});
        return;
    }

    @Override // com.facebook.ads.redexgen.X.QQ
    public final void A08() {
        if (getVideoView() == null) goto L5;
        getVideoView().getEventBus().A04(new AbstractC31428s[]{this.A02, this.A01, this.A03});
    L5:
        super.A08();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AudioManager r1 = (AudioManager) getContext().getApplicationContext().getSystemService(A02(0, 5, 68));
        WeakReference<AudioManager.OnAudioFocusChangeListener> r0 = this.A00;
        if (r0 != null) goto L9;
        AudioManager.OnAudioFocusChangeListener r2 = null;
    L5:
        r1.abandonAudioFocus(r2);
        super.onDetachedFromWindow();
        if (A05[4].length() != 13) goto L8;
        A05[3] = "22FJBjB3Y4dWSYUEkMs";
        return;
    L8:
        throw new RuntimeException();
    L9:
        r2 = r0.get();
        goto L5
    }
}
