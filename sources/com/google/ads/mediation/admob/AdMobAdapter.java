package com.google.ads.mediation.admob;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.ads.mediation.AbstractAdViewAdapter;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class AdMobAdapter extends AbstractAdViewAdapter {
    static final String AD_JSON_PARAMETER = "adJson";
    static final String AD_PARAMETER = "_ad";
    static final String HOUSE_ADS_PARAMETER = "mad_hac";

    @NonNull
    public static final String NEW_BUNDLE = "_newBundle";

    public AdMobAdapter() {
    }

    @Override // com.google.ads.mediation.AbstractAdViewAdapter
    @NonNull
    protected Bundle buildExtrasBundle(@NonNull Bundle r4, @NonNull Bundle r5) {
        if (r4 != null) goto L5;
        r4 = new Bundle();
    L5:
        if (r4.getBoolean(NEW_BUNDLE) == false) goto L7;
        r4 = new Bundle(r4);
    L7:
        r4.putInt("gw", 1);
        r4.putString(HOUSE_ADS_PARAMETER, r5.getString(HOUSE_ADS_PARAMETER));
        if (TextUtils.isEmpty(r5.getString(AD_JSON_PARAMETER)) == true) goto L10;
        r4.putString(AD_PARAMETER, r5.getString(AD_JSON_PARAMETER));
    L10:
        r4.putBoolean("_noRefresh", true);
        return r4;
    }
}
