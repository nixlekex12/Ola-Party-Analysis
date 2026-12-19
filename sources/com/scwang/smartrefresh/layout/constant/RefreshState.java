package com.scwang.smartrefresh.layout.constant;

/* JADX INFO: loaded from: classes4.dex */
public final enum RefreshState extends Enum<RefreshState> {
    private static final /* synthetic */ RefreshState[] $VALUES = null;
    public static final RefreshState LoadFinish = null;
    public static final RefreshState LoadReleased = null;
    public static final RefreshState Loading = null;
    public static final RefreshState None = null;
    public static final RefreshState PullDownCanceled = null;
    public static final RefreshState PullDownToRefresh = null;
    public static final RefreshState PullUpCanceled = null;
    public static final RefreshState PullUpToLoad = null;
    public static final RefreshState RefreshFinish = null;
    public static final RefreshState RefreshReleased = null;
    public static final RefreshState Refreshing = null;
    public static final RefreshState ReleaseToLoad = null;
    public static final RefreshState ReleaseToRefresh = null;
    public static final RefreshState ReleaseToTwoLevel = null;
    public static final RefreshState TwoLevel = null;
    public static final RefreshState TwoLevelFinish = null;
    public static final RefreshState TwoLevelReleased = null;
    public final boolean isDragging;
    public final boolean isFinishing;
    public final boolean isFooter;
    public final boolean isHeader;
    public final boolean isOpening;

    static {
        RefreshState r7 = new RefreshState("None", 0, 0, false, false, false);
        None = r7;
        RefreshState r0 = new RefreshState("PullDownToRefresh", 1, 1, true, false, false);
        PullDownToRefresh = r0;
        RefreshState r1 = new RefreshState("PullUpToLoad", 2, 2, true, false, false);
        PullUpToLoad = r1;
        RefreshState r2 = new RefreshState("PullDownCanceled", 3, 1, false, false, false);
        PullDownCanceled = r2;
        RefreshState r3 = new RefreshState("PullUpCanceled", 4, 2, false, false, false);
        PullUpCanceled = r3;
        RefreshState r4 = new RefreshState("ReleaseToRefresh", 5, 1, true, false, false);
        ReleaseToRefresh = r4;
        RefreshState r5 = new RefreshState("ReleaseToLoad", 6, 2, true, false, false);
        ReleaseToLoad = r5;
        RefreshState r6 = new RefreshState("ReleaseToTwoLevel", 7, 1, true, false, false);
        ReleaseToTwoLevel = r6;
        RefreshState r8 = new RefreshState("TwoLevelReleased", 8, 1, false, false, false);
        TwoLevelReleased = r8;
        RefreshState r16 = new RefreshState("RefreshReleased", 9, 1, false, false, false);
        RefreshReleased = r16;
        RefreshState r9 = new RefreshState("LoadReleased", 10, 2, false, false, false);
        LoadReleased = r9;
        RefreshState r10 = new RefreshState("Refreshing", 11, 1, false, true, false);
        Refreshing = r10;
        RefreshState r11 = new RefreshState("Loading", 12, 2, false, true, false);
        Loading = r11;
        RefreshState r12 = new RefreshState("TwoLevel", 13, 1, false, true, false);
        TwoLevel = r12;
        RefreshState r13 = new RefreshState("RefreshFinish", 14, 1, false, false, true);
        RefreshFinish = r13;
        RefreshState r14 = new RefreshState("LoadFinish", 15, 2, false, false, true);
        LoadFinish = r14;
        RefreshState r15 = new RefreshState("TwoLevelFinish", 16, 1, false, false, true);
        TwoLevelFinish = r15;
        $VALUES = new RefreshState[]{r7, r0, r1, r2, r3, r4, r5, r6, r8, r16, r9, r10, r11, r12, r13, r14, r15};
    }

    private RefreshState(String r2, int r3, int r4, boolean r5, boolean r6, boolean r7) {
        super(r2, r3);
        boolean r8 = false;
        if (r4 != 1) goto L5;
        boolean r0 = true;
    L6:
        this.isHeader = r0;
        if (r4 != 2) goto L9;
        r8 = true;
    L9:
        this.isFooter = r8;
        this.isDragging = r5;
        this.isOpening = r6;
        this.isFinishing = r7;
        return;
    L5:
        r0 = false;
        goto L6
    }

    public static RefreshState valueOf(String r1) {
        return (RefreshState) Enum.valueOf(RefreshState.class, r1);
    }

    public static RefreshState[] values() {
        return (RefreshState[]) $VALUES.clone();
    }
}
