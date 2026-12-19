package tv.athena.service.api.event;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.core.sly.c;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class ServiceBroadcastEvent implements c {

    @NotNull
    private final String funcName;
    private final long groupId;
    private final long groupType;

    @NotNull
    private final byte[] message;

    @NotNull
    private final String serverName;
    private final long uid;

    public ServiceBroadcastEvent(long r2, long r4, long r6, @NotNull String r8, @NotNull String r9, @NotNull byte[] r10) {
        Intrinsics.g(r8, "serverName");
        Intrinsics.g(r9, "funcName");
        Intrinsics.g(r10, CrashHianalyticsData.MESSAGE);
        this.uid = r2;
        this.groupType = r4;
        this.groupId = r6;
        this.serverName = r8;
        this.funcName = r9;
        this.message = r10;
    }

    @NotNull
    public final String getFuncName() {
        return this.funcName;
    }

    public final long getGroupId() {
        return this.groupId;
    }

    public final long getGroupType() {
        return this.groupType;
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
        return "ServiceBroadcastEvent(uid=" + this.uid + ", groupType=" + this.groupType + ", groupId=" + this.groupId + ", serverName='" + this.serverName + "', funcName='" + this.funcName + "')";
    }
}
