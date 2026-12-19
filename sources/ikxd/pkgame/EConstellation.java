package ikxd.pkgame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EConstellation extends Enum<EConstellation> implements WireEnum {
    private static final /* synthetic */ EConstellation[] $VALUES = null;
    public static final ProtoAdapter<EConstellation> ADAPTER = null;
    public static final EConstellation UNRECOGNIZED = null;
    public static final EConstellation kAquarius = null;
    public static final EConstellation kAries = null;
    public static final EConstellation kCancer = null;
    public static final EConstellation kCapricornus = null;
    public static final EConstellation kGemini = null;
    public static final EConstellation kLeo = null;
    public static final EConstellation kLibra = null;
    public static final EConstellation kPisces = null;
    public static final EConstellation kSagittarius = null;
    public static final EConstellation kScorpio = null;
    public static final EConstellation kTaurus = null;
    public static final EConstellation kUnknown = null;
    public static final EConstellation kVirgo = null;
    private final int value;

    static {
        EConstellation r0 = new EConstellation("kUnknown", 0, 0);
        kUnknown = r0;
        EConstellation r1 = new EConstellation("kCapricornus", 1, 1);
        kCapricornus = r1;
        EConstellation r3 = new EConstellation("kAquarius", 2, 2);
        kAquarius = r3;
        EConstellation r5 = new EConstellation("kPisces", 3, 3);
        kPisces = r5;
        EConstellation r7 = new EConstellation("kAries", 4, 4);
        kAries = r7;
        EConstellation r9 = new EConstellation("kTaurus", 5, 5);
        kTaurus = r9;
        EConstellation r11 = new EConstellation("kGemini", 6, 6);
        kGemini = r11;
        EConstellation r13 = new EConstellation("kCancer", 7, 7);
        kCancer = r13;
        EConstellation r15 = new EConstellation("kLeo", 8, 8);
        kLeo = r15;
        EConstellation r14 = new EConstellation("kVirgo", 9, 9);
        kVirgo = r14;
        EConstellation r12 = new EConstellation("kLibra", 10, 10);
        kLibra = r12;
        EConstellation r10 = new EConstellation("kScorpio", 11, 11);
        kScorpio = r10;
        EConstellation r8 = new EConstellation("kSagittarius", 12, 12);
        kSagittarius = r8;
        EConstellation r6 = new EConstellation("UNRECOGNIZED", 13, -1);
        UNRECOGNIZED = r6;
        $VALUES = new EConstellation[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(EConstellation.class);
    }

    private EConstellation(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EConstellation fromValue(int r0) {
        switch(r0) {
            case 0: goto L30;
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L18;
            case 7: goto L16;
            case 8: goto L14;
            case 9: goto L12;
            case 10: goto L10;
            case 11: goto L8;
            case 12: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kSagittarius;
    L8:
        return kScorpio;
    L10:
        return kLibra;
    L12:
        return kVirgo;
    L14:
        return kLeo;
    L16:
        return kCancer;
    L18:
        return kGemini;
    L20:
        return kTaurus;
    L22:
        return kAries;
    L24:
        return kPisces;
    L26:
        return kAquarius;
    L28:
        return kCapricornus;
    L30:
        return kUnknown;
    }

    public static EConstellation valueOf(String r1) {
        return (EConstellation) Enum.valueOf(EConstellation.class, r1);
    }

    public static EConstellation[] values() {
        return (EConstellation[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
