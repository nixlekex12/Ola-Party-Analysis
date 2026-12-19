package ikxd.pkgame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ScreenDirection extends Enum<ScreenDirection> implements WireEnum {
    private static final /* synthetic */ ScreenDirection[] $VALUES = null;
    public static final ProtoAdapter<ScreenDirection> ADAPTER = null;
    public static final ScreenDirection UNRECOGNIZED = null;
    public static final ScreenDirection k_screen_direction_horizontal = null;
    public static final ScreenDirection k_screen_direction_none = null;
    public static final ScreenDirection k_screen_direction_vertical = null;
    private final int value;

    static {
        ScreenDirection r0 = new ScreenDirection("k_screen_direction_none", 0, 0);
        k_screen_direction_none = r0;
        ScreenDirection r1 = new ScreenDirection("k_screen_direction_vertical", 1, 1);
        k_screen_direction_vertical = r1;
        ScreenDirection r3 = new ScreenDirection("k_screen_direction_horizontal", 2, 2);
        k_screen_direction_horizontal = r3;
        ScreenDirection r5 = new ScreenDirection("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ScreenDirection[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ScreenDirection.class);
    }

    private ScreenDirection(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ScreenDirection fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return k_screen_direction_horizontal;
    L12:
        return k_screen_direction_vertical;
    L14:
        return k_screen_direction_none;
    }

    public static ScreenDirection valueOf(String r1) {
        return (ScreenDirection) Enum.valueOf(ScreenDirection.class, r1);
    }

    public static ScreenDirection[] values() {
        return (ScreenDirection[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
