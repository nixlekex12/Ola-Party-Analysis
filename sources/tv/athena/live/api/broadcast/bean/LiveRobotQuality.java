package tv.athena.live.api.broadcast.bean;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class LiveRobotQuality {
    public static final Companion Companion = null;
    private final int conclusion;

    @NotNull
    private final int[] nums;
    private final int reason;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public LiveRobotQuality(int r2, int r3, @NotNull int[] r4) {
        Intrinsics.g(r4, "nums");
        this.conclusion = r2;
        this.reason = r3;
        this.nums = r4;
    }

    public static /* synthetic */ LiveRobotQuality copy$default(LiveRobotQuality r0, int r1, int r2, int[] r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.conclusion;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.reason;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.nums;
    L12:
        return r0.copy(r1, r2, r3);
    }

    public final int component1() {
        return this.conclusion;
    }

    public final int component2() {
        return this.reason;
    }

    @NotNull
    public final int[] component3() {
        return this.nums;
    }

    @NotNull
    public final LiveRobotQuality copy(int r2, int r3, @NotNull int[] r4) {
        Intrinsics.g(r4, "nums");
        return new LiveRobotQuality(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L20:
        return true;
    L5:
        if ((r5 instanceof LiveRobotQuality) == false) goto L19;
        LiveRobotQuality r6 = (LiveRobotQuality) r5;
        if (this.conclusion != r6.conclusion) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == false) goto L19;
        if (this.reason != r6.reason) goto L14;
        boolean r2 = true;
    L15:
        if (r2 == false) goto L19;
        if (Intrinsics.c(this.nums, r6.nums) == false) goto L19;
    L14:
        r2 = false;
        goto L15
    L9:
        r1 = false;
    L19:
        return false;
    }

    public final int getConclusion() {
        return this.conclusion;
    }

    @NotNull
    public final int[] getNums() {
        return this.nums;
    }

    public final int getReason() {
        return this.reason;
    }

    public int hashCode() {
        int r0 = ((this.conclusion * 31) + this.reason) * 31;
        int[] r1 = this.nums;
        if (r1 == null) goto L5;
        int r2 = Arrays.hashCode(r1);
    L7:
        return r0 + r2;
    L5:
        r2 = 0;
        goto L7
    }

    @NotNull
    public String toString() {
        return "LiveRobotQuality(conclusion=" + this.conclusion + ", reason=" + this.reason + ", nums=" + Arrays.toString(this.nums) + ")";
    }
}
