package net.ihago.channel.srv.edge;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum HomePageType extends Enum<HomePageType> implements WireEnum {
    private static final /* synthetic */ HomePageType[] $VALUES = null;
    public static final ProtoAdapter<HomePageType> ADAPTER = null;
    public static final HomePageType TypeCafeShop = null;
    public static final HomePageType TypeDefault = null;
    public static final HomePageType TypeNewFriend = null;
    public static final HomePageType UNRECOGNIZED = null;
    private final int value;

    static {
        HomePageType r0 = new HomePageType("TypeDefault", 0, 0);
        TypeDefault = r0;
        HomePageType r1 = new HomePageType("TypeNewFriend", 1, 1);
        TypeNewFriend = r1;
        HomePageType r3 = new HomePageType("TypeCafeShop", 2, 2);
        TypeCafeShop = r3;
        HomePageType r5 = new HomePageType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new HomePageType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(HomePageType.class);
    }

    private HomePageType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static HomePageType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return TypeCafeShop;
    L12:
        return TypeNewFriend;
    L14:
        return TypeDefault;
    }

    public static HomePageType valueOf(String r1) {
        return (HomePageType) Enum.valueOf(HomePageType.class, r1);
    }

    public static HomePageType[] values() {
        return (HomePageType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
