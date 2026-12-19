package com.google.android.libraries.places.widget.internal.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.internal.zzgt;
import com.live.party.R;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzr extends r {
    private int zza;
    private boolean zzb;
    private final zzb zzc;

    public zzr(zzb r3) {
        super(new zzq(null));
        this.zzb = true;
        this.zzc = r3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        zzb((zzt) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return zza(r1, r2);
    }

    @Override // androidx.recyclerview.widget.r
    public final void submitList(@Nullable List r3) {
        int r1 = 0;
        if (this.zza != 0) goto L8;
        if (r3 == null) goto L8;
        if (r3.isEmpty() == true) goto L8;
        boolean r0 = true;
    L9:
        this.zzb = r0;     // Catch: RuntimeException -> L15 Throwable -> L17
        if (r3 == null) goto L13;
        r1 = r3.size();     // Catch: RuntimeException -> L15 Throwable -> L17
    L13:
        this.zza = r1;     // Catch: RuntimeException -> L15 Throwable -> L17
        super.submitList(r3);     // Catch: RuntimeException -> L15 Throwable -> L17
        return;
    L8:
        r0 = false;
    L17:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    public final zzt zza(ViewGroup r5, int r6) {
        LayoutInflater r7 = LayoutInflater.from(r5.getContext());     // Catch: Throwable -> L4 Error -> L6
        return new zzt(this.zzc, r7.inflate(R.layout.places_autocomplete_prediction, r5, false));
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    public final void zzb(zzt r2, int r3) {
        r2.zza((AutocompletePrediction) getItem(r3), this.zzb);     // Catch: RuntimeException -> L4 Throwable -> L6
        return;
    L6:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }
}
