package com.google.android.libraries.places.internal;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkError;
import com.android.volley.ParseError;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.h;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
final class zzdh {
    static ApiException zza(VolleyError r4) {
        int r1 = 8;
        if ((r4 instanceof NetworkError) == false) goto L6;
        r1 = 7;
    L17:
        h r0 = r4.networkResponse;
        if (r0 != null) goto L20;
        String r2 = "N/A";
    L22:
        return new ApiException(new Status(r1, String.format("Unexpected server error (HTTP Code: %s. Message: %s.)", new Object[]{r2, r4})));
    L20:
        r2 = String.valueOf(r0.a);
        goto L22
    L6:
        if ((r4 instanceof TimeoutError) == false) goto L9;
        r1 = 15;
        goto L17
    L9:
        if ((r4 instanceof ServerError) == true) goto L17;
        if ((r4 instanceof ParseError) == true) goto L17;
        if ((r4 instanceof AuthFailureError) == false) goto L16;
        r1 = 9011;
        goto L17
    L16:
        r1 = 13;
        goto L17
    }
}
