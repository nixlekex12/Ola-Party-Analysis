package net.ihago.money.api.giftwish;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EUri extends Enum<EUri> implements WireEnum {
    private static final /* synthetic */ EUri[] $VALUES = null;
    public static final ProtoAdapter<EUri> ADAPTER = null;
    public static final EUri UNRECOGNIZED = null;
    public static final EUri URI_NONE = null;
    public static final EUri URI_WISH_ACHIEVE = null;
    public static final EUri URI_WISH_OPEN = null;
    public static final EUri URI_WISH_UPDATE = null;
    private final int value;

    static {
        EUri r0 = new EUri("URI_NONE", 0, 0);
        URI_NONE = r0;
        EUri r1 = new EUri("URI_WISH_ACHIEVE", 1, 1);
        URI_WISH_ACHIEVE = r1;
        EUri r3 = new EUri("URI_WISH_OPEN", 2, 2);
        URI_WISH_OPEN = r3;
        EUri r5 = new EUri("URI_WISH_UPDATE", 3, 3);
        URI_WISH_UPDATE = r5;
        EUri r7 = new EUri("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EUri[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EUri.class);
    }

    private EUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EUri fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return URI_WISH_UPDATE;
    L14:
        return URI_WISH_OPEN;
    L16:
        return URI_WISH_ACHIEVE;
    L18:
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
