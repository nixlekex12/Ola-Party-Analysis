package com.google.android.gms.maps;

import android.location.Location;

/* JADX INFO: loaded from: classes3.dex */
public interface LocationSource {

    public interface OnLocationChangedListener {
        void onLocationChanged(Location r1);
    }

    void activate(OnLocationChangedListener r1);

    void deactivate();
}
