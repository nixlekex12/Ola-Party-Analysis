package net.ihago.ymicro.srv.fmgrowup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum OfficialAttestation extends Enum<OfficialAttestation> implements WireEnum {
    private static final /* synthetic */ OfficialAttestation[] $VALUES = null;
    public static final ProtoAdapter<OfficialAttestation> ADAPTER = null;
    public static final OfficialAttestation ATTESTATION_CANCEL = null;
    public static final OfficialAttestation ATTESTATION_NONE = null;
    public static final OfficialAttestation ATTESTATION_PASS = null;
    public static final OfficialAttestation UNRECOGNIZED = null;
    private final int value;

    static {
        OfficialAttestation r0 = new OfficialAttestation("ATTESTATION_NONE", 0, 0);
        ATTESTATION_NONE = r0;
        OfficialAttestation r1 = new OfficialAttestation("ATTESTATION_PASS", 1, 1);
        ATTESTATION_PASS = r1;
        OfficialAttestation r3 = new OfficialAttestation("ATTESTATION_CANCEL", 2, 2);
        ATTESTATION_CANCEL = r3;
        OfficialAttestation r5 = new OfficialAttestation("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new OfficialAttestation[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(OfficialAttestation.class);
    }

    private OfficialAttestation(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static OfficialAttestation fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ATTESTATION_CANCEL;
    L12:
        return ATTESTATION_PASS;
    L14:
        return ATTESTATION_NONE;
    }

    public static OfficialAttestation valueOf(String r1) {
        return (OfficialAttestation) Enum.valueOf(OfficialAttestation.class, r1);
    }

    public static OfficialAttestation[] values() {
        return (OfficialAttestation[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
