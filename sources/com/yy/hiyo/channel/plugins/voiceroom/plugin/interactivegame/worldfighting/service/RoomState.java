package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final enum RoomState extends Enum<RoomState> {
    private static final /* synthetic */ RoomState[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final RoomState Matching = null;
    public static final RoomState None = null;
    public static final RoomState Over = null;
    public static final RoomState Playing = null;
    public static final RoomState Ready = null;
    private final int value;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final RoomState a(int r2) {
            if (r2 == 1) goto L15;
            if (r2 == 2) goto L19;
            if (r2 == 3) goto L18;
            if (r2 == 4) goto L17;
            return RoomState.None;
        L17:
            return RoomState.Over;
        L18:
            return RoomState.Playing;
        L19:
            return RoomState.Ready;
        L15:
            return RoomState.Matching;
        }
    }

    private static final /* synthetic */ RoomState[] $values() {
        return new RoomState[]{None, Matching, Ready, Playing, Over};
    }

    static {
        None = new RoomState("None", 0, 0);
        Matching = new RoomState("Matching", 1, 1);
        Ready = new RoomState("Ready", 2, 2);
        Playing = new RoomState("Playing", 3, 3);
        Over = new RoomState("Over", 4, 4);
        $VALUES = $values();
        Companion = new a(null);
    }

    private RoomState(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomState valueOf(String r1) {
        return (RoomState) Enum.valueOf(RoomState.class, r1);
    }

    public static RoomState[] values() {
        return (RoomState[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
