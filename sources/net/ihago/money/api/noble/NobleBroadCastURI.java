package net.ihago.money.api.noble;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NobleBroadCastURI extends Enum<NobleBroadCastURI> implements WireEnum {
    private static final /* synthetic */ NobleBroadCastURI[] $VALUES = null;
    public static final ProtoAdapter<NobleBroadCastURI> ADAPTER = null;
    public static final NobleBroadCastURI UNRECOGNIZED = null;
    public static final NobleBroadCastURI URINobleChangeNotify = null;
    public static final NobleBroadCastURI URINoblePurchaseProgressNotify = null;
    public static final NobleBroadCastURI URINone = null;
    private final int value;

    static {
        NobleBroadCastURI r0 = new NobleBroadCastURI("URINone", 0, 0);
        URINone = r0;
        NobleBroadCastURI r1 = new NobleBroadCastURI("URINobleChangeNotify", 1, 1);
        URINobleChangeNotify = r1;
        NobleBroadCastURI r3 = new NobleBroadCastURI("URINoblePurchaseProgressNotify", 2, 2);
        URINoblePurchaseProgressNotify = r3;
        NobleBroadCastURI r5 = new NobleBroadCastURI("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new NobleBroadCastURI[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(NobleBroadCastURI.class);
    }

    private NobleBroadCastURI(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NobleBroadCastURI fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return URINoblePurchaseProgressNotify;
    L12:
        return URINobleChangeNotify;
    L14:
        return URINone;
    }

    public static NobleBroadCastURI valueOf(String r1) {
        return (NobleBroadCastURI) Enum.valueOf(NobleBroadCastURI.class, r1);
    }

    public static NobleBroadCastURI[] values() {
        return (NobleBroadCastURI[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
