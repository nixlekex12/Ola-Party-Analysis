package net.ihago.channel.srv.roompk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TeamTheme extends Enum<TeamTheme> implements WireEnum {
    private static final /* synthetic */ TeamTheme[] $VALUES = null;
    public static final ProtoAdapter<TeamTheme> ADAPTER = null;
    public static final TeamTheme TEAM_THEME_FIRE = null;
    public static final TeamTheme TEAM_THEME_ICE = null;
    public static final TeamTheme TEAM_THEME_NONE = null;
    public static final TeamTheme UNRECOGNIZED = null;
    private final int value;

    static {
        TeamTheme r0 = new TeamTheme("TEAM_THEME_NONE", 0, 0);
        TEAM_THEME_NONE = r0;
        TeamTheme r1 = new TeamTheme("TEAM_THEME_ICE", 1, 1);
        TEAM_THEME_ICE = r1;
        TeamTheme r3 = new TeamTheme("TEAM_THEME_FIRE", 2, 101);
        TEAM_THEME_FIRE = r3;
        TeamTheme r5 = new TeamTheme("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new TeamTheme[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(TeamTheme.class);
    }

    private TeamTheme(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TeamTheme fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 101) goto L10;
        return UNRECOGNIZED;
    L10:
        return TEAM_THEME_FIRE;
    L12:
        return TEAM_THEME_ICE;
    L14:
        return TEAM_THEME_NONE;
    }

    public static TeamTheme valueOf(String r1) {
        return (TeamTheme) Enum.valueOf(TeamTheme.class, r1);
    }

    public static TeamTheme[] values() {
        return (TeamTheme[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
