package tv.athena.live.api;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.base.LiveRoomBzMode;
import tv.athena.live.base.manager.b;
import tv.athena.live.base.manager.g;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface ILivePlatformService {

    @Metadata
    public static final enum CdnDecodeType extends Enum<CdnDecodeType> {
        private static final /* synthetic */ CdnDecodeType[] $VALUES = null;
        public static final CdnDecodeType HWCODEC = null;
        public static final CdnDecodeType SWCODEC = null;
        public static final CdnDecodeType UNKOWN = null;

        static {
            CdnDecodeType r1 = new CdnDecodeType("UNKOWN", 0);
            UNKOWN = r1;
            CdnDecodeType r2 = new CdnDecodeType("SWCODEC", 1);
            SWCODEC = r2;
            CdnDecodeType r3 = new CdnDecodeType("HWCODEC", 2);
            HWCODEC = r3;
            $VALUES = new CdnDecodeType[]{r1, r2, r3};
        }

        private CdnDecodeType(String r1, int r2) {
            super(r1, r2);
        }

        public static CdnDecodeType valueOf(String r1) {
            return (CdnDecodeType) Enum.valueOf(CdnDecodeType.class, r1);
        }

        public static CdnDecodeType[] values() {
            return (CdnDecodeType[]) $VALUES.clone();
        }
    }

    @Nullable
    g createActivityManager(@NotNull FragmentActivity r1, @NotNull Bundle r2, @Nullable Long r3, @Nullable Long r4, @NotNull List<String> r5);

    @Deprecated
    @Nullable
    g createLiveRoomComponentManager(@Nullable Long r1, @Nullable Long r2, @NotNull List<String> r3, @NotNull LiveRoomBzMode r4);

    @Nullable
    g createLiveRoomComponentManager(@Nullable Long r1, @NotNull b r2, @NotNull LiveRoomBzMode r3);

    @Nullable
    LivePlatformConfig getLivePlatformConfig();

    void init(@NotNull LivePlatformConfig r1);

    void updataCdnDecodeType(@NotNull CdnDecodeType r1);

    void updateRtcConfig(@NotNull String r1, @NotNull String r2);
}
