package com.facebook.appevents;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum FlushReason extends Enum<FlushReason> {
    private static final /* synthetic */ FlushReason[] $VALUES = null;
    public static final FlushReason EAGER_FLUSHING_EVENT = null;
    public static final FlushReason EVENT_THRESHOLD = null;
    public static final FlushReason EXPLICIT = null;
    public static final FlushReason PERSISTED_EVENTS = null;
    public static final FlushReason SESSION_CHANGE = null;
    public static final FlushReason TIMER = null;

    private static final /* synthetic */ FlushReason[] $values() {
        return new FlushReason[]{EXPLICIT, TIMER, SESSION_CHANGE, PERSISTED_EVENTS, EVENT_THRESHOLD, EAGER_FLUSHING_EVENT};
    }

    static {
        EXPLICIT = new FlushReason("EXPLICIT", 0);
        TIMER = new FlushReason("TIMER", 1);
        SESSION_CHANGE = new FlushReason("SESSION_CHANGE", 2);
        PERSISTED_EVENTS = new FlushReason("PERSISTED_EVENTS", 3);
        EVENT_THRESHOLD = new FlushReason("EVENT_THRESHOLD", 4);
        EAGER_FLUSHING_EVENT = new FlushReason("EAGER_FLUSHING_EVENT", 5);
        $VALUES = $values();
    }

    private FlushReason(String r1, int r2) {
        super(r1, r2);
    }

    public static FlushReason valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (FlushReason) Enum.valueOf(FlushReason.class, r1);
    }

    public static FlushReason[] values() {
        FlushReason[] r0 = $VALUES;
        return (FlushReason[]) Arrays.copyOf(r0, r0.length);
    }
}
