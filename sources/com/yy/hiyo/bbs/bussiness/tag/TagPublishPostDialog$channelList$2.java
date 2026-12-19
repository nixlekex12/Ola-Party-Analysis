package com.yy.hiyo.bbs.bussiness.tag;

import com.yy.appbase.service.ServiceManagerProxy;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class TagPublishPostDialog$channelList$2 extends Lambda implements Function0<List<com.yy.hiyo.share.base.a>> {
    public static final TagPublishPostDialog$channelList$2 INSTANCE = null;

    static {
        INSTANCE = new TagPublishPostDialog$channelList$2();
    }

    TagPublishPostDialog$channelList$2() {
        super(0);
    }

    public static /* synthetic */ String a() {
        return invoke$lambda$0();
    }

    private static final String invoke$lambda$0() {
        return "bbs";
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ List<com.yy.hiyo.share.base.a> invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final List<com.yy.hiyo.share.base.a> invoke2() {
        return ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).r0(new e());
    }
}
