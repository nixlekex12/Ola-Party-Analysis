package net.ihago.base.srv.addrlist;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EAddrNotifyUri extends Enum<EAddrNotifyUri> implements WireEnum {
    private static final /* synthetic */ EAddrNotifyUri[] $VALUES = null;
    public static final ProtoAdapter<EAddrNotifyUri> ADAPTER = null;
    public static final EAddrNotifyUri UNRECOGNIZED = null;
    public static final EAddrNotifyUri kAddrUriNone = null;
    public static final EAddrNotifyUri kAddrUriRedPoint = null;
    private final int value;

    static {
        EAddrNotifyUri r0 = new EAddrNotifyUri("kAddrUriNone", 0, 0);
        kAddrUriNone = r0;
        EAddrNotifyUri r1 = new EAddrNotifyUri("kAddrUriRedPoint", 1, 1);
        kAddrUriRedPoint = r1;
        EAddrNotifyUri r3 = new EAddrNotifyUri("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EAddrNotifyUri[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EAddrNotifyUri.class);
    }

    private EAddrNotifyUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EAddrNotifyUri fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kAddrUriRedPoint;
    L10:
        return kAddrUriNone;
    }

    public static EAddrNotifyUri valueOf(String r1) {
        return (EAddrNotifyUri) Enum.valueOf(EAddrNotifyUri.class, r1);
    }

    public static EAddrNotifyUri[] values() {
        return (EAddrNotifyUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
