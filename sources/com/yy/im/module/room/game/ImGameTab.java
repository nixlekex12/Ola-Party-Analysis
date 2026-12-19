package com.yy.im.module.room.game;

/* JADX INFO: loaded from: classes9.dex */
public final enum ImGameTab extends Enum<ImGameTab> {
    private static final /* synthetic */ ImGameTab[] $VALUES = null;
    public static final ImGameTab PARTY = null;
    public static final ImGameTab PK = null;

    private static final /* synthetic */ ImGameTab[] $values() {
        return new ImGameTab[]{PK, PARTY};
    }

    static {
        PK = new ImGameTab("PK", 0);
        PARTY = new ImGameTab("PARTY", 1);
        $VALUES = $values();
    }

    private ImGameTab(String r1, int r2) {
        super(r1, r2);
    }

    public static ImGameTab valueOf(String r1) {
        return (ImGameTab) Enum.valueOf(ImGameTab.class, r1);
    }

    public static ImGameTab[] values() {
        return (ImGameTab[]) $VALUES.clone();
    }
}
