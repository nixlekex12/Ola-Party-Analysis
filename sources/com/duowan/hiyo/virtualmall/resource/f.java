package com.duowan.hiyo.virtualmall.resource;

import common.Page;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.metadata.ListPreloadCommoditiesRes;

/* JADX INFO: loaded from: classes2.dex */
public final class f {
    public static final /* synthetic */ String a(Page r0) {
        return c(r0);
    }

    public static final /* synthetic */ String b(ListPreloadCommoditiesRes r0) {
        return d(r0);
    }

    private static final String c(Page r2) {
        return "Page{offset:" + r2.offset + ", total:" + r2.total + ", limit:" + r2.limit + '}';
    }

    private static final String d(ListPreloadCommoditiesRes r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("Response {version:");
        r0.append(r3.version);
        r0.append(", ");
        Page r1 = r3.page;
        Intrinsics.checkNotNullExpressionValue(r1, "page");
        r0.append(c(r1));
        r0.append(", commodities.size:");
        r0.append(r3.commodities.size());
        r0.append('}');
        return r0.toString();
    }
}
