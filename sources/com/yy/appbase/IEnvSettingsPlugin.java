package com.yy.appbase;

import androidx.annotation.Keep;
import com.yy.framework.core.r;
import java.io.Closeable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public interface IEnvSettingsPlugin extends Closeable {
    void registerDebugRoutingController(@Nullable r r1);

    void registerDebugSvgaController(@Nullable r r1);

    void registerEnvSettingController(@Nullable r r1);

    void registerScanController(@Nullable r r1);
}
