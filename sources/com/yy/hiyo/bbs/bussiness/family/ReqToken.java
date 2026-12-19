package com.yy.hiyo.bbs.bussiness.family;

/* JADX INFO: loaded from: classes6.dex */
final enum ReqToken extends Enum<ReqToken> {
    private static final /* synthetic */ ReqToken[] $VALUES = null;
    public static final ReqToken REQ_INIT = null;
    public static final ReqToken REQ_LOAD_MORE = null;
    public static final ReqToken REQ_REFRESH = null;

    private static final /* synthetic */ ReqToken[] $values() {
        return new ReqToken[]{REQ_INIT, REQ_REFRESH, REQ_LOAD_MORE};
    }

    static {
        REQ_INIT = new ReqToken("REQ_INIT", 0);
        REQ_REFRESH = new ReqToken("REQ_REFRESH", 1);
        REQ_LOAD_MORE = new ReqToken("REQ_LOAD_MORE", 2);
        $VALUES = $values();
    }

    private ReqToken(String r1, int r2) {
        super(r1, r2);
    }

    public static ReqToken valueOf(String r1) {
        return (ReqToken) Enum.valueOf(ReqToken.class, r1);
    }

    public static ReqToken[] values() {
        return (ReqToken[]) $VALUES.clone();
    }
}
