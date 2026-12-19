package net.ihago.base.tag;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum VerifyStatus extends Enum<VerifyStatus> implements WireEnum {
    private static final /* synthetic */ VerifyStatus[] $VALUES = null;
    public static final ProtoAdapter<VerifyStatus> ADAPTER = null;
    public static final VerifyStatus UNRECOGNIZED = null;
    public static final VerifyStatus VERIFY_STATUS_ILLEGAL = null;
    public static final VerifyStatus VERIFY_STATUS_INFRINGEMENT = null;
    public static final VerifyStatus VERIFY_STATUS_NONE = null;
    public static final VerifyStatus VERIFY_STATUS_PASS = null;
    public static final VerifyStatus VERIFY_STATUS_UNVERIFY = null;
    private final int value;

    static {
        VerifyStatus r0 = new VerifyStatus("VERIFY_STATUS_NONE", 0, 0);
        VERIFY_STATUS_NONE = r0;
        VerifyStatus r1 = new VerifyStatus("VERIFY_STATUS_UNVERIFY", 1, 1);
        VERIFY_STATUS_UNVERIFY = r1;
        VerifyStatus r3 = new VerifyStatus("VERIFY_STATUS_PASS", 2, 2);
        VERIFY_STATUS_PASS = r3;
        VerifyStatus r5 = new VerifyStatus("VERIFY_STATUS_ILLEGAL", 3, 3);
        VERIFY_STATUS_ILLEGAL = r5;
        VerifyStatus r7 = new VerifyStatus("VERIFY_STATUS_INFRINGEMENT", 4, 4);
        VERIFY_STATUS_INFRINGEMENT = r7;
        VerifyStatus r9 = new VerifyStatus("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new VerifyStatus[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(VerifyStatus.class);
    }

    private VerifyStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static VerifyStatus fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return VERIFY_STATUS_INFRINGEMENT;
    L16:
        return VERIFY_STATUS_ILLEGAL;
    L18:
        return VERIFY_STATUS_PASS;
    L20:
        return VERIFY_STATUS_UNVERIFY;
    L22:
        return VERIFY_STATUS_NONE;
    }

    public static VerifyStatus valueOf(String r1) {
        return (VerifyStatus) Enum.valueOf(VerifyStatus.class, r1);
    }

    public static VerifyStatus[] values() {
        return (VerifyStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
