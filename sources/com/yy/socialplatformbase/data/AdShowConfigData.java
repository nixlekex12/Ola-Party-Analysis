package com.yy.socialplatformbase.data;

import androidx.annotation.Keep;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class AdShowConfigData {
    private int bannerType;

    @Nullable
    private List<String> urls;

    public AdShowConfigData() {
    }

    public static /* synthetic */ void getBannerType$annotations() {
    }

    public final int getBannerType() {
        return this.bannerType;
    }

    @Nullable
    public final List<String> getUrls() {
        return this.urls;
    }

    public final void setBannerType(int r1) {
        this.bannerType = r1;
    }

    public final void setUrls(@Nullable List<String> r1) {
        this.urls = r1;
    }
}
