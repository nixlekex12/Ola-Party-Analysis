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
import com.google.android.gms.maps.internal.IMapViewDelegate;
import com.google.android.gms.maps.internal.MapLifecycleDelegate;
import com.google.android.gms.maps.internal.zzby;
import com.google.android.gms.maps.internal.zzbz;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MapView extends FrameLayout {
    private final zzb zzbg;

    @VisibleForTesting
    static class zza implements MapLifecycleDelegate {
        private final ViewGroup parent;
        private final IMapViewDelegate zzbh;
        private View zzbi;

        public zza(ViewGroup r1, IMapViewDelegate r2) {
            this.zzbh = (IMapViewDelegate) Preconditions.checkNotNull(r2);
            this.parent = (ViewGroup) Preconditions.checkNotNull(r1);
        }

        @Override // com.google.android.gms.maps.internal.MapLifecycleDelegate
        public final void getMapAsync(OnMapReadyCallback r3) {
            this.zzbh.getMapAsync(new zzac(this, r3));     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onCreate(Bundle r3) {
            Bundle r0 = new Bundle();     // Catch: RemoteException -> L4
            zzby.zza(r3, r0);     // Catch: RemoteException -> L4
            this.zzbh.onCreate(r0);     // Catch: RemoteException -> L4
            zzby.zza(r0, r3);     // Catch: RemoteException -> L4
            this.zzbi = (View) ObjectWrapper.unwrap(this.zzbh.getView());     // Catch: RemoteException -> L4
            this.parent.removeAllViews();     // Catch: RemoteException -> L4
            this.parent.addView(this.zzbi);     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final View onCreateView(LayoutInflater r1, ViewGroup r2, Bundle r3) {
            throw new UnsupportedOperationException("onCreateView not allowed on MapViewDelegate");
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onDestroy() {
            this.zzbh.onDestroy();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onDestroyView() {
            throw new UnsupportedOperationException("onDestroyView not allowed on MapViewDelegate");
        }

        public final void onEnterAmbient(Bundle r3) {
            Bundle r0 = new Bundle();     // Catch: RemoteException -> L4
            zzby.zza(r3, r0);     // Catch: RemoteException -> L4
            this.zzbh.onEnterAmbient(r0);     // Catch: RemoteException -> L4
            zzby.zza(r0, r3);     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        public final void onExitAmbient() {
            this.zzbh.onExitAmbient();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onInflate(Activity r1, Bundle r2, Bundle r3) {
            throw new UnsupportedOperationException("onInflate not allowed on MapViewDelegate");
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onLowMemory() {
            this.zzbh.onLowMemory();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onPause() {
            this.zzbh.onPause();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onResume() {
            this.zzbh.onResume();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onSaveInstanceState(Bundle r3) {
            Bundle r0 = new Bundle();     // Catch: RemoteException -> L4
            zzby.zza(r3, r0);     // Catch: RemoteException -> L4
            this.zzbh.onSaveInstanceState(r0);     // Catch: RemoteException -> L4
            zzby.zza(r0, r3);     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onStart() {
            this.zzbh.onStart();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onStop() {
            this.zzbh.onStop();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }
    }

    @VisibleForTesting
    static class zzb extends DeferredLifecycleHelper<zza> {
        private OnDelegateCreatedListener<zza> zzbd;
        private final List<OnMapReadyCallback> zzbf;
        private final ViewGroup zzbj;
        private final Context zzbk;
        private final GoogleMapOptions zzbl;

        @VisibleForTesting
        zzb(ViewGroup r2, Context r3, GoogleMapOptions r4) {
            this.zzbf = new ArrayList();
            this.zzbj = r2;
            this.zzbk = r3;
            this.zzbl = r4;
        }

        @Override // com.google.android.gms.dynamic.DeferredLifecycleHelper
        protected final void createDelegate(OnDelegateCreatedListener<zza> r4) {
            this.zzbd = r4;
            if (r4 != null) goto L5;
            return;
        L5:
            if (getDelegate() != null) goto L23;
            MapsInitializer.initialize(this.zzbk);     // Catch: RemoteException -> L15 GooglePlayServicesNotAvailableException -> L19
            IMapViewDelegate r5 = zzbz.zza(this.zzbk).zza(ObjectWrapper.wrap(this.zzbk), this.zzbl);     // Catch: RemoteException -> L15 GooglePlayServicesNotAvailableException -> L19
            if (r5 != null) goto L9;
            return;
        L9:
            this.zzbd.onDelegateCreated(new zza(this.zzbj, r5));     // Catch: RemoteException -> L15 GooglePlayServicesNotAvailableException -> L19
            Iterator<OnMapReadyCallback> r6 = this.zzbf.iterator();     // Catch: RemoteException -> L15 GooglePlayServicesNotAvailableException -> L19
        L11:
            if (r6.hasNext() == false) goto L13;
            OnMapReadyCallback r0 = r6.next();     // Catch: RemoteException -> L15 GooglePlayServicesNotAvailableException -> L19
            getDelegate().getMapAsync(r0);     // Catch: RemoteException -> L15 GooglePlayServicesNotAvailableException -> L19
            goto L11
        L13:
            this.zzbf.clear();     // Catch: RemoteException -> L15 GooglePlayServicesNotAvailableException -> L19
            return;
        L15:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        L24:
            return;
        }

        public final void getMapAsync(OnMapReadyCallback r2) {
            if (getDelegate() == null) goto L6;
            getDelegate().getMapAsync(r2);
            return;
        L6:
            this.zzbf.add(r2);
        }
    }

    public MapView(Context r3) {
        super(r3);
        this.zzbg = new zzb(this, r3, null);
        setClickable(true);
    }

    public MapView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.zzbg = new zzb(this, r2, GoogleMapOptions.createFromAttributes(r2, r3));
        setClickable(true);
    }

    public MapView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.zzbg = new zzb(this, r1, GoogleMapOptions.createFromAttributes(r1, r2));
        setClickable(true);
    }

    public MapView(Context r2, GoogleMapOptions r3) {
        super(r2);
        this.zzbg = new zzb(this, r2, r3);
        setClickable(true);
    }

    public void getMapAsync(OnMapReadyCallback r2) {
        Preconditions.checkMainThread("getMapAsync() must be called on the main thread");
        this.zzbg.getMapAsync(r2);
    }

    public final void onCreate(Bundle r3) {
        StrictMode.ThreadPolicy r0 = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(r0).permitAll().build());
        this.zzbg.onCreate(r3);     // Catch: Throwable -> L8
        if (this.zzbg.getDelegate() != null) goto L6;
        DeferredLifecycleHelper.showGooglePlayUnavailableMessage(this);     // Catch: Throwable -> L8
    L6:
        StrictMode.setThreadPolicy(r0);
        return;
    L8:
        th = move-exception;
        StrictMode.setThreadPolicy(r0);
        throw th;
    }

    public final void onDestroy() {
        this.zzbg.onDestroy();
    }

    public final void onEnterAmbient(Bundle r3) {
        Preconditions.checkMainThread("onEnterAmbient() must be called on the main thread");
        zzb r0 = this.zzbg;
        if (r0.getDelegate() == null) goto L6;
        r0.getDelegate().onEnterAmbient(r3);
        return;
    }

    public final void onExitAmbient() {
        Preconditions.checkMainThread("onExitAmbient() must be called on the main thread");
        zzb r0 = this.zzbg;
        if (r0.getDelegate() == null) goto L6;
        r0.getDelegate().onExitAmbient();
        return;
    }

    public final void onLowMemory() {
        this.zzbg.onLowMemory();
    }

    public final void onPause() {
        this.zzbg.onPause();
    }

    public final void onResume() {
        this.zzbg.onResume();
    }

    public final void onSaveInstanceState(Bundle r2) {
        this.zzbg.onSaveInstanceState(r2);
    }

    public final void onStart() {
        this.zzbg.onStart();
    }

    public final void onStop() {
        this.zzbg.onStop();
    }
}
