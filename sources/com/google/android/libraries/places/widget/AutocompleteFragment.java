package com.google.android.libraries.places.widget;

import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.internal.zzgt;
import com.google.android.libraries.places.internal.zzhh;
import com.google.android.libraries.places.internal.zzhm;
import com.google.android.libraries.places.internal.zziy;
import com.google.android.libraries.places.internal.zzjq;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.live.party.R;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class AutocompleteFragment extends Fragment {
    private View zza;
    private View zzb;
    private EditText zzc;

    @Nullable
    private LocationBias zzd;

    @Nullable
    private LocationRestriction zze;

    @Nullable
    private String zzf;

    @Nullable
    private TypeFilter zzg;

    @Nullable
    private zzjq zzh;

    @Nullable
    private PlaceSelectionListener zzi;

    public AutocompleteFragment() {
    }

    private final void zzb() {
        if (true == this.zzc.getText().toString().isEmpty()) goto L5;
        int r0 = 0;
    L6:
        this.zzb.setVisibility(r0);
        return;
    L5:
        r0 = 8;
        goto L6
    }

    @Override // android.app.Fragment
    public void onActivityResult(int r4, int r5, @Nullable Intent r6) {
        getView().setEnabled(true);     // Catch: RuntimeException -> L18 Throwable -> L20
        if (r4 == 30421) goto L6;
    L16:
        super.onActivityResult(r4, r5, r6);     // Catch: RuntimeException -> L18 Throwable -> L20
        return;
    L6:
        if (this.zzi != null) goto L11;
        if (Log.isLoggable("Places", 5) == false) goto L15;
        Log.w("Places", "No PlaceSelectionListener is set. No result will be delivered.");     // Catch: RuntimeException -> L18 Throwable -> L20
    L15:
        r4 = 30421;
        goto L16
    L11:
        if (r5 != (-1)) goto L13;
        Place r7 = Autocomplete.getPlaceFromIntent(r6);     // Catch: RuntimeException -> L18 Throwable -> L20
        this.zzi.onPlaceSelected(r7);     // Catch: RuntimeException -> L18 Throwable -> L20
        setText(r7.getName());     // Catch: RuntimeException -> L18 Throwable -> L20
        goto L15
    L13:
        if (r5 != 2) goto L15;
        Status r8 = Autocomplete.getStatusFromIntent(r6);     // Catch: RuntimeException -> L18 Throwable -> L20
        this.zzi.onError(r8);     // Catch: RuntimeException -> L18 Throwable -> L20
        r4 = 30421;
        r5 = 2;
    L20:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // android.app.Fragment
    @RecentlyNonNull
    public View onCreateView(@RecentlyNonNull LayoutInflater r2, @Nullable ViewGroup r3, @Nullable Bundle r4) {
        View r5 = r2.inflate(R.layout.places_autocomplete_fragment, r3, false);     // Catch: Throwable -> L5 Error -> L7
        this.zza = r5.findViewById(R.id.places_autocomplete_search_button);     // Catch: Throwable -> L5 Error -> L7
        this.zzb = r5.findViewById(R.id.places_autocomplete_clear_button);     // Catch: Throwable -> L5 Error -> L7
        this.zzc = (EditText) r5.findViewById(R.id.places_autocomplete_search_input);     // Catch: Throwable -> L5 Error -> L7
        String r6 = zzhm.zzc(r2.getContext(), R.string.places_autocomplete_search_hint);     // Catch: Throwable -> L5 Error -> L7
        this.zzc.setHint(r6);     // Catch: Throwable -> L5 Error -> L7
        View.OnClickListener r7 = new zzc(this);     // Catch: Throwable -> L5 Error -> L7
        this.zza.setOnClickListener(r7);     // Catch: Throwable -> L5 Error -> L7
        this.zzc.setOnClickListener(r7);     // Catch: Throwable -> L5 Error -> L7
        this.zzb.setOnClickListener(new zzd(this));     // Catch: Throwable -> L5 Error -> L7
        zzb();     // Catch: Throwable -> L5 Error -> L7
        r5.setEnabled(false);     // Catch: Throwable -> L5 Error -> L7
        return r5;
    L5:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        this.zza = null;     // Catch: RuntimeException -> L5 Throwable -> L7
        this.zzb = null;     // Catch: RuntimeException -> L5 Throwable -> L7
        this.zzc = null;     // Catch: RuntimeException -> L5 Throwable -> L7
        super.onDestroyView();     // Catch: RuntimeException -> L5 Throwable -> L7
        return;
    L7:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    public void setCountry(@Nullable String r1) {
        this.zzf = r1;
    }

    public void setHint(@Nullable CharSequence r2) {
        if (r2 == null) goto L12;
    L5:
        this.zzc.setHint(r2);     // Catch: Throwable -> L7 Error -> L9
        this.zza.setContentDescription(r2);     // Catch: Throwable -> L7 Error -> L9
        return;
    L7:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    L12:
        r2 = getString(R.string.places_autocomplete_search_hint);     // Catch: Throwable -> L7 Error -> L9
        goto L5
    }

    public void setLocationBias(@Nullable LocationBias r1) {
        this.zzd = r1;
    }

    public void setLocationRestriction(@Nullable LocationRestriction r1) {
        this.zze = r1;
    }

    public void setOnPlaceSelectedListener(@Nullable PlaceSelectionListener r1) {
        this.zzi = r1;
    }

    public void setPlaceFields(@RecentlyNonNull List<Place.Field> r2) {
        zziy.zzc(r2, "Place Fields must not be null.");     // Catch: Throwable -> L4 Error -> L6
        this.zzh = zzjq.zzj(r2);     // Catch: Throwable -> L4 Error -> L6
        getView().setEnabled(true);     // Catch: Throwable -> L4 Error -> L6
        return;
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    public void setText(@Nullable CharSequence r2) {
        this.zzc.setText(r2);     // Catch: RuntimeException -> L4 Throwable -> L6
        zzb();     // Catch: RuntimeException -> L4 Throwable -> L6
        return;
    L6:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    public void setTypeFilter(@Nullable TypeFilter r1) {
        this.zzg = r1;
    }

    final /* synthetic */ void zza(View r3) {
        if (getView().isEnabled() == true) goto L8;
        zziy.zzc(this.zzh, "Place Fields must be set.");
        if (Log.isLoggable("Places", 6) == false) goto L10;
        Log.e("Places", "Autocomplete activity cannot be launched until fragment is enabled.");
        return;
    L10:
        return;
    L8:
        Autocomplete.IntentBuilder r4 = new Autocomplete.IntentBuilder(AutocompleteActivityMode.OVERLAY, this.zzh);
        r4.setInitialQuery(this.zzc.getText().toString());
        r4.setHint(this.zzc.getHint().toString());
        r4.setCountry(this.zzf);
        r4.setLocationBias(this.zzd);
        r4.setLocationRestriction(this.zze);
        r4.setTypeFilter(this.zzg);
        r4.zza(zzhh.zza);
        Intent r5 = r4.build(getActivity());
        getView().setEnabled(false);
        startActivityForResult(r5, 30421);
    }
}
