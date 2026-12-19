package net.ihago.money.api.theme3d;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ThemeForbidReason extends Enum<ThemeForbidReason> implements WireEnum {
    private static final /* synthetic */ ThemeForbidReason[] $VALUES = null;
    public static final ProtoAdapter<ThemeForbidReason> ADAPTER = null;
    public static final ThemeForbidReason THEME_FORBID_REASON_EXPIRED = null;
    public static final ThemeForbidReason THEME_FORBID_REASON_LOCKED = null;
    public static final ThemeForbidReason THEME_FORBID_REASON_NONE = null;
    public static final ThemeForbidReason THEME_FORBID_REASON_NOT_BUY = null;
    public static final ThemeForbidReason THEME_FORBID_REASON_NOT_FOUND = null;
    public static final ThemeForbidReason THEME_FORBID_REASON_OFFLINE = null;
    public static final ThemeForbidReason UNRECOGNIZED = null;
    private final int value;

    static {
        ThemeForbidReason r0 = new ThemeForbidReason("THEME_FORBID_REASON_NONE", 0, 0);
        THEME_FORBID_REASON_NONE = r0;
        ThemeForbidReason r1 = new ThemeForbidReason("THEME_FORBID_REASON_OFFLINE", 1, 1);
        THEME_FORBID_REASON_OFFLINE = r1;
        ThemeForbidReason r3 = new ThemeForbidReason("THEME_FORBID_REASON_NOT_BUY", 2, 2);
        THEME_FORBID_REASON_NOT_BUY = r3;
        ThemeForbidReason r5 = new ThemeForbidReason("THEME_FORBID_REASON_EXPIRED", 3, 3);
        THEME_FORBID_REASON_EXPIRED = r5;
        ThemeForbidReason r7 = new ThemeForbidReason("THEME_FORBID_REASON_LOCKED", 4, 4);
        THEME_FORBID_REASON_LOCKED = r7;
        ThemeForbidReason r9 = new ThemeForbidReason("THEME_FORBID_REASON_NOT_FOUND", 5, 5);
        THEME_FORBID_REASON_NOT_FOUND = r9;
        ThemeForbidReason r11 = new ThemeForbidReason("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ThemeForbidReason[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ThemeForbidReason.class);
    }

    private ThemeForbidReason(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ThemeForbidReason fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return THEME_FORBID_REASON_NOT_FOUND;
    L18:
        return THEME_FORBID_REASON_LOCKED;
    L20:
        return THEME_FORBID_REASON_EXPIRED;
    L22:
        return THEME_FORBID_REASON_NOT_BUY;
    L24:
        return THEME_FORBID_REASON_OFFLINE;
    L26:
        return THEME_FORBID_REASON_NONE;
    }

    public static ThemeForbidReason valueOf(String r1) {
        return (ThemeForbidReason) Enum.valueOf(ThemeForbidReason.class, r1);
    }

    public static ThemeForbidReason[] values() {
        return (ThemeForbidReason[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
