package tv.athena.live.api.roominfo;

import com.yy.liveplatform.proto.nano.LpfLiveinterconnect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class MicInfo {

    @NotNull
    private LpfLiveinterconnect.LiveInterconnectInfo info;

    @NotNull
    private MicStatus status;

    @Metadata
    public static final enum MicStatus extends Enum<MicStatus> {
        private static final /* synthetic */ MicStatus[] $VALUES = null;
        public static final MicStatus AUDIO_CLOSE = null;
        public static final MicStatus AUDIO_OPEN = null;
        public static final MicStatus MEDIA_TYPE_CHANGE = null;
        public static final MicStatus MIC_BACKGROUND = null;
        public static final MicStatus MIC_EMPTY = null;
        public static final MicStatus MIC_FOREGROUND = null;
        public static final MicStatus MIC_LOCKED = null;
        public static final MicStatus MIC_UNLOCK = null;
        public static final MicStatus MIC_USER_INFO_CHANGE = null;
        public static final MicStatus VIDEO_CLOSE = null;
        public static final MicStatus VIDEO_OPEN = null;

        static {
            MicStatus r1 = new MicStatus("MIC_EMPTY", 0);
            MIC_EMPTY = r1;
            MicStatus r2 = new MicStatus("VIDEO_OPEN", 1);
            VIDEO_OPEN = r2;
            MicStatus r3 = new MicStatus("VIDEO_CLOSE", 2);
            VIDEO_CLOSE = r3;
            MicStatus r4 = new MicStatus("AUDIO_OPEN", 3);
            AUDIO_OPEN = r4;
            MicStatus r5 = new MicStatus("AUDIO_CLOSE", 4);
            AUDIO_CLOSE = r5;
            MicStatus r6 = new MicStatus("MIC_LOCKED", 5);
            MIC_LOCKED = r6;
            MicStatus r7 = new MicStatus("MIC_UNLOCK", 6);
            MIC_UNLOCK = r7;
            MicStatus r8 = new MicStatus("MIC_BACKGROUND", 7);
            MIC_BACKGROUND = r8;
            MicStatus r9 = new MicStatus("MIC_FOREGROUND", 8);
            MIC_FOREGROUND = r9;
            MicStatus r10 = new MicStatus("MIC_USER_INFO_CHANGE", 9);
            MIC_USER_INFO_CHANGE = r10;
            MicStatus r11 = new MicStatus("MEDIA_TYPE_CHANGE", 10);
            MEDIA_TYPE_CHANGE = r11;
            $VALUES = new MicStatus[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11};
        }

        private MicStatus(String r1, int r2) {
            super(r1, r2);
        }

        public static MicStatus valueOf(String r1) {
            return (MicStatus) Enum.valueOf(MicStatus.class, r1);
        }

        public static MicStatus[] values() {
            return (MicStatus[]) $VALUES.clone();
        }
    }

    public MicInfo(@NotNull LpfLiveinterconnect.LiveInterconnectInfo r2, @NotNull MicStatus r3) {
        Intrinsics.g(r2, "info");
        Intrinsics.g(r3, "status");
        this.info = r2;
        this.status = r3;
    }

    public static /* synthetic */ MicInfo copy$default(MicInfo r0, LpfLiveinterconnect.LiveInterconnectInfo r1, MicStatus r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.info;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.status;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final LpfLiveinterconnect.LiveInterconnectInfo component1() {
        return this.info;
    }

    @NotNull
    public final MicStatus component2() {
        return this.status;
    }

    @NotNull
    public final MicInfo copy(@NotNull LpfLiveinterconnect.LiveInterconnectInfo r2, @NotNull MicStatus r3) {
        Intrinsics.g(r2, "info");
        Intrinsics.g(r3, "status");
        return new MicInfo(r2, r3);
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L4;
        return true;
    L4:
        if ((r3 instanceof MicInfo) == false) goto L10;
        MicInfo r4 = (MicInfo) r3;
        if (Intrinsics.c(this.info, r4.info) == true) goto L8;
        return false;
    L8:
        if (Intrinsics.c(this.status, r4.status) == true) goto L16;
        return false;
    L16:
        return true;
    L10:
        return false;
    }

    @NotNull
    public final LpfLiveinterconnect.LiveInterconnectInfo getInfo() {
        return this.info;
    }

    @NotNull
    public final MicStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        LpfLiveinterconnect.LiveInterconnectInfo r0 = this.info;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        MicStatus r4 = this.status;
        if (r4 == null) goto L10;
        r1 = r4.hashCode();
    L10:
        return r3 + r1;
    L5:
        r2 = 0;
        goto L6
    }

    public final void setInfo(@NotNull LpfLiveinterconnect.LiveInterconnectInfo r2) {
        Intrinsics.g(r2, "<set-?>");
        this.info = r2;
    }

    public final void setStatus(@NotNull MicStatus r2) {
        Intrinsics.g(r2, "<set-?>");
        this.status = r2;
    }

    @NotNull
    public String toString() {
        return "MicInfo(info=" + this.info + ", status=" + this.status + ")";
    }
}
