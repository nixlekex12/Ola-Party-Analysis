package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ChannelRoleType extends Enum<ChannelRoleType> implements WireEnum {
    private static final /* synthetic */ ChannelRoleType[] $VALUES = null;
    public static final ProtoAdapter<ChannelRoleType> ADAPTER = null;
    public static final ChannelRoleType CHANNEL_ROLE_TYPE_NONE = null;
    public static final ChannelRoleType CRT_GUEST = null;
    public static final ChannelRoleType CRT_MASTER = null;
    public static final ChannelRoleType CRT_MEMBER = null;
    public static final ChannelRoleType CRT_OWNER = null;
    public static final ChannelRoleType UNRECOGNIZED = null;
    private final int value;

    static {
        ChannelRoleType r0 = new ChannelRoleType("CHANNEL_ROLE_TYPE_NONE", 0, 0);
        CHANNEL_ROLE_TYPE_NONE = r0;
        ChannelRoleType r1 = new ChannelRoleType("CRT_GUEST", 1, 1);
        CRT_GUEST = r1;
        ChannelRoleType r3 = new ChannelRoleType("CRT_MEMBER", 2, 5);
        CRT_MEMBER = r3;
        ChannelRoleType r5 = new ChannelRoleType("CRT_MASTER", 3, 10);
        CRT_MASTER = r5;
        ChannelRoleType r8 = new ChannelRoleType("CRT_OWNER", 4, 15);
        CRT_OWNER = r8;
        ChannelRoleType r10 = new ChannelRoleType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r10;
        $VALUES = new ChannelRoleType[]{r0, r1, r3, r5, r8, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChannelRoleType.class);
    }

    private ChannelRoleType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChannelRoleType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 5) goto L18;
        if (r1 == 10) goto L16;
        if (r1 == 15) goto L14;
        return UNRECOGNIZED;
    L14:
        return CRT_OWNER;
    L16:
        return CRT_MASTER;
    L18:
        return CRT_MEMBER;
    L20:
        return CRT_GUEST;
    L22:
        return CHANNEL_ROLE_TYPE_NONE;
    }

    public static ChannelRoleType valueOf(String r1) {
        return (ChannelRoleType) Enum.valueOf(ChannelRoleType.class, r1);
    }

    public static ChannelRoleType[] values() {
        return (ChannelRoleType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
