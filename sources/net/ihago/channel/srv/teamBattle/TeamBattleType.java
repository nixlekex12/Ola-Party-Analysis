package net.ihago.channel.srv.teamBattle;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TeamBattleType extends Enum<TeamBattleType> implements WireEnum {
    private static final /* synthetic */ TeamBattleType[] $VALUES = null;
    public static final ProtoAdapter<TeamBattleType> ADAPTER = null;
    public static final TeamBattleType TBBattle = null;
    public static final TeamBattleType TBTeam = null;
    public static final TeamBattleType UNRECOGNIZED = null;
    private final int value;

    static {
        TeamBattleType r0 = new TeamBattleType("TBTeam", 0, 0);
        TBTeam = r0;
        TeamBattleType r1 = new TeamBattleType("TBBattle", 1, 1);
        TBBattle = r1;
        TeamBattleType r3 = new TeamBattleType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new TeamBattleType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(TeamBattleType.class);
    }

    private TeamBattleType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TeamBattleType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return TBBattle;
    L10:
        return TBTeam;
    }

    public static TeamBattleType valueOf(String r1) {
        return (TeamBattleType) Enum.valueOf(TeamBattleType.class, r1);
    }

    public static TeamBattleType[] values() {
        return (TeamBattleType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
