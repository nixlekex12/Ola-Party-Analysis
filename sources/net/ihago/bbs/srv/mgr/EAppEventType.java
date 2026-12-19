package net.ihago.bbs.srv.mgr;

import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EAppEventType extends Enum<EAppEventType> implements WireEnum {
    private static final /* synthetic */ EAppEventType[] $VALUES = null;
    public static final ProtoAdapter<EAppEventType> ADAPTER = null;
    public static final EAppEventType E_APP_EVENT_DEF_TAB_PEOPLE = null;
    public static final EAppEventType E_APP_EVENT_NONE = null;
    public static final EAppEventType E_APP_EVENT_PEOPLE_CITY_TAB = null;
    public static final EAppEventType E_APP_EVENT_PEOPLE_FriendsBC_TAB = null;
    public static final EAppEventType E_APP_EVENT_PEOPLE_SELFIE_TAG_TAB = null;
    public static final EAppEventType E_APP_EVENT_SQUARE_LIVE_OFF = null;
    public static final EAppEventType UNRECOGNIZED = null;
    private final int value;

    static {
        EAppEventType r0 = new EAppEventType("E_APP_EVENT_NONE", 0, 0);
        E_APP_EVENT_NONE = r0;
        EAppEventType r1 = new EAppEventType("E_APP_EVENT_DEF_TAB_PEOPLE", 1, 100);
        E_APP_EVENT_DEF_TAB_PEOPLE = r1;
        EAppEventType r3 = new EAppEventType("E_APP_EVENT_PEOPLE_CITY_TAB", 2, 101);
        E_APP_EVENT_PEOPLE_CITY_TAB = r3;
        EAppEventType r5 = new EAppEventType("E_APP_EVENT_PEOPLE_SELFIE_TAG_TAB", 3, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        E_APP_EVENT_PEOPLE_SELFIE_TAG_TAB = r5;
        EAppEventType r7 = new EAppEventType("E_APP_EVENT_PEOPLE_FriendsBC_TAB", 4, 103);
        E_APP_EVENT_PEOPLE_FriendsBC_TAB = r7;
        EAppEventType r9 = new EAppEventType("E_APP_EVENT_SQUARE_LIVE_OFF", 5, LocationRequest.PRIORITY_LOW_POWER);
        E_APP_EVENT_SQUARE_LIVE_OFF = r9;
        EAppEventType r11 = new EAppEventType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new EAppEventType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(EAppEventType.class);
    }

    private EAppEventType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EAppEventType fromValue(int r0) {
        if (r0 == 0) goto L17;
        switch(r0) {
            case 100: goto L15;
            case 101: goto L13;
            case 102: goto L11;
            case 103: goto L9;
            case 104: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return E_APP_EVENT_SQUARE_LIVE_OFF;
    L9:
        return E_APP_EVENT_PEOPLE_FriendsBC_TAB;
    L11:
        return E_APP_EVENT_PEOPLE_SELFIE_TAG_TAB;
    L13:
        return E_APP_EVENT_PEOPLE_CITY_TAB;
    L15:
        return E_APP_EVENT_DEF_TAB_PEOPLE;
    L17:
        return E_APP_EVENT_NONE;
    }

    public static EAppEventType valueOf(String r1) {
        return (EAppEventType) Enum.valueOf(EAppEventType.class, r1);
    }

    public static EAppEventType[] values() {
        return (EAppEventType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
