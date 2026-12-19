package ikxd.task;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ETaskTitleId extends Enum<ETaskTitleId> implements WireEnum {
    private static final /* synthetic */ ETaskTitleId[] $VALUES = null;
    public static final ProtoAdapter<ETaskTitleId> ADAPTER = null;
    public static final ETaskTitleId ETitleIdEmoji = null;
    public static final ETaskTitleId ETitleIdEulogist = null;
    public static final ETaskTitleId ETitleIdForesight = null;
    public static final ETaskTitleId ETitleIdNightCat = null;
    public static final ETaskTitleId ETitleIdQuick = null;
    public static final ETaskTitleId ETitleIdSocialButterfly = null;
    public static final ETaskTitleId ETitleIdSounded = null;
    public static final ETaskTitleId ETitleIdTalkative = null;
    public static final ETaskTitleId ETitleIdUnknown = null;
    public static final ETaskTitleId ETitleIdWANKO = null;
    public static final ETaskTitleId UNRECOGNIZED = null;
    private final int value;

    static {
        ETaskTitleId r0 = new ETaskTitleId("ETitleIdUnknown", 0, 0);
        ETitleIdUnknown = r0;
        ETaskTitleId r1 = new ETaskTitleId("ETitleIdQuick", 1, 1);
        ETitleIdQuick = r1;
        ETaskTitleId r3 = new ETaskTitleId("ETitleIdForesight", 2, 2);
        ETitleIdForesight = r3;
        ETaskTitleId r5 = new ETaskTitleId("ETitleIdEulogist", 3, 3);
        ETitleIdEulogist = r5;
        ETaskTitleId r7 = new ETaskTitleId("ETitleIdWANKO", 4, 4);
        ETitleIdWANKO = r7;
        ETaskTitleId r9 = new ETaskTitleId("ETitleIdSocialButterfly", 5, 5);
        ETitleIdSocialButterfly = r9;
        ETaskTitleId r11 = new ETaskTitleId("ETitleIdTalkative", 6, 6);
        ETitleIdTalkative = r11;
        ETaskTitleId r13 = new ETaskTitleId("ETitleIdEmoji", 7, 7);
        ETitleIdEmoji = r13;
        ETaskTitleId r15 = new ETaskTitleId("ETitleIdSounded", 8, 8);
        ETitleIdSounded = r15;
        ETaskTitleId r14 = new ETaskTitleId("ETitleIdNightCat", 9, 9);
        ETitleIdNightCat = r14;
        ETaskTitleId r12 = new ETaskTitleId("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r12;
        $VALUES = new ETaskTitleId[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(ETaskTitleId.class);
    }

    private ETaskTitleId(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ETaskTitleId fromValue(int r0) {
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

    public static ETaskTitleId valueOf(String r1) {
        return (ETaskTitleId) Enum.valueOf(ETaskTitleId.class, r1);
    }

    public static ETaskTitleId[] values() {
        return (ETaskTitleId[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
