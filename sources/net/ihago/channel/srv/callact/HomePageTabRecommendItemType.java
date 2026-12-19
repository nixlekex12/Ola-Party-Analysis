package net.ihago.channel.srv.callact;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum HomePageTabRecommendItemType extends Enum<HomePageTabRecommendItemType> implements WireEnum {
    private static final /* synthetic */ HomePageTabRecommendItemType[] $VALUES = null;
    public static final ProtoAdapter<HomePageTabRecommendItemType> ADAPTER = null;
    public static final HomePageTabRecommendItemType HPTRIT_ACT = null;
    public static final HomePageTabRecommendItemType HPTRIT_BANNER = null;
    public static final HomePageTabRecommendItemType HPTRIT_NONE = null;
    public static final HomePageTabRecommendItemType UNRECOGNIZED = null;
    private final int value;

    static {
        HomePageTabRecommendItemType r0 = new HomePageTabRecommendItemType("HPTRIT_NONE", 0, 0);
        HPTRIT_NONE = r0;
        HomePageTabRecommendItemType r1 = new HomePageTabRecommendItemType("HPTRIT_ACT", 1, 1);
        HPTRIT_ACT = r1;
        HomePageTabRecommendItemType r3 = new HomePageTabRecommendItemType("HPTRIT_BANNER", 2, 2);
        HPTRIT_BANNER = r3;
        HomePageTabRecommendItemType r5 = new HomePageTabRecommendItemType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new HomePageTabRecommendItemType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(HomePageTabRecommendItemType.class);
    }

    private HomePageTabRecommendItemType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static HomePageTabRecommendItemType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return HPTRIT_BANNER;
    L12:
        return HPTRIT_ACT;
    L14:
        return HPTRIT_NONE;
    }

    public static HomePageTabRecommendItemType valueOf(String r1) {
        return (HomePageTabRecommendItemType) Enum.valueOf(HomePageTabRecommendItemType.class, r1);
    }

    public static HomePageTabRecommendItemType[] values() {
        return (HomePageTabRecommendItemType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
