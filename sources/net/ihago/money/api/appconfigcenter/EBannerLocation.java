package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EBannerLocation extends Enum<EBannerLocation> implements WireEnum {
    private static final /* synthetic */ EBannerLocation[] $VALUES = null;
    public static final ProtoAdapter<EBannerLocation> ADAPTER = null;
    public static final EBannerLocation LOCATION_ACTIVITY_PAGE = null;
    public static final EBannerLocation LOCATION_ALL = null;
    public static final EBannerLocation LOCATION_BBS = null;
    public static final EBannerLocation LOCATION_GROUP_DISCOVERY = null;
    public static final EBannerLocation LOCATION_RREC = null;
    public static final EBannerLocation LOCATION_VIDEO_ACTIVITY_PAGE = null;
    public static final EBannerLocation Location3DTabPage = null;
    public static final EBannerLocation LocationGameListPage = null;
    public static final EBannerLocation UNRECOGNIZED = null;
    private final int value;

    static {
        EBannerLocation r0 = new EBannerLocation("LOCATION_ALL", 0, 0);
        LOCATION_ALL = r0;
        EBannerLocation r1 = new EBannerLocation("LOCATION_RREC", 1, 1);
        LOCATION_RREC = r1;
        EBannerLocation r3 = new EBannerLocation("LOCATION_BBS", 2, 2);
        LOCATION_BBS = r3;
        EBannerLocation r5 = new EBannerLocation("LOCATION_GROUP_DISCOVERY", 3, 3);
        LOCATION_GROUP_DISCOVERY = r5;
        EBannerLocation r7 = new EBannerLocation("LOCATION_ACTIVITY_PAGE", 4, 4);
        LOCATION_ACTIVITY_PAGE = r7;
        EBannerLocation r9 = new EBannerLocation("LOCATION_VIDEO_ACTIVITY_PAGE", 5, 5);
        LOCATION_VIDEO_ACTIVITY_PAGE = r9;
        EBannerLocation r11 = new EBannerLocation("LocationGameListPage", 6, 6);
        LocationGameListPage = r11;
        EBannerLocation r13 = new EBannerLocation("Location3DTabPage", 7, 7);
        Location3DTabPage = r13;
        EBannerLocation r15 = new EBannerLocation("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r15;
        $VALUES = new EBannerLocation[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(EBannerLocation.class);
    }

    private EBannerLocation(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EBannerLocation fromValue(int r0) {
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
        return Location3DTabPage;
    L8:
        return LocationGameListPage;
    L10:
        return LOCATION_VIDEO_ACTIVITY_PAGE;
    L12:
        return LOCATION_ACTIVITY_PAGE;
    L14:
        return LOCATION_GROUP_DISCOVERY;
    L16:
        return LOCATION_BBS;
    L18:
        return LOCATION_RREC;
    L20:
        return LOCATION_ALL;
    }

    public static EBannerLocation valueOf(String r1) {
        return (EBannerLocation) Enum.valueOf(EBannerLocation.class, r1);
    }

    public static EBannerLocation[] values() {
        return (EBannerLocation[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
