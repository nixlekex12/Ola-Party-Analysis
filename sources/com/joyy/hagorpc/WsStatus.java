package com.joyy.hagorpc;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum WsStatus extends Enum<WsStatus> {
    private static final /* synthetic */ WsStatus[] $VALUES = null;
    public static final WsStatus CONNECTING = null;
    public static final WsStatus CONNECT_FAIL = null;
    public static final WsStatus CONNECT_NONE = null;
    public static final WsStatus CONNECT_SUCCESS = null;

    private static final /* synthetic */ WsStatus[] $values() {
        return new WsStatus[]{CONNECT_NONE, CONNECT_SUCCESS, CONNECT_FAIL, CONNECTING};
    }

    static {
        CONNECT_NONE = new WsStatus("CONNECT_NONE", 0);
        CONNECT_SUCCESS = new WsStatus("CONNECT_SUCCESS", 1);
        CONNECT_FAIL = new WsStatus("CONNECT_FAIL", 2);
        CONNECTING = new WsStatus("CONNECTING", 3);
        $VALUES = $values();
    }

    private WsStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static WsStatus valueOf(String r1) {
        return (WsStatus) Enum.valueOf(WsStatus.class, r1);
    }

    public static WsStatus[] values() {
        return (WsStatus[]) $VALUES.clone();
    }
}
