package com.facebook.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public interface f {
    @NotNull
    String getAction();

    int getMinVersion();

    @JvmName
    @NotNull
    String name();
}
