package net.ihago.im.srv.limited;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GroupType extends Enum<GroupType> implements WireEnum {
    private static final /* synthetic */ GroupType[] $VALUES = null;
    public static final ProtoAdapter<GroupType> ADAPTER = null;
    public static final GroupType GROUP_TYPE_GAME = null;
    public static final GroupType GROUP_TYPE_NONE = null;
    public static final GroupType UNRECOGNIZED = null;
    private final int value;

    static {
        GroupType r0 = new GroupType("GROUP_TYPE_NONE", 0, 0);
        GROUP_TYPE_NONE = r0;
        GroupType r1 = new GroupType("GROUP_TYPE_GAME", 1, 1);
        GROUP_TYPE_GAME = r1;
        GroupType r3 = new GroupType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new GroupType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(GroupType.class);
    }

    private GroupType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GroupType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return GROUP_TYPE_GAME;
    L10:
        return GROUP_TYPE_NONE;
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
