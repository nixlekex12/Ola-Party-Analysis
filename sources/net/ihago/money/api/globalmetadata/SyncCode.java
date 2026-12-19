package net.ihago.money.api.globalmetadata;

import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SyncCode extends Enum<SyncCode> implements WireEnum {
    private static final /* synthetic */ SyncCode[] $VALUES = null;
    public static final ProtoAdapter<SyncCode> ADAPTER = null;
    public static final SyncCode SyncCodeAlreadyExist = null;
    public static final SyncCode SyncCodeContainSensitiveWord = null;
    public static final SyncCode SyncCodeNone = null;
    public static final SyncCode SyncCodeSystemError = null;
    public static final SyncCode UNRECOGNIZED = null;
    private final int value;

    static {
        SyncCode r0 = new SyncCode("SyncCodeNone", 0, 0);
        SyncCodeNone = r0;
        SyncCode r1 = new SyncCode("SyncCodeSystemError", 1, 100);
        SyncCodeSystemError = r1;
        SyncCode r3 = new SyncCode("SyncCodeAlreadyExist", 2, 101);
        SyncCodeAlreadyExist = r3;
        SyncCode r5 = new SyncCode("SyncCodeContainSensitiveWord", 3, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        SyncCodeContainSensitiveWord = r5;
        SyncCode r7 = new SyncCode("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new SyncCode[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(SyncCode.class);
    }

    private SyncCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SyncCode fromValue(int r0) {
        if (r0 == 0) goto L13;
        switch(r0) {
            case 100: goto L11;
            case 101: goto L9;
            case 102: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return SyncCodeContainSensitiveWord;
    L9:
        return SyncCodeAlreadyExist;
    L11:
        return SyncCodeSystemError;
    L13:
        return SyncCodeNone;
    }

    public static SyncCode valueOf(String r1) {
        return (SyncCode) Enum.valueOf(SyncCode.class, r1);
    }

    public static SyncCode[] values() {
        return (SyncCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
