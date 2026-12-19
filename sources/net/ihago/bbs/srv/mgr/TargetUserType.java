package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum TargetUserType extends Enum<TargetUserType> implements WireEnum {
    private static final /* synthetic */ TargetUserType[] $VALUES = null;
    public static final ProtoAdapter<TargetUserType> ADAPTER = null;
    public static final TargetUserType TARGET_USER_TYPE_ALL = null;
    public static final TargetUserType TARGET_USER_TYPE_NEW = null;
    public static final TargetUserType TARGET_USER_TYPE_NONE = null;
    public static final TargetUserType TARGET_USER_TYPE_OLD = null;
    public static final TargetUserType UNRECOGNIZED = null;
    private final int value;

    static {
        TargetUserType r0 = new TargetUserType("TARGET_USER_TYPE_NONE", 0, 0);
        TARGET_USER_TYPE_NONE = r0;
        TargetUserType r1 = new TargetUserType("TARGET_USER_TYPE_NEW", 1, 1);
        TARGET_USER_TYPE_NEW = r1;
        TargetUserType r3 = new TargetUserType("TARGET_USER_TYPE_OLD", 2, 2);
        TARGET_USER_TYPE_OLD = r3;
        TargetUserType r5 = new TargetUserType("TARGET_USER_TYPE_ALL", 3, 3);
        TARGET_USER_TYPE_ALL = r5;
        TargetUserType r7 = new TargetUserType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new TargetUserType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(TargetUserType.class);
    }

    private TargetUserType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TargetUserType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return TARGET_USER_TYPE_ALL;
    L14:
        return TARGET_USER_TYPE_OLD;
    L16:
        return TARGET_USER_TYPE_NEW;
    L18:
        return TARGET_USER_TYPE_NONE;
    }

    public static TargetUserType valueOf(String r1) {
        return (TargetUserType) Enum.valueOf(TargetUserType.class, r1);
    }

    public static TargetUserType[] values() {
        return (TargetUserType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
