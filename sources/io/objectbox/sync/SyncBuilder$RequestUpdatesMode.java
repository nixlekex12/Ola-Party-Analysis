package io.objectbox.sync;

/* JADX INFO: loaded from: classes10.dex */
public final enum SyncBuilder$RequestUpdatesMode extends Enum<SyncBuilder$RequestUpdatesMode> {
    private static final /* synthetic */ SyncBuilder$RequestUpdatesMode[] $VALUES = null;
    public static final SyncBuilder$RequestUpdatesMode AUTO = null;
    public static final SyncBuilder$RequestUpdatesMode AUTO_NO_PUSHES = null;
    public static final SyncBuilder$RequestUpdatesMode MANUAL = null;

    static {
        SyncBuilder$RequestUpdatesMode r0 = new SyncBuilder$RequestUpdatesMode("MANUAL", 0);
        MANUAL = r0;
        SyncBuilder$RequestUpdatesMode r1 = new SyncBuilder$RequestUpdatesMode("AUTO", 1);
        AUTO = r1;
        SyncBuilder$RequestUpdatesMode r3 = new SyncBuilder$RequestUpdatesMode("AUTO_NO_PUSHES", 2);
        AUTO_NO_PUSHES = r3;
        $VALUES = new SyncBuilder$RequestUpdatesMode[]{r0, r1, r3};
    }

    private SyncBuilder$RequestUpdatesMode(String r1, int r2) {
        super(r1, r2);
    }

    public static SyncBuilder$RequestUpdatesMode valueOf(String r1) {
        return (SyncBuilder$RequestUpdatesMode) Enum.valueOf(SyncBuilder$RequestUpdatesMode.class, r1);
    }

    public static SyncBuilder$RequestUpdatesMode[] values() {
        return (SyncBuilder$RequestUpdatesMode[]) $VALUES.clone();
    }
}
