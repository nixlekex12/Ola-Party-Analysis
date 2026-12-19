package com.yy.hiyo.user.profile.sevice.request;

/* JADX INFO: loaded from: classes9.dex */
public final enum RequestType extends Enum<RequestType> {
    private static final /* synthetic */ RequestType[] $VALUES = null;
    public static final RequestType ALBUM = null;
    public static final RequestType POST = null;

    private static final /* synthetic */ RequestType[] $values() {
        return new RequestType[]{ALBUM, POST};
    }

    static {
        ALBUM = new RequestType("ALBUM", 0);
        POST = new RequestType("POST", 1);
        $VALUES = $values();
    }

    private RequestType(String r1, int r2) {
        super(r1, r2);
    }

    public static RequestType valueOf(String r1) {
        return (RequestType) Enum.valueOf(RequestType.class, r1);
    }

    public static RequestType[] values() {
        return (RequestType[]) $VALUES.clone();
    }
}
