package com.google.android.libraries.places.widget.internal.ui;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.internal.zzcn;
import com.google.android.libraries.places.internal.zzgt;
import com.google.android.libraries.places.internal.zzhj;
import com.google.android.libraries.places.internal.zzhl;
import com.google.android.libraries.places.internal.zzhm;
import com.google.android.libraries.places.internal.zzhn;
import com.google.android.libraries.places.internal.zzhx;
import com.google.android.libraries.places.internal.zzib;
import com.google.android.libraries.places.internal.zzid;
import com.google.android.libraries.places.internal.zzig;
import com.google.android.libraries.places.internal.zzih;
import com.google.android.libraries.places.internal.zziy;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.live.party.R;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ValidFragment"})
public final class AutocompleteImplFragment extends Fragment {
    private final PlacesClient zza;
    private final zzhj zzb;
    private final zzih zzc;
    private final zzcn zzd;
    private zzid zze;
    private PlaceSelectionListener zzf;
    private EditText zzg;
    private RecyclerView zzh;
    private View zzi;
    private View zzj;
    private View zzk;
    private View zzl;
    private View zzm;
    private View zzn;
    private View zzo;
    private View zzp;
    private TextView zzq;
    private TextView zzr;
    private zzr zzs;
    private final zzj zzt;

    private AutocompleteImplFragment(@LayoutRes int r2, PlacesClient r3, zzhj r4, zzih r5, zzcn r6) {
        super(r2);
        this.zzt = new zzj(this, null);
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
    }

    /* synthetic */ AutocompleteImplFragment(int r1, PlacesClient r2, zzhj r3, zzih r4, zzcn r5, zzm r6) {
        this(r1, r2, r3, r4, r5);
    }

