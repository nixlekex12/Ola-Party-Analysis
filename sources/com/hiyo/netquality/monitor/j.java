package com.hiyo.netquality.monitor;

import com.hiyo.netquality.detect.NetworkType;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface j {
    void onChange(@NotNull NetworkType r1, @Nullable Map<String, ? extends Object> r2);
}
