package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum AccountSource extends Enum<AccountSource> implements WireEnum {
    private static final /* synthetic */ AccountSource[] $VALUES = null;
    public static final AccountSource ACCOUNT_SOURCE_APPLE = null;
    public static final AccountSource ACCOUNT_SOURCE_FACEBOOK = null;
    public static final AccountSource ACCOUNT_SOURCE_GOOGLE = null;
    public static final AccountSource ACCOUNT_SOURCE_IMO = null;
    public static final AccountSource ACCOUNT_SOURCE_KIT = null;
    public static final AccountSource ACCOUNT_SOURCE_LINE = null;
    public static final AccountSource ACCOUNT_SOURCE_MANGATOON = null;
    public static final AccountSource ACCOUNT_SOURCE_MT = null;
    public static final AccountSource ACCOUNT_SOURCE_NOIZZ = null;
    public static final AccountSource ACCOUNT_SOURCE_NONE = null;
    public static final AccountSource ACCOUNT_SOURCE_PHONE = null;
    public static final AccountSource ACCOUNT_SOURCE_VK = null;
    public static final AccountSource ACCOUNT_SOURCE_ZALO = null;
    public static final ProtoAdapter<AccountSource> ADAPTER = null;
    public static final AccountSource UNRECOGNIZED = null;
    private final int value;

    static {
        AccountSource r0 = new AccountSource("ACCOUNT_SOURCE_NONE", 0, 0);
        ACCOUNT_SOURCE_NONE = r0;
        AccountSource r1 = new AccountSource("ACCOUNT_SOURCE_FACEBOOK", 1, 5);
        ACCOUNT_SOURCE_FACEBOOK = r1;
        AccountSource r3 = new AccountSource("ACCOUNT_SOURCE_GOOGLE", 2, 6);
        ACCOUNT_SOURCE_GOOGLE = r3;
        AccountSource r6 = new AccountSource("ACCOUNT_SOURCE_LINE", 3, 7);
        ACCOUNT_SOURCE_LINE = r6;
        AccountSource r9 = new AccountSource("ACCOUNT_SOURCE_VK", 4, 8);
        ACCOUNT_SOURCE_VK = r9;
        AccountSource r12 = new AccountSource("ACCOUNT_SOURCE_ZALO", 5, 9);
        ACCOUNT_SOURCE_ZALO = r12;
        AccountSource r15 = new AccountSource("ACCOUNT_SOURCE_KIT", 6, 10);
        ACCOUNT_SOURCE_KIT = r15;
        AccountSource r5 = new AccountSource("ACCOUNT_SOURCE_APPLE", 7, 11);
        ACCOUNT_SOURCE_APPLE = r5;
        AccountSource r8 = new AccountSource("ACCOUNT_SOURCE_IMO", 8, 12);
        ACCOUNT_SOURCE_IMO = r8;
        AccountSource r11 = new AccountSource("ACCOUNT_SOURCE_NOIZZ", 9, 13);
        ACCOUNT_SOURCE_NOIZZ = r11;
        AccountSource r14 = new AccountSource("ACCOUNT_SOURCE_PHONE", 10, 21);
        ACCOUNT_SOURCE_PHONE = r14;
        AccountSource r2 = new AccountSource("ACCOUNT_SOURCE_MANGATOON", 11, 22);
        ACCOUNT_SOURCE_MANGATOON = r2;
        AccountSource r10 = new AccountSource("ACCOUNT_SOURCE_MT", 12, 32);
        ACCOUNT_SOURCE_MT = r10;
        AccountSource r7 = new AccountSource("UNRECOGNIZED", 13, -1);
        UNRECOGNIZED = r7;
        $VALUES = new AccountSource[]{r0, r1, r3, r6, r9, r12, r15, r5, r8, r11, r14, r2, r10, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(AccountSource.class);
    }

    private AccountSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AccountSource fromValue(int r1) {
        if (r1 == 0) goto L37;
        if (r1 == 32) goto L35;
        if (r1 == 21) goto L33;
        if (r1 == 22) goto L31;
        switch(r1) {
            case 5: goto L29;
            case 6: goto L27;
            case 7: goto L25;
            case 8: goto L23;
            case 9: goto L21;
            case 10: goto L19;
            case 11: goto L17;
            case 12: goto L15;
            case 13: goto L13;
            default: goto L11;
        };
    L11:
        return UNRECOGNIZED;
    L13:
        return ACCOUNT_SOURCE_NOIZZ;
    L15:
        return ACCOUNT_SOURCE_IMO;
    L17:
        return ACCOUNT_SOURCE_APPLE;
    L19:
        return ACCOUNT_SOURCE_KIT;
    L21:
        return ACCOUNT_SOURCE_ZALO;
    L23:
        return ACCOUNT_SOURCE_VK;
    L25:
        return ACCOUNT_SOURCE_LINE;
    L27:
        return ACCOUNT_SOURCE_GOOGLE;
    L29:
        return ACCOUNT_SOURCE_FACEBOOK;
    L31:
        return ACCOUNT_SOURCE_MANGATOON;
    L33:
        return ACCOUNT_SOURCE_PHONE;
    L35:
        return ACCOUNT_SOURCE_MT;
    L37:
        return ACCOUNT_SOURCE_NONE;
    }

    public static AccountSource valueOf(String r1) {
        return (AccountSource) Enum.valueOf(AccountSource.class, r1);
    }

    public static AccountSource[] values() {
        return (AccountSource[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
