package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum OriginType extends Enum<OriginType> implements WireEnum {
    private static final /* synthetic */ OriginType[] $VALUES = null;
    public static final ProtoAdapter<OriginType> ADAPTER = null;
    public static final OriginType UNRECOGNIZED = null;
    public static final OriginType kOriginApplovin = null;
    public static final OriginType kOriginFb = null;
    public static final OriginType kOriginGoogle = null;
    public static final OriginType kOriginInmobi = null;
    public static final OriginType kOriginLiffoff = null;
    public static final OriginType kOriginMintegral = null;
    public static final OriginType kOriginNone = null;
    public static final OriginType kOriginPangle = null;
    public static final OriginType kOriginTopOn = null;
    public static final OriginType kOriginTradPlus = null;
    public static final OriginType kOriginUnity = null;
    public static final OriginType kOriginVungle = null;
    private final int value;

    static {
        OriginType r0 = new OriginType("kOriginNone", 0, 0);
        kOriginNone = r0;
        OriginType r1 = new OriginType("kOriginFb", 1, 1);
        kOriginFb = r1;
        OriginType r3 = new OriginType("kOriginGoogle", 2, 2);
        kOriginGoogle = r3;
        OriginType r5 = new OriginType("kOriginVungle", 3, 3);
        kOriginVungle = r5;
        OriginType r7 = new OriginType("kOriginUnity", 4, 4);
        kOriginUnity = r7;
        OriginType r9 = new OriginType("kOriginPangle", 5, 5);
        kOriginPangle = r9;
        OriginType r11 = new OriginType("kOriginApplovin", 6, 6);
        kOriginApplovin = r11;
        OriginType r13 = new OriginType("kOriginMintegral", 7, 7);
        kOriginMintegral = r13;
        OriginType r15 = new OriginType("kOriginTopOn", 8, 8);
        kOriginTopOn = r15;
        OriginType r14 = new OriginType("kOriginTradPlus", 9, 9);
        kOriginTradPlus = r14;
        OriginType r12 = new OriginType("kOriginLiffoff", 10, 10);
        kOriginLiffoff = r12;
        OriginType r10 = new OriginType("kOriginInmobi", 11, 11);
        kOriginInmobi = r10;
        OriginType r8 = new OriginType("UNRECOGNIZED", 12, -1);
        UNRECOGNIZED = r8;
        $VALUES = new OriginType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(OriginType.class);
    }

    private OriginType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static OriginType fromValue(int r0) {
        switch(r0) {
            case 0: goto L28;
            case 1: goto L26;
            case 2: goto L24;
            case 3: goto L22;
            case 4: goto L20;
            case 5: goto L18;
            case 6: goto L16;
            case 7: goto L14;
            case 8: goto L12;
            case 9: goto L10;
            case 10: goto L8;
            case 11: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kOriginInmobi;
    L8:
        return kOriginLiffoff;
    L10:
        return kOriginTradPlus;
    L12:
        return kOriginTopOn;
    L14:
        return kOriginMintegral;
    L16:
        return kOriginApplovin;
    L18:
        return kOriginPangle;
    L20:
        return kOriginUnity;
    L22:
        return kOriginVungle;
    L24:
        return kOriginGoogle;
    L26:
        return kOriginFb;
    L28:
        return kOriginNone;
    }

    public static OriginType valueOf(String r1) {
        return (OriginType) Enum.valueOf(OriginType.class, r1);
    }

    public static OriginType[] values() {
        return (OriginType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
