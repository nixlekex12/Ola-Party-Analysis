package net.ihago.social.api.discoverpeople;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MasterType extends Enum<MasterType> implements WireEnum {
    private static final /* synthetic */ MasterType[] $VALUES = null;
    public static final ProtoAdapter<MasterType> ADAPTER = null;
    public static final MasterType Master = null;
    public static final MasterType MasterNotUsed = null;
    public static final MasterType SuperMaster = null;
    public static final MasterType UNRECOGNIZED = null;
    private final int value;

    static {
        MasterType r0 = new MasterType("MasterNotUsed", 0, 0);
        MasterNotUsed = r0;
        MasterType r1 = new MasterType("Master", 1, 1);
        Master = r1;
        MasterType r3 = new MasterType("SuperMaster", 2, 2);
        SuperMaster = r3;
        MasterType r5 = new MasterType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new MasterType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(MasterType.class);
    }

    private MasterType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MasterType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return SuperMaster;
    L12:
        return Master;
    L14:
        return MasterNotUsed;
    }

    public static MasterType valueOf(String r1) {
        return (MasterType) Enum.valueOf(MasterType.class, r1);
    }

    public static MasterType[] values() {
        return (MasterType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
