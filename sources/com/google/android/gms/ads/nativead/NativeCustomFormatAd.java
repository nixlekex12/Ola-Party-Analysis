package com.google.android.gms.ads.nativead;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.MediaContent;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface NativeCustomFormatAd {

    public interface DisplayOpenMeasurement {
        void setView(@NonNull View r1);

        boolean start();
    }

    public interface OnCustomClickListener {
        void onCustomClick(@NonNull NativeCustomFormatAd r1, @NonNull String r2);
    }

    public interface OnCustomFormatAdLoadedListener {
        void onCustomFormatAdLoaded(@NonNull NativeCustomFormatAd r1);
    }

    void destroy();

    @Nullable
    List<String> getAvailableAssetNames();

    @Nullable
    String getCustomFormatId();

    @NonNull
    DisplayOpenMeasurement getDisplayOpenMeasurement();

    @Nullable
    NativeAd.Image getImage(@NonNull String r1);

    @Nullable
    MediaContent getMediaContent();

    @Nullable
    CharSequence getText(@NonNull String r1);

    void performClick(@NonNull String r1);

    void recordImpression();
}
