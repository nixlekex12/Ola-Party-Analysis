package net.ihago.money.api.couples;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CpBcUri extends Enum<CpBcUri> implements WireEnum {
    private static final /* synthetic */ CpBcUri[] $VALUES = null;
    public static final ProtoAdapter<CpBcUri> ADAPTER = null;
    public static final CpBcUri KCpUriEasyGiftApplyCountChange = null;
    public static final CpBcUri KCpUriEasyGiftCpInvite = null;
    public static final CpBcUri KCpUriMicEffectGuide = null;
    public static final CpBcUri UNRECOGNIZED = null;
    public static final CpBcUri kCpUriBeCouple = null;
    public static final CpBcUri kCpUriCpCountChg = null;
    public static final CpBcUri kCpUriCpDivorce = null;
    public static final CpBcUri kCpUriCpInvite = null;
    public static final CpBcUri kCpUriCpNestAddCpNum = null;
    public static final CpBcUri kCpUriCpPrivilegeActive = null;
    public static final CpBcUri kCpUriCpPrivilegeGuide = null;
    public static final CpBcUri kCpUriCpPrivilegeMarkDisappear = null;
    public static final CpBcUri kCpUriCpPrivilegeMarkShow = null;
    public static final CpBcUri kCpUriLevelChange = null;
    public static final CpBcUri kCpUriNone = null;
    public static final CpBcUri kCpUriTrigger = null;
    private final int value;

    static {
        CpBcUri r0 = new CpBcUri("kCpUriNone", 0, 0);
        kCpUriNone = r0;
        CpBcUri r1 = new CpBcUri("kCpUriBeCouple", 1, 1);
        kCpUriBeCouple = r1;
        CpBcUri r3 = new CpBcUri("kCpUriTrigger", 2, 2);
        kCpUriTrigger = r3;
        CpBcUri r5 = new CpBcUri("kCpUriLevelChange", 3, 3);
        kCpUriLevelChange = r5;
        CpBcUri r7 = new CpBcUri("kCpUriCpInvite", 4, 4);
        kCpUriCpInvite = r7;
        CpBcUri r9 = new CpBcUri("kCpUriCpPrivilegeGuide", 5, 5);
        kCpUriCpPrivilegeGuide = r9;
        CpBcUri r11 = new CpBcUri("kCpUriCpPrivilegeActive", 6, 6);
        kCpUriCpPrivilegeActive = r11;
        CpBcUri r13 = new CpBcUri("kCpUriCpPrivilegeMarkShow", 7, 7);
        kCpUriCpPrivilegeMarkShow = r13;
        CpBcUri r15 = new CpBcUri("kCpUriCpPrivilegeMarkDisappear", 8, 8);
        kCpUriCpPrivilegeMarkDisappear = r15;
        CpBcUri r14 = new CpBcUri("kCpUriCpNestAddCpNum", 9, 9);
        kCpUriCpNestAddCpNum = r14;
        CpBcUri r12 = new CpBcUri("kCpUriCpCountChg", 10, 10);
        kCpUriCpCountChg = r12;
        CpBcUri r10 = new CpBcUri("kCpUriCpDivorce", 11, 11);
        kCpUriCpDivorce = r10;
        CpBcUri r8 = new CpBcUri("KCpUriMicEffectGuide", 12, 12);
        KCpUriMicEffectGuide = r8;
        CpBcUri r6 = new CpBcUri("KCpUriEasyGiftCpInvite", 13, 21);
        KCpUriEasyGiftCpInvite = r6;
        CpBcUri r4 = new CpBcUri("KCpUriEasyGiftApplyCountChange", 14, 22);
        KCpUriEasyGiftApplyCountChange = r4;
        CpBcUri r16 = new CpBcUri("UNRECOGNIZED", 15, -1);
        UNRECOGNIZED = r16;
        $VALUES = new CpBcUri[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r16};
        ADAPTER = ProtoAdapter.newEnumAdapter(CpBcUri.class);
    }

    private CpBcUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CpBcUri fromValue(int r1) {
        if (r1 == 21) goto L38;
        if (r1 == 22) goto L36;
        switch(r1) {
            case 0: goto L34;
            case 1: goto L32;
            case 2: goto L30;
            case 3: goto L28;
            case 4: goto L26;
            case 5: goto L24;
            case 6: goto L22;
            case 7: goto L20;
            case 8: goto L18;
            case 9: goto L16;
            case 10: goto L14;
            case 11: goto L12;
            case 12: goto L10;
            default: goto L8;
        };
    L8:
        return UNRECOGNIZED;
    L10:
        return KCpUriMicEffectGuide;
    L12:
        return kCpUriCpDivorce;
    L14:
        return kCpUriCpCountChg;
    L16:
        return kCpUriCpNestAddCpNum;
    L18:
        return kCpUriCpPrivilegeMarkDisappear;
    L20:
        return kCpUriCpPrivilegeMarkShow;
    L22:
        return kCpUriCpPrivilegeActive;
    L24:
        return kCpUriCpPrivilegeGuide;
    L26:
        return kCpUriCpInvite;
    L28:
        return kCpUriLevelChange;
    L30:
        return kCpUriTrigger;
    L32:
        return kCpUriBeCouple;
    L34:
        return kCpUriNone;
    L36:
        return KCpUriEasyGiftApplyCountChange;
    L38:
        return KCpUriEasyGiftCpInvite;
    }

    public static CpBcUri valueOf(String r1) {
        return (CpBcUri) Enum.valueOf(CpBcUri.class, r1);
    }

    public static CpBcUri[] values() {
        return (CpBcUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
