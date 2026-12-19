package com.yy.hiyo.user.profile.widget;

import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class LikeLayout$profileService$2 extends Lambda implements Function0<com.yy.hiyo.user.base.service.a> {
    public static final LikeLayout$profileService$2 INSTANCE = null;

    static {
        INSTANCE = new LikeLayout$profileService$2();
    }

    LikeLayout$profileService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.hiyo.user.base.service.a invoke() {
        return (com.yy.hiyo.user.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.a.class);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.hiyo.user.base.service.a invoke() {
        return invoke();
    }
}
