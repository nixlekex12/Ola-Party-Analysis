package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ThemeRoomCard2DMicLayout extends Enum<ThemeRoomCard2DMicLayout> implements WireEnum {
    private static final /* synthetic */ ThemeRoomCard2DMicLayout[] $VALUES = null;
    public static final ProtoAdapter<ThemeRoomCard2DMicLayout> ADAPTER = null;
    public static final ThemeRoomCard2DMicLayout ThemeRoomCard2DAcquireWayCompere = null;
    public static final ThemeRoomCard2DMicLayout ThemeRoomCard2DAcquireWayMultiMic = null;
    public static final ThemeRoomCard2DMicLayout ThemeRoomCard2DMicLayoutClassics = null;
    public static final ThemeRoomCard2DMicLayout ThemeRoomCard2DMicLayoutNone = null;
    public static final ThemeRoomCard2DMicLayout UNRECOGNIZED = null;
    private final int value;

    static {
        ThemeRoomCard2DMicLayout r0 = new ThemeRoomCard2DMicLayout("ThemeRoomCard2DMicLayoutNone", 0, 0);
        ThemeRoomCard2DMicLayoutNone = r0;
        ThemeRoomCard2DMicLayout r1 = new ThemeRoomCard2DMicLayout("ThemeRoomCard2DMicLayoutClassics", 1, 1);
        ThemeRoomCard2DMicLayoutClassics = r1;
        ThemeRoomCard2DMicLayout r3 = new ThemeRoomCard2DMicLayout("ThemeRoomCard2DAcquireWayCompere", 2, 2);
        ThemeRoomCard2DAcquireWayCompere = r3;
        ThemeRoomCard2DMicLayout r5 = new ThemeRoomCard2DMicLayout("ThemeRoomCard2DAcquireWayMultiMic", 3, 3);
        ThemeRoomCard2DAcquireWayMultiMic = r5;
        ThemeRoomCard2DMicLayout r7 = new ThemeRoomCard2DMicLayout("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ThemeRoomCard2DMicLayout[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ThemeRoomCard2DMicLayout.class);
    }

    private ThemeRoomCard2DMicLayout(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ThemeRoomCard2DMicLayout fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return ThemeRoomCard2DAcquireWayMultiMic;
    L14:
        return ThemeRoomCard2DAcquireWayCompere;
    L16:
        return ThemeRoomCard2DMicLayoutClassics;
    L18:
        return ThemeRoomCard2DMicLayoutNone;
    }

    public static ThemeRoomCard2DMicLayout valueOf(String r1) {
        return (ThemeRoomCard2DMicLayout) Enum.valueOf(ThemeRoomCard2DMicLayout.class, r1);
    }

    public static ThemeRoomCard2DMicLayout[] values() {
        return (ThemeRoomCard2DMicLayout[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
