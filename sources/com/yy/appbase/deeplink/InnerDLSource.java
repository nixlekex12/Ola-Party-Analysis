package com.yy.appbase.deeplink;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final enum InnerDLSource extends Enum<InnerDLSource> {
    private static final /* synthetic */ InnerDLSource[] $VALUES = null;
    public static final InnerDLSource BOTTOM_FROM_DIALOG = null;
    public static final InnerDLSource DDL = null;
    public static final InnerDLSource GAME = null;
    public static final InnerDLSource GAME_TAB = null;
    public static final InnerDLSource MID_FROM_DIALOG = null;
    public static final InnerDLSource PROFILE = null;
    public static final InnerDLSource TODAY_TAB = null;

    @NotNull
    private final String value;

    private static final /* synthetic */ InnerDLSource[] $values() {
        return new InnerDLSource[]{BOTTOM_FROM_DIALOG, TODAY_TAB, GAME_TAB, GAME, DDL, MID_FROM_DIALOG, PROFILE};
    }

    static {
        BOTTOM_FROM_DIALOG = new InnerDLSource("BOTTOM_FROM_DIALOG", 0, "BOTTOM_FROM_DIALOG");
        TODAY_TAB = new InnerDLSource("TODAY_TAB", 1, "TODAY_TAB");
        GAME_TAB = new InnerDLSource("GAME_TAB", 2, "GAME_TAB");
        GAME = new InnerDLSource("GAME", 3, "GAME");
        DDL = new InnerDLSource("DDL", 4, "DDL");
        MID_FROM_DIALOG = new InnerDLSource("MID_FROM_DIALOG", 5, "MID_FROM_DIALOG");
        PROFILE = new InnerDLSource("PROFILE", 6, "PROFILE");
        $VALUES = $values();
    }

    private InnerDLSource(String r1, int r2, String r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static InnerDLSource valueOf(String r1) {
        return (InnerDLSource) Enum.valueOf(InnerDLSource.class, r1);
    }

    public static InnerDLSource[] values() {
        return (InnerDLSource[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
