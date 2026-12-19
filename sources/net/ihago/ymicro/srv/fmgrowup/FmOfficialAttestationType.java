package net.ihago.ymicro.srv.fmgrowup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FmOfficialAttestationType extends Enum<FmOfficialAttestationType> implements WireEnum {
    private static final /* synthetic */ FmOfficialAttestationType[] $VALUES = null;
    public static final ProtoAdapter<FmOfficialAttestationType> ADAPTER = null;
    public static final FmOfficialAttestationType OFFICIAL_ATTESTATION_ACTIVE = null;
    public static final FmOfficialAttestationType OFFICIAL_NONE = null;
    public static final FmOfficialAttestationType UNRECOGNIZED = null;
    private final int value;

    static {
        FmOfficialAttestationType r0 = new FmOfficialAttestationType("OFFICIAL_NONE", 0, 0);
        OFFICIAL_NONE = r0;
        FmOfficialAttestationType r1 = new FmOfficialAttestationType("OFFICIAL_ATTESTATION_ACTIVE", 1, 1);
        OFFICIAL_ATTESTATION_ACTIVE = r1;
        FmOfficialAttestationType r3 = new FmOfficialAttestationType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new FmOfficialAttestationType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(FmOfficialAttestationType.class);
    }

    private FmOfficialAttestationType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FmOfficialAttestationType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return OFFICIAL_ATTESTATION_ACTIVE;
    L10:
        return OFFICIAL_NONE;
    }

    public static FmOfficialAttestationType valueOf(String r1) {
        return (FmOfficialAttestationType) Enum.valueOf(FmOfficialAttestationType.class, r1);
    }

    public static FmOfficialAttestationType[] values() {
        return (FmOfficialAttestationType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
