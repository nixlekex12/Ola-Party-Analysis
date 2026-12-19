package net.ihago.money.api.pay;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GetUserRevenueOrigin extends Enum<GetUserRevenueOrigin> implements WireEnum {
    private static final /* synthetic */ GetUserRevenueOrigin[] $VALUES = null;
    public static final ProtoAdapter<GetUserRevenueOrigin> ADAPTER = null;
    public static final GetUserRevenueOrigin KOriginNone = null;
    public static final GetUserRevenueOrigin KOriginProfile = null;
    public static final GetUserRevenueOrigin KOriginRoom = null;
    public static final GetUserRevenueOrigin KOriginWallet = null;
    public static final GetUserRevenueOrigin UNRECOGNIZED = null;
    private final int value;

    static {
        GetUserRevenueOrigin r0 = new GetUserRevenueOrigin("KOriginNone", 0, 0);
        KOriginNone = r0;
        GetUserRevenueOrigin r1 = new GetUserRevenueOrigin("KOriginRoom", 1, 1);
        KOriginRoom = r1;
        GetUserRevenueOrigin r3 = new GetUserRevenueOrigin("KOriginWallet", 2, 2);
        KOriginWallet = r3;
        GetUserRevenueOrigin r5 = new GetUserRevenueOrigin("KOriginProfile", 3, 3);
        KOriginProfile = r5;
        GetUserRevenueOrigin r7 = new GetUserRevenueOrigin("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new GetUserRevenueOrigin[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(GetUserRevenueOrigin.class);
    }

    private GetUserRevenueOrigin(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GetUserRevenueOrigin fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return KOriginProfile;
    L14:
        return KOriginWallet;
    L16:
        return KOriginRoom;
    L18:
        return KOriginNone;
    }

    public static GetUserRevenueOrigin valueOf(String r1) {
        return (GetUserRevenueOrigin) Enum.valueOf(GetUserRevenueOrigin.class, r1);
    }

    public static GetUserRevenueOrigin[] values() {
        return (GetUserRevenueOrigin[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
