package com.yy.hiyo.channel.module.recommend.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.module.recommend.base.OlaTabStatus;
import com.yy.hiyo.channel.module.recommend.base.f;
import com.yy.hiyo.channel.module.recommend.base.l;
import com.yy.hiyo.channel.module.recommend.base.m;
import com.yy.hiyo.channel.module.recommend.base.p;
import com.yy.hiyo.channel.module.recommend.v2.data.DataBeanFactory;
import com.yy.hiyo.channel.module.recommend.v2.data.h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b implements f, t {

    @NotNull
    private final OlaTabStatus a;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ b a;

        public a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            z.i().p(com.yy.framework.core.e.r, this.a);
        }
    }

    public b() {
        u.X(new a(this), 0);
        this.a = new OlaTabStatus();
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.f
    @NotNull
    public OlaTabStatus Lo() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.f
    @NotNull
    public l OC() {
        return DataBeanFactory.a;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.f
    public void Uw() {
        h.a.q();
    }

    public void Xq() {
        h.a.h();
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.f
    @NotNull
    public com.yy.hiyo.channel.module.recommend.base.backflow.a la() {
        return new com.yy.hiyo.channel.module.recommend.backflow.b();
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.f
    @NotNull
    public com.yy.hiyo.channel.module.recommend.base.t n6() {
        return com.yy.hiyo.channel.module.recommend.v6.f.a;
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != com.yy.framework.core.e.r) goto L6;
        Xq();
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.f
    @NotNull
    public m ri() {
        return h.a;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.f
    public void vn(@Nullable Boolean r2, @Nullable Boolean r3) {
        com.yy.hiyo.channel.module.recommend.v2.common.b.a.g(r2, r3);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.f
    @NotNull
    public p wa() {
        return com.yy.hiyo.channel.module.recommend.v3.data.a.a;
    }
}
