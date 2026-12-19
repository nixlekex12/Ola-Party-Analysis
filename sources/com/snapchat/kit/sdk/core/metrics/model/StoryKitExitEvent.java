package com.snapchat.kit.sdk.core.metrics.model;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final enum StoryKitExitEvent extends Enum<StoryKitExitEvent> implements WireEnum {
    private static final /* synthetic */ StoryKitExitEvent[] $VALUES = null;
    public static final ProtoAdapter<StoryKitExitEvent> ADAPTER = null;
    public static final StoryKitExitEvent STORY_KIT_EXIT_EVENT_AUTO_ADVANCE = null;
    public static final StoryKitExitEvent STORY_KIT_EXIT_EVENT_EXTERNAL_APP_EVENT = null;
    public static final StoryKitExitEvent STORY_KIT_EXIT_EVENT_PLAYER_CLOSE = null;
    public static final StoryKitExitEvent STORY_KIT_EXIT_EVENT_PLAYER_NONE = null;
    public static final StoryKitExitEvent STORY_KIT_EXIT_EVENT_TAP_LEFT = null;
    public static final StoryKitExitEvent STORY_KIT_EXIT_EVENT_TAP_RIGHT = null;
    private final int value;

    static {
        StoryKitExitEvent r0 = new StoryKitExitEvent("STORY_KIT_EXIT_EVENT_PLAYER_NONE", 0, 0);
        STORY_KIT_EXIT_EVENT_PLAYER_NONE = r0;
        StoryKitExitEvent r1 = new StoryKitExitEvent("STORY_KIT_EXIT_EVENT_TAP_LEFT", 1, 1);
        STORY_KIT_EXIT_EVENT_TAP_LEFT = r1;
        StoryKitExitEvent r3 = new StoryKitExitEvent("STORY_KIT_EXIT_EVENT_TAP_RIGHT", 2, 2);
        STORY_KIT_EXIT_EVENT_TAP_RIGHT = r3;
        StoryKitExitEvent r5 = new StoryKitExitEvent("STORY_KIT_EXIT_EVENT_AUTO_ADVANCE", 3, 3);
        STORY_KIT_EXIT_EVENT_AUTO_ADVANCE = r5;
        StoryKitExitEvent r7 = new StoryKitExitEvent("STORY_KIT_EXIT_EVENT_PLAYER_CLOSE", 4, 4);
        STORY_KIT_EXIT_EVENT_PLAYER_CLOSE = r7;
        StoryKitExitEvent r9 = new StoryKitExitEvent("STORY_KIT_EXIT_EVENT_EXTERNAL_APP_EVENT", 5, 5);
        STORY_KIT_EXIT_EVENT_EXTERNAL_APP_EVENT = r9;
        $VALUES = new StoryKitExitEvent[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = new ProtoAdapter_StoryKitExitEvent();
    }

    private StoryKitExitEvent(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static StoryKitExitEvent fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return null;
    L16:
        return STORY_KIT_EXIT_EVENT_EXTERNAL_APP_EVENT;
    L18:
        return STORY_KIT_EXIT_EVENT_PLAYER_CLOSE;
    L20:
        return STORY_KIT_EXIT_EVENT_AUTO_ADVANCE;
    L22:
        return STORY_KIT_EXIT_EVENT_TAP_RIGHT;
    L24:
        return STORY_KIT_EXIT_EVENT_TAP_LEFT;
    L26:
        return STORY_KIT_EXIT_EVENT_PLAYER_NONE;
    }

    public static StoryKitExitEvent valueOf(String r1) {
        return (StoryKitExitEvent) Enum.valueOf(StoryKitExitEvent.class, r1);
    }

    public static StoryKitExitEvent[] values() {
        return (StoryKitExitEvent[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
