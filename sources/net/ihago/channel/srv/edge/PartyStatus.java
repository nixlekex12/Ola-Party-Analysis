package net.ihago.channel.srv.edge;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PartyStatus extends Enum<PartyStatus> implements WireEnum {
    private static final /* synthetic */ PartyStatus[] $VALUES = null;
    public static final ProtoAdapter<PartyStatus> ADAPTER = null;
    public static final PartyStatus PS_NONE = null;
    public static final PartyStatus PS_TEAM = null;
    public static final PartyStatus PS_TEAM_UP = null;
    public static final PartyStatus UNRECOGNIZED = null;
    private final int value;

    static {
        PartyStatus r0 = new PartyStatus("PS_NONE", 0, 0);
        PS_NONE = r0;
        PartyStatus r1 = new PartyStatus("PS_TEAM", 1, 1);
        PS_TEAM = r1;
        PartyStatus r3 = new PartyStatus("PS_TEAM_UP", 2, 2);
        PS_TEAM_UP = r3;
        PartyStatus r5 = new PartyStatus("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PartyStatus[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PartyStatus.class);
    }

    private PartyStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PartyStatus fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return PS_TEAM_UP;
    L12:
        return PS_TEAM;
    L14:
        return PS_NONE;
    }

    public static PartyStatus valueOf(String r1) {
        return (PartyStatus) Enum.valueOf(PartyStatus.class, r1);
    }

    public static PartyStatus[] values() {
        return (PartyStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
