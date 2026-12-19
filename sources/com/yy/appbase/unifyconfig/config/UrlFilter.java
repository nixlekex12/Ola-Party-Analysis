package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class UrlFilter {

    @Nullable
    private List<SingleFilter> black;

    @Nullable
    private final String originUrl;

    @Nullable
    private List<SingleFilter> white;

    public UrlFilter() {
    }

    @Nullable
    public final List<SingleFilter> getBlack() {
        return this.black;
    }

    @Nullable
    public final String getOriginUrl() {
        return this.originUrl;
    }

    @Nullable
    public List<SingleFilter> getWhite() {
        return this.white;
    }

    protected final void setBlack(@Nullable List<SingleFilter> r1) {
        this.black = r1;
    }

    protected void setWhite(@Nullable List<SingleFilter> r1) {
        this.white = r1;
    }
}
