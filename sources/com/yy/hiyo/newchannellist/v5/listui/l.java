package com.yy.hiyo.newchannellist.v5.listui;

import com.yy.hiyo.newchannellist.ListTab;

/* JADX INFO: loaded from: classes8.dex */
public final class l {
    public static final /* synthetic */ String a(com.yy.architecture.c r0) {
        return c(r0);
    }

    public static final /* synthetic */ String b(ListTab r0) {
        return d(r0);
    }

    private static final String c(com.yy.architecture.c<? extends com.yy.appbase.common.k<com.yy.hiyo.newchannellist.l>> r2) {
        if ((r2 instanceof com.yy.architecture.c.C0796c) == false) goto L6;
        StringBuilder r0 = new StringBuilder();
        r0.append("Result.Success hasMore=");
        com.yy.architecture.c.C0796c r3 = (com.yy.architecture.c.C0796c) r2;
        r0.append(((com.yy.appbase.common.k) r3.a()).b());
        r0.append(" size=");
        r0.append(((com.yy.appbase.common.k) r3.a()).a().size());
        return r0.toString();
    L6:
        if ((r2 instanceof com.yy.architecture.c.a) == false) goto L9;
        return "Result.Error";
    L9:
        if ((r2 instanceof com.yy.architecture.c.b) == false) goto L11;
        return "Result.Loading";
    L11:
        return "Result.Other";
    }

    private static final String d(ListTab r3) {
        return "ListTab(tabId:" + r3.getTabId() + ", title:" + r3.getTitle() + ", size:" + r3.getTotalList().size() + ')';
    }
}
