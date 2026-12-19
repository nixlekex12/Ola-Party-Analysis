package com.google.android.ump;

import android.app.Activity;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;

/* JADX INFO: loaded from: classes3.dex */
public interface ConsentForm {

    public interface OnConsentFormDismissedListener {
        void onConsentFormDismissed(@Nullable FormError r1);
    }

    void show(@RecentlyNonNull Activity r1, @RecentlyNonNull OnConsentFormDismissedListener r2);
}
