package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response;

import com.inmobi.unification.sdk.InitializationStatus;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final enum RequestState extends Enum<RequestState> {
    private static final /* synthetic */ RequestState[] $VALUES = null;
    public static final RequestState Cancel = null;
    public static final RequestState NetError = null;
    public static final RequestState Success = null;

    private static final /* synthetic */ RequestState[] $values() {
        return new RequestState[]{Success, NetError, Cancel};
    }

    static {
        Success = new RequestState(InitializationStatus.SUCCESS, 0);
        NetError = new RequestState("NetError", 1);
        Cancel = new RequestState("Cancel", 2);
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
