package ikxd.uinfo;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EUinfoTitleId extends Enum<EUinfoTitleId> implements WireEnum {
    private static final /* synthetic */ EUinfoTitleId[] $VALUES = null;
    public static final ProtoAdapter<EUinfoTitleId> ADAPTER = null;
    public static final EUinfoTitleId ETitleIdEmoji = null;
    public static final EUinfoTitleId ETitleIdEulogist = null;
    public static final EUinfoTitleId ETitleIdForesight = null;
    public static final EUinfoTitleId ETitleIdNightCat = null;
    public static final EUinfoTitleId ETitleIdQuick = null;
    public static final EUinfoTitleId ETitleIdSocialButterfly = null;
    public static final EUinfoTitleId ETitleIdSounded = null;
    public static final EUinfoTitleId ETitleIdTalkative = null;
    public static final EUinfoTitleId ETitleIdUnknown = null;
    public static final EUinfoTitleId ETitleIdWANKO = null;
    public static final EUinfoTitleId UNRECOGNIZED = null;
    private final int value;

    static {
        EUinfoTitleId r0 = new EUinfoTitleId("ETitleIdUnknown", 0, 0);
        ETitleIdUnknown = r0;
        EUinfoTitleId r1 = new EUinfoTitleId("ETitleIdQuick", 1, 1);
        ETitleIdQuick = r1;
        EUinfoTitleId r3 = new EUinfoTitleId("ETitleIdForesight", 2, 2);
        ETitleIdForesight = r3;
        EUinfoTitleId r5 = new EUinfoTitleId("ETitleIdEulogist", 3, 3);
        ETitleIdEulogist = r5;
        EUinfoTitleId r7 = new EUinfoTitleId("ETitleIdWANKO", 4, 4);
        ETitleIdWANKO = r7;
        EUinfoTitleId r9 = new EUinfoTitleId("ETitleIdSocialButterfly", 5, 5);
        ETitleIdSocialButterfly = r9;
        EUinfoTitleId r11 = new EUinfoTitleId("ETitleIdTalkative", 6, 6);
        ETitleIdTalkative = r11;
        EUinfoTitleId r13 = new EUinfoTitleId("ETitleIdEmoji", 7, 7);
        ETitleIdEmoji = r13;
        EUinfoTitleId r15 = new EUinfoTitleId("ETitleIdSounded", 8, 8);
        ETitleIdSounded = r15;
        EUinfoTitleId r14 = new EUinfoTitleId("ETitleIdNightCat", 9, 9);
        ETitleIdNightCat = r14;
        EUinfoTitleId r12 = new EUinfoTitleId("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r12;
        $VALUES = new EUinfoTitleId[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(EUinfoTitleId.class);
    }

    private EUinfoTitleId(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EUinfoTitleId fromValue(int r0) {
        switch(r0) {
            case 0: goto L24;
            case 1: goto L22;
            case 2: goto L20;
            case 3: goto L18;
            case 4: goto L16;
            case 5: goto L14;
            case 6: goto L12;
            case 7: goto L10;
            case 8: goto L8;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return ETitleIdNightCat;
    L8:
        return ETitleIdSounded;
    L10:
        return ETitleIdEmoji;
    L12:
        return ETitleIdTalkative;
    L14:
        return ETitleIdSocialButterfly;
    L16:
        return ETitleIdWANKO;
    L18:
        return ETitleIdEulogist;
    L20:
        return ETitleIdForesight;
    L22:
        return ETitleIdQuick;
    L24:
        return ETitleIdUnknown;
    }

    public static EUinfoTitleId valueOf(String r1) {
        return (EUinfoTitleId) Enum.valueOf(EUinfoTitleId.class, r1);
    }

    public static EUinfoTitleId[] values() {
        return (EUinfoTitleId[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
