package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import androidx.loader.app.a;
import androidx.loader.content.c;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes2.dex */
final class zbw implements a.InterfaceC0068a {
    final /* synthetic */ SignInHubActivity zba;

    /* synthetic */ zbw(SignInHubActivity r1, zbv r2) {
        this.zba = r1;
    }

    @Override // androidx.loader.app.a.InterfaceC0068a
    public final c onCreateLoader(int r2, Bundle r3) {
        return new zbc(this.zba, GoogleApiClient.getAllClients());
    }

    @Override // androidx.loader.app.a.InterfaceC0068a
    public final /* bridge */ /* synthetic */ void onLoadFinished(c r2, Object r3) {
        Void r4 = (Void) r3;
        SignInHubActivity r5 = this.zba;
        r5.setResult(SignInHubActivity.zba(r5), SignInHubActivity.zbb(r5));
        this.zba.finish();
    }

    @Override // androidx.loader.app.a.InterfaceC0068a
    public final void onLoaderReset(c r1) {
    }
}
