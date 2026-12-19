package net.ihago.room.api.calculator;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CalculatorBcUri extends Enum<CalculatorBcUri> implements WireEnum {
    private static final /* synthetic */ CalculatorBcUri[] $VALUES = null;
    public static final ProtoAdapter<CalculatorBcUri> ADAPTER = null;
    public static final CalculatorBcUri UNRECOGNIZED = null;
    public static final CalculatorBcUri UriCharmValueRaiseNotify = null;
    public static final CalculatorBcUri UriCloseCalculatorNotify = null;
    public static final CalculatorBcUri UriForceCloseCalculatorNotify = null;
    public static final CalculatorBcUri UriNone = null;
    public static final CalculatorBcUri UriOpenCalculatorNotify = null;
    public static final CalculatorBcUri UriResetCalculatorNotify = null;
    private final int value;

    static {
        CalculatorBcUri r0 = new CalculatorBcUri("UriNone", 0, 0);
        UriNone = r0;
        CalculatorBcUri r1 = new CalculatorBcUri("UriOpenCalculatorNotify", 1, 1);
        UriOpenCalculatorNotify = r1;
        CalculatorBcUri r3 = new CalculatorBcUri("UriCloseCalculatorNotify", 2, 2);
        UriCloseCalculatorNotify = r3;
        CalculatorBcUri r5 = new CalculatorBcUri("UriForceCloseCalculatorNotify", 3, 3);
        UriForceCloseCalculatorNotify = r5;
        CalculatorBcUri r7 = new CalculatorBcUri("UriResetCalculatorNotify", 4, 4);
        UriResetCalculatorNotify = r7;
        CalculatorBcUri r9 = new CalculatorBcUri("UriCharmValueRaiseNotify", 5, 5);
        UriCharmValueRaiseNotify = r9;
        CalculatorBcUri r11 = new CalculatorBcUri("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new CalculatorBcUri[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(CalculatorBcUri.class);
    }

    private CalculatorBcUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CalculatorBcUri fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return UriCharmValueRaiseNotify;
    L18:
        return UriResetCalculatorNotify;
    L20:
        return UriForceCloseCalculatorNotify;
    L22:
        return UriCloseCalculatorNotify;
    L24:
        return UriOpenCalculatorNotify;
    L26:
        return UriNone;
    }

    public static CalculatorBcUri valueOf(String r1) {
        return (CalculatorBcUri) Enum.valueOf(CalculatorBcUri.class, r1);
    }

    public static CalculatorBcUri[] values() {
        return (CalculatorBcUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
