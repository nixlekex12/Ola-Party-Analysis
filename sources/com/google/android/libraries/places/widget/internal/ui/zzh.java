package com.google.android.libraries.places.widget.internal.ui;

import android.content.Context;
import androidx.annotation.LayoutRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.internal.zzcn;
import com.google.android.libraries.places.internal.zzcq;
import com.google.android.libraries.places.internal.zzgq;
import com.google.android.libraries.places.internal.zzgr;
import com.google.android.libraries.places.internal.zzgv;
import com.google.android.libraries.places.internal.zzhj;
import com.google.android.libraries.places.internal.zzih;
import com.google.android.libraries.places.internal.zzii;

/* JADX INFO: loaded from: classes3.dex */
public final class zzh extends g {
    private final int zza;
    private final PlacesClient zzb;
    private final zzhj zzc;
    private final zzih zzd;
    private final zzcn zze;

    public zzh(@LayoutRes int r2, Context r3, zzhj r4) {
        this.zza = r2;
        Context r5 = r3.getApplicationContext();
        zzgq r6 = zzgr.zzd(r5);
        r6.zzd(2);
        zzgr r7 = r6.zze();
        zzgv r0 = new zzgv(r5);
        this.zzb = Places.zza(r5, r7);
        this.zzc = r4;
        this.zzd = new zzii(r0, r7);
        this.zze = new zzcq();
    }

    @Override // androidx.fragment.app.g
    public final Fragment instantiate(ClassLoader r10, String r11) {
        if (g.loadFragmentClass(r10, r11) != AutocompleteImplFragment.class) goto L7;
        return new AutocompleteImplFragment(this.zza, this.zzb, this.zzc, this.zzd, this.zze, null);
    L7:
        return super.instantiate(r10, r11);
    }
}
