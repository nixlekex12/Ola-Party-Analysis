package com.yy.hiyo.share.panel.service;

/* JADX INFO: loaded from: classes9.dex */
public final enum RequestStatus extends Enum<RequestStatus> {
    private static final /* synthetic */ RequestStatus[] $VALUES = null;
    public static final RequestStatus ERROR = null;
    public static final RequestStatus IDLE = null;
    public static final RequestStatus LOADING = null;
    public static final RequestStatus LOADING_MORE = null;

    private static final /* synthetic */ RequestStatus[] $values() {
        return new RequestStatus[]{IDLE, LOADING, LOADING_MORE, ERROR};
    }

    static {
        IDLE = new RequestStatus("IDLE", 0);
        LOADING = new RequestStatus("LOADING", 1);
        LOADING_MORE = new RequestStatus("LOADING_MORE", 2);
        ERROR = new RequestStatus("ERROR", 3);
        $VALUES = $values();
    }

    private RequestStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static RequestStatus valueOf(String r1) {
        return (RequestStatus) Enum.valueOf(RequestStatus.class, r1);
    }

    public static RequestStatus[] values() {
        return (RequestStatus[]) $VALUES.clone();
    }
}
