package com.vungle.ads.internal.platform;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface d {

    @NotNull
    public static final a Companion = null;

    @Metadata
    public static final class a {
        static final /* synthetic */ a $$INSTANCE = null;

        static {
            $$INSTANCE = new a();
        }

        private a() {
        }
    }

    static {
        Companion = a.$$INSTANCE;
    }

    @Nullable
    com.vungle.ads.internal.model.b getAdvertisingInfo();

    @Nullable
    String getAppSetId();

    @NotNull
    String getCarrierName();

    @Nullable
    String getUserAgent();

    void getUserAgentLazy(@NotNull androidx.core.util.a<String> r1);

    float getVolumeLevel();

    boolean isAtLeastMinimumSDK();

    boolean isBatterySaverEnabled();

    boolean isSdCardPresent();

    boolean isSideLoaded();

    boolean isSilentModeEnabled();

    boolean isSoundEnabled();
}
