package tv.athena.service.api;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class BindResponse {

    @NotNull
    private final String context;

    @NotNull
    private final String descption;
    private final int resultCode;

    @NotNull
    private final Map<String, String> serverHeader;

    public BindResponse(@NotNull String r2, int r3, @NotNull String r4, @NotNull Map<String, String> r5) {
        Intrinsics.g(r2, "context");
        Intrinsics.g(r4, "descption");
        Intrinsics.g(r5, "serverHeader");
        this.context = r2;
        this.resultCode = r3;
        this.descption = r4;
        this.serverHeader = r5;
    }

    @NotNull
    public final String getContext() {
        return this.context;
    }

    @NotNull
    public final String getDescption() {
        return this.descption;
    }

    public final int getResultCode() {
        return this.resultCode;
    }

    @NotNull
    public final Map<String, String> getServerHeader() {
        return this.serverHeader;
    }
}
