package com.yy.hiyo.gamelist.home.adapter.module.partygame;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.GameConveneStatus;
import net.ihago.room.api.rrec.GameStatus;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final enum PartyGameStatusType extends Enum<PartyGameStatusType> {
    private static final /* synthetic */ PartyGameStatusType[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final PartyGameStatusType MATCH = null;
    public static final PartyGameStatusType NONE = null;
    public static final PartyGameStatusType PLAYING = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final PartyGameStatusType a(@NotNull RoomTabItem r3) {
            Intrinsics.checkNotNullParameter(r3, "item");
            Integer r0 = r3.game_status;
            int r1 = GameStatus.GAME_STATUS_PLAYING.getValue();
            if (r0 != null) goto L6;
        L9:
            Integer r4 = r3.game_convene_status;
            int r2 = GameConveneStatus.GAME_CONVENE_STATUS_CONVENING.getValue();
            if (r4 == null) goto L17;
            if (r4.intValue() != r2) goto L17;
            return PartyGameStatusType.MATCH;
        L17:
            return PartyGameStatusType.NONE;
        L6:
            if (r0.intValue() != r1) goto L9;
            return PartyGameStatusType.PLAYING;
        }
    }

    private static final /* synthetic */ PartyGameStatusType[] $values() {
        return new PartyGameStatusType[]{NONE, MATCH, PLAYING};
    }

    static {
        NONE = new PartyGameStatusType("NONE", 0);
        MATCH = new PartyGameStatusType("MATCH", 1);
        PLAYING = new PartyGameStatusType("PLAYING", 2);
        $VALUES = $values();
        Companion = new a(null);
    }

    private PartyGameStatusType(String r1, int r2) {
        super(r1, r2);
    }

    public static PartyGameStatusType valueOf(String r1) {
        return (PartyGameStatusType) Enum.valueOf(PartyGameStatusType.class, r1);
    }

    public static PartyGameStatusType[] values() {
        return (PartyGameStatusType[]) $VALUES.clone();
    }
}
