package com.yy.hiyo.search.ui.newui;

import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class NSearchJiayuanTabPage$mSearchService$2 extends Lambda implements Function0<com.yy.hiyo.search.base.b> {
    public static final NSearchJiayuanTabPage$mSearchService$2 INSTANCE = null;

    static {
        INSTANCE = new NSearchJiayuanTabPage$mSearchService$2();
    }

    NSearchJiayuanTabPage$mSearchService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final com.yy.hiyo.search.base.b invoke() {
        return (com.yy.hiyo.search.base.b) ServiceManagerProxy.getService(com.yy.hiyo.search.base.b.class);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.hiyo.search.base.b invoke() {
        return invoke();
    }
}
