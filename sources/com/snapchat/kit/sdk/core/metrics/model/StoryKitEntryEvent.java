package com.snapchat.kit.sdk.core.metrics.model;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final enum StoryKitEntryEvent extends Enum<StoryKitEntryEvent> implements WireEnum {
    private static final /* synthetic */ StoryKitEntryEvent[] $VALUES = null;
    public static final ProtoAdapter<StoryKitEntryEvent> ADAPTER = null;
    public static final StoryKitEntryEvent STORY_KIT_ENTRY_EVENT_AUTO_ADVANCE = null;
    public static final StoryKitEntryEvent STORY_KIT_ENTRY_EVENT_PLAYER_NONE = null;
    public static final StoryKitEntryEvent STORY_KIT_ENTRY_EVENT_PLAYER_OPEN = null;
    public static final StoryKitEntryEvent STORY_KIT_ENTRY_EVENT_TAP_LEFT = null;
    public static final StoryKitEntryEvent STORY_KIT_ENTRY_EVENT_TAP_RIGHT = null;
    private final int value;

    static {
        StoryKitEntryEvent r0 = new StoryKitEntryEvent("STORY_KIT_ENTRY_EVENT_PLAYER_NONE", 0, 0);
        STORY_KIT_ENTRY_EVENT_PLAYER_NONE = r0;
        StoryKitEntryEvent r1 = new StoryKitEntryEvent("STORY_KIT_ENTRY_EVENT_PLAYER_OPEN", 1, 1);
        STORY_KIT_ENTRY_EVENT_PLAYER_OPEN = r1;
        StoryKitEntryEvent r3 = new StoryKitEntryEvent("STORY_KIT_ENTRY_EVENT_TAP_LEFT", 2, 2);
        STORY_KIT_ENTRY_EVENT_TAP_LEFT = r3;
        StoryKitEntryEvent r5 = new StoryKitEntryEvent("STORY_KIT_ENTRY_EVENT_TAP_RIGHT", 3, 3);
        STORY_KIT_ENTRY_EVENT_TAP_RIGHT = r5;
        StoryKitEntryEvent r7 = new StoryKitEntryEvent("STORY_KIT_ENTRY_EVENT_AUTO_ADVANCE", 4, 4);
        STORY_KIT_ENTRY_EVENT_AUTO_ADVANCE = r7;
        $VALUES = new StoryKitEntryEvent[]{r0, r1, r3, r5, r7};
        ADAPTER = new ProtoAdapter_StoryKitEntryEvent();
    }

    private StoryKitEntryEvent(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static StoryKitEntryEvent fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return null;
    L14:
        return STORY_KIT_ENTRY_EVENT_AUTO_ADVANCE;
    L16:
        return STORY_KIT_ENTRY_EVENT_TAP_RIGHT;
    L18:
        return STORY_KIT_ENTRY_EVENT_TAP_LEFT;
    L20:
        return STORY_KIT_ENTRY_EVENT_PLAYER_OPEN;
    L22:
        return STORY_KIT_ENTRY_EVENT_PLAYER_NONE;
    }

    public static StoryKitEntryEvent valueOf(String r1) {
        return (StoryKitEntryEvent) Enum.valueOf(StoryKitEntryEvent.class, r1);
    }

    public static StoryKitEntryEvent[] values() {
        return (StoryKitEntryEvent[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
