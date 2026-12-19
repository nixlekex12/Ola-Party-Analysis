package com.yy.hiyo.bbs.service;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.bbs.srv.mgr.GetHomePageHotPostReq;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class PostService$fetchHomeHotPost$1 extends Lambda implements Function2<GetHomePageHotPostReq, GetHomePageHotPostReq, Boolean> {
    public static final PostService$fetchHomeHotPost$1 INSTANCE = null;

    static {
        INSTANCE = new PostService$fetchHomeHotPost$1();
    }

    PostService$fetchHomeHotPost$1() {
        super(2);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(@NotNull GetHomePageHotPostReq r2, @NotNull GetHomePageHotPostReq r3) {
        Intrinsics.checkNotNullParameter(r2, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(r3, "<anonymous parameter 1>");
        return Boolean.TRUE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(GetHomePageHotPostReq r1, GetHomePageHotPostReq r2) {
        return invoke2(r1, r2);
    }
}
