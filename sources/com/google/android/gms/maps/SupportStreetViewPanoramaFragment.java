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
import com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate;
import com.google.android.gms.maps.internal.StreetViewLifecycleDelegate;
import com.google.android.gms.maps.internal.zzby;
import com.google.android.gms.maps.internal.zzbz;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SupportStreetViewPanoramaFragment extends Fragment {
    private final zzb zzci;

    @VisibleForTesting
    static class zza implements StreetViewLifecycleDelegate {
        private final Fragment fragment;
        private final IStreetViewPanoramaFragmentDelegate zzbu;

        public zza(Fragment r1, IStreetViewPanoramaFragmentDelegate r2) {
            this.zzbu = (IStreetViewPanoramaFragmentDelegate) Preconditions.checkNotNull(r2);
            this.fragment = (Fragment) Preconditions.checkNotNull(r1);
        }

        @Override // com.google.android.gms.maps.internal.StreetViewLifecycleDelegate
        public final void getStreetViewPanoramaAsync(OnStreetViewPanoramaReadyCallback r3) {
            this.zzbu.getStreetViewPanoramaAsync(new zzal(this, r3));     // Catch: RemoteException -> L4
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
            this.zzbu.onCreate(r1);     // Catch: RemoteException -> L10
            zzby.zza(r1, r5);     // Catch: RemoteException -> L10
            return;
        L6:
            if (r2.containsKey("StreetViewPanoramaOptions") == false) goto L8;
            zzby.zza(r1, "StreetViewPanoramaOptions", r2.getParcelable("StreetViewPanoramaOptions"));     // Catch: RemoteException -> L10
        L10:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final View onCreateView(LayoutInflater r3, ViewGroup r4, Bundle r5) {
            Bundle r0 = new Bundle();     // Catch: RemoteException -> L5
            zzby.zza(r5, r0);     // Catch: RemoteException -> L5
            IObjectWrapper r6 = this.zzbu.onCreateView(ObjectWrapper.wrap(r3), ObjectWrapper.wrap(r4), r0);     // Catch: RemoteException -> L5
            zzby.zza(r0, r5);     // Catch: RemoteException -> L5
            return (View) ObjectWrapper.unwrap(r6);
        L5:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onDestroy() {
            this.zzbu.onDestroy();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onDestroyView() {
            this.zzbu.onDestroyView();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onInflate(Activity r3, Bundle r4, Bundle r5) {
            Bundle r6 = new Bundle();     // Catch: RemoteException -> L4
            zzby.zza(r5, r6);     // Catch: RemoteException -> L4
            this.zzbu.onInflate(ObjectWrapper.wrap(r3), null, r6);     // Catch: RemoteException -> L4
            zzby.zza(r6, r5);     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onLowMemory() {
            this.zzbu.onLowMemory();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onPause() {
            this.zzbu.onPause();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onResume() {
            this.zzbu.onResume();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onSaveInstanceState(Bundle r3) {
            Bundle r0 = new Bundle();     // Catch: RemoteException -> L4
            zzby.zza(r3, r0);     // Catch: RemoteException -> L4
            this.zzbu.onSaveInstanceState(r0);     // Catch: RemoteException -> L4
            zzby.zza(r0, r3);     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onStart() {
            this.zzbu.onStart();     // Catch: RemoteException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onStop() {
            this.zzbu.onStop();     // Catch: RemoteException -> L4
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
        private final List<OnStreetViewPanoramaReadyCallback> zzbw;

        @VisibleForTesting
        zzb(Fragment r2) {
            this.zzbw = new ArrayList();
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
            if (getDelegate() != null) goto L23;
            MapsInitializer.initialize(this.zzbe);     // Catch: RemoteException -> L14 GooglePlayServicesNotAvailableException -> L18
            IStreetViewPanoramaFragmentDelegate r0 = zzbz.zza(this.zzbe).zzd(ObjectWrapper.wrap(this.zzbe));     // Catch: RemoteException -> L14 GooglePlayServicesNotAvailableException -> L18
            this.zzbd.onDelegateCreated(new zza(this.fragment, r0));     // Catch: RemoteException -> L14 GooglePlayServicesNotAvailableException -> L18
            Iterator<OnStreetViewPanoramaReadyCallback> r1 = this.zzbw.iterator();     // Catch: RemoteException -> L14 GooglePlayServicesNotAvailableException -> L18
        L10:
            if (r1.hasNext() == false) goto L12;
            OnStreetViewPanoramaReadyCallback r2 = r1.next();     // Catch: RemoteException -> L14 GooglePlayServicesNotAvailableException -> L18
            getDelegate().getStreetViewPanoramaAsync(r2);     // Catch: RemoteException -> L14 GooglePlayServicesNotAvailableException -> L18
            goto L10
        L12:
            this.zzbw.clear();     // Catch: RemoteException -> L14 GooglePlayServicesNotAvailableException -> L18
            return;
        L14:
            e = move-exception;
            throw new RuntimeRemoteException(e);
        L24:
            return;
        }

        @Override // com.google.android.gms.dynamic.DeferredLifecycleHelper
        protected final void createDelegate(OnDelegateCreatedListener<zza> r1) {
            this.zzbd = r1;
            zzd();
        }

        public final void getStreetViewPanoramaAsync(OnStreetViewPanoramaReadyCallback r2) {
            if (getDelegate() == null) goto L6;
            getDelegate().getStreetViewPanoramaAsync(r2);
            return;
        L6:
            this.zzbw.add(r2);
        }
    }

    public SupportStreetViewPanoramaFragment() {
        this.zzci = new zzb(this);
    }

    public static SupportStreetViewPanoramaFragment newInstance() {
        return new SupportStreetViewPanoramaFragment();
    }

    public static SupportStreetViewPanoramaFragment newInstance(StreetViewPanoramaOptions r3) {
        SupportStreetViewPanoramaFragment r0 = new SupportStreetViewPanoramaFragment();
        Bundle r1 = new Bundle();
        r1.putParcelable("StreetViewPanoramaOptions", r3);
        r0.setArguments(r1);
        return r0;
    }

    public void getStreetViewPanoramaAsync(OnStreetViewPanoramaReadyCallback r2) {
        Preconditions.checkMainThread("getStreetViewPanoramaAsync() must be called on the main thread");
        this.zzci.getStreetViewPanoramaAsync(r2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle r2) {
        if (r2 == null) goto L4;
        r2.setClassLoader(SupportStreetViewPanoramaFragment.class.getClassLoader());
    L4:
        super.onActivityCreated(r2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity r2) {
        super.onAttach(r2);
        zzb.zza(this.zzci, r2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle r2) {
        super.onCreate(r2);
        this.zzci.onCreate(r2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater r2, ViewGroup r3, Bundle r4) {
        return this.zzci.onCreateView(r2, r3, r4);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.zzci.onDestroy();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.zzci.onDestroyView();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onInflate(Activity r3, AttributeSet r4, Bundle r5) {
        StrictMode.ThreadPolicy r0 = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(r0).permitAll().build());
        super.onInflate(r3, r4, r5);     // Catch: Throwable -> L6
        zzb.zza(this.zzci, r3);     // Catch: Throwable -> L6
        Bundle r6 = new Bundle();     // Catch: Throwable -> L6
        this.zzci.onInflate(r3, r6, r5);     // Catch: Throwable -> L6
        StrictMode.setThreadPolicy(r0);
        return;
    L6:
        th = move-exception;
        StrictMode.setThreadPolicy(r0);
        throw th;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        this.zzci.onLowMemory();
        super.onLowMemory();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        this.zzci.onPause();
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.zzci.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle r2) {
        if (r2 == null) goto L4;
        r2.setClassLoader(SupportStreetViewPanoramaFragment.class.getClassLoader());
    L4:
        super.onSaveInstanceState(r2);
        this.zzci.onSaveInstanceState(r2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.zzci.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        this.zzci.onStop();
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle r1) {
        super.setArguments(r1);
    }
}
