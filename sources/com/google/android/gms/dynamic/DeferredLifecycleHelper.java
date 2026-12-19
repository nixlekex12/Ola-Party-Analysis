package com.google.android.gms.dynamic;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.LifecycleDelegate;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public abstract class DeferredLifecycleHelper<T extends LifecycleDelegate> {
    private LifecycleDelegate zaa;

    @Nullable
    private Bundle zab;
    private LinkedList zac;
    private final OnDelegateCreatedListener zad;

    @KeepForSdk
    public DeferredLifecycleHelper() {
        this.zad = new zaa(this);
    }

    @KeepForSdk
    public static void showGooglePlayUnavailableMessage(@NonNull FrameLayout r8) {
        GoogleApiAvailability r0 = GoogleApiAvailability.getInstance();
        Context r1 = r8.getContext();
        int r2 = r0.isGooglePlayServicesAvailable(r1);
        String r3 = com.google.android.gms.common.internal.zac.zad(r1, r2);
        String r4 = com.google.android.gms.common.internal.zac.zac(r1, r2);
        LinearLayout r5 = new LinearLayout(r8.getContext());
        r5.setOrientation(1);
        r5.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        r8.addView(r5);
        TextView r6 = new TextView(r8.getContext());
        r6.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        r6.setText(r3);
        r5.addView(r6);
        Intent r9 = r0.getErrorResolutionIntent(r1, r2, null);
        if (r9 == null) goto L6;
        Button r7 = new Button(r1);
        r7.setId(R.id.button1);
        r7.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        r7.setText(r4);
        r5.addView(r7);
        r7.setOnClickListener(new zae(r1, r9));
        return;
    }

    static /* bridge */ /* synthetic */ LifecycleDelegate zaa(DeferredLifecycleHelper r0) {
        return r0.zaa;
    }

    static /* bridge */ /* synthetic */ LinkedList zab(DeferredLifecycleHelper r0) {
        return r0.zac;
    }

    static /* bridge */ /* synthetic */ void zac(DeferredLifecycleHelper r0, LifecycleDelegate r1) {
        r0.zaa = r1;
    }

    static /* bridge */ /* synthetic */ void zad(DeferredLifecycleHelper r0, Bundle r1) {
        r0.zab = null;
    }

    private final void zae(int r2) {
    L3:
        if (this.zac.isEmpty() == true) goto L7;
        if (((zah) this.zac.getLast()).zaa() < r2) goto L10;
        this.zac.removeLast();
        goto L3
    L10:
        return;
    }

    private final void zaf(@Nullable Bundle r2, zah r3) {
        LifecycleDelegate r0 = this.zaa;
        if (r0 == null) goto L7;
        r3.zab(r0);
        return;
    L7:
        if (this.zac != null) goto L9;
        this.zac = new LinkedList();
    L9:
        this.zac.add(r3);
        if (r2 == null) goto L15;
        Bundle r4 = this.zab;
        if (r4 != null) goto L14;
        this.zab = (Bundle) r2.clone();
        goto L15
    L14:
        r4.putAll(r2);
    L15:
        createDelegate(this.zad);
    }

    @KeepForSdk
    protected abstract void createDelegate(@NonNull OnDelegateCreatedListener<T> r1);

    @NonNull
    @KeepForSdk
    public T getDelegate() {
        return (T) this.zaa;
    }

    @KeepForSdk
    protected void handleGooglePlayUnavailable(@NonNull FrameLayout r1) {
        showGooglePlayUnavailableMessage(r1);
    }

    @KeepForSdk
    public void onCreate(@Nullable Bundle r2) {
        zaf(r2, new zac(this, r2));
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public View onCreateView(@NonNull LayoutInflater r9, @Nullable ViewGroup r10, @Nullable Bundle r11) {
        FrameLayout r6 = new FrameLayout(r9.getContext());
        zaf(r11, new zad(this, r6, r9, r10, r11));
        if (this.zaa != null) goto L5;
        handleGooglePlayUnavailable(r6);
    L5:
        return r6;
    }

    @KeepForSdk
    public void onDestroy() {
        LifecycleDelegate r0 = this.zaa;
        if (r0 == null) goto L6;
        r0.onDestroy();
        return;
    L6:
        zae(1);
    }

    @KeepForSdk
    public void onDestroyView() {
        LifecycleDelegate r0 = this.zaa;
        if (r0 == null) goto L6;
        r0.onDestroyView();
        return;
    L6:
        zae(2);
    }

    @KeepForSdk
    public void onInflate(@NonNull Activity r2, @NonNull Bundle r3, @Nullable Bundle r4) {
        zaf(r4, new zab(this, r2, r3, r4));
    }

    @KeepForSdk
    public void onLowMemory() {
        LifecycleDelegate r0 = this.zaa;
        if (r0 == null) goto L6;
        r0.onLowMemory();
        return;
    }

    @KeepForSdk
    public void onPause() {
        LifecycleDelegate r0 = this.zaa;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    L6:
        zae(5);
    }

    @KeepForSdk
    public void onResume() {
        zaf(null, new zag(this));
    }

    @KeepForSdk
    public void onSaveInstanceState(@NonNull Bundle r2) {
        LifecycleDelegate r0 = this.zaa;
        if (r0 == null) goto L6;
        r0.onSaveInstanceState(r2);
        return;
    L6:
        Bundle r1 = this.zab;
        if (r1 == null) goto L10;
        r2.putAll(r1);
        return;
    }

    @KeepForSdk
    public void onStart() {
        zaf(null, new zaf(this));
    }

    @KeepForSdk
    public void onStop() {
        LifecycleDelegate r0 = this.zaa;
        if (r0 == null) goto L6;
        r0.onStop();
        return;
    L6:
        zae(4);
    }
}
