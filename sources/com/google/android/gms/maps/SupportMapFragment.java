package com.google.android.gms.maps;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.DeferredLifecycleHelper;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.OnDelegateCreatedListener;
import com.google.android.gms.maps.internal.IMapFragmentDelegate;
import com.google.android.gms.maps.internal.MapLifecycleDelegate;
import com.google.android.gms.maps.internal.zzby;
import com.google.android.gms.maps.internal.zzbz;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SupportMapFragment extends Fragment {
    private final zzb zzch;

    @VisibleForTesting
    static class zza implements MapLifecycleDelegate {
        private final Fragment fragment;
        private final IMapFragmentDelegate zzbb;

        public zza(Fragment r1, IMapFragmentDelegate r2) {
            this.zzbb = (IMapFragmentDelegate) Preconditions.checkNotNull(r2);
            this.fragment = (Fragment) Preconditions.checkNotNull(r1);
        }

        @Override // com.google.android.gms.maps.internal.MapLifecycleDelegate
        public final void getMapAsync(OnMapReadyCallback r3) {
            this.zzbb.getMapAsync(new zzak(this, r3));     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onCreate(Bundle r5) {
            Bundle r1 = new Bundle();     // Catch: RemoteException -> L10
            zzby.zza(r5, r1);     // Catch: RemoteException -> L10
            Bundle r2 = this.fragment.getArguments();     // Catch: RemoteException -> L10
            if (r2 != null) goto L6;
        L8:
            this.zzbb.onCreate(r1);     // Catch: RemoteException -> L10
            zzby.zza(r1, r5);     // Catch: RemoteException -> L10
            return;
        L6:
            if (r2.containsKey("MapOptions") == false) goto L8;
            zzby.zza(r1, "MapOptions", r2.getParcelable("MapOptions"));     // Catch: RemoteException -> L10
        L10:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final View onCreateView(LayoutInflater r3, ViewGroup r4, Bundle r5) {
            Bundle r0 = new Bundle();     // Catch: RemoteException -> L5
            zzby.zza(r5, r0);     // Catch: RemoteException -> L5
            IObjectWrapper r6 = this.zzbb.onCreateView(ObjectWrapper.wrap(r3), ObjectWrapper.wrap(r4), r0);     // Catch: RemoteException -> L5
            zzby.zza(r0, r5);     // Catch: RemoteException -> L5
            return (View) ObjectWrapper.unwrap(r6);
        L5:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onDestroy() {
            this.zzbb.onDestroy();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onDestroyView() {
            this.zzbb.onDestroyView();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        public final void onEnterAmbient(Bundle r3) {
            Bundle r0 = new Bundle();     // Catch: RemoteException -> L4
            zzby.zza(r3, r0);     // Catch: RemoteException -> L4
            this.zzbb.onEnterAmbient(r0);     // Catch: RemoteException -> L4
            zzby.zza(r0, r3);     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        public final void onExitAmbient() {
            this.zzbb.onExitAmbient();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onInflate(Activity r3, Bundle r4, Bundle r5) {
            GoogleMapOptions r6 = (GoogleMapOptions) r4.getParcelable("MapOptions");
            Bundle r0 = new Bundle();     // Catch: RemoteException -> L5
            zzby.zza(r5, r0);     // Catch: RemoteException -> L5
            this.zzbb.onInflate(ObjectWrapper.wrap(r3), r6, r0);     // Catch: RemoteException -> L5
            zzby.zza(r0, r5);     // Catch: RemoteException -> L5
            return;
        L5:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onLowMemory() {
            this.zzbb.onLowMemory();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onPause() {
            this.zzbb.onPause();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onResume() {
            this.zzbb.onResume();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onSaveInstanceState(Bundle r3) {
            Bundle r0 = new Bundle();     // Catch: RemoteException -> L4
            zzby.zza(r3, r0);     // Catch: RemoteException -> L4
            this.zzbb.onSaveInstanceState(r0);     // Catch: RemoteException -> L4
            zzby.zza(r0, r3);     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onStart() {
            this.zzbb.onStart();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onStop() {
            this.zzbb.onStop();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }
    }

    @VisibleForTesting
    static class zzb extends DeferredLifecycleHelper<zza> {
        private final Fragment fragment;
        private OnDelegateCreatedListener<zza> zzbd;
        private Activity zzbe;
        private final List<OnMapReadyCallback> zzbf;

        @VisibleForTesting
        zzb(Fragment r2) {
            this.zzbf = new ArrayList();
            this.fragment = r2;
        }

        private final void setActivity(Activity r1) {
            this.zzbe = r1;
            zzd();
        }

        static /* synthetic */ void zza(zzb r0, Activity r1) {
            r0.setActivity(r1);
        }

        private final void zzd() {
            if (this.zzbe != null) goto L5;
            return;
        L5:
            if (this.zzbd != null) goto L7;
            return;
        L7:
            if (getDelegate() != null) goto L26;
            MapsInitializer.initialize(this.zzbe);     // Catch: RemoteException -> L17 GooglePlayServicesNotAvailableException -> L21
            IMapFragmentDelegate r0 = zzbz.zza(this.zzbe).zzc(ObjectWrapper.wrap(this.zzbe));     // Catch: RemoteException -> L17 GooglePlayServicesNotAvailableException -> L21
            if (r0 != null) goto L11;
            return;
        L11:
            this.zzbd.onDelegateCreated(new zza(this.fragment, r0));     // Catch: RemoteException -> L17 GooglePlayServicesNotAvailableException -> L21
            Iterator<OnMapReadyCallback> r1 = this.zzbf.iterator();     // Catch: RemoteException -> L17 GooglePlayServicesNotAvailableException -> L21
        L13:
            if (r1.hasNext() == false) goto L15;
            OnMapReadyCallback r2 = r1.next();     // Catch: RemoteException -> L17 GooglePlayServicesNotAvailableException -> L21
            getDelegate().getMapAsync(r2);     // Catch: RemoteException -> L17 GooglePlayServicesNotAvailableException -> L21
            goto L13
        L15:
            this.zzbf.clear();     // Catch: RemoteException -> L17 GooglePlayServicesNotAvailableException -> L21
            return;
        L17:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        L27:
            return;
        }

        @Override // com.google.android.gms.dynamic.DeferredLifecycleHelper
        protected final void createDelegate(OnDelegateCreatedListener<zza> r1) {
            this.zzbd = r1;
            zzd();
        }

        public final void getMapAsync(OnMapReadyCallback r2) {
            if (getDelegate() == null) goto L6;
            getDelegate().getMapAsync(r2);
            return;
        L6:
            this.zzbf.add(r2);
        }
    }

    public SupportMapFragment() {
        this.zzch = new zzb(this);
    }

    public static SupportMapFragment newInstance() {
        return new SupportMapFragment();
    }

    public static SupportMapFragment newInstance(GoogleMapOptions r3) {
        SupportMapFragment r0 = new SupportMapFragment();
        Bundle r1 = new Bundle();
        r1.putParcelable("MapOptions", r3);
        r0.setArguments(r1);
        return r0;
    }

    public void getMapAsync(OnMapReadyCallback r2) {
        Preconditions.checkMainThread("getMapAsync must be called on the main thread.");
        this.zzch.getMapAsync(r2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle r2) {
        if (r2 == null) goto L4;
        r2.setClassLoader(SupportMapFragment.class.getClassLoader());
    L4:
        super.onActivityCreated(r2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity r2) {
        super.onAttach(r2);
        zzb.zza(this.zzch, r2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle r2) {
        super.onCreate(r2);
        this.zzch.onCreate(r2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater r2, ViewGroup r3, Bundle r4) {
        View r5 = this.zzch.onCreateView(r2, r3, r4);
        r5.setClickable(true);
        return r5;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.zzch.onDestroy();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.zzch.onDestroyView();
        super.onDestroyView();
    }

    public final void onEnterAmbient(Bundle r3) {
        Preconditions.checkMainThread("onEnterAmbient must be called on the main thread.");
        zzb r0 = this.zzch;
        if (r0.getDelegate() == null) goto L6;
        r0.getDelegate().onEnterAmbient(r3);
        return;
    }

    public final void onExitAmbient() {
        Preconditions.checkMainThread("onExitAmbient must be called on the main thread.");
        zzb r0 = this.zzch;
        if (r0.getDelegate() == null) goto L6;
        r0.getDelegate().onExitAmbient();
        return;
    }

    @Override // androidx.fragment.app.Fragment
    public void onInflate(Activity r4, AttributeSet r5, Bundle r6) {
        StrictMode.ThreadPolicy r0 = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(r0).permitAll().build());
        super.onInflate(r4, r5, r6);     // Catch: Throwable -> L6
        zzb.zza(this.zzch, r4);     // Catch: Throwable -> L6
        GoogleMapOptions r7 = GoogleMapOptions.createFromAttributes(r4, r5);     // Catch: Throwable -> L6
        Bundle r1 = new Bundle();     // Catch: Throwable -> L6
        r1.putParcelable("MapOptions", r7);     // Catch: Throwable -> L6
        this.zzch.onInflate(r4, r1, r6);     // Catch: Throwable -> L6
        StrictMode.setThreadPolicy(r0);
        return;
    L6:
        th = move-exception;
        StrictMode.setThreadPolicy(r0);
        throw th;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        this.zzch.onLowMemory();
        super.onLowMemory();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        this.zzch.onPause();
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.zzch.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle r2) {
        if (r2 == null) goto L4;
        r2.setClassLoader(SupportMapFragment.class.getClassLoader());
    L4:
        super.onSaveInstanceState(r2);
        this.zzch.onSaveInstanceState(r2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.zzch.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        this.zzch.onStop();
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle r1) {
        super.setArguments(r1);
    }
}
