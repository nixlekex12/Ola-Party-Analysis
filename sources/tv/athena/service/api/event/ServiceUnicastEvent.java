package tv.athena.service.api.event;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.core.sly.c;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class ServiceUnicastEvent implements c {

    @NotNull
    private final String funcName;

    @NotNull
    private final byte[] message;

    @NotNull
    private final String serverName;
    private final long uid;

    public ServiceUnicastEvent(long r2, @NotNull String r4, @NotNull String r5, @NotNull byte[] r6) {
        Intrinsics.g(r4, "serverName");
        Intrinsics.g(r5, "funcName");
        Intrinsics.g(r6, CrashHianalyticsData.MESSAGE);
        this.uid = r2;
        this.serverName = r4;
        this.funcName = r5;
        this.message = r6;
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
    public final String getServerName() {
        return this.serverName;
    }

    public final long getUid() {
        return this.uid;
    }

    @NotNull
    public String toString() {
        return "ServiceUnicastEvent(uid=" + this.uid + ", serverName='" + this.serverName + "', funcName='" + this.funcName + "')";
    }
}
