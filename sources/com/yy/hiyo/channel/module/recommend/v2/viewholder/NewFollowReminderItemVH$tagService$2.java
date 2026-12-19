package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
final class NewFollowReminderItemVH$tagService$2 extends Lambda implements Function0<com.yy.hiyo.bbs.base.service.j> {
    public static final NewFollowReminderItemVH$tagService$2 INSTANCE = null;

    static {
        INSTANCE = new NewFollowReminderItemVH$tagService$2();
    }

    NewFollowReminderItemVH$tagService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @Nullable
    public final com.yy.hiyo.bbs.base.service.j invoke() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 != null) goto L7;
        return null;
    L7:
        return (com.yy.hiyo.bbs.base.service.j) r0.U(com.yy.hiyo.bbs.base.service.j.class);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.hiyo.bbs.base.service.j invoke() {
        return invoke();
    }
}
