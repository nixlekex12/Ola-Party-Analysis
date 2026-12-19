package com.facebook.ads.internal.api;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.VideoAutoplayBehavior;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public interface NativeAdApi {
    NativeAd.AdCreativeType getAdCreativeType();

    VideoAutoplayBehavior getVideoAutoplayBehavior();

    void registerViewForInteraction(View r1, MediaView r2);

    void registerViewForInteraction(View r1, MediaView r2, @Nullable ImageView r3);

    void registerViewForInteraction(View r1, MediaView r2, @Nullable ImageView r3, @Nullable List<View> r4);

    void registerViewForInteraction(View r1, MediaView r2, @Nullable MediaView r3);

    void registerViewForInteraction(View r1, MediaView r2, @Nullable MediaView r3, @Nullable List<View> r4);

    void registerViewForInteraction(View r1, MediaView r2, @Nullable List<View> r3);
}
