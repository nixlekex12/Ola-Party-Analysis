package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.internal.LifecycleFragment;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zag implements DialogInterface.OnClickListener {
    public zag() {
    }

    public static zag zab(Activity r1, @Nullable Intent r2, int r3) {
        return new zad(r2, r1, r3);
    }

    public static zag zac(@NonNull Fragment r1, @Nullable Intent r2, int r3) {
        return new zae(r2, r1, r3);
    }

    public static zag zad(@NonNull LifecycleFragment r1, @Nullable Intent r2, int r3) {
        return new zaf(r2, r1, 2);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r5, int r6) {
        zaa();     // Catch: Throwable -> L5 ActivityNotFoundException -> L7
        r5.dismiss();
        return;
    L7:
        e = move-exception;
        String r0 = "Failed to start resolution intent.";
        if (true != Build.FINGERPRINT.contains("generic")) goto L11;
        r0 = "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.";
    L11:
        Log.e("DialogRedirect", r0, e);     // Catch: Throwable -> L5
        r5.dismiss();
        return;
    L5:
        th = move-exception;
        r5.dismiss();
        throw th;
    }

    protected abstract void zaa();
}
