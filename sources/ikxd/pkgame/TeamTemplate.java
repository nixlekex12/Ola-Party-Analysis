package ikxd.pkgame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum TeamTemplate extends Enum<TeamTemplate> implements WireEnum {
    private static final /* synthetic */ TeamTemplate[] $VALUES = null;
    public static final ProtoAdapter<TeamTemplate> ADAPTER = null;
    public static final TeamTemplate UNRECOGNIZED = null;
    public static final TeamTemplate k_team_template_default = null;
    public static final TeamTemplate k_team_template_none = null;
    private final int value;

    static {
        TeamTemplate r0 = new TeamTemplate("k_team_template_none", 0, 0);
        k_team_template_none = r0;
        TeamTemplate r1 = new TeamTemplate("k_team_template_default", 1, 1);
        k_team_template_default = r1;
        TeamTemplate r3 = new TeamTemplate("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new TeamTemplate[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(TeamTemplate.class);
    }

    private TeamTemplate(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TeamTemplate fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return k_team_template_default;
    L10:
        return k_team_template_none;
    }

    public static TeamTemplate valueOf(String r1) {
        return (TeamTemplate) Enum.valueOf(TeamTemplate.class, r1);
    }

    public static TeamTemplate[] values() {
        return (TeamTemplate[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
