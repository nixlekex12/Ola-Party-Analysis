package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.util.client.zzm;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbvg;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class AdActivity extends Activity {

    @Nullable
    private zzbvg zza;

    public AdActivity() {
    }

    private final void zza() {
        zzbvg r0 = this.zza;
        if (r0 == null) goto L11;
        r0.zzx();     // Catch: RemoteException -> L6
        return;
    L6:
        e = move-exception;
        zzm.zzl("#007 Could not call remote method.", e);
        return;
    }

    @Override // android.app.Activity
    protected final void onActivityResult(int r3, int r4, @NonNull Intent r5) {
        zzbvg r0 = this.zza;     // Catch: Exception -> L6
        if (r0 == null) goto L8;
        r0.zzh(r3, r4, r5);     // Catch: Exception -> L6
    L8:
        super.onActivityResult(r3, r4, r5);
        return;
    L6:
        e = move-exception;
        zzm.zzl("#007 Could not call remote method.", e);
        goto L8
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        zzbvg r1 = this.zza;     // Catch: RemoteException -> L8
        if (r1 == null) goto L10;
        if (r1.zzH() == true) goto L10;
        return;
    L10:
        super.onBackPressed();
        zzbvg r2 = this.zza;     // Catch: RemoteException -> L15
        if (r2 == null) goto L23;
        r2.zzi();     // Catch: RemoteException -> L15
        return;
    L23:
        return;
    L15:
        e = move-exception;
        zzm.zzl("#007 Could not call remote method.", e);
        return;
    L8:
        e = move-exception;
        zzm.zzl("#007 Could not call remote method.", e);
        goto L10
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration r2) {
        super.onConfigurationChanged(r2);
        zzbvg r0 = this.zza;     // Catch: RemoteException -> L7
        if (r0 == null) goto L12;
        r0.zzk(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // android.app.Activity
    protected final void onCreate(@Nullable Bundle r3) {
        super.onCreate(r3);
        zzbvg r0 = zzay.zza().zzo(this);
        this.zza = r0;
        if (r0 != null) goto L10;
        e = null;
    L7:
        zzm.zzl("#007 Could not call remote method.", e);
        finish();
        return;
    L10:
        r0.zzl(r3);     // Catch: RemoteException -> L6
        return;
    L6:
        e = e;
        goto L7
    }

    @Override // android.app.Activity
    protected final void onDestroy() {
        zzbvg r0 = this.zza;     // Catch: RemoteException -> L6
        if (r0 == null) goto L8;
        r0.zzm();     // Catch: RemoteException -> L6
    L8:
        super.onDestroy();
        return;
    L6:
        e = move-exception;
        zzm.zzl("#007 Could not call remote method.", e);
        goto L8
    }

    @Override // android.app.Activity
    protected final void onPause() {
        zzbvg r0 = this.zza;     // Catch: RemoteException -> L6
        if (r0 == null) goto L8;
        r0.zzo();     // Catch: RemoteException -> L6
    L8:
        super.onPause();
        return;
    L6:
        e = move-exception;
        zzm.zzl("#007 Could not call remote method.", e);
        finish();
        goto L8
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int r2, @NonNull String[] r3, @NonNull int[] r4) {
        zzbvg r0 = this.zza;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zzp(r2, r3, r4);     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // android.app.Activity
    protected final void onRestart() {
        super.onRestart();
        zzbvg r0 = this.zza;     // Catch: RemoteException -> L7
        if (r0 == null) goto L12;
        r0.zzq();     // Catch: RemoteException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        zzm.zzl("#007 Could not call remote method.", e);
        finish();
    }

    @Override // android.app.Activity
    protected final void onResume() {
        super.onResume();
        zzbvg r0 = this.zza;     // Catch: RemoteException -> L7
        if (r0 == null) goto L12;
        r0.zzr();     // Catch: RemoteException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        zzm.zzl("#007 Could not call remote method.", e);
        finish();
    }

    @Override // android.app.Activity
    protected final void onSaveInstanceState(@NonNull Bundle r3) {
        zzbvg r0 = this.zza;     // Catch: RemoteException -> L6
        if (r0 == null) goto L8;
        r0.zzs(r3);     // Catch: RemoteException -> L6
    L8:
        super.onSaveInstanceState(r3);
        return;
    L6:
        e = move-exception;
        zzm.zzl("#007 Could not call remote method.", e);
        finish();
        goto L8
    }

    @Override // android.app.Activity
    protected final void onStart() {
        super.onStart();
        zzbvg r0 = this.zza;     // Catch: RemoteException -> L7
        if (r0 == null) goto L12;
        r0.zzt();     // Catch: RemoteException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        zzm.zzl("#007 Could not call remote method.", e);
        finish();
    }

    @Override // android.app.Activity
    protected final void onStop() {
        zzbvg r0 = this.zza;     // Catch: RemoteException -> L6
        if (r0 == null) goto L8;
        r0.zzu();     // Catch: RemoteException -> L6
    L8:
        super.onStop();
        return;
    L6:
        e = move-exception;
        zzm.zzl("#007 Could not call remote method.", e);
        finish();
        goto L8
    }

    @Override // android.app.Activity
    protected final void onUserLeaveHint() {
        super.onUserLeaveHint();
        zzbvg r0 = this.zza;     // Catch: RemoteException -> L7
        if (r0 == null) goto L12;
        r0.zzv();     // Catch: RemoteException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // android.app.Activity
    public final void setContentView(int r1) {
        super.setContentView(r1);
        zza();
    }

    @Override // android.app.Activity
    public final void setContentView(@NonNull View r1) {
        super.setContentView(r1);
        zza();
    }

    @Override // android.app.Activity
    public final void setContentView(@NonNull View r1, @NonNull ViewGroup.LayoutParams r2) {
        super.setContentView(r1, r2);
        zza();
    }
}
