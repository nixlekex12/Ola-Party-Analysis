package com.yy.mobile.framework.revenuesdk.gift;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final enum GiftListFrom extends Enum<GiftListFrom> {
    private static final /* synthetic */ GiftListFrom[] $VALUES = null;
    public static final GiftListFrom FILE = null;
    public static final GiftListFrom MEMORY = null;
    public static final GiftListFrom NONE = null;
    public static final GiftListFrom REMOTE = null;

    private static final /* synthetic */ GiftListFrom[] $values() {
        return new GiftListFrom[]{NONE, MEMORY, FILE, REMOTE};
    }

    static {
        NONE = new GiftListFrom("NONE", 0);
        MEMORY = new GiftListFrom("MEMORY", 1);
        FILE = new GiftListFrom("FILE", 2);
        REMOTE = new GiftListFrom("REMOTE", 3);
        $VALUES = $values();
    }

    private GiftListFrom(String r1, int r2) {
        super(r1, r2);
    }

    public static GiftListFrom valueOf(String r1) {
        return (GiftListFrom) Enum.valueOf(GiftListFrom.class, r1);
    }

    public static GiftListFrom[] values() {
        return (GiftListFrom[]) $VALUES.clone();
    }
}
