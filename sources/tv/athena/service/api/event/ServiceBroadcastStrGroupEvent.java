package tv.athena.service.api.event;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.core.sly.c;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class ServiceBroadcastStrGroupEvent implements c {

    @NotNull
    private final String funcName;

    @NotNull
    private final String groupString;

    @NotNull
    private final byte[] message;

    @NotNull
    private final String serverName;
    private final long uid;

    public ServiceBroadcastStrGroupEvent(long r2, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull byte[] r7) {
        Intrinsics.g(r4, "groupString");
        Intrinsics.g(r5, "serverName");
        Intrinsics.g(r6, "funcName");
        Intrinsics.g(r7, CrashHianalyticsData.MESSAGE);
        this.uid = r2;
        this.groupString = r4;
        this.serverName = r5;
        this.funcName = r6;
        this.message = r7;
    }

    @NotNull
    public final String getFuncName() {
        return this.funcName;
    }

    @NotNull
    public final String getGroupString() {
        return this.groupString;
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
        return "ServiceBroadcastStrGroupEvent(uid=" + this.uid + ", groupString='" + this.groupString + "', serverName='" + this.serverName + "', funcName='" + this.funcName + "')";
    }
}
