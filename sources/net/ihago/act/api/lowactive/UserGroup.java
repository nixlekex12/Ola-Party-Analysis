package net.ihago.act.api.lowactive;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum UserGroup extends Enum<UserGroup> implements WireEnum {
    private static final /* synthetic */ UserGroup[] $VALUES = null;
    public static final ProtoAdapter<UserGroup> ADAPTER = null;
    public static final UserGroup UG_R0 = null;
    public static final UserGroup UG_R1 = null;
    public static final UserGroup UG_R2 = null;
    public static final UserGroup UG_UnKown = null;
    public static final UserGroup UNRECOGNIZED = null;
    private final int value;

    static {
        UserGroup r0 = new UserGroup("UG_R0", 0, 0);
        UG_R0 = r0;
        UserGroup r1 = new UserGroup("UG_R1", 1, 1);
        UG_R1 = r1;
        UserGroup r3 = new UserGroup("UG_R2", 2, 2);
        UG_R2 = r3;
        UserGroup r5 = new UserGroup("UG_UnKown", 3, 999);
        UG_UnKown = r5;
        UserGroup r7 = new UserGroup("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new UserGroup[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(UserGroup.class);
    }

    private UserGroup(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static UserGroup fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 999) goto L12;
        return UNRECOGNIZED;
    L12:
        return UG_UnKown;
    L14:
        return UG_R2;
    L16:
        return UG_R1;
    L18:
        return UG_R0;
    }

    public static UserGroup valueOf(String r1) {
        return (UserGroup) Enum.valueOf(UserGroup.class, r1);
    }

    public static UserGroup[] values() {
        return (UserGroup[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
