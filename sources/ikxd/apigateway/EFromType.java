package ikxd.apigateway;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EFromType extends Enum<EFromType> implements WireEnum {
    private static final /* synthetic */ EFromType[] $VALUES = null;
    public static final ProtoAdapter<EFromType> ADAPTER = null;
    public static final EFromType Deeplink = null;
    public static final EFromType FirstTime = null;
    public static final EFromType None = null;
    public static final EFromType UNRECOGNIZED = null;
    private final int value;

    static {
        EFromType r0 = new EFromType("None", 0, 0);
        None = r0;
        EFromType r1 = new EFromType("Deeplink", 1, 1);
        Deeplink = r1;
        EFromType r3 = new EFromType("FirstTime", 2, 2);
        FirstTime = r3;
        EFromType r5 = new EFromType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EFromType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EFromType.class);
    }

    private EFromType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EFromType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return FirstTime;
    L12:
        return Deeplink;
    L14:
        return None;
    }

    public static EFromType valueOf(String r1) {
        return (EFromType) Enum.valueOf(EFromType.class, r1);
    }

    public static EFromType[] values() {
        return (EFromType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
