package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
final class ConfigData {

    @Nullable
    private final List<String> ignoreOverrideBlack;

    @Nullable
    private final List<UrlFilter> list;

    public ConfigData() {
    }

    @Nullable
    public final List<String> getIgnoreOverrideBlack() {
        return this.ignoreOverrideBlack;
    }

    @Nullable
    public final List<UrlFilter> getList() {
        return this.list;
    }
}
