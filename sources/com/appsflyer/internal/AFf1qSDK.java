package com.appsflyer.internal;

import com.appsflyer.internal.platform_extension.Plugin;
import com.appsflyer.internal.platform_extension.PluginInfo;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1qSDK implements AFf1sSDK {

    @NotNull
    private PluginInfo valueOf;

    public AFf1qSDK() {
        this.valueOf = new PluginInfo(Plugin.NATIVE, "6.11.2", null, 4, null);
    }

    @Override // com.appsflyer.internal.AFf1sSDK
    @NotNull
    public final Map<String, Object> AFInAppEventType() {
        Map<String, Object> r0 = j0.m(new Pair[]{kotlin.o.a("platform", this.valueOf.getPlugin().getPluginName()), kotlin.o.a("version", this.valueOf.getVersion())});
        if ((!this.valueOf.getAdditionalParams().isEmpty()) == false) goto L5;
        r0.put("extras", this.valueOf.getAdditionalParams());
    L5:
        return r0;
    }

    @Override // com.appsflyer.internal.AFf1sSDK
    public final void AFKeystoreWrapper(@NotNull PluginInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "");
        this.valueOf = r2;
    }
}
