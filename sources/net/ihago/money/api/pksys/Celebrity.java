package net.ihago.money.api.pksys;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Celebrity extends Enum<Celebrity> implements WireEnum {
    private static final /* synthetic */ Celebrity[] $VALUES = null;
    public static final ProtoAdapter<Celebrity> ADAPTER = null;
    public static final Celebrity CNone = null;
    public static final Celebrity PkRecGiftAnchor = null;
    public static final Celebrity PkSendGiftUser = null;
    public static final Celebrity SeasonPkWinAnchor = null;
    public static final Celebrity SeasonRecGiftAnchor = null;
    public static final Celebrity SeasonSendGiftMuchPkUser = null;
    public static final Celebrity SeasonSendGiftUser = null;
    public static final Celebrity UNRECOGNIZED = null;
    private final int value;

    static {
        Celebrity r0 = new Celebrity("CNone", 0, 0);
        CNone = r0;
        Celebrity r1 = new Celebrity("PkRecGiftAnchor", 1, 1);
        PkRecGiftAnchor = r1;
        Celebrity r3 = new Celebrity("PkSendGiftUser", 2, 2);
        PkSendGiftUser = r3;
        Celebrity r5 = new Celebrity("SeasonPkWinAnchor", 3, 3);
        SeasonPkWinAnchor = r5;
        Celebrity r7 = new Celebrity("SeasonRecGiftAnchor", 4, 4);
        SeasonRecGiftAnchor = r7;
        Celebrity r9 = new Celebrity("SeasonSendGiftUser", 5, 5);
        SeasonSendGiftUser = r9;
        Celebrity r11 = new Celebrity("SeasonSendGiftMuchPkUser", 6, 6);
        SeasonSendGiftMuchPkUser = r11;
        Celebrity r13 = new Celebrity("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new Celebrity[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(Celebrity.class);
    }

    private Celebrity(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Celebrity fromValue(int r0) {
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
        return SeasonSendGiftMuchPkUser;
    L8:
        return SeasonSendGiftUser;
    L10:
        return SeasonRecGiftAnchor;
    L12:
        return SeasonPkWinAnchor;
    L14:
        return PkSendGiftUser;
    L16:
        return PkRecGiftAnchor;
    L18:
        return CNone;
    }

    public static Celebrity valueOf(String r1) {
        return (Celebrity) Enum.valueOf(Celebrity.class, r1);
    }

    public static Celebrity[] values() {
        return (Celebrity[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
