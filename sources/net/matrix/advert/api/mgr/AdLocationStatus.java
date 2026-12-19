package net.matrix.advert.api.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AdLocationStatus extends Enum<AdLocationStatus> implements WireEnum {
    private static final /* synthetic */ AdLocationStatus[] $VALUES = null;
    public static final ProtoAdapter<AdLocationStatus> ADAPTER = null;
    public static final AdLocationStatus AdLocationStatusNoConfig = null;
    public static final AdLocationStatus AdLocationStatusNoShow = null;
    public static final AdLocationStatus AdLocationStatusNone = null;
    public static final AdLocationStatus AdLocationStatusOK = null;
    public static final AdLocationStatus UNRECOGNIZED = null;
    private final int value;

    static {
        AdLocationStatus r0 = new AdLocationStatus("AdLocationStatusNone", 0, 0);
        AdLocationStatusNone = r0;
        AdLocationStatus r1 = new AdLocationStatus("AdLocationStatusOK", 1, 1);
        AdLocationStatusOK = r1;
        AdLocationStatus r3 = new AdLocationStatus("AdLocationStatusNoConfig", 2, 2);
        AdLocationStatusNoConfig = r3;
        AdLocationStatus r5 = new AdLocationStatus("AdLocationStatusNoShow", 3, 3);
        AdLocationStatusNoShow = r5;
        AdLocationStatus r7 = new AdLocationStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new AdLocationStatus[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(AdLocationStatus.class);
    }

    private AdLocationStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AdLocationStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return AdLocationStatusNoShow;
    L14:
        return AdLocationStatusNoConfig;
    L16:
        return AdLocationStatusOK;
    L18:
        return AdLocationStatusNone;
    }

    public static AdLocationStatus valueOf(String r1) {
        return (AdLocationStatus) Enum.valueOf(AdLocationStatus.class, r1);
    }

    public static AdLocationStatus[] values() {
        return (AdLocationStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
