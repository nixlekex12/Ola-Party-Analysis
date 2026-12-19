package net.ihago.channel.srv.teamBattle;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum UpdateType extends Enum<UpdateType> implements WireEnum {
    private static final /* synthetic */ UpdateType[] $VALUES = null;
    public static final ProtoAdapter<UpdateType> ADAPTER = null;
    public static final UpdateType ChallengeUpdating = null;
    public static final UpdateType TeamDeleted = null;
    public static final UpdateType TeamIsBegin = null;
    public static final UpdateType TeamUpdating = null;
    public static final UpdateType UNRECOGNIZED = null;
    private final int value;

    static {
        UpdateType r0 = new UpdateType("ChallengeUpdating", 0, 0);
        ChallengeUpdating = r0;
        UpdateType r1 = new UpdateType("TeamUpdating", 1, 1);
        TeamUpdating = r1;
        UpdateType r3 = new UpdateType("TeamDeleted", 2, 2);
        TeamDeleted = r3;
        UpdateType r5 = new UpdateType("TeamIsBegin", 3, 3);
        TeamIsBegin = r5;
        UpdateType r7 = new UpdateType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new UpdateType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(UpdateType.class);
    }

    private UpdateType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static UpdateType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return TeamIsBegin;
    L14:
        return TeamDeleted;
    L16:
        return TeamUpdating;
    L18:
        return ChallengeUpdating;
    }

    public static UpdateType valueOf(String r1) {
        return (UpdateType) Enum.valueOf(UpdateType.class, r1);
    }

    public static UpdateType[] values() {
        return (UpdateType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
