package com.yy.hiyo.teamup.dialog;

/* JADX INFO: loaded from: classes9.dex */
public final enum TeamUpQuickJoinCardType extends Enum<TeamUpQuickJoinCardType> {
    private static final /* synthetic */ TeamUpQuickJoinCardType[] $VALUES = null;
    public static final TeamUpQuickJoinCardType CREATE_ROOM = null;
    public static final TeamUpQuickJoinCardType GAME = null;

    private static final /* synthetic */ TeamUpQuickJoinCardType[] $values() {
        return new TeamUpQuickJoinCardType[]{GAME, CREATE_ROOM};
    }

    static {
        GAME = new TeamUpQuickJoinCardType("GAME", 0);
        CREATE_ROOM = new TeamUpQuickJoinCardType("CREATE_ROOM", 1);
        $VALUES = $values();
    }

    private TeamUpQuickJoinCardType(String r1, int r2) {
        super(r1, r2);
    }

    public static TeamUpQuickJoinCardType valueOf(String r1) {
        return (TeamUpQuickJoinCardType) Enum.valueOf(TeamUpQuickJoinCardType.class, r1);
    }

    public static TeamUpQuickJoinCardType[] values() {
        return (TeamUpQuickJoinCardType[]) $VALUES.clone();
    }
}
