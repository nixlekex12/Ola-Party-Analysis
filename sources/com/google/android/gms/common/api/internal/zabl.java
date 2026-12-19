package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes2.dex */
final class zabl implements BackgroundDetector.BackgroundStateChangeListener {
    final /* synthetic */ GoogleApiManager zaa;

    zabl(GoogleApiManager r1) {
        this.zaa = r1;
    }

    @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
    public final void onBackgroundStateChanged(boolean r4) {
        GoogleApiManager r0 = this.zaa;
        GoogleApiManager.zad(r0).sendMessage(GoogleApiManager.zad(r0).obtainMessage(1, Boolean.valueOf(r4)));
    }
}
