package com.yy.hiyo.channel.paidlive;

/* JADX INFO: loaded from: classes7.dex */
public final enum AuthorizationStatus extends Enum<AuthorizationStatus> {
    private static final /* synthetic */ AuthorizationStatus[] $VALUES = null;
    public static final AuthorizationStatus IN_TRIAL = null;
    public static final AuthorizationStatus NO_LIMIT = null;
    public static final AuthorizationStatus PENDING_PAYMENT = null;

    private static final /* synthetic */ AuthorizationStatus[] $values() {
        return new AuthorizationStatus[]{NO_LIMIT, IN_TRIAL, PENDING_PAYMENT};
    }

    static {
        NO_LIMIT = new AuthorizationStatus("NO_LIMIT", 0);
        IN_TRIAL = new AuthorizationStatus("IN_TRIAL", 1);
        PENDING_PAYMENT = new AuthorizationStatus("PENDING_PAYMENT", 2);
        $VALUES = $values();
    }

    private AuthorizationStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static AuthorizationStatus valueOf(String r1) {
        return (AuthorizationStatus) Enum.valueOf(AuthorizationStatus.class, r1);
    }

    public static AuthorizationStatus[] values() {
        return (AuthorizationStatus[]) $VALUES.clone();
    }
}
