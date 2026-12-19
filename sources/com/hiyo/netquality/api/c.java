package com.hiyo.netquality.api;

import android.content.Context;
import com.hago.kmmbase.g;
import com.hiyo.grace.c0;
import com.hiyo.netquality.config.NetworkQualityServiceConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface c extends g {
    boolean a();

    @Nullable
    Context appContext();

    @Nullable
    c0 pool();

    @NotNull
    NetworkQualityServiceConfig t();
}
