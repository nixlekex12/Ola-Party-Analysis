package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum VisibleUserType extends Enum<VisibleUserType> implements WireEnum {
    private static final /* synthetic */ VisibleUserType[] $VALUES = null;
    public static final ProtoAdapter<VisibleUserType> ADAPTER = null;
    public static final VisibleUserType UNRECOGNIZED = null;
    public static final VisibleUserType VISIBLE_USER_TYPE_ALL = null;
    public static final VisibleUserType VISIBLE_USER_TYPE_GOOD_USER = null;
    public static final VisibleUserType VISIBLE_USER_TYPE_NEW_USER = null;
    public static final VisibleUserType VISIBLE_USER_TYPE_OLD_USER = null;
    public static final VisibleUserType VISIBLE_USER_TYPE_WHITELIST_USER = null;
    private final int value;

    static {
        VisibleUserType r0 = new VisibleUserType("VISIBLE_USER_TYPE_ALL", 0, 0);
        VISIBLE_USER_TYPE_ALL = r0;
        VisibleUserType r1 = new VisibleUserType("VISIBLE_USER_TYPE_NEW_USER", 1, 1);
        VISIBLE_USER_TYPE_NEW_USER = r1;
        VisibleUserType r3 = new VisibleUserType("VISIBLE_USER_TYPE_OLD_USER", 2, 2);
        VISIBLE_USER_TYPE_OLD_USER = r3;
        VisibleUserType r5 = new VisibleUserType("VISIBLE_USER_TYPE_GOOD_USER", 3, 3);
        VISIBLE_USER_TYPE_GOOD_USER = r5;
        VisibleUserType r7 = new VisibleUserType("VISIBLE_USER_TYPE_WHITELIST_USER", 4, 4);
        VISIBLE_USER_TYPE_WHITELIST_USER = r7;
        VisibleUserType r9 = new VisibleUserType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new VisibleUserType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(VisibleUserType.class);
    }

    private VisibleUserType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static VisibleUserType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return VISIBLE_USER_TYPE_WHITELIST_USER;
    L16:
        return VISIBLE_USER_TYPE_GOOD_USER;
    L18:
        return VISIBLE_USER_TYPE_OLD_USER;
    L20:
        return VISIBLE_USER_TYPE_NEW_USER;
    L22:
        return VISIBLE_USER_TYPE_ALL;
    }

    public static VisibleUserType valueOf(String r1) {
        return (VisibleUserType) Enum.valueOf(VisibleUserType.class, r1);
    }

    public static VisibleUserType[] values() {
        return (VisibleUserType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
