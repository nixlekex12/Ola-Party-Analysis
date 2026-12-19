package net.ihago.ymicro.srv.uaasadmin;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ClaimStatus extends Enum<ClaimStatus> implements WireEnum {
    private static final /* synthetic */ ClaimStatus[] $VALUES = null;
    public static final ProtoAdapter<ClaimStatus> ADAPTER = null;
    public static final ClaimStatus UNRECOGNIZED = null;
    public static final ClaimStatus kCSDefault = null;
    public static final ClaimStatus kCSDeny = null;
    public static final ClaimStatus kCSFailed = null;
    public static final ClaimStatus kCSMobileAlreadyUsed = null;
    public static final ClaimStatus kCSOk = null;
    public static final ClaimStatus kCSPass = null;
    public static final ClaimStatus kCSPending = null;
    public static final ClaimStatus kCSReopen = null;
    private final int value;

    static {
        ClaimStatus r0 = new ClaimStatus("kCSDefault", 0, 0);
        kCSDefault = r0;
        ClaimStatus r1 = new ClaimStatus("kCSPending", 1, 1);
        kCSPending = r1;
        ClaimStatus r3 = new ClaimStatus("kCSDeny", 2, 2);
        kCSDeny = r3;
        ClaimStatus r5 = new ClaimStatus("kCSPass", 3, 3);
        kCSPass = r5;
        ClaimStatus r7 = new ClaimStatus("kCSOk", 4, 4);
        kCSOk = r7;
        ClaimStatus r9 = new ClaimStatus("kCSReopen", 5, 5);
        kCSReopen = r9;
        ClaimStatus r11 = new ClaimStatus("kCSMobileAlreadyUsed", 6, 6);
        kCSMobileAlreadyUsed = r11;
        ClaimStatus r13 = new ClaimStatus("kCSFailed", 7, -1);
        kCSFailed = r13;
        ClaimStatus r15 = new ClaimStatus("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r15;
        $VALUES = new ClaimStatus[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(ClaimStatus.class);
    }

    private ClaimStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ClaimStatus fromValue(int r0) {
        switch(r0) {
            case -1: goto L20;
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kCSMobileAlreadyUsed;
    L8:
        return kCSReopen;
    L10:
        return kCSOk;
    L12:
        return kCSPass;
    L14:
        return kCSDeny;
    L16:
        return kCSPending;
    L18:
        return kCSDefault;
    L20:
        return kCSFailed;
    }

    public static ClaimStatus valueOf(String r1) {
        return (ClaimStatus) Enum.valueOf(ClaimStatus.class, r1);
    }

    public static ClaimStatus[] values() {
        return (ClaimStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
