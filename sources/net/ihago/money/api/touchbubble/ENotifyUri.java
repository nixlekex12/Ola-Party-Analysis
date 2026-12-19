package net.ihago.money.api.touchbubble;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ENotifyUri extends Enum<ENotifyUri> implements WireEnum {
    private static final /* synthetic */ ENotifyUri[] $VALUES = null;
    public static final ProtoAdapter<ENotifyUri> ADAPTER = null;
    public static final ENotifyUri UNRECOGNIZED = null;
    public static final ENotifyUri URI_NONE = null;
    public static final ENotifyUri URI_SEND_GOT_BUBBLE = null;
    private final int value;

    static {
        ENotifyUri r0 = new ENotifyUri("URI_NONE", 0, 0);
        URI_NONE = r0;
        ENotifyUri r1 = new ENotifyUri("URI_SEND_GOT_BUBBLE", 1, 1);
        URI_SEND_GOT_BUBBLE = r1;
        ENotifyUri r3 = new ENotifyUri("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ENotifyUri[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ENotifyUri.class);
    }

    private ENotifyUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ENotifyUri fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return URI_SEND_GOT_BUBBLE;
    L10:
        return URI_NONE;
    }

    public static ENotifyUri valueOf(String r1) {
        return (ENotifyUri) Enum.valueOf(ENotifyUri.class, r1);
    }

    public static ENotifyUri[] values() {
        return (ENotifyUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
