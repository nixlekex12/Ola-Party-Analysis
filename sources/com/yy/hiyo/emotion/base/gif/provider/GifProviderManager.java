package com.yy.hiyo.emotion.base.gif.provider;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class GifProviderManager {

    @NotNull
    public static final GifProviderManager a = null;

    @Retention(RetentionPolicy.RUNTIME)
    public @interface GifProviderType {
    }

    static {
        a = new GifProviderManager();
    }

    private GifProviderManager() {
    }

    @NotNull
    public final a a(@GifProviderType int r2) {
        if (r2 != 1) goto L7;
        return new com.yy.hiyo.emotion.base.gif.provider.tenor.a();
    L7:
        throw new IllegalArgumentException("error type");
    }
}
