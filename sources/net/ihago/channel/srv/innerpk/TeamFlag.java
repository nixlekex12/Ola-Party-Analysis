package net.ihago.channel.srv.innerpk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TeamFlag extends Enum<TeamFlag> implements WireEnum {
    private static final /* synthetic */ TeamFlag[] $VALUES = null;
    public static final ProtoAdapter<TeamFlag> ADAPTER = null;
    public static final TeamFlag TF_LEFT = null;
    public static final TeamFlag TF_NONE = null;
    public static final TeamFlag TF_RIGHT = null;
    public static final TeamFlag UNRECOGNIZED = null;
    private final int value;

    static {
        TeamFlag r0 = new TeamFlag("TF_NONE", 0, 0);
        TF_NONE = r0;
        TeamFlag r1 = new TeamFlag("TF_LEFT", 1, 1);
        TF_LEFT = r1;
        TeamFlag r3 = new TeamFlag("TF_RIGHT", 2, 2);
        TF_RIGHT = r3;
        TeamFlag r5 = new TeamFlag("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new TeamFlag[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(TeamFlag.class);
    }

    private TeamFlag(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TeamFlag fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return TF_RIGHT;
    L12:
        return TF_LEFT;
    L14:
        return TF_NONE;
    }

    public static TeamFlag valueOf(String r1) {
        return (TeamFlag) Enum.valueOf(TeamFlag.class, r1);
    }

    public static TeamFlag[] values() {
        return (TeamFlag[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
