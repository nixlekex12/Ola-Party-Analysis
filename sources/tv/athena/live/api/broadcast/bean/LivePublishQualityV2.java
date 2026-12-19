package tv.athena.live.api.broadcast.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class LivePublishQualityV2 {
    private final int configBitRate;
    private final int encodedBitrate;
    private final int networkQuality;

    @NotNull
    private final LiveRobotQuality robotQuality;

    public LivePublishQualityV2(@NotNull LiveRobotQuality r2, int r3, int r4, int r5) {
        Intrinsics.g(r2, "robotQuality");
        this.robotQuality = r2;
        this.networkQuality = r3;
        this.configBitRate = r4;
        this.encodedBitrate = r5;
    }

    public static /* synthetic */ LivePublishQualityV2 copy$default(LivePublishQualityV2 r0, LiveRobotQuality r1, int r2, int r3, int r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.robotQuality;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.networkQuality;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.configBitRate;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.encodedBitrate;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @NotNull
    public final LiveRobotQuality component1() {
        return this.robotQuality;
    }

    public final int component2() {
        return this.networkQuality;
    }

    public final int component3() {
        return this.configBitRate;
    }

    public final int component4() {
        return this.encodedBitrate;
    }

    @NotNull
    public final LivePublishQualityV2 copy(@NotNull LiveRobotQuality r2, int r3, int r4, int r5) {
        Intrinsics.g(r2, "robotQuality");
        return new LivePublishQualityV2(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L25:
        return true;
    L5:
        if ((r5 instanceof LivePublishQualityV2) == false) goto L24;
        LivePublishQualityV2 r6 = (LivePublishQualityV2) r5;
        if (Intrinsics.c(this.robotQuality, r6.robotQuality) == false) goto L24;
        if (this.networkQuality != r6.networkQuality) goto L11;
        boolean r1 = true;
    L12:
        if (r1 == false) goto L24;
        if (this.configBitRate != r6.configBitRate) goto L16;
        boolean r2 = true;
    L17:
        if (r2 == false) goto L24;
        if (this.encodedBitrate != r6.encodedBitrate) goto L21;
        boolean r7 = true;
    L22:
        if (r7 == false) goto L24;
    L21:
        r7 = false;
        goto L22
    L16:
        r2 = false;
        goto L17
    L11:
        r1 = false;
    L24:
        return false;
    }

    public final int getConfigBitRate() {
        return this.configBitRate;
    }

    public final int getEncodedBitrate() {
        return this.encodedBitrate;
    }

    public final int getNetworkQuality() {
        return this.networkQuality;
    }

    @NotNull
    public final LiveRobotQuality getRobotQuality() {
        return this.robotQuality;
    }

    public int hashCode() {
        LiveRobotQuality r0 = this.robotQuality;
        if (r0 == null) goto L5;
        int r1 = r0.hashCode();
    L7:
        return (((((r1 * 31) + this.networkQuality) * 31) + this.configBitRate) * 31) + this.encodedBitrate;
    L5:
        r1 = 0;
        goto L7
    }

    @NotNull
    public String toString() {
        return "LivePublishQualityV2(robotQuality=" + this.robotQuality + ", networkQuality=" + this.networkQuality + ", configBitRate=" + this.configBitRate + ", encodedBitrate=" + this.encodedBitrate + ")";
    }
}
