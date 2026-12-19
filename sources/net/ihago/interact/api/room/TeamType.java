package net.ihago.interact.api.room;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TeamType extends Enum<TeamType> implements WireEnum {
    private static final /* synthetic */ TeamType[] $VALUES = null;
    public static final ProtoAdapter<TeamType> ADAPTER = null;
    public static final TeamType TeamTypeBlue = null;
    public static final TeamType TeamTypeNone = null;
    public static final TeamType TeamTypeRed = null;
    public static final TeamType UNRECOGNIZED = null;
    private final int value;

    static {
        TeamType r0 = new TeamType("TeamTypeNone", 0, 0);
        TeamTypeNone = r0;
        TeamType r1 = new TeamType("TeamTypeRed", 1, 1);
        TeamTypeRed = r1;
        TeamType r3 = new TeamType("TeamTypeBlue", 2, 2);
        TeamTypeBlue = r3;
        TeamType r5 = new TeamType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new TeamType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(TeamType.class);
    }

    private TeamType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TeamType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return TeamTypeBlue;
    L12:
        return TeamTypeRed;
    L14:
        return TeamTypeNone;
    }

    public static TeamType valueOf(String r1) {
        return (TeamType) Enum.valueOf(TeamType.class, r1);
    }

    public static TeamType[] values() {
        return (TeamType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
