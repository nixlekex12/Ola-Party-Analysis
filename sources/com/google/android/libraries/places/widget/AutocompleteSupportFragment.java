package com.google.android.libraries.places.widget;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.t;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.internal.zzgt;
import com.google.android.libraries.places.internal.zzhh;
import com.google.android.libraries.places.internal.zzhi;
import com.google.android.libraries.places.internal.zzhj;
import com.google.android.libraries.places.internal.zzhm;
import com.google.android.libraries.places.internal.zzjq;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.live.party.R;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AutocompleteSupportFragment extends Fragment {
    private final t zza;
    private final t zzb;
    private zzhi zzc;

    @Nullable
    private PlaceSelectionListener zzd;

    public AutocompleteSupportFragment() {
        super(R.layout.places_autocomplete_fragment);
        this.zza = new t();
        this.zzb = new t();
        this.zzc = zzhj.zzn(AutocompleteActivityMode.OVERLAY, zzjq.zzl(), zzhh.zza);
    }

    @RecentlyNonNull
    public static AutocompleteSupportFragment newInstance() {
        return new AutocompleteSupportFragment();
    }

    static /* synthetic */ void zzd(EditText r0, View r1, CharSequence r2) {
        r0.setHint(r2);     // Catch: Throwable -> L4 Error -> L6
        r1.setContentDescription(r2);     // Catch: Throwable -> L4 Error -> L6
        return;
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    private final void zze() {
        Intent r0 = new Autocomplete.IntentBuilder(this.zzc.zzm()).build(requireContext());
        if (requireView().isEnabled() == false) goto L6;
        requireView().setEnabled(false);
        startActivityForResult(r0, 30421);
        return;
    }

    private final void zzf(View r3) {
        if (true == TextUtils.isEmpty((CharSequence) this.zza.f())) goto L5;
        int r0 = 0;
    L6:
        r3.setVisibility(r0);
        return;
    L5:
        r0 = 8;
        goto L6
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int r2, int r3, @Nullable Intent r4) {
        if (r2 == 30421) goto L29;
        return;
    L29:
        PlaceSelectionListener r5 = this.zzd;     // Catch: Throwable -> L23 Error -> L25
        if (r5 == null) goto L9;
        if (r4 != null) goto L18;
        if (Log.isLoggable("Places", 6) == false) goto L31;
        Log.e("Places", "Intent data was null.");     // Catch: Throwable -> L23 Error -> L25
        return;
    L31:
        return;
    L18:
        if (r3 != (-1)) goto L21;
        Place r6 = Autocomplete.getPlaceFromIntent(r4);     // Catch: Throwable -> L23 Error -> L25
        r5.onPlaceSelected(r6);     // Catch: Throwable -> L23 Error -> L25
        setText(r6.getName());     // Catch: Throwable -> L23 Error -> L25
        return;
    L21:
        r5.onError(Autocomplete.getStatusFromIntent(r4));     // Catch: Throwable -> L23 Error -> L25
        return;
    L9:
        if (Log.isLoggable("Places", 5) == false) goto L30;
        Log.w("Places", "No PlaceSelectionListener is set. No result will be delivered.");     // Catch: Throwable -> L23 Error -> L25
        return;
    L30:
        return;
    L23:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle r3) {
        super.onCreate(r3);
        if (r3 != null) goto L21;
        return;
    L21:
        zzhj r4 = (zzhj) r3.getParcelable("options");     // Catch: RuntimeException -> L15 Throwable -> L17
        if (r4 != null) goto L8;
        return;
    L8:
        if (this.zza.f() != 0) goto L11;
        this.zza.n(r4.zzm());     // Catch: RuntimeException -> L15 Throwable -> L17
    L11:
        if (this.zzb.f() != 0) goto L13;
        this.zzb.n(r4.zzl());     // Catch: RuntimeException -> L15 Throwable -> L17
    L13:
        this.zzc = r4.zzg();     // Catch: RuntimeException -> L15 Throwable -> L17
        return;
    L17:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        requireView().setEnabled(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@RecentlyNonNull Bundle r3) {
        r3.putParcelable("options", this.zzc.zzm());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@RecentlyNonNull View r5, @Nullable Bundle r6) {
        final View r7 = r5.findViewById(R.id.places_autocomplete_search_button);
        final View r0 = r5.findViewById(R.id.places_autocomplete_clear_button);
        final EditText r8 = (EditText) r5.findViewById(R.id.places_autocomplete_search_input);
        r8.setHint(zzhm.zzc(requireContext(), R.string.places_autocomplete_search_hint));
        r7.setOnClickListener(new zze(this));
        r8.setOnClickListener(new zzf(this));
        r0.setOnClickListener(new zzg(this));
        zzf(r0);
        this.zza.j(getViewLifecycleOwner(), new zzh(this, r8, r0));
        this.zzb.j(getViewLifecycleOwner(), new zzi(r8, r7));
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setActivityMode(@RecentlyNonNull AutocompleteActivityMode r2) {
        this.zzc.zzf(r2);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setCountries(@RecentlyNonNull List<String> r2) {
        this.zzc.zza(r2);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setCountries(@RecentlyNonNull String... r2) {
        this.zzc.zza(zzjq.zzk(r2));
        return this;
    }

    @RecentlyNonNull
    @Deprecated
    public AutocompleteSupportFragment setCountry(@Nullable String r2) {
        this.zzc.zzn(r2);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @RecentlyNonNull
    public AutocompleteSupportFragment setHint(@Nullable CharSequence r3) {
        if (r3 == null) goto L4;
        this.zzc.zzb(r3.toString());     // Catch: Throwable -> L9 Error -> L11
        t r0 = this.zzb;     // Catch: Throwable -> L9 Error -> L11
        CharSequence r4 = r3;
    L5:
        r0.n(r4);     // Catch: Throwable -> L9 Error -> L11
        return this;
    L4:
        String r5 = getString(R.string.places_autocomplete_search_hint);     // Catch: Throwable -> L9 Error -> L11
        this.zzc.zzb(r5);     // Catch: Throwable -> L9 Error -> L11
        r0 = this.zzb;     // Catch: Throwable -> L9 Error -> L11
        r4 = r5;
    L9:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setLocationBias(@Nullable LocationBias r2) {
        this.zzc.zzd(r2);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setLocationRestriction(@Nullable LocationRestriction r2) {
        this.zzc.zze(r2);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setOnPlaceSelectedListener(@Nullable PlaceSelectionListener r1) {
        this.zzd = r1;
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setPlaceFields(@RecentlyNonNull List<Place.Field> r2) {
        this.zzc.zzh(r2);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setText(@Nullable CharSequence r3) {
        zzhi r0 = this.zzc;     // Catch: Throwable -> L8 Error -> L10
        if (TextUtils.isEmpty(r3) == false) goto L5;
        String r1 = null;
    L6:
        r0.zzc(r1);     // Catch: Throwable -> L8 Error -> L10
        this.zza.n(r3);     // Catch: Throwable -> L8 Error -> L10
        return this;
    L5:
        r1 = r3.toString();     // Catch: Throwable -> L8 Error -> L10
    L8:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @RecentlyNonNull
    @Deprecated
    public AutocompleteSupportFragment setTypeFilter(@Nullable TypeFilter r2) {
        this.zzc.zzk(r2);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setTypesFilter(@RecentlyNonNull List<String> r2) {
        this.zzc.zzl(r2);
        return this;
    }

    final /* synthetic */ void zza(View r1) {
        zze();
    }

    final /* synthetic */ void zzb(View r1) {
        zze();
    }

    final /* synthetic */ void zzc(EditText r1, View r2, CharSequence r3) {
        r1.setText(r3);     // Catch: Throwable -> L4 Error -> L6
        zzf(r2);     // Catch: Throwable -> L4 Error -> L6
        return;
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }
}
