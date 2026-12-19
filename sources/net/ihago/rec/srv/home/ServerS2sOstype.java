package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ServerS2sOstype extends Enum<ServerS2sOstype> implements WireEnum {
    private static final /* synthetic */ ServerS2sOstype[] $VALUES = null;
    public static final ProtoAdapter<ServerS2sOstype> ADAPTER = null;
    public static final ServerS2sOstype OSTYPE_ANDROID = null;
    public static final ServerS2sOstype OSTYPE_IOS = null;
    public static final ServerS2sOstype OSTYPE_NONE = null;
    public static final ServerS2sOstype UNRECOGNIZED = null;
    private final int value;

    static {
        ServerS2sOstype r0 = new ServerS2sOstype("OSTYPE_NONE", 0, 0);
        OSTYPE_NONE = r0;
        ServerS2sOstype r1 = new ServerS2sOstype("OSTYPE_ANDROID", 1, 1);
        OSTYPE_ANDROID = r1;
        ServerS2sOstype r3 = new ServerS2sOstype("OSTYPE_IOS", 2, 2);
        OSTYPE_IOS = r3;
        ServerS2sOstype r5 = new ServerS2sOstype("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ServerS2sOstype[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ServerS2sOstype.class);
    }

    private ServerS2sOstype(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ServerS2sOstype fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return OSTYPE_IOS;
    L12:
        return OSTYPE_ANDROID;
    L14:
        return OSTYPE_NONE;
    }

    public static ServerS2sOstype valueOf(String r1) {
        return (ServerS2sOstype) Enum.valueOf(ServerS2sOstype.class, r1);
    }

    public static ServerS2sOstype[] values() {
        return (ServerS2sOstype[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
