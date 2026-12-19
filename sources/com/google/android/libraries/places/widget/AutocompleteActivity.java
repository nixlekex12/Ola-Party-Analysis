package com.google.android.libraries.places.widget;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzgt;
import com.google.android.libraries.places.internal.zzhj;
import com.google.android.libraries.places.internal.zziy;
import com.google.android.libraries.places.widget.internal.ui.AutocompleteImplFragment;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
public class AutocompleteActivity extends AppCompatActivity implements PlaceSelectionListener {

    @LayoutRes
    private int zza;

    @StyleRes
    private int zzb;
    private boolean zzc;

    public AutocompleteActivity() {
        super(R.layout.places_autocomplete_activity);
    }

    private final void zzc(int r3, @Nullable Place r4, Status r5) {
        Intent r0 = new Intent();     // Catch: Throwable -> L7 Error -> L9
        if (r4 == null) goto L5;
        r0.putExtra("places/selected_place", r4);     // Catch: Throwable -> L7 Error -> L9
    L5:
        r0.putExtra("places/status", r5);     // Catch: Throwable -> L7 Error -> L9
        setResult(r3, r0);     // Catch: Throwable -> L7 Error -> L9
        finish();     // Catch: Throwable -> L7 Error -> L9
        return;
    L7:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onCreate(@Nullable Bundle r7) {
        zziy.zzk(Places.isInitialized(), "Places must be initialized.");     // Catch: Throwable -> L21 Error -> L23
        boolean r1 = false;
        if (getCallingActivity() == null) goto L5;
        boolean r0 = true;
    L6:
        zziy.zzk(r0, "Cannot find caller. startActivityForResult should be used.");     // Catch: Throwable -> L21 Error -> L23
        zzhj r2 = (zzhj) getIntent().getParcelableExtra("places/AutocompleteOptions");     // Catch: Throwable -> L21 Error -> L23
        r2.getClass();
        AutocompleteActivityMode r3 = AutocompleteActivityMode.FULLSCREEN;     // Catch: Throwable -> L21 Error -> L23
        int r4 = r2.zzh().ordinal();     // Catch: Throwable -> L21 Error -> L23
        if (r4 == 0) goto L13;
        if (r4 != 1) goto L14;
        this.zza = R.layout.places_autocomplete_impl_fragment_overlay;     // Catch: Throwable -> L21 Error -> L23
        this.zzb = R.style.PlacesAutocompleteOverlay;     // Catch: Throwable -> L21 Error -> L23
    L14:
        getSupportFragmentManager().setFragmentFactory(new com.google.android.libraries.places.widget.internal.ui.zzh(this.zza, this, r2));     // Catch: Throwable -> L21 Error -> L23
        setTheme(this.zzb);     // Catch: Throwable -> L21 Error -> L23
        super.onCreate(r7);     // Catch: Throwable -> L21 Error -> L23
        final AutocompleteImplFragment r8 = (AutocompleteImplFragment) getSupportFragmentManager().findFragmentById(R.id.places_autocomplete_content);     // Catch: Throwable -> L21 Error -> L23
        if (r8 == null) goto L17;
        r1 = true;
    L17:
        zziy.zzj(r1);     // Catch: Throwable -> L21 Error -> L23
        r8.zzh(this);     // Catch: Throwable -> L21 Error -> L23
        final View r5 = findViewById(android.R.id.content);     // Catch: Throwable -> L21 Error -> L23
        r5.setOnTouchListener(new zza(this, r8, r5));     // Catch: Throwable -> L21 Error -> L23
        r5.setOnClickListener(new zzb(this));     // Catch: Throwable -> L21 Error -> L23
        if (r2.zzj().isEmpty() == false) goto L28;
        zzc(2, null, new Status(9012, "Place Fields must not be empty."));     // Catch: Throwable -> L21 Error -> L23
        return;
    L28:
        return;
    L13:
        this.zza = R.layout.places_autocomplete_impl_fragment_fullscreen;     // Catch: Throwable -> L21 Error -> L23
        this.zzb = R.style.PlacesAutocompleteFullscreen;     // Catch: Throwable -> L21 Error -> L23
        goto L14
    L5:
        r0 = false;
    L21:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // com.google.android.libraries.places.widget.listener.PlaceSelectionListener
    public void onError(@RecentlyNonNull Status r3) {
        if (true == r3.isCanceled()) goto L5;
        int r0 = 2;
    L6:
        zzc(r0, null, r3);
        return;
    L5:
        r0 = 0;
        goto L6
    }

    @Override // com.google.android.libraries.places.widget.listener.PlaceSelectionListener
    public void onPlaceSelected(@RecentlyNonNull Place r3) {
        zzc(-1, r3, Status.RESULT_SUCCESS);
    }

    final /* synthetic */ void zza(View r4) {
        if (this.zzc == false) goto L6;
        zzc(0, null, new Status(16));
        return;
    }

    final /* synthetic */ boolean zzb(AutocompleteImplFragment r1, View r2, View r3, MotionEvent r4) {
        this.zzc = false;
        View r5 = r1.getView();
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r4.getY() <= r5.getBottom()) goto L9;
        this.zzc = true;
        r2.performClick();
        return true;
    L9:
        return false;
    }
}
