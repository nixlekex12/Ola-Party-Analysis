package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AdvertiseType extends Enum<AdvertiseType> implements WireEnum {
    private static final /* synthetic */ AdvertiseType[] $VALUES = null;
    public static final ProtoAdapter<AdvertiseType> ADAPTER = null;
    public static final AdvertiseType UNRECOGNIZED = null;
    public static final AdvertiseType kTypeBigBanner = null;
    public static final AdvertiseType kTypeInterst = null;
    public static final AdvertiseType kTypeMotivation = null;
    public static final AdvertiseType kTypeNative = null;
    public static final AdvertiseType kTypeNativeBanner = null;
    public static final AdvertiseType kTypeNone = null;
    public static final AdvertiseType kTypeOpenScreen = null;
    public static final AdvertiseType kTypeSmallBanner = null;
    private final int value;

    static {
        AdvertiseType r0 = new AdvertiseType("kTypeNone", 0, 0);
        kTypeNone = r0;
        AdvertiseType r1 = new AdvertiseType("kTypeSmallBanner", 1, 1);
        kTypeSmallBanner = r1;
        AdvertiseType r3 = new AdvertiseType("kTypeBigBanner", 2, 2);
        kTypeBigBanner = r3;
        AdvertiseType r5 = new AdvertiseType("kTypeNativeBanner", 3, 3);
        kTypeNativeBanner = r5;
        AdvertiseType r7 = new AdvertiseType("kTypeNative", 4, 4);
        kTypeNative = r7;
        AdvertiseType r9 = new AdvertiseType("kTypeInterst", 5, 5);
        kTypeInterst = r9;
        AdvertiseType r11 = new AdvertiseType("kTypeMotivation", 6, 6);
        kTypeMotivation = r11;
        AdvertiseType r13 = new AdvertiseType("kTypeOpenScreen", 7, 7);
        kTypeOpenScreen = r13;
        AdvertiseType r15 = new AdvertiseType("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r15;
        $VALUES = new AdvertiseType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(AdvertiseType.class);
    }

    private AdvertiseType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AdvertiseType fromValue(int r0) {
        switch(r0) {
            case 0: goto L20;
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kTypeOpenScreen;
    L8:
        return kTypeMotivation;
    L10:
        return kTypeInterst;
    L12:
        return kTypeNative;
    L14:
        return kTypeNativeBanner;
    L16:
        return kTypeBigBanner;
    L18:
        return kTypeSmallBanner;
    L20:
        return kTypeNone;
    }

    public static AdvertiseType valueOf(String r1) {
        return (AdvertiseType) Enum.valueOf(AdvertiseType.class, r1);
    }

    public static AdvertiseType[] values() {
        return (AdvertiseType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
