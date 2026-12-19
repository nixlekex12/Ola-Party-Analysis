package com.google.android.libraries.places.widget.internal.ui;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.h;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.internal.zzgt;

/* JADX INFO: loaded from: classes3.dex */
final class zzq extends h.f {
    private zzq() {
    }

    /* synthetic */ zzq(zzp r1) {
    }

    public static final boolean zza(AutocompletePrediction r0, AutocompletePrediction r1) {
        return r0.getPlaceId().equals(r1.getPlaceId());
    L6:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // androidx.recyclerview.widget.h.f
    @SuppressLint({"DiffUtilEquals"})
    public final /* synthetic */ boolean areContentsTheSame(Object r1, Object r2) {
        return ((AutocompletePrediction) r1).equals((AutocompletePrediction) r2);
    }

    @Override // androidx.recyclerview.widget.h.f
    public final /* bridge */ /* synthetic */ boolean areItemsTheSame(Object r1, Object r2) {
        return zza((AutocompletePrediction) r1, (AutocompletePrediction) r2);
    }
}
