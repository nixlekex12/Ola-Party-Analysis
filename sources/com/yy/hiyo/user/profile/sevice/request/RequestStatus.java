package com.yy.hiyo.user.profile.sevice.request;

/* JADX INFO: loaded from: classes9.dex */
public final enum RequestStatus extends Enum<RequestStatus> {
    private static final /* synthetic */ RequestStatus[] $VALUES = null;
    public static final RequestStatus FAILURE = null;
    public static final RequestStatus NONE = null;
    public static final RequestStatus RUNNING = null;
    public static final RequestStatus SUCCESS = null;

    private static final /* synthetic */ RequestStatus[] $values() {
        return new RequestStatus[]{NONE, RUNNING, FAILURE, SUCCESS};
    }

    static {
        NONE = new RequestStatus("NONE", 0);
        RUNNING = new RequestStatus("RUNNING", 1);
        FAILURE = new RequestStatus("FAILURE", 2);
        SUCCESS = new RequestStatus("SUCCESS", 3);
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
