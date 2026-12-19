package net.ihago.money.api.appconfigcenter;

import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AdvertiseID extends Enum<AdvertiseID> implements WireEnum {
    private static final /* synthetic */ AdvertiseID[] $VALUES = null;
    public static final ProtoAdapter<AdvertiseID> ADAPTER = null;
    public static final AdvertiseID UNRECOGNIZED = null;
    public static final AdvertiseID kBannerFriendList = null;
    public static final AdvertiseID kBannerMessageList = null;
    public static final AdvertiseID kBannerSidebar = null;
    public static final AdvertiseID kBannerStartUpBottom = null;
    public static final AdvertiseID kBannerStartUpList = null;
    public static final AdvertiseID kBaoshipintuReborn = null;
    public static final AdvertiseID kDaguanlanReborn = null;
    public static final AdvertiseID kGupaiCoinNotEnough = null;
    public static final AdvertiseID kGupaiGetCoin = null;
    public static final AdvertiseID kIDNone = null;
    public static final AdvertiseID kInterestBackendToFront = null;
    public static final AdvertiseID kInterestDoubleScore = null;
    public static final AdvertiseID kInterestReborn = null;
    public static final AdvertiseID kInterestSingleList = null;
    public static final AdvertiseID kQuit1v1 = null;
    public static final AdvertiseID kSingleReturnList = null;
    private final int value;

    static {
        AdvertiseID r0 = new AdvertiseID("kIDNone", 0, 0);
        kIDNone = r0;
        AdvertiseID r1 = new AdvertiseID("kBannerStartUpList", 1, 1);
        kBannerStartUpList = r1;
        AdvertiseID r3 = new AdvertiseID("kBannerStartUpBottom", 2, 2);
        kBannerStartUpBottom = r3;
        AdvertiseID r5 = new AdvertiseID("kBannerSidebar", 3, 3);
        kBannerSidebar = r5;
        AdvertiseID r7 = new AdvertiseID("kBannerFriendList", 4, 4);
        kBannerFriendList = r7;
        AdvertiseID r9 = new AdvertiseID("kBannerMessageList", 5, 5);
        kBannerMessageList = r9;
        AdvertiseID r11 = new AdvertiseID("kInterestSingleList", 6, 100);
        kInterestSingleList = r11;
        AdvertiseID r13 = new AdvertiseID("kInterestBackendToFront", 7, 101);
        kInterestBackendToFront = r13;
        AdvertiseID r12 = new AdvertiseID("kInterestReborn", 8, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        kInterestReborn = r12;
        AdvertiseID r10 = new AdvertiseID("kInterestDoubleScore", 9, 103);
        kInterestDoubleScore = r10;
        AdvertiseID r8 = new AdvertiseID("kSingleReturnList", 10, 201);
        kSingleReturnList = r8;
        AdvertiseID r6 = new AdvertiseID("kQuit1v1", 11, 300);
        kQuit1v1 = r6;
        AdvertiseID r4 = new AdvertiseID("kDaguanlanReborn", 12, 301);
        kDaguanlanReborn = r4;
        AdvertiseID r2 = new AdvertiseID("kBaoshipintuReborn", 13, 302);
        kBaoshipintuReborn = r2;
        AdvertiseID r14 = new AdvertiseID("kGupaiGetCoin", 14, 303);
        kGupaiGetCoin = r14;
        AdvertiseID r15 = new AdvertiseID("kGupaiCoinNotEnough", 15, 304);
        kGupaiCoinNotEnough = r15;
        AdvertiseID r16 = new AdvertiseID("UNRECOGNIZED", 16, -1);
        UNRECOGNIZED = r16;
        $VALUES = new AdvertiseID[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16};
        ADAPTER = ProtoAdapter.newEnumAdapter(AdvertiseID.class);
    }

    private AdvertiseID(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AdvertiseID fromValue(int r1) {
        if (r1 == 0) goto L50;
        if (r1 == 1) goto L48;
        if (r1 == 2) goto L46;
        if (r1 == 3) goto L44;
        if (r1 == 4) goto L42;
        if (r1 == 5) goto L40;
        if (r1 == 201) goto L38;
        switch(r1) {
            case 100: goto L36;
            case 101: goto L34;
            case 102: goto L32;
            case 103: goto L30;
            default: goto L16;
        };
    L16:
        switch(r1) {
            case 300: goto L28;
            case 301: goto L26;
            case 302: goto L24;
            case 303: goto L22;
            case 304: goto L20;
            default: goto L18;
        };
    L18:
        return UNRECOGNIZED;
    L20:
        return kGupaiCoinNotEnough;
    L22:
        return kGupaiGetCoin;
    L24:
        return kBaoshipintuReborn;
    L26:
        return kDaguanlanReborn;
    L28:
        return kQuit1v1;
    L30:
        return kInterestDoubleScore;
    L32:
        return kInterestReborn;
    L34:
        return kInterestBackendToFront;
    L36:
        return kInterestSingleList;
    L38:
        return kSingleReturnList;
    L40:
        return kBannerMessageList;
    L42:
        return kBannerFriendList;
    L44:
        return kBannerSidebar;
    L46:
        return kBannerStartUpBottom;
    L48:
        return kBannerStartUpList;
    L50:
        return kIDNone;
    }

    public static AdvertiseID valueOf(String r1) {
        return (AdvertiseID) Enum.valueOf(AdvertiseID.class, r1);
    }

    public static AdvertiseID[] values() {
        return (AdvertiseID[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
