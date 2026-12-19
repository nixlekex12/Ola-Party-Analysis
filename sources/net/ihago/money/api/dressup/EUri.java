package net.ihago.money.api.dressup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EUri extends Enum<EUri> implements WireEnum {
    private static final /* synthetic */ EUri[] $VALUES = null;
    public static final ProtoAdapter<EUri> ADAPTER = null;
    public static final EUri UNRECOGNIZED = null;
    public static final EUri URI_DRESS_GIFT = null;
    public static final EUri URI_KTV_MOTION = null;
    public static final EUri URI_NONE = null;
    public static final EUri URI_PALETTE_EXPIRED = null;
    public static final EUri URI_REFRESH_TAB = null;
    public static final EUri URI_USER_DRESS = null;
    public static final EUri URI_USER_MOUNT = null;
    private final int value;

    static {
        EUri r0 = new EUri("URI_NONE", 0, 0);
        URI_NONE = r0;
        EUri r1 = new EUri("URI_USER_DRESS", 1, 1);
        URI_USER_DRESS = r1;
        EUri r3 = new EUri("URI_DRESS_GIFT", 2, 2);
        URI_DRESS_GIFT = r3;
        EUri r5 = new EUri("URI_USER_MOUNT", 3, 3);
        URI_USER_MOUNT = r5;
        EUri r7 = new EUri("URI_PALETTE_EXPIRED", 4, 4);
        URI_PALETTE_EXPIRED = r7;
        EUri r9 = new EUri("URI_REFRESH_TAB", 5, 5);
        URI_REFRESH_TAB = r9;
        EUri r11 = new EUri("URI_KTV_MOTION", 6, 6);
        URI_KTV_MOTION = r11;
        EUri r13 = new EUri("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new EUri[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(EUri.class);
    }

    private EUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EUri fromValue(int r0) {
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
        return URI_KTV_MOTION;
    L8:
        return URI_REFRESH_TAB;
    L10:
        return URI_PALETTE_EXPIRED;
    L12:
        return URI_USER_MOUNT;
    L14:
        return URI_DRESS_GIFT;
    L16:
        return URI_USER_DRESS;
    L18:
        return URI_NONE;
    }

    public static EUri valueOf(String r1) {
        return (EUri) Enum.valueOf(EUri.class, r1);
    }

    public static EUri[] values() {
        return (EUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
