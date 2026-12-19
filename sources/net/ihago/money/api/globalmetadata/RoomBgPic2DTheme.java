package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoomBgPic2DTheme extends Enum<RoomBgPic2DTheme> implements WireEnum {
    private static final /* synthetic */ RoomBgPic2DTheme[] $VALUES = null;
    public static final ProtoAdapter<RoomBgPic2DTheme> ADAPTER = null;
    public static final RoomBgPic2DTheme RoomBgPic2DThemeActivity = null;
    public static final RoomBgPic2DTheme RoomBgPic2DThemeMall = null;
    public static final RoomBgPic2DTheme RoomBgPic2DThemeNormal = null;
    public static final RoomBgPic2DTheme UNRECOGNIZED = null;
    private final int value;

    static {
        RoomBgPic2DTheme r0 = new RoomBgPic2DTheme("RoomBgPic2DThemeNormal", 0, 0);
        RoomBgPic2DThemeNormal = r0;
        RoomBgPic2DTheme r1 = new RoomBgPic2DTheme("RoomBgPic2DThemeActivity", 1, 1);
        RoomBgPic2DThemeActivity = r1;
        RoomBgPic2DTheme r3 = new RoomBgPic2DTheme("RoomBgPic2DThemeMall", 2, 2);
        RoomBgPic2DThemeMall = r3;
        RoomBgPic2DTheme r5 = new RoomBgPic2DTheme("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new RoomBgPic2DTheme[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomBgPic2DTheme.class);
    }

    private RoomBgPic2DTheme(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomBgPic2DTheme fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return RoomBgPic2DThemeMall;
    L12:
        return RoomBgPic2DThemeActivity;
    L14:
        return RoomBgPic2DThemeNormal;
    }

    public static RoomBgPic2DTheme valueOf(String r1) {
        return (RoomBgPic2DTheme) Enum.valueOf(RoomBgPic2DTheme.class, r1);
    }

    public static RoomBgPic2DTheme[] values() {
        return (RoomBgPic2DTheme[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
