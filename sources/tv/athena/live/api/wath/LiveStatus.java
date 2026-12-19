package tv.athena.live.api.wath;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final enum LiveStatus extends Enum<LiveStatus> {
    private static final /* synthetic */ LiveStatus[] $VALUES = null;
    public static final LiveStatus END = null;
    public static final LiveStatus LIVING = null;

    static {
        LiveStatus r1 = new LiveStatus("LIVING", 0);
        LIVING = r1;
        LiveStatus r2 = new LiveStatus("END", 1);
        END = r2;
        $VALUES = new LiveStatus[]{r1, r2};
    }

    private LiveStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static LiveStatus valueOf(String r1) {
        return (LiveStatus) Enum.valueOf(LiveStatus.class, r1);
    }

    public static LiveStatus[] values() {
        return (LiveStatus[]) $VALUES.clone();
    }
}
