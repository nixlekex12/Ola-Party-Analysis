package net.ihago.money.api.appconfigcenter;

import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AdvertiseUri extends Enum<AdvertiseUri> implements WireEnum {
    private static final /* synthetic */ AdvertiseUri[] $VALUES = null;
    public static final ProtoAdapter<AdvertiseUri> ADAPTER = null;
    public static final AdvertiseUri UNRECOGNIZED = null;
    public static final AdvertiseUri kUriGetAdvertiseConfigReq = null;
    public static final AdvertiseUri kUriGetAdvertiseConfigRsp = null;
    public static final AdvertiseUri kUriGetRoomBannersConfigReq = null;
    public static final AdvertiseUri kUriGetRoomBannersConfigRsp = null;
    public static final AdvertiseUri kUriNone = null;
    private final int value;

    static {
        AdvertiseUri r0 = new AdvertiseUri("kUriNone", 0, 0);
        kUriNone = r0;
        AdvertiseUri r1 = new AdvertiseUri("kUriGetAdvertiseConfigReq", 1, 101);
        kUriGetAdvertiseConfigReq = r1;
        AdvertiseUri r3 = new AdvertiseUri("kUriGetAdvertiseConfigRsp", 2, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        kUriGetAdvertiseConfigRsp = r3;
        AdvertiseUri r5 = new AdvertiseUri("kUriGetRoomBannersConfigReq", 3, 103);
        kUriGetRoomBannersConfigReq = r5;
        AdvertiseUri r7 = new AdvertiseUri("kUriGetRoomBannersConfigRsp", 4, LocationRequest.PRIORITY_LOW_POWER);
        kUriGetRoomBannersConfigRsp = r7;
        AdvertiseUri r9 = new AdvertiseUri("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new AdvertiseUri[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(AdvertiseUri.class);
    }

    private AdvertiseUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AdvertiseUri fromValue(int r0) {
        if (r0 == 0) goto L15;
        switch(r0) {
            case 101: goto L13;
            case 102: goto L11;
            case 103: goto L9;
            case 104: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return kUriGetRoomBannersConfigRsp;
    L9:
        return kUriGetRoomBannersConfigReq;
    L11:
        return kUriGetAdvertiseConfigRsp;
    L13:
        return kUriGetAdvertiseConfigReq;
    L15:
        return kUriNone;
    }

    public static AdvertiseUri valueOf(String r1) {
        return (AdvertiseUri) Enum.valueOf(AdvertiseUri.class, r1);
    }

    public static AdvertiseUri[] values() {
        return (AdvertiseUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
