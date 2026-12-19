package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface i {

    public interface a {
        void a();

        void a(@Nullable Object r1);

        void b(@Nullable Object r1);
    }

    void a();

    void a(byte r1, @Nullable Map<String, String> r2);

    void b();

    boolean c();

    void e();

    @NotNull
    AdConfig getAdConfig();

    @Nullable
    String getAdType();

    @Nullable
    String getCreativeId();

    @Nullable
    Object getDataModel();

    @Nullable
    a getFullScreenEventsListener();

    @Nullable
    String getImpressionId();

    @NotNull
    String getMarkupType();

    byte getPlacementType();

    @Nullable
    View getVideoContainerView();

    @Nullable
    ye getViewableAd();

    void setFullScreenActivityContext(@Nullable Activity r1);
}
