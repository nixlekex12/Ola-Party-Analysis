package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AmongusInviteType extends Enum<AmongusInviteType> implements WireEnum {
    private static final /* synthetic */ AmongusInviteType[] $VALUES = null;
    public static final ProtoAdapter<AmongusInviteType> ADAPTER = null;
    public static final AmongusInviteType INVITE_TYPE_AMONGUS = null;
    public static final AmongusInviteType INVITE_TYPE_ENTER_ROOM = null;
    public static final AmongusInviteType INVITE_TYPE_NONE = null;
    public static final AmongusInviteType INVITE_TYPE_START_GAME = null;
    public static final AmongusInviteType UNRECOGNIZED = null;
    private final int value;

    static {
        AmongusInviteType r0 = new AmongusInviteType("INVITE_TYPE_NONE", 0, 0);
        INVITE_TYPE_NONE = r0;
        AmongusInviteType r1 = new AmongusInviteType("INVITE_TYPE_AMONGUS", 1, 1);
        INVITE_TYPE_AMONGUS = r1;
        AmongusInviteType r3 = new AmongusInviteType("INVITE_TYPE_ENTER_ROOM", 2, 2);
        INVITE_TYPE_ENTER_ROOM = r3;
        AmongusInviteType r5 = new AmongusInviteType("INVITE_TYPE_START_GAME", 3, 3);
        INVITE_TYPE_START_GAME = r5;
        AmongusInviteType r7 = new AmongusInviteType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new AmongusInviteType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(AmongusInviteType.class);
    }

    private AmongusInviteType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AmongusInviteType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return INVITE_TYPE_START_GAME;
    L14:
        return INVITE_TYPE_ENTER_ROOM;
    L16:
        return INVITE_TYPE_AMONGUS;
    L18:
        return INVITE_TYPE_NONE;
    }

    public static AmongusInviteType valueOf(String r1) {
        return (AmongusInviteType) Enum.valueOf(AmongusInviteType.class, r1);
    }

    public static AmongusInviteType[] values() {
        return (AmongusInviteType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
