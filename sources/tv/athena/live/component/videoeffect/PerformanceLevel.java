package tv.athena.live.component.videoeffect;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final enum PerformanceLevel extends Enum<PerformanceLevel> {
    private static final /* synthetic */ PerformanceLevel[] $VALUES = null;
    public static final PerformanceLevel Level_0 = null;
    public static final PerformanceLevel Level_1 = null;
    public static final PerformanceLevel Level_2 = null;

    static {
        PerformanceLevel r1 = new PerformanceLevel("Level_0", 0);
        Level_0 = r1;
        PerformanceLevel r2 = new PerformanceLevel("Level_1", 1);
        Level_1 = r2;
        PerformanceLevel r3 = new PerformanceLevel("Level_2", 2);
        Level_2 = r3;
        $VALUES = new PerformanceLevel[]{r1, r2, r3};
    }

    private PerformanceLevel(String r1, int r2) {
        super(r1, r2);
    }

    public static PerformanceLevel valueOf(String r1) {
        return (PerformanceLevel) Enum.valueOf(PerformanceLevel.class, r1);
    }

    public static PerformanceLevel[] values() {
        return (PerformanceLevel[]) $VALUES.clone();
    }
}
