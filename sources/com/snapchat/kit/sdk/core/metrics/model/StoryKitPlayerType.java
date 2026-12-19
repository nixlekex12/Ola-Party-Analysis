package com.snapchat.kit.sdk.core.metrics.model;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final enum StoryKitPlayerType extends Enum<StoryKitPlayerType> implements WireEnum {
    private static final /* synthetic */ StoryKitPlayerType[] $VALUES = null;
    public static final ProtoAdapter<StoryKitPlayerType> ADAPTER = null;
    public static final StoryKitPlayerType STORY_KIT_PLAYER_TYPE_EMBEDDED = null;
    public static final StoryKitPlayerType STORY_KIT_PLAYER_TYPE_FULLSCREEN = null;
    public static final StoryKitPlayerType STORY_KIT_PLAYER_TYPE_NONE = null;
    private final int value;

    static {
        StoryKitPlayerType r0 = new StoryKitPlayerType("STORY_KIT_PLAYER_TYPE_NONE", 0, 0);
        STORY_KIT_PLAYER_TYPE_NONE = r0;
        StoryKitPlayerType r1 = new StoryKitPlayerType("STORY_KIT_PLAYER_TYPE_EMBEDDED", 1, 1);
        STORY_KIT_PLAYER_TYPE_EMBEDDED = r1;
        StoryKitPlayerType r3 = new StoryKitPlayerType("STORY_KIT_PLAYER_TYPE_FULLSCREEN", 2, 2);
        STORY_KIT_PLAYER_TYPE_FULLSCREEN = r3;
        $VALUES = new StoryKitPlayerType[]{r0, r1, r3};
        ADAPTER = new ProtoAdapter_StoryKitPlayerType();
    }

    private StoryKitPlayerType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static StoryKitPlayerType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return null;
    L10:
        return STORY_KIT_PLAYER_TYPE_FULLSCREEN;
    L12:
        return STORY_KIT_PLAYER_TYPE_EMBEDDED;
    L14:
        return STORY_KIT_PLAYER_TYPE_NONE;
    }

    public static StoryKitPlayerType valueOf(String r1) {
        return (StoryKitPlayerType) Enum.valueOf(StoryKitPlayerType.class, r1);
    }

    public static StoryKitPlayerType[] values() {
        return (StoryKitPlayerType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
