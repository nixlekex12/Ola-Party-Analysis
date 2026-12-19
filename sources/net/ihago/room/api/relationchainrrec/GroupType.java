package net.ihago.room.api.relationchainrrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GroupType extends Enum<GroupType> implements WireEnum {
    private static final /* synthetic */ GroupType[] $VALUES = null;
    public static final ProtoAdapter<GroupType> ADAPTER = null;
    public static final GroupType EGT_GAME = null;
    public static final GroupType EGT_GANG_UP = null;
    public static final GroupType EGT_MAKE_FRIENDS = null;
    public static final GroupType EGT_NONE = null;
    public static final GroupType UNRECOGNIZED = null;
    private final int value;

    static {
        GroupType r0 = new GroupType("EGT_NONE", 0, 0);
        EGT_NONE = r0;
        GroupType r1 = new GroupType("EGT_MAKE_FRIENDS", 1, 1);
        EGT_MAKE_FRIENDS = r1;
        GroupType r3 = new GroupType("EGT_GAME", 2, 2);
        EGT_GAME = r3;
        GroupType r5 = new GroupType("EGT_GANG_UP", 3, 3);
        EGT_GANG_UP = r5;
        GroupType r7 = new GroupType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new GroupType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(GroupType.class);
    }

    private GroupType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GroupType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return EGT_GANG_UP;
    L14:
        return EGT_GAME;
    L16:
        return EGT_MAKE_FRIENDS;
    L18:
        return EGT_NONE;
    }

    public static GroupType valueOf(String r1) {
        return (GroupType) Enum.valueOf(GroupType.class, r1);
    }

    public static GroupType[] values() {
        return (GroupType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
