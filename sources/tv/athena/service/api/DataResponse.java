package tv.athena.service.api;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class DataResponse {

    @NotNull
    private final String context;

    @NotNull
    private final String descption;

    @NotNull
    private final String funcName;

    @NotNull
    private final byte[] message;

    @NotNull
    private final String prototype;
    private final int resultCode;

    @NotNull
    private final Map<String, String> serverHeader;

    @NotNull
    private final String serverName;

    @NotNull
    private final String traceId;

    public DataResponse(@NotNull String r2, int r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull byte[] r7, @NotNull String r8, @NotNull String r9, @NotNull Map<String, String> r10) {
        Intrinsics.g(r2, "context");
        Intrinsics.g(r4, "descption");
        Intrinsics.g(r5, "serverName");
        Intrinsics.g(r6, "funcName");
        Intrinsics.g(r7, CrashHianalyticsData.MESSAGE);
        Intrinsics.g(r8, "prototype");
        Intrinsics.g(r9, "traceId");
        Intrinsics.g(r10, "serverHeader");
        this.context = r2;
        this.resultCode = r3;
        this.descption = r4;
        this.serverName = r5;
        this.funcName = r6;
        this.message = r7;
        this.prototype = r8;
        this.traceId = r9;
        this.serverHeader = r10;
    }

    @NotNull
    public final String getContext() {
        return this.context;
    }

    @NotNull
    public final String getDescption() {
        return this.descption;
    }

    @NotNull
    public final String getFuncName() {
        return this.funcName;
    }

    @NotNull
    public final byte[] getMessage() {
        return this.message;
    }

    @NotNull
    public final String getPrototype() {
        return this.prototype;
    }

    public final int getResultCode() {
        return this.resultCode;
    }

    @NotNull
    public final Map<String, String> getServerHeader() {
        return this.serverHeader;
    }

    @NotNull
    public final String getServerName() {
        return this.serverName;
    }

    @NotNull
    public final String getTraceId() {
        return this.traceId;
    }
}
