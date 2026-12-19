package com.snapchat.kit.sdk.core.metrics.model;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final enum StoryKitMediaType extends Enum<StoryKitMediaType> implements WireEnum {
    private static final /* synthetic */ StoryKitMediaType[] $VALUES = null;
    public static final ProtoAdapter<StoryKitMediaType> ADAPTER = null;
    public static final StoryKitMediaType STORY_KIT_MEDIA_TYPE_IMAGE = null;
    public static final StoryKitMediaType STORY_KIT_MEDIA_TYPE_NONE = null;
    public static final StoryKitMediaType STORY_KIT_MEDIA_TYPE_VIDEO = null;
    private final int value;

    static {
        StoryKitMediaType r0 = new StoryKitMediaType("STORY_KIT_MEDIA_TYPE_NONE", 0, 0);
        STORY_KIT_MEDIA_TYPE_NONE = r0;
        StoryKitMediaType r1 = new StoryKitMediaType("STORY_KIT_MEDIA_TYPE_VIDEO", 1, 1);
        STORY_KIT_MEDIA_TYPE_VIDEO = r1;
        StoryKitMediaType r3 = new StoryKitMediaType("STORY_KIT_MEDIA_TYPE_IMAGE", 2, 2);
        STORY_KIT_MEDIA_TYPE_IMAGE = r3;
        $VALUES = new StoryKitMediaType[]{r0, r1, r3};
        ADAPTER = new ProtoAdapter_StoryKitMediaType();
    }

    private StoryKitMediaType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static StoryKitMediaType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return null;
    L10:
        return STORY_KIT_MEDIA_TYPE_IMAGE;
    L12:
        return STORY_KIT_MEDIA_TYPE_VIDEO;
    L14:
        return STORY_KIT_MEDIA_TYPE_NONE;
    }

    public static StoryKitMediaType valueOf(String r1) {
        return (StoryKitMediaType) Enum.valueOf(StoryKitMediaType.class, r1);
    }

    public static StoryKitMediaType[] values() {
        return (StoryKitMediaType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
