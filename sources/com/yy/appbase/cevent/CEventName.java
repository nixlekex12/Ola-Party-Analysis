package com.yy.appbase.cevent;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final enum CEventName extends Enum<CEventName> {
    private static final /* synthetic */ CEventName[] $VALUES = null;
    public static final CEventName DRESS_MALL_OPEN = null;
    public static final CEventName GAME_SHARE = null;
    public static final CEventName PAGE_CHANGED = null;
    public static final CEventName PAGE_STAY = null;

    @NotNull
    private final String eventName;

    private static final /* synthetic */ CEventName[] $values() {
        return new CEventName[]{PAGE_CHANGED, PAGE_STAY, GAME_SHARE, DRESS_MALL_OPEN};
    }

    static {
        PAGE_CHANGED = new CEventName("PAGE_CHANGED", 0, "page_changed");
        PAGE_STAY = new CEventName("PAGE_STAY", 1, "page_stay");
        GAME_SHARE = new CEventName("GAME_SHARE", 2, "12");
        DRESS_MALL_OPEN = new CEventName("DRESS_MALL_OPEN", 3, "DressupUserEnter");
        $VALUES = $values();
    }

    private CEventName(String r1, int r2, String r3) {
        super(r1, r2);
        this.eventName = r3;
    }

    public static CEventName valueOf(String r1) {
        return (CEventName) Enum.valueOf(CEventName.class, r1);
    }

    public static CEventName[] values() {
        return (CEventName[]) $VALUES.clone();
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }
}
