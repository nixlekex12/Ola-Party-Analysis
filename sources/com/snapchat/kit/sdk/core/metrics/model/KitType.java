package com.snapchat.kit.sdk.core.metrics.model;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final enum KitType extends Enum<KitType> implements WireEnum {
    private static final /* synthetic */ KitType[] $VALUES = null;
    public static final ProtoAdapter<KitType> ADAPTER = null;
    public static final KitType BITMOJI_KIT = null;
    public static final KitType CREATIVE_KIT = null;
    public static final KitType LOGIN_KIT = null;
    public static final KitType STORY_KIT = null;
    public static final KitType UNKNOWN_KIT_TYPE = null;
    private final int value;

    static {
        KitType r0 = new KitType("UNKNOWN_KIT_TYPE", 0, 0);
        UNKNOWN_KIT_TYPE = r0;
        KitType r1 = new KitType("BITMOJI_KIT", 1, 1);
        BITMOJI_KIT = r1;
        KitType r3 = new KitType("CREATIVE_KIT", 2, 2);
        CREATIVE_KIT = r3;
        KitType r5 = new KitType("LOGIN_KIT", 3, 3);
        LOGIN_KIT = r5;
        KitType r7 = new KitType("STORY_KIT", 4, 4);
        STORY_KIT = r7;
        $VALUES = new KitType[]{r0, r1, r3, r5, r7};
        ADAPTER = new ProtoAdapter_KitType();
    }

    private KitType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static KitType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return null;
    L14:
        return STORY_KIT;
    L16:
        return LOGIN_KIT;
    L18:
        return CREATIVE_KIT;
    L20:
        return BITMOJI_KIT;
    L22:
        return UNKNOWN_KIT_TYPE;
    }

    public static KitType valueOf(String r1) {
        return (KitType) Enum.valueOf(KitType.class, r1);
    }

    public static KitType[] values() {
        return (KitType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
