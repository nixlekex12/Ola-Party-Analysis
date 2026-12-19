package com.yy.hiyo.wallet.redpacket;

import net.ihago.money.api.redpacket.PacketInfo;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    public static boolean a(PacketInfo r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.remain_seconds.intValue() >= 0) goto L8;
        return false;
    L8:
        if (r2.current.intValue() >= r2.total.intValue()) goto L12;
        return true;
    L12:
        return false;
    }

    public static boolean b(PacketInfo r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.remain_seconds.intValue() <= 0) goto L7;
        return false;
    }
}
