package com.joyy.hagorpc;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum MSGTYPE extends Enum<MSGTYPE> {
    private static final /* synthetic */ MSGTYPE[] $VALUES = null;
    public static final MSGTYPE MSGTYPE_NOTICE = null;
    public static final MSGTYPE MSGTYPE_REQ = null;
    public static final MSGTYPE MSGTYPE_RESP = null;
    public static final MSGTYPE MSGTYPE_UNKNOWN = null;
    public static final MSGTYPE UNRECOGNIZED = null;
    private final int value;

    private static final /* synthetic */ MSGTYPE[] $values() {
        return new MSGTYPE[]{MSGTYPE_UNKNOWN, MSGTYPE_REQ, MSGTYPE_RESP, MSGTYPE_NOTICE, UNRECOGNIZED};
    }

    static {
        MSGTYPE_UNKNOWN = new MSGTYPE("MSGTYPE_UNKNOWN", 0, 0);
        MSGTYPE_REQ = new MSGTYPE("MSGTYPE_REQ", 1, 1);
        MSGTYPE_RESP = new MSGTYPE("MSGTYPE_RESP", 2, 2);
        MSGTYPE_NOTICE = new MSGTYPE("MSGTYPE_NOTICE", 3, 3);
        UNRECOGNIZED = new MSGTYPE("UNRECOGNIZED", 4, -1);
        $VALUES = $values();
    }

    private MSGTYPE(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MSGTYPE valueOf(String r1) {
        return (MSGTYPE) Enum.valueOf(MSGTYPE.class, r1);
    }

    public static MSGTYPE[] values() {
        return (MSGTYPE[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
