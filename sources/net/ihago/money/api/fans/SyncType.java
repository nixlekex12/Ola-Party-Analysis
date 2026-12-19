package net.ihago.money.api.fans;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SyncType extends Enum<SyncType> implements WireEnum {
    private static final /* synthetic */ SyncType[] $VALUES = null;
    public static final ProtoAdapter<SyncType> ADAPTER = null;
    public static final SyncType SYNC_TYPE_GROUP_NAME = null;
    public static final SyncType SYNC_TYPE_GROUP_TYPE = null;
    public static final SyncType SYNC_TYPE_NEW_GROUP = null;
    public static final SyncType SYNC_TYPE_WEARING = null;
    public static final SyncType UNRECOGNIZED = null;
    private final int value;

    static {
        SyncType r0 = new SyncType("SYNC_TYPE_NEW_GROUP", 0, 0);
        SYNC_TYPE_NEW_GROUP = r0;
        SyncType r1 = new SyncType("SYNC_TYPE_GROUP_NAME", 1, 1);
        SYNC_TYPE_GROUP_NAME = r1;
        SyncType r3 = new SyncType("SYNC_TYPE_GROUP_TYPE", 2, 2);
        SYNC_TYPE_GROUP_TYPE = r3;
        SyncType r5 = new SyncType("SYNC_TYPE_WEARING", 3, 3);
        SYNC_TYPE_WEARING = r5;
        SyncType r7 = new SyncType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new SyncType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(SyncType.class);
    }

    private SyncType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SyncType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return SYNC_TYPE_WEARING;
    L14:
        return SYNC_TYPE_GROUP_TYPE;
    L16:
        return SYNC_TYPE_GROUP_NAME;
    L18:
        return SYNC_TYPE_NEW_GROUP;
    }

    public static SyncType valueOf(String r1) {
        return (SyncType) Enum.valueOf(SyncType.class, r1);
    }

    public static SyncType[] values() {
        return (SyncType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
