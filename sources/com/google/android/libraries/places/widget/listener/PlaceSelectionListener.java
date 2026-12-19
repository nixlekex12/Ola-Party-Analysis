package com.google.android.libraries.places.widget.listener;

import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.Place;

/* JADX INFO: loaded from: classes3.dex */
public interface PlaceSelectionListener {
    void onError(@RecentlyNonNull Status r1);

    void onPlaceSelected(@RecentlyNonNull Place r1);
}
