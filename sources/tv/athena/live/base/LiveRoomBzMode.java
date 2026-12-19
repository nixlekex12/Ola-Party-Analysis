package tv.athena.live.base;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final enum LiveRoomBzMode extends Enum<LiveRoomBzMode> {
    private static final /* synthetic */ LiveRoomBzMode[] $VALUES = null;
    public static final LiveRoomBzMode NORMAL = null;
    public static final LiveRoomBzMode PURESDK = null;

    static {
        LiveRoomBzMode r1 = new LiveRoomBzMode("NORMAL", 0);
        NORMAL = r1;
        LiveRoomBzMode r2 = new LiveRoomBzMode("PURESDK", 1);
        PURESDK = r2;
        $VALUES = new LiveRoomBzMode[]{r1, r2};
    }

    private LiveRoomBzMode(String r1, int r2) {
        super(r1, r2);
    }

    public static LiveRoomBzMode valueOf(String r1) {
        return (LiveRoomBzMode) Enum.valueOf(LiveRoomBzMode.class, r1);
    }

    public static LiveRoomBzMode[] values() {
        return (LiveRoomBzMode[]) $VALUES.clone();
    }
}
