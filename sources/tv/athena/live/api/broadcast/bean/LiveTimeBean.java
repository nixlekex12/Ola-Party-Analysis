package tv.athena.live.api.broadcast.bean;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class LiveTimeBean {
    private final long second;

    @NotNull
    private final String time;

    public LiveTimeBean(long r2, @NotNull String r4) {
        Intrinsics.g(r4, CrashHianalyticsData.TIME);
        this.second = r2;
        this.time = r4;
    }

    public static /* synthetic */ LiveTimeBean copy$default(LiveTimeBean r0, long r1, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.second;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r3 = r0.time;
    L9:
        return r0.copy(r1, r3);
    }

    public final long component1() {
        return this.second;
    }

    @NotNull
    public final String component2() {
        return this.time;
    }

    @NotNull
    public final LiveTimeBean copy(long r2, @NotNull String r4) {
        Intrinsics.g(r4, CrashHianalyticsData.TIME);
        return new LiveTimeBean(r2, r4);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L5;
    L15:
        return true;
    L5:
        if ((r8 instanceof LiveTimeBean) == false) goto L14;
        LiveTimeBean r9 = (LiveTimeBean) r8;
        if (this.second != r9.second) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == false) goto L14;
        if (Intrinsics.c(this.time, r9.time) == false) goto L14;
    L9:
        r1 = false;
    L14:
        return false;
    }

    public final long getSecond() {
        return this.second;
    }

    @NotNull
    public final String getTime() {
        return this.time;
    }

    public int hashCode() {
        long r0 = this.second;
        int r1 = ((int) (r0 ^ (r0 >>> 32))) * 31;
        String r2 = this.time;
        if (r2 == null) goto L5;
        int r3 = r2.hashCode();
    L7:
        return r1 + r3;
    L5:
        r3 = 0;
        goto L7
    }

    @NotNull
    public String toString() {
        return "LiveTimeBean(second=" + this.second + ", time=" + this.time + ")";
    }
}
