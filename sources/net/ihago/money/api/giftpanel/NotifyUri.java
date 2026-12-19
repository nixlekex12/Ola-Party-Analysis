package net.ihago.money.api.giftpanel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NotifyUri extends Enum<NotifyUri> implements WireEnum {
    private static final /* synthetic */ NotifyUri[] $VALUES = null;
    public static final ProtoAdapter<NotifyUri> ADAPTER = null;
    public static final NotifyUri UNRECOGNIZED = null;
    public static final NotifyUri URI_GIFT_CHANGE = null;
    public static final NotifyUri URI_NONE = null;
    private final int value;

    static {
        NotifyUri r0 = new NotifyUri("URI_NONE", 0, 0);
        URI_NONE = r0;
        NotifyUri r1 = new NotifyUri("URI_GIFT_CHANGE", 1, 1);
        URI_GIFT_CHANGE = r1;
        NotifyUri r3 = new NotifyUri("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new NotifyUri[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(NotifyUri.class);
    }

    private NotifyUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NotifyUri fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return URI_GIFT_CHANGE;
    L10:
        return URI_NONE;
    }

    public static NotifyUri valueOf(String r1) {
        return (NotifyUri) Enum.valueOf(NotifyUri.class, r1);
    }

    public static NotifyUri[] values() {
        return (NotifyUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
