package com.yy.hiyo.gamelist.home.roogamematch;

/* JADX INFO: loaded from: classes8.dex */
public final enum RequestState extends Enum<RequestState> {
    private static final /* synthetic */ RequestState[] $VALUES = null;
    public static final RequestState LOADING_MORE = null;
    public static final RequestState NONE = null;
    public static final RequestState REFRESH = null;

    private static final /* synthetic */ RequestState[] $values() {
        return new RequestState[]{NONE, REFRESH, LOADING_MORE};
    }

    static {
        NONE = new RequestState("NONE", 0);
        REFRESH = new RequestState("REFRESH", 1);
        LOADING_MORE = new RequestState("LOADING_MORE", 2);
        $VALUES = $values();
    }

    private RequestState(String r1, int r2) {
        super(r1, r2);
    }

    public static RequestState valueOf(String r1) {
        return (RequestState) Enum.valueOf(RequestState.class, r1);
    }

    public static RequestState[] values() {
        return (RequestState[]) $VALUES.clone();
    }
}
