package net.ihago.money.api.paylevel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PayLevelBroadCastURI extends Enum<PayLevelBroadCastURI> implements WireEnum {
    private static final /* synthetic */ PayLevelBroadCastURI[] $VALUES = null;
    public static final ProtoAdapter<PayLevelBroadCastURI> ADAPTER = null;
    public static final PayLevelBroadCastURI UNRECOGNIZED = null;
    public static final PayLevelBroadCastURI URINone = null;
    public static final PayLevelBroadCastURI URIPayLevelChangeNotify = null;
    private final int value;

    static {
        PayLevelBroadCastURI r0 = new PayLevelBroadCastURI("URINone", 0, 0);
        URINone = r0;
        PayLevelBroadCastURI r1 = new PayLevelBroadCastURI("URIPayLevelChangeNotify", 1, 1);
        URIPayLevelChangeNotify = r1;
        PayLevelBroadCastURI r3 = new PayLevelBroadCastURI("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new PayLevelBroadCastURI[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(PayLevelBroadCastURI.class);
    }

    private PayLevelBroadCastURI(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PayLevelBroadCastURI fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return URIPayLevelChangeNotify;
    L10:
        return URINone;
    }

    public static PayLevelBroadCastURI valueOf(String r1) {
        return (PayLevelBroadCastURI) Enum.valueOf(PayLevelBroadCastURI.class, r1);
    }

    public static PayLevelBroadCastURI[] values() {
        return (PayLevelBroadCastURI[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
