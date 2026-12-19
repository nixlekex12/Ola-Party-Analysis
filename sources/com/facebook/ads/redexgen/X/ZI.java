package com.facebook.ads.redexgen.X;

import com.facebook.ads.MediaViewListener;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZI implements MP {
    public final /* synthetic */ MediaViewListener A00;
    public final /* synthetic */ ZH A01;

    public ZI(ZH r1, MediaViewListener r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.MP
    public final void AB8() {
        this.A00.onComplete(ZH.A00(this.A01));
    }

    @Override // com.facebook.ads.redexgen.X.MP
    public final void ABP() {
        this.A00.onEnterFullscreen(ZH.A00(this.A01));
    }

    @Override // com.facebook.ads.redexgen.X.MP
    public final void ABV() {
        this.A00.onExitFullscreen(ZH.A00(this.A01));
    }

    @Override // com.facebook.ads.redexgen.X.MP
    public final void ABc() {
        this.A00.onFullscreenBackground(ZH.A00(this.A01));
    }

    @Override // com.facebook.ads.redexgen.X.MP
    public final void ABe() {
        this.A00.onFullscreenForeground(ZH.A00(this.A01));
    }

    @Override // com.facebook.ads.redexgen.X.MP
    public final void ACY() {
        this.A00.onPlay(ZH.A00(this.A01));
    }

    @Override // com.facebook.ads.redexgen.X.MP
    public final void ADi() {
        this.A00.onVolumeChange(ZH.A00(this.A01), ZH.A01(this.A01).getVolume());
    }

    @Override // com.facebook.ads.redexgen.X.MP
    public final void onPause() {
        this.A00.onPause(ZH.A00(this.A01));
    }
}
