package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SyncStatus extends Enum<SyncStatus> implements WireEnum {
    private static final /* synthetic */ SyncStatus[] $VALUES = null;
    public static final ProtoAdapter<SyncStatus> ADAPTER = null;
    public static final SyncStatus SyncStatusFail = null;
    public static final SyncStatus SyncStatusReady = null;
    public static final SyncStatus SyncStatusSuccess = null;
    public static final SyncStatus UNRECOGNIZED = null;
    private final int value;

    static {
        SyncStatus r0 = new SyncStatus("SyncStatusReady", 0, 0);
        SyncStatusReady = r0;
        SyncStatus r1 = new SyncStatus("SyncStatusSuccess", 1, 1);
        SyncStatusSuccess = r1;
        SyncStatus r3 = new SyncStatus("SyncStatusFail", 2, 2);
        SyncStatusFail = r3;
        SyncStatus r5 = new SyncStatus("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new SyncStatus[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(SyncStatus.class);
    }

    private SyncStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SyncStatus fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return SyncStatusFail;
    L12:
        return SyncStatusSuccess;
    L14:
        return SyncStatusReady;
    }

    public static SyncStatus valueOf(String r1) {
        return (SyncStatus) Enum.valueOf(SyncStatus.class, r1);
    }

    public static SyncStatus[] values() {
        return (SyncStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
