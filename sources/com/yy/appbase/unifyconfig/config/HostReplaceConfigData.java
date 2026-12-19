package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
final class HostReplaceConfigData {

    @SerializedName("webReplaceConfig")
    @Nullable
    private final HashMap<String, HashMap<String, String>> webReplaceConfig;

    public HostReplaceConfigData() {
    }

    @Nullable
    public final HashMap<String, HashMap<String, String>> getWebReplaceConfig() {
        return this.webReplaceConfig;
    }
}
