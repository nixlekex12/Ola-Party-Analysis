package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.a;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.internal.common.zzi;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd extends Fragment implements LifecycleFragment {
    private static final WeakHashMap zza = null;
    private final Map zzb;
    private int zzc;

    @Nullable
    private Bundle zzd;

    static {
        zza = new WeakHashMap();
    }

    public zzd() {
        this.zzb = Collections.synchronizedMap(new a());
        this.zzc = 0;
    }

    static /* bridge */ /* synthetic */ int zza(zzd r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ Bundle zzb(zzd r0) {
        return r0.zzd;
    }

    public static zzd zzc(FragmentActivity r4) {
        WeakHashMap r1 = zza;
        WeakReference r2 = (WeakReference) r1.get(r4);
        if (r2 == null) goto L18;
        zzd r3 = (zzd) r2.get();
        if (r3 == null) goto L18;
        return r3;
    L18:
        zzd r5 = (zzd) r4.getSupportFragmentManager().findFragmentByTag("SupportLifecycleFragmentImpl");     // Catch: ClassCastException -> L15
        if (r5 != null) goto L11;
    L12:
        r5 = new zzd();
        r4.getSupportFragmentManager().beginTransaction().e(r5, "SupportLifecycleFragmentImpl").i();
    L13:
        r1.put(r4, new WeakReference(r5));
        return r5;
    L11:
        if (r5.isRemoving() == false) goto L13;
    L15:
        e = move-exception;
        throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final void addCallback(String r3, @NonNull LifecycleCallback r4) {
        if (this.zzb.containsKey(r3) == true) goto L9;
        this.zzb.put(r3, r4);
        if (this.zzc <= 0) goto L10;
        new zzi(Looper.getMainLooper()).post(new zzc(this, r4, r3));
        return;
    L10:
        return;
    L9:
        throw new IllegalArgumentException("LifecycleCallback with tag " + r3 + " already added to this fragment.");
    }

    @Override // androidx.fragment.app.Fragment
    public final void dump(String r3, @Nullable FileDescriptor r4, PrintWriter r5, @Nullable String[] r6) {
        super.dump(r3, r4, r5, r6);
        Iterator r0 = this.zzb.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((LifecycleCallback) r0.next()).dump(r3, r4, r5, r6);
        goto L4
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    @Nullable
    public final <T extends LifecycleCallback> T getCallbackOrNull(String r2, Class<T> r3) {
        return r3.cast(this.zzb.get(r2));
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    @Nullable
    public final /* synthetic */ Activity getLifecycleActivity() {
        return getActivity();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final boolean isCreated() {
        if (this.zzc <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final boolean isStarted() {
        if (this.zzc < 2) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int r3, int r4, @Nullable Intent r5) {
        super.onActivityResult(r3, r4, r5);
        Iterator r0 = this.zzb.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((LifecycleCallback) r0.next()).onActivityResult(r3, r4, r5);
        goto L4
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle r4) {
        super.onCreate(r4);
        this.zzc = 1;
        this.zzd = r4;
        Iterator r0 = this.zzb.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        Map.Entry r1 = (Map.Entry) r0.next();
        LifecycleCallback r2 = (LifecycleCallback) r1.getValue();
        if (r4 == null) goto L8;
        Bundle r3 = r4.getBundle((String) r1.getKey());
    L9:
        r2.onCreate(r3);
        goto L4
    L8:
        r3 = null;
        goto L9
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.zzc = 5;
        Iterator r0 = this.zzb.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((LifecycleCallback) r0.next()).onDestroy();
        goto L4
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.zzc = 3;
        Iterator r0 = this.zzb.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((LifecycleCallback) r0.next()).onResume();
        goto L4
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle r5) {
        super.onSaveInstanceState(r5);
        if (r5 == null) goto L9;
        Iterator r0 = this.zzb.entrySet().iterator();
    L7:
        if (r0.hasNext() == false) goto L11;
        Map.Entry r1 = (Map.Entry) r0.next();
        Bundle r2 = new Bundle();
        ((LifecycleCallback) r1.getValue()).onSaveInstanceState(r2);
        r5.putBundle((String) r1.getKey(), r2);
        goto L7
    L11:
        return;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.zzc = 2;
        Iterator r0 = this.zzb.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((LifecycleCallback) r0.next()).onStart();
        goto L4
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.zzc = 4;
        Iterator r0 = this.zzb.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((LifecycleCallback) r0.next()).onStop();
        goto L4
    }
}
