package tv.athena.service.api;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.service.api.IUnPack;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class ByteArrayResponse<K extends IUnPack> {

    @NotNull
    private final String context;

    @NotNull
    private final String descption;

    @NotNull
    private final String funcName;

    @NotNull
    private final K message;
    private final int resultCode;

    @NotNull
    private final Map<String, String> serverHeader;

    @NotNull
    private final String serverName;

    @NotNull
    private final String traceId;

    public ByteArrayResponse(@NotNull String r2, int r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull K r8, @NotNull Map<String, String> r9) {
        Intrinsics.g(r2, "context");
        Intrinsics.g(r4, "traceId");
        Intrinsics.g(r5, "descption");
        Intrinsics.g(r6, "serverName");
        Intrinsics.g(r7, "funcName");
        Intrinsics.g(r8, CrashHianalyticsData.MESSAGE);
        Intrinsics.g(r9, "serverHeader");
        this.context = r2;
        this.resultCode = r3;
        this.traceId = r4;
        this.descption = r5;
        this.serverName = r6;
        this.funcName = r7;
        this.message = r8;
        this.serverHeader = r9;
    }

    public /* synthetic */ ByteArrayResponse(String r11, int r12, String r13, String r14, String r15, String r16, IUnPack r17, Map r18, int r19, DefaultConstructorMarker r20) {
        if ((r19 & 4) == 0) goto L5;
        String r4 = "";
    L6:
        this(r11, r12, r4, r14, r15, r16, r17, r18);
        return;
    L5:
        r4 = r13;
        goto L6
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
    public final K getMessage() {
        return this.message;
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
