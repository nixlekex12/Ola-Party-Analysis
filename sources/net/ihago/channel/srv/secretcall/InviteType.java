package net.ihago.channel.srv.secretcall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum InviteType extends Enum<InviteType> implements WireEnum {
    private static final /* synthetic */ InviteType[] $VALUES = null;
    public static final ProtoAdapter<InviteType> ADAPTER = null;
    public static final InviteType INVITE_NONE = null;
    public static final InviteType INVITE_PARTY = null;
    public static final InviteType INVITE_PULLDOWN_POPUPS = null;
    public static final InviteType UNRECOGNIZED = null;
    private final int value;

    static {
        InviteType r0 = new InviteType("INVITE_NONE", 0, 0);
        INVITE_NONE = r0;
        InviteType r1 = new InviteType("INVITE_PARTY", 1, 1);
        INVITE_PARTY = r1;
        InviteType r3 = new InviteType("INVITE_PULLDOWN_POPUPS", 2, 2);
        INVITE_PULLDOWN_POPUPS = r3;
        InviteType r5 = new InviteType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new InviteType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(InviteType.class);
    }

    private InviteType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static InviteType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return INVITE_PULLDOWN_POPUPS;
    L12:
        return INVITE_PARTY;
    L14:
        return INVITE_NONE;
    }

    public static InviteType valueOf(String r1) {
        return (InviteType) Enum.valueOf(InviteType.class, r1);
    }

    public static InviteType[] values() {
        return (InviteType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