    static /* bridge */ /* synthetic */ EditText zza(AutocompleteImplFragment r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ zzid zzb(AutocompleteImplFragment r0) {
        return r0.zze;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle r8) {
        super.onCreate(r8);
        zzig r0 = new zzig(this.zzb.zzf(), this.zzb.zzh(), this.zzb.zzm(), this.zzd);     // Catch: Throwable -> L5 Error -> L7
        zzid r1 = (zzid) new f0(this, new zzib(new zzhx(this.zza, this.zzb, r0.zzh()), r0, this.zzc)).a(zzid.class);     // Catch: Throwable -> L5 Error -> L7
        this.zze = r1;     // Catch: Throwable -> L5 Error -> L7
        r1.zze(r8);     // Catch: Throwable -> L5 Error -> L7
        requireActivity().getOnBackPressedDispatcher().a(this, new zzf(this, true));     // Catch: Throwable -> L5 Error -> L7
        return;
    L5:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.zze.zzi();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.zze.zzh();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@RecentlyNonNull View r6, @Nullable Bundle r7) {
        this.zzg = (EditText) r6.findViewById(R.id.places_autocomplete_search_bar);     // Catch: Throwable -> L29 Error -> L31
        this.zzh = (RecyclerView) r6.findViewById(R.id.places_autocomplete_list);     // Catch: Throwable -> L29 Error -> L31
        this.zzi = r6.findViewById(R.id.places_autocomplete_back_button);     // Catch: Throwable -> L29 Error -> L31
        this.zzj = r6.findViewById(R.id.places_autocomplete_clear_button);     // Catch: Throwable -> L29 Error -> L31
        this.zzk = r6.findViewById(R.id.places_autocomplete_search_bar_separator);     // Catch: Throwable -> L29 Error -> L31
        this.zzl = r6.findViewById(R.id.places_autocomplete_progress);     // Catch: Throwable -> L29 Error -> L31
        this.zzm = r6.findViewById(R.id.places_autocomplete_try_again_progress);     // Catch: Throwable -> L29 Error -> L31
        this.zzn = r6.findViewById(R.id.places_autocomplete_powered_by_google);     // Catch: Throwable -> L29 Error -> L31
        this.zzo = r6.findViewById(R.id.places_autocomplete_powered_by_google_separator);     // Catch: Throwable -> L29 Error -> L31
        this.zzp = r6.findViewById(R.id.places_autocomplete_sad_cloud);     // Catch: Throwable -> L29 Error -> L31
        this.zzq = (TextView) r6.findViewById(R.id.places_autocomplete_error_message);     // Catch: Throwable -> L29 Error -> L31
        this.zzr = (TextView) r6.findViewById(R.id.places_autocomplete_try_again);     // Catch: Throwable -> L29 Error -> L31
        this.zzg.addTextChangedListener(this.zzt);     // Catch: Throwable -> L29 Error -> L31
        this.zzg.setOnFocusChangeListener(new zzl(null));     // Catch: Throwable -> L29 Error -> L31
        EditText r8 = this.zzg;     // Catch: Throwable -> L29 Error -> L31
        if (TextUtils.isEmpty(this.zzb.zzl()) == false) goto L6;
        String r0 = zzhm.zzc(requireContext(), R.string.places_autocomplete_search_hint);     // Catch: Throwable -> L29 Error -> L31
    L7:
        r8.setHint(r0);     // Catch: Throwable -> L29 Error -> L31
        AutocompleteActivityMode r9 = AutocompleteActivityMode.FULLSCREEN;     // Catch: Throwable -> L29 Error -> L31
        int r10 = this.zzb.zzh().ordinal();     // Catch: Throwable -> L29 Error -> L31
        if (r10 != 0) goto L10;
        int r11 = this.zzb.zza();     // Catch: Throwable -> L29 Error -> L31
        int r1 = this.zzb.zzb();     // Catch: Throwable -> L29 Error -> L31
        if (Color.alpha(r11) >= 255) goto L18;
        r11 = 0;
    L18:
        if (r11 == 0) goto L27;
        if (r1 == 0) goto L27;
        int r2 = zzhn.zza(r11, ContextCompat.getColor(requireContext(), R.color.places_text_white_alpha_87), ContextCompat.getColor(requireContext(), R.color.places_text_black_alpha_87));     // Catch: Throwable -> L29 Error -> L31
        int r3 = zzhn.zza(r11, ContextCompat.getColor(requireContext(), R.color.places_text_white_alpha_26), ContextCompat.getColor(requireContext(), R.color.places_text_black_alpha_26));     // Catch: Throwable -> L29 Error -> L31
        r6.findViewById(R.id.places_autocomplete_search_bar_container).setBackgroundColor(r11);     // Catch: Throwable -> L29 Error -> L31
        Window r12 = requireActivity().getWindow();     // Catch: Throwable -> L29 Error -> L31
        if (zzhn.zzc(r1, -1, -16777216) == true) goto L23;
        r12.setStatusBarColor(r1);     // Catch: Throwable -> L29 Error -> L31
    L26:
        this.zzg.setTextColor(r2);     // Catch: Throwable -> L29 Error -> L31
        this.zzg.setHintTextColor(r3);     // Catch: Throwable -> L29 Error -> L31
        zzhn.zzb((ImageView) this.zzi, r2);     // Catch: Throwable -> L29 Error -> L31
        zzhn.zzb((ImageView) this.zzj, r2);     // Catch: Throwable -> L29 Error -> L31
        goto L27
    L23:
        if (Build.VERSION.SDK_INT < 23) goto L26;
        r12.setStatusBarColor(r1);     // Catch: Throwable -> L29 Error -> L31
        r12.getDecorView().setSystemUiVisibility(Segment.SIZE);     // Catch: Throwable -> L29 Error -> L31
    L27:
        this.zzi.setOnClickListener(new zzd(this));     // Catch: Throwable -> L29 Error -> L31
        this.zzj.setOnClickListener(new zzc(this));     // Catch: Throwable -> L29 Error -> L31
        this.zzr.setOnClickListener(new zza(this));     // Catch: Throwable -> L29 Error -> L31
        this.zzs = new zzr(new zzb(this));     // Catch: Throwable -> L29 Error -> L31
        this.zzh.setLayoutManager(new LinearLayoutManager(requireContext()));     // Catch: Throwable -> L29 Error -> L31
        this.zzh.setItemAnimator(new zzo(getResources()));     // Catch: Throwable -> L29 Error -> L31
        this.zzh.setAdapter(this.zzs);     // Catch: Throwable -> L29 Error -> L31
        this.zzh.addOnScrollListener(new zzg(this));     // Catch: Throwable -> L29 Error -> L31
        this.zze.zza().j(getViewLifecycleOwner(), new zze(this));     // Catch: Throwable -> L29 Error -> L31
        return;
    L10:
        if (r10 != 1) goto L27;
        int r13 = getResources().getIdentifier("status_bar_height", "dimen", "android");     // Catch: Throwable -> L29 Error -> L31
        if (r13 <= 0) goto L27;
        requireActivity().getWindow().addFlags(67108864);     // Catch: Throwable -> L29 Error -> L31
        ViewCompat.N0(r6, r6.getPaddingLeft(), r6.getPaddingTop() + getResources().getDimensionPixelSize(r13), r6.getPaddingRight(), r6.getPaddingBottom());     // Catch: Throwable -> L29 Error -> L31
        goto L27
    L6:
        r0 = this.zzb.zzl();     // Catch: Throwable -> L29 Error -> L31
    L29:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    final /* synthetic */ void zzc(View r1) {
        this.zze.zzj();
    }

    final /* synthetic */ void zzd(View r1) {
        this.zze.zzk();     // Catch: Throwable -> L4 Error -> L6
        return;
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    final /* synthetic */ void zze(AutocompletePrediction r2, int r3) {
        this.zze.zzf(r2, r3);     // Catch: Throwable -> L4 Error -> L6
        return;
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    final /* synthetic */ void zzf(View r2) {
        this.zze.zzl(this.zzg.getText().toString());     // Catch: Throwable -> L4 Error -> L6
        return;
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    final /* synthetic */ void zzg(zzhl r6) {
        this.zzj.setVisibility(0);     // Catch: Throwable -> L31 Error -> L33
        this.zzk.setVisibility(0);     // Catch: Throwable -> L31 Error -> L33
        this.zzl.setVisibility(8);     // Catch: Throwable -> L31 Error -> L33
        this.zzm.setVisibility(8);     // Catch: Throwable -> L31 Error -> L33
        this.zzn.setVisibility(0);     // Catch: Throwable -> L31 Error -> L33
        this.zzo.setVisibility(8);     // Catch: Throwable -> L31 Error -> L33
        this.zzp.setVisibility(8);     // Catch: Throwable -> L31 Error -> L33
        this.zzq.setVisibility(8);     // Catch: Throwable -> L31 Error -> L33
        this.zzr.setVisibility(8);     // Catch: Throwable -> L31 Error -> L33
        AutocompleteActivityMode r0 = AutocompleteActivityMode.FULLSCREEN;     // Catch: Throwable -> L31 Error -> L33
        switch((r6.zzf() - 1)) {
            case 0: goto L23;
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L4;
            case 8: goto L9;
            case 9: goto L5;
            default: goto L4;
        };     // Catch: Throwable -> L31 Error -> L33
    L4:
        PlaceSelectionListener r1 = this.zzf;     // Catch: Throwable -> L31 Error -> L33
        Place r7 = r6.zzc();     // Catch: Throwable -> L31 Error -> L33
        r7.getClass();
        r1.onPlaceSelected(r7);     // Catch: Throwable -> L31 Error -> L33
        return;
    L5:
        PlaceSelectionListener r2 = this.zzf;     // Catch: Throwable -> L31 Error -> L33
        Status r8 = r6.zza();     // Catch: Throwable -> L31 Error -> L33
        r8.getClass();
        r2.onError(r8);     // Catch: Throwable -> L31 Error -> L33
        return;
    L9:
        AutocompletePrediction r9 = r6.zzb();     // Catch: Throwable -> L31 Error -> L33
        zziy.zzc(r9, "Prediction should not be null.");     // Catch: Throwable -> L31 Error -> L33
        this.zzg.clearFocus();     // Catch: Throwable -> L31 Error -> L33
        this.zzg.removeTextChangedListener(this.zzt);     // Catch: Throwable -> L31 Error -> L33
        this.zzg.setText(r9.getPrimaryText(null));     // Catch: Throwable -> L31 Error -> L33
        this.zzg.addTextChangedListener(this.zzt);     // Catch: Throwable -> L31 Error -> L33
    L10:
        this.zzs.submitList(null);     // Catch: Throwable -> L31 Error -> L33
        this.zzn.setVisibility(8);     // Catch: Throwable -> L31 Error -> L33
        this.zzp.setVisibility(0);     // Catch: Throwable -> L31 Error -> L33
        this.zzr.setVisibility(0);     // Catch: Throwable -> L31 Error -> L33
        this.zzq.setText(getString(R.string.places_search_error));     // Catch: Throwable -> L31 Error -> L33
        this.zzq.setVisibility(0);     // Catch: Throwable -> L31 Error -> L33
        return;
    L12:
        this.zzs.submitList(null);     // Catch: Throwable -> L31 Error -> L33
        this.zzn.setVisibility(8);     // Catch: Throwable -> L31 Error -> L33
        this.zzp.setVisibility(0);     // Catch: Throwable -> L31 Error -> L33
        this.zzr.setVisibility(4);     // Catch: Throwable -> L31 Error -> L33
        this.zzq.setText(getString(R.string.places_autocomplete_no_results_for_query, new Object[]{r6.zze()}));     // Catch: Throwable -> L31 Error -> L33
        this.zzq.setVisibility(0);     // Catch: Throwable -> L31 Error -> L33
        return;
    L14:
        this.zzs.submitList(r6.zzd());     // Catch: Throwable -> L31 Error -> L33
        this.zzo.setVisibility(0);     // Catch: Throwable -> L31 Error -> L33
        return;
    L16:
        this.zzr.setVisibility(8);     // Catch: Throwable -> L31 Error -> L33
        this.zzm.setVisibility(0);     // Catch: Throwable -> L31 Error -> L33
        this.zzn.setVisibility(8);     // Catch: Throwable -> L31 Error -> L33
        this.zzp.setVisibility(0);     // Catch: Throwable -> L31 Error -> L33
        this.zzq.setVisibility(0);     // Catch: Throwable -> L31 Error -> L33
        return;
    L18:
        this.zzl.setVisibility(0);     // Catch: Throwable -> L31 Error -> L33
        return;
    L20:
        this.zzs.submitList(null);     // Catch: Throwable -> L31 Error -> L33
        this.zzj.setVisibility(8);     // Catch: Throwable -> L31 Error -> L33
        this.zzg.getText().clear();     // Catch: Throwable -> L31 Error -> L33
        return;
    L23:
        if (TextUtils.isEmpty(this.zzb.zzm()) == false) goto L25;
        this.zzj.setVisibility(8);     // Catch: Throwable -> L31 Error -> L33
    L25:
        this.zzg.requestFocus();     // Catch: Throwable -> L31 Error -> L33
        this.zzg.setText(this.zzb.zzm());     // Catch: Throwable -> L31 Error -> L33
        EditText r10 = this.zzg;     // Catch: Throwable -> L31 Error -> L33
        r10.setSelection(r10.getText().length());     // Catch: Throwable -> L31 Error -> L33
        return;
    L31:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    public final void zzh(@RecentlyNonNull PlaceSelectionListener r1) {
        this.zzf = r1;
    }
}
