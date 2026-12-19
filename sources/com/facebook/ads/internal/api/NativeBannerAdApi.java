package com.facebook.ads.internal.api;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.MediaView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public interface NativeBannerAdApi {
    void registerViewForInteraction(View r1, ImageView r2);

    void registerViewForInteraction(View r1, ImageView r2, @Nullable List<View> r3);

    void registerViewForInteraction(View r1, MediaView r2);

    void registerViewForInteraction(View r1, MediaView r2, @Nullable List<View> r3);
}
