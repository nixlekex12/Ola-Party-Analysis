package net.ihago.ymicro.srv.uaasadmin;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AccountStatus extends Enum<AccountStatus> implements WireEnum {
    private static final /* synthetic */ AccountStatus[] $VALUES = null;
    public static final ProtoAdapter<AccountStatus> ADAPTER = null;
    public static final AccountStatus UNRECOGNIZED = null;
    public static final AccountStatus kAlreadyBoundMobile = null;
    public static final AccountStatus kAlreadyBoundThirdparty = null;
    public static final AccountStatus kAlreadyExistsClaim = null;
    public static final AccountStatus kNotFound = null;
    public static final AccountStatus kOk = null;
    public static final AccountStatus kReachClaimLimit = null;
    private final int value;

    static {
        AccountStatus r0 = new AccountStatus("kOk", 0, 0);
        kOk = r0;
        AccountStatus r1 = new AccountStatus("kAlreadyBoundMobile", 1, 1);
        kAlreadyBoundMobile = r1;
        AccountStatus r3 = new AccountStatus("kAlreadyBoundThirdparty", 2, 2);
        kAlreadyBoundThirdparty = r3;
        AccountStatus r5 = new AccountStatus("kNotFound", 3, 3);
        kNotFound = r5;
        AccountStatus r7 = new AccountStatus("kAlreadyExistsClaim", 4, 4);
        kAlreadyExistsClaim = r7;
        AccountStatus r9 = new AccountStatus("kReachClaimLimit", 5, 5);
        kReachClaimLimit = r9;
        AccountStatus r11 = new AccountStatus("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new AccountStatus[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(AccountStatus.class);
    }

    private AccountStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AccountStatus fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return kReachClaimLimit;
    L18:
        return kAlreadyExistsClaim;
    L20:
        return kNotFound;
    L22:
        return kAlreadyBoundThirdparty;
    L24:
        return kAlreadyBoundMobile;
    L26:
        return kOk;
    }

    public static AccountStatus valueOf(String r1) {
        return (AccountStatus) Enum.valueOf(AccountStatus.class, r1);
    }

    public static AccountStatus[] values() {
        return (AccountStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
