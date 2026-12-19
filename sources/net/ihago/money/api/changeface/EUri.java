package net.ihago.money.api.changeface;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EUri extends Enum<EUri> implements WireEnum {
    private static final /* synthetic */ EUri[] $VALUES = null;
    public static final ProtoAdapter<EUri> ADAPTER = null;
    public static final EUri UNRECOGNIZED = null;
    public static final EUri URI_NONE = null;
    public static final EUri URI_USER_CF_UPDATE = null;
    private final int value;

    static {
        EUri r0 = new EUri("URI_NONE", 0, 0);
        URI_NONE = r0;
        EUri r1 = new EUri("URI_USER_CF_UPDATE", 1, 1);
        URI_USER_CF_UPDATE = r1;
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
        return URI_USER_CF_UPDATE;
    L10:
        return URI_NONE;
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
