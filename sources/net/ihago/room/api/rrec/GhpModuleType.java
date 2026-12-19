package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GhpModuleType extends Enum<GhpModuleType> implements WireEnum {
    private static final /* synthetic */ GhpModuleType[] $VALUES = null;
    public static final ProtoAdapter<GhpModuleType> ADAPTER = null;
    public static final GhpModuleType GHP_MODULE_TYPE_Live = null;
    public static final GhpModuleType GHP_MODULE_TYPE_NONE = null;
    public static final GhpModuleType GHP_MODULE_TYPE_RECOM = null;
    public static final GhpModuleType UNRECOGNIZED = null;
    private final int value;

    static {
        GhpModuleType r0 = new GhpModuleType("GHP_MODULE_TYPE_NONE", 0, 0);
        GHP_MODULE_TYPE_NONE = r0;
        GhpModuleType r1 = new GhpModuleType("GHP_MODULE_TYPE_RECOM", 1, 1);
        GHP_MODULE_TYPE_RECOM = r1;
        GhpModuleType r3 = new GhpModuleType("GHP_MODULE_TYPE_Live", 2, 2);
        GHP_MODULE_TYPE_Live = r3;
        GhpModuleType r5 = new GhpModuleType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GhpModuleType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GhpModuleType.class);
    }

    private GhpModuleType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GhpModuleType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return GHP_MODULE_TYPE_Live;
    L12:
        return GHP_MODULE_TYPE_RECOM;
    L14:
        return GHP_MODULE_TYPE_NONE;
    }

    public static GhpModuleType valueOf(String r1) {
        return (GhpModuleType) Enum.valueOf(GhpModuleType.class, r1);
    }

    public static GhpModuleType[] values() {
        return (GhpModuleType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
