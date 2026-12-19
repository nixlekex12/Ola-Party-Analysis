package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AdvertisePosition extends Enum<AdvertisePosition> implements WireEnum {
    private static final /* synthetic */ AdvertisePosition[] $VALUES = null;
    public static final ProtoAdapter<AdvertisePosition> ADAPTER = null;
    public static final AdvertisePosition UNRECOGNIZED = null;
    public static final AdvertisePosition kPositionBottom = null;
    public static final AdvertisePosition kPositionCenter = null;
    public static final AdvertisePosition kPositionLeft = null;
    public static final AdvertisePosition kPositionLine = null;
    public static final AdvertisePosition kPositionNone = null;
    public static final AdvertisePosition kPositionRight = null;
    public static final AdvertisePosition kPositionTop = null;
    private final int value;

    static {
        AdvertisePosition r0 = new AdvertisePosition("kPositionNone", 0, 0);
        kPositionNone = r0;
        AdvertisePosition r1 = new AdvertisePosition("kPositionBottom", 1, 1);
        kPositionBottom = r1;
        AdvertisePosition r3 = new AdvertisePosition("kPositionCenter", 2, 2);
        kPositionCenter = r3;
        AdvertisePosition r5 = new AdvertisePosition("kPositionTop", 3, 3);
        kPositionTop = r5;
        AdvertisePosition r7 = new AdvertisePosition("kPositionLeft", 4, 4);
        kPositionLeft = r7;
        AdvertisePosition r9 = new AdvertisePosition("kPositionRight", 5, 5);
        kPositionRight = r9;
        AdvertisePosition r11 = new AdvertisePosition("kPositionLine", 6, 6);
        kPositionLine = r11;
        AdvertisePosition r13 = new AdvertisePosition("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new AdvertisePosition[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(AdvertisePosition.class);
    }

    private AdvertisePosition(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AdvertisePosition fromValue(int r0) {
        switch(r0) {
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
        return kPositionLine;
    L8:
        return kPositionRight;
    L10:
        return kPositionLeft;
    L12:
        return kPositionTop;
    L14:
        return kPositionCenter;
    L16:
        return kPositionBottom;
    L18:
        return kPositionNone;
    }

    public static AdvertisePosition valueOf(String r1) {
        return (AdvertisePosition) Enum.valueOf(AdvertisePosition.class, r1);
    }

    public static AdvertisePosition[] values() {
        return (AdvertisePosition[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
