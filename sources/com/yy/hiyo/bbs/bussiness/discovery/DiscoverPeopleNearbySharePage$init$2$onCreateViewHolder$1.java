package com.yy.hiyo.bbs.bussiness.discovery;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
/* synthetic */ class DiscoverPeopleNearbySharePage$init$2$onCreateViewHolder$1 extends FunctionReferenceImpl implements Function2<Integer, com.yy.hiyo.bbs.base.bean.c, Unit> {
    DiscoverPeopleNearbySharePage$init$2$onCreateViewHolder$1(Object r8) {
        super(2, r8, DiscoverPeopleNearbySharePage.class, "shareToIm", "shareToIm(ILcom/yy/hiyo/bbs/base/bean/BaseDiscoverUser;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer r1, com.yy.hiyo.bbs.base.bean.c r2) {
        invoke(r1.intValue(), r2);
        return Unit.a;
    }

    public final void invoke(int r2, @NotNull com.yy.hiyo.bbs.base.bean.c r3) {
        Intrinsics.checkNotNullParameter(r3, "p1");
        DiscoverPeopleNearbySharePage.Ec((DiscoverPeopleNearbySharePage) this.receiver, r2, r3);
    }
}
