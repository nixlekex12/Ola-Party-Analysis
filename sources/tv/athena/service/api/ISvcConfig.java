package tv.athena.service.api;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tv.athena.service.api.hide.IService;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface ISvcConfig {
    boolean apply();

    @NotNull
    ISvcConfig setAppId(long r1);

    @NotNull
    ISvcConfig setAreaCode(@NotNull String r1);

    @NotNull
    ISvcConfig setDefaultHeaders(@NotNull Map<String, String> r1);

    @NotNull
    ISvcConfig setDefaultRouteArgs(@NotNull Map<String, String> r1);

    @NotNull
    ISvcConfig setIService(@NotNull IService r1);

    @NotNull
    ISvcConfig setSCode(int r1);

    @NotNull
    ISvcConfig setServerIp(@NotNull String r1);

    @NotNull
    ISvcConfig setServerPort(int r1);
}
