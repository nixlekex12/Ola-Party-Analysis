package net.matrix.money.api.adreward;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EUri extends Enum<EUri> implements WireEnum {
    private static final /* synthetic */ EUri[] $VALUES = null;
    public static final ProtoAdapter<EUri> ADAPTER = null;
    public static final EUri UNRECOGNIZED = null;
    public static final EUri UriADCallback = null;
    public static final EUri UriNone = null;
    private final int value;

    static {
        EUri r0 = new EUri("UriNone", 0, 0);
        UriNone = r0;
        EUri r1 = new EUri("UriADCallback", 1, 1);
        UriADCallback = r1;
        EUri r3 = new EUri("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EUri[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EUri.class);
    }

    private EUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EUri fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return UriADCallback;
    L10:
        return UriNone;
    }

    public static EUri valueOf(String r1) {
        return (EUri) Enum.valueOf(EUri.class, r1);
    }

    public static EUri[] values() {
        return (EUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
