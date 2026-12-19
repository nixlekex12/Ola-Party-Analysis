package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum FollowTabType extends Enum<FollowTabType> implements WireEnum {
    private static final /* synthetic */ FollowTabType[] $VALUES = null;
    public static final ProtoAdapter<FollowTabType> ADAPTER = null;
    public static final FollowTabType ChannelActType = null;
    public static final FollowTabType CreateChannelType = null;
    public static final FollowTabType FollowCardType = null;
    public static final FollowTabType FollowTabTypeNone = null;
    public static final FollowTabType JoinChannelType = null;
    public static final FollowTabType UNRECOGNIZED = null;
    private final int value;

    static {
        FollowTabType r0 = new FollowTabType("FollowTabTypeNone", 0, 0);
        FollowTabTypeNone = r0;
        FollowTabType r1 = new FollowTabType("ChannelActType", 1, 1);
        ChannelActType = r1;
        FollowTabType r3 = new FollowTabType("FollowCardType", 2, 2);
        FollowCardType = r3;
        FollowTabType r5 = new FollowTabType("CreateChannelType", 3, 3);
        CreateChannelType = r5;
        FollowTabType r7 = new FollowTabType("JoinChannelType", 4, 4);
        JoinChannelType = r7;
        FollowTabType r9 = new FollowTabType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new FollowTabType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(FollowTabType.class);
    }

    private FollowTabType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FollowTabType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return JoinChannelType;
    L16:
        return CreateChannelType;
    L18:
        return FollowCardType;
    L20:
        return ChannelActType;
    L22:
        return FollowTabTypeNone;
    }

    public static FollowTabType valueOf(String r1) {
        return (FollowTabType) Enum.valueOf(FollowTabType.class, r1);
    }

    public static FollowTabType[] values() {
        return (FollowTabType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
