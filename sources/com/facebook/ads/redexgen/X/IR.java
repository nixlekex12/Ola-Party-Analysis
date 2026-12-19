package com.facebook.ads.redexgen.X;

import android.hardware.display.DisplayManager;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class IR implements DisplayManager.DisplayListener {
    public final DisplayManager A00;
    public final /* synthetic */ IT A01;

    public IR(IT r1, DisplayManager r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    public final void A00() {
        this.A00.registerDisplayListener(this, null);
    }

    public final void A01() {
        this.A00.unregisterDisplayListener(this);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int r1) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int r2) {
        if (r2 != 0) goto L5;
        IT.A05(this.A01);
        return;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int r1) {
    }
}
