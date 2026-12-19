package com.liaoinstan.springview.listener;

/* JADX INFO: loaded from: classes4.dex */
public final enum AppBarStateChangeListener$State extends Enum<AppBarStateChangeListener$State> {
    private static final /* synthetic */ AppBarStateChangeListener$State[] $VALUES = null;
    public static final AppBarStateChangeListener$State COLLAPSED = null;
    public static final AppBarStateChangeListener$State EXPANDED = null;
    public static final AppBarStateChangeListener$State IDLE = null;

    static {
        AppBarStateChangeListener$State r0 = new AppBarStateChangeListener$State("EXPANDED", 0);
        EXPANDED = r0;
        AppBarStateChangeListener$State r1 = new AppBarStateChangeListener$State("COLLAPSED", 1);
        COLLAPSED = r1;
        AppBarStateChangeListener$State r3 = new AppBarStateChangeListener$State("IDLE", 2);
        IDLE = r3;
        $VALUES = new AppBarStateChangeListener$State[]{r0, r1, r3};
    }

    private AppBarStateChangeListener$State(String r1, int r2) {
        super(r1, r2);
    }

    public static AppBarStateChangeListener$State valueOf(String r1) {
        return (AppBarStateChangeListener$State) Enum.valueOf(AppBarStateChangeListener$State.class, r1);
    }

    public static AppBarStateChangeListener$State[] values() {
        return (AppBarStateChangeListener$State[]) $VALUES.clone();
    }
}
