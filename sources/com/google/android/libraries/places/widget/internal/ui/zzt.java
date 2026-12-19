package com.google.android.libraries.places.widget.internal.ui;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.internal.zzgt;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
public final class zzt extends RecyclerView.a0 {
    private final TextView zza;
    private final TextView zzb;
    private AutocompletePrediction zzc;
    private boolean zzd;

    public zzt(final zzb r2, View r3) {
        super(r3);
        this.zza = (TextView) r3.findViewById(R.id.places_autocomplete_prediction_primary_text);
        this.zzb = (TextView) r3.findViewById(R.id.places_autocomplete_prediction_secondary_text);
        this.itemView.setOnClickListener(new zzs(this, r2));
    }

    public final void zza(AutocompletePrediction r4, boolean r5) {
        this.zzc = r4;
        this.zzd = r5;
        this.zza.setText(r4.getPrimaryText(new ForegroundColorSpan(ContextCompat.getColor(this.itemView.getContext(), R.color.places_autocomplete_prediction_primary_text_highlight))));
        SpannableString r6 = r4.getSecondaryText(null);
        this.zzb.setText(r6);
        if (r6.length() != 0) goto L7;
        this.zzb.setVisibility(8);
        TextView r7 = this.zza;
        int r8 = 16;
    L5:
        r7.setGravity(r8);
        return;
    L7:
        this.zzb.setVisibility(0);
        r7 = this.zza;
        r8 = 80;
        goto L5
    }

    public final boolean zzb() {
        return this.zzd;
    }

    final /* synthetic */ void zzc(zzb r2, View r3) {
        AutocompletePrediction r4 = this.zzc;
        if (r4 != null) goto L12;
        return;
    L12:
        int r0 = getAdapterPosition();     // Catch: RuntimeException -> L6 Throwable -> L8
        r2.zza.zze(r4, r0);     // Catch: RuntimeException -> L6 Throwable -> L8
        return;
    L8:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }
}
