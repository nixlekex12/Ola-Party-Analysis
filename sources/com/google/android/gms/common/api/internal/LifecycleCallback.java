package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class LifecycleCallback {

    @NonNull
    @KeepForSdk
    protected final LifecycleFragment mLifecycleFragment;

    @KeepForSdk
    protected LifecycleCallback(@NonNull LifecycleFragment r1) {
        this.mLifecycleFragment = r1;
    }

    @Keep
    private static LifecycleFragment getChimeraLifecycleFragmentImpl(LifecycleActivity r1) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    @NonNull
    @KeepForSdk
    public static LifecycleFragment getFragment(@NonNull Activity r1) {
        return getFragment(new LifecycleActivity(r1));
    }

    @NonNull
    @KeepForSdk
    public static LifecycleFragment getFragment(@NonNull ContextWrapper r0) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    @KeepForSdk
    protected static LifecycleFragment getFragment(@NonNull LifecycleActivity r1) {
        if (r1.zzd() == false) goto L7;
        return zzd.zzc(r1.zzb());
    L7:
        if (r1.zzc() == false) goto L11;
        return zzb.zzc(r1.zza());
    L11:
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    @KeepForSdk
    @MainThread
    public void dump(@NonNull String r1, @NonNull FileDescriptor r2, @NonNull PrintWriter r3, @NonNull String[] r4) {
    }

    @NonNull
    @KeepForSdk
    public Activity getActivity() {
        Activity r0 = this.mLifecycleFragment.getLifecycleActivity();
        Preconditions.checkNotNull(r0);
        return r0;
    }

    @KeepForSdk
    @MainThread
    public void onActivityResult(int r1, int r2, @NonNull Intent r3) {
    }

    @KeepForSdk
    @MainThread
    public void onCreate(@Nullable Bundle r1) {
    }

    @KeepForSdk
    @MainThread
    public void onDestroy() {
    }

    @KeepForSdk
    @MainThread
    public void onResume() {
    }

    @KeepForSdk
    @MainThread
    public void onSaveInstanceState(@NonNull Bundle r1) {
    }

    @KeepForSdk
    @MainThread
    public void onStart() {
    }

    @KeepForSdk
    @MainThread
    public void onStop() {
    }
}
