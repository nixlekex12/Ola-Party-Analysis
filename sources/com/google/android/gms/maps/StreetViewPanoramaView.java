package com.google.android.gms.maps;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.DeferredLifecycleHelper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.OnDelegateCreatedListener;
import com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate;
import com.google.android.gms.maps.internal.StreetViewLifecycleDelegate;
import com.google.android.gms.maps.internal.zzby;
import com.google.android.gms.maps.internal.zzbz;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class StreetViewPanoramaView extends FrameLayout {
    private final zzb zzcd;

    @VisibleForTesting
    static class zza implements StreetViewLifecycleDelegate {
        private final ViewGroup parent;
        private final IStreetViewPanoramaViewDelegate zzce;
        private View zzcf;

        public zza(ViewGroup r1, IStreetViewPanoramaViewDelegate r2) {
            this.zzce = (IStreetViewPanoramaViewDelegate) Preconditions.checkNotNull(r2);
            this.parent = (ViewGroup) Preconditions.checkNotNull(r1);
        }

        @Override // com.google.android.gms.maps.internal.StreetViewLifecycleDelegate
        public final void getStreetViewPanoramaAsync(OnStreetViewPanoramaReadyCallback r3) {
            this.zzce.getStreetViewPanoramaAsync(new zzaj(this, r3));     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onCreate(Bundle r3) {
            Bundle r0 = new Bundle();     // Catch: RemoteException -> L4
            zzby.zza(r3, r0);     // Catch: RemoteException -> L4
            this.zzce.onCreate(r0);     // Catch: RemoteException -> L4
            zzby.zza(r0, r3);     // Catch: RemoteException -> L4
            this.zzcf = (View) ObjectWrapper.unwrap(this.zzce.getView());     // Catch: RemoteException -> L4
            this.parent.removeAllViews();     // Catch: RemoteException -> L4
            this.parent.addView(this.zzcf);     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final View onCreateView(LayoutInflater r1, ViewGroup r2, Bundle r3) {
            throw new UnsupportedOperationException("onCreateView not allowed on StreetViewPanoramaViewDelegate");
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onDestroy() {
            this.zzce.onDestroy();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onDestroyView() {
            throw new UnsupportedOperationException("onDestroyView not allowed on StreetViewPanoramaViewDelegate");
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onInflate(Activity r1, Bundle r2, Bundle r3) {
            throw new UnsupportedOperationException("onInflate not allowed on StreetViewPanoramaViewDelegate");
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onLowMemory() {
            this.zzce.onLowMemory();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onPause() {
            this.zzce.onPause();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onResume() {
            this.zzce.onResume();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onSaveInstanceState(Bundle r3) {
            Bundle r0 = new Bundle();     // Catch: RemoteException -> L4
            zzby.zza(r3, r0);     // Catch: RemoteException -> L4
            this.zzce.onSaveInstanceState(r0);     // Catch: RemoteException -> L4
            zzby.zza(r0, r3);     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onStart() {
            this.zzce.onStart();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onStop() {
            this.zzce.onStop();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }
    }

    @VisibleForTesting
    static class zzb extends DeferredLifecycleHelper<zza> {
        private OnDelegateCreatedListener<zza> zzbd;
        private final ViewGroup zzbj;
        private final Context zzbk;
        private final List<OnStreetViewPanoramaReadyCallback> zzbw;
        private final StreetViewPanoramaOptions zzcg;

        @VisibleForTesting
        zzb(ViewGroup r2, Context r3, StreetViewPanoramaOptions r4) {
            this.zzbw = new ArrayList();
            this.zzbj = r2;
            this.zzbk = r3;
            this.zzcg = r4;
        }

        @Override // com.google.android.gms.dynamic.DeferredLifecycleHelper
        protected final void createDelegate(OnDelegateCreatedListener<zza> r4) {
            this.zzbd = r4;
            if (r4 != null) goto L5;
            return;
        L5:
            if (getDelegate() != null) goto L20;
            MapsInitializer.initialize(this.zzbk);     // Catch: RemoteException -> L12 GooglePlayServicesNotAvailableException -> L16
            IStreetViewPanoramaViewDelegate r5 = zzbz.zza(this.zzbk).zza(ObjectWrapper.wrap(this.zzbk), this.zzcg);     // Catch: RemoteException -> L12 GooglePlayServicesNotAvailableException -> L16
            this.zzbd.onDelegateCreated(new zza(this.zzbj, r5));     // Catch: RemoteException -> L12 GooglePlayServicesNotAvailableException -> L16
            Iterator<OnStreetViewPanoramaReadyCallback> r6 = this.zzbw.iterator();     // Catch: RemoteException -> L12 GooglePlayServicesNotAvailableException -> L16
        L8:
            if (r6.hasNext() == false) goto L10;
            OnStreetViewPanoramaReadyCallback r0 = r6.next();     // Catch: RemoteException -> L12 GooglePlayServicesNotAvailableException -> L16
            getDelegate().getStreetViewPanoramaAsync(r0);     // Catch: RemoteException -> L12 GooglePlayServicesNotAvailableException -> L16
            goto L8
        L10:
            this.zzbw.clear();     // Catch: RemoteException -> L12 GooglePlayServicesNotAvailableException -> L16
            return;
        L12:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        L21:
            return;
        }

        public final void getStreetViewPanoramaAsync(OnStreetViewPanoramaReadyCallback r2) {
            if (getDelegate() == null) goto L6;
            getDelegate().getStreetViewPanoramaAsync(r2);
            return;
        L6:
            this.zzbw.add(r2);
        }
    }

    public StreetViewPanoramaView(Context r3) {
        super(r3);
        this.zzcd = new zzb(this, r3, null);
    }

    public StreetViewPanoramaView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.zzcd = new zzb(this, r2, null);
    }

    public StreetViewPanoramaView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.zzcd = new zzb(this, r1, null);
    }

    public StreetViewPanoramaView(Context r2, StreetViewPanoramaOptions r3) {
        super(r2);
        this.zzcd = new zzb(this, r2, r3);
    }

    public void getStreetViewPanoramaAsync(OnStreetViewPanoramaReadyCallback r2) {
        Preconditions.checkMainThread("getStreetViewPanoramaAsync() must be called on the main thread");
        this.zzcd.getStreetViewPanoramaAsync(r2);
    }

    public final void onCreate(Bundle r3) {
        StrictMode.ThreadPolicy r0 = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(r0).permitAll().build());
        this.zzcd.onCreate(r3);     // Catch: Throwable -> L8
        if (this.zzcd.getDelegate() != null) goto L6;
        DeferredLifecycleHelper.showGooglePlayUnavailableMessage(this);     // Catch: Throwable -> L8
    L6:
        StrictMode.setThreadPolicy(r0);
        return;
    L8:
        th = move-exception;
        StrictMode.setThreadPolicy(r0);
        throw th;
    }

    public void onDestroy() {
        this.zzcd.onDestroy();
    }

    public final void onLowMemory() {
        this.zzcd.onLowMemory();
    }

    public final void onPause() {
        this.zzcd.onPause();
    }

    public void onResume() {
        this.zzcd.onResume();
    }

    public final void onSaveInstanceState(Bundle r2) {
        this.zzcd.onSaveInstanceState(r2);
    }

    public void onStart() {
        this.zzcd.onStart();
    }

    public void onStop() {
        this.zzcd.onStop();
    }
}
