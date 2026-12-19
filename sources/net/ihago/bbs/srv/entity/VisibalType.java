package net.ihago.bbs.srv.entity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum VisibalType extends Enum<VisibalType> implements WireEnum {
    private static final /* synthetic */ VisibalType[] $VALUES = null;
    public static final ProtoAdapter<VisibalType> ADAPTER = null;
    public static final VisibalType Fans = null;
    public static final VisibalType Friends = null;
    public static final VisibalType Group = null;
    public static final VisibalType Owner = null;
    public static final VisibalType Public = null;
    public static final VisibalType UNRECOGNIZED = null;
    private final int value;

    static {
        VisibalType r0 = new VisibalType("Public", 0, 0);
        Public = r0;
        VisibalType r1 = new VisibalType("Owner", 1, 1);
        Owner = r1;
        VisibalType r3 = new VisibalType("Fans", 2, 2);
        Fans = r3;
        VisibalType r5 = new VisibalType("Friends", 3, 3);
        Friends = r5;
        VisibalType r7 = new VisibalType("Group", 4, 4);
        Group = r7;
        VisibalType r9 = new VisibalType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new VisibalType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(VisibalType.class);
    }

    private VisibalType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static VisibalType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return Group;
    L16:
        return Friends;
    L18:
        return Fans;
    L20:
        return Owner;
    L22:
        return Public;
    }

    public static VisibalType valueOf(String r1) {
        return (VisibalType) Enum.valueOf(VisibalType.class, r1);
    }

    public static VisibalType[] values() {
        return (VisibalType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
