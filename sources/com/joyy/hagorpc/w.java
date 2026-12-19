package com.joyy.hagorpc;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class w {
    @NotNull
    public static final MSGTYPE a(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L18;
        if (r1 == 2) goto L17;
        if (r1 == 3) goto L16;
        return MSGTYPE.UNRECOGNIZED;
    L16:
        return MSGTYPE.MSGTYPE_NOTICE;
    L17:
        return MSGTYPE.MSGTYPE_RESP;
    L18:
        return MSGTYPE.MSGTYPE_REQ;
    L14:
        return MSGTYPE.MSGTYPE_UNKNOWN;
    }
}
