package net.ihago.channel.srv.teamBattle;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum UpdateTypeV2 extends Enum<UpdateTypeV2> implements WireEnum {
    private static final /* synthetic */ UpdateTypeV2[] $VALUES = null;
    public static final ProtoAdapter<UpdateTypeV2> ADAPTER = null;
    public static final UpdateTypeV2 ChallengeUpdatingV2 = null;
    public static final UpdateTypeV2 TeamDeletedV2 = null;
    public static final UpdateTypeV2 TeamEnd = null;
    public static final UpdateTypeV2 TeamIsBeginV2 = null;
    public static final UpdateTypeV2 TeamIsFull = null;
    public static final UpdateTypeV2 TeamUpdatingV2 = null;
    public static final UpdateTypeV2 UNRECOGNIZED = null;
    private final int value;

    static {
        UpdateTypeV2 r0 = new UpdateTypeV2("ChallengeUpdatingV2", 0, 0);
        ChallengeUpdatingV2 = r0;
        UpdateTypeV2 r1 = new UpdateTypeV2("TeamUpdatingV2", 1, 1);
        TeamUpdatingV2 = r1;
        UpdateTypeV2 r3 = new UpdateTypeV2("TeamDeletedV2", 2, 2);
        TeamDeletedV2 = r3;
        UpdateTypeV2 r5 = new UpdateTypeV2("TeamIsBeginV2", 3, 3);
        TeamIsBeginV2 = r5;
        UpdateTypeV2 r7 = new UpdateTypeV2("TeamIsFull", 4, 4);
        TeamIsFull = r7;
        UpdateTypeV2 r9 = new UpdateTypeV2("TeamEnd", 5, 5);
        TeamEnd = r9;
        UpdateTypeV2 r11 = new UpdateTypeV2("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new UpdateTypeV2[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(UpdateTypeV2.class);
    }

    private UpdateTypeV2(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static UpdateTypeV2 fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return TeamEnd;
    L18:
        return TeamIsFull;
    L20:
        return TeamIsBeginV2;
    L22:
        return TeamDeletedV2;
    L24:
        return TeamUpdatingV2;
    L26:
        return ChallengeUpdatingV2;
    }

    public static UpdateTypeV2 valueOf(String r1) {
        return (UpdateTypeV2) Enum.valueOf(UpdateTypeV2.class, r1);
    }

    public static UpdateTypeV2[] values() {
        return (UpdateTypeV2[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
