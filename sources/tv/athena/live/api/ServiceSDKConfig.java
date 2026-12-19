package tv.athena.live.api;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.utils.a;
import tv.athena.service.transport.g;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class ServiceSDKConfig {
    private boolean isNeedInitService;
    private String loginUid;
    private String lpfLoginToken;
    private String mLpfBusinessVersion;

    @Nullable
    private g mLpfTransport;
    private final HashMap<String, String> mRouteArgs;

    public ServiceSDKConfig() {
        this.mRouteArgs = new HashMap();
        this.lpfLoginToken = "";
        this.mLpfBusinessVersion = "";
        this.loginUid = "";
    }

    @NotNull
    public final String getBusinessVersion() {
        return this.mLpfBusinessVersion;
    }

    @NotNull
    @Nullable
    public final String getLoginToken() {
        return this.lpfLoginToken;
    }

    @NotNull
    @Nullable
    public final String getLoginUid() {
        return this.loginUid;
    }

    @Nullable
    public final g getMLpfTransport() {
        return this.mLpfTransport;
    }

    @NotNull
    public final HashMap<String, String> getRouteArgs() {
        return this.mRouteArgs;
    }

    public final boolean isNeedInitService() {
        return this.isNeedInitService;
    }

    public final void setBusinessVersion(@NotNull String r3) {
        Intrinsics.g(r3, "version");
        a.f("LivePlatformSdk", "ServiceSDKConfig setBusinessVersion " + r3);
        this.mLpfBusinessVersion = r3;
    }

    public final void setLoginToken(@NotNull String r3) {
        Intrinsics.g(r3, "loginToken");
        a.f("LivePlatformSdk", "ServiceSDKConfig setLoginToken (" + r3 + ')');
        this.lpfLoginToken = r3;
    }

    public final void setLoginUid(@NotNull String r3) {
        Intrinsics.g(r3, "loginUid");
        a.f("LivePlatformSdk", "ServiceSDKConfig setLoginUid (" + r3 + ')');
        this.loginUid = r3;
    }

    public final void setMLpfTransport(@Nullable g r1) {
        this.mLpfTransport = r1;
    }

    public final void setNeedInitService(boolean r1) {
        this.isNeedInitService = r1;
    }

    public final void setRouteArgs(@NotNull String r3) {
        Intrinsics.g(r3, "selector");
        if (this.mRouteArgs.isEmpty() == false) goto L6;
        a.f("LivePlatformSdk", "ServiceSDKConfig setRouteArgs(" + r3 + ')');
        this.mRouteArgs.put("setselector", r3);
        return;
    }
}
