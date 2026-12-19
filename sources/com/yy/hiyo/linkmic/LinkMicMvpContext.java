package com.yy.hiyo.linkmic;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.linkmic.data.LinkMicDataManager;
import com.yy.hiyo.mvp.base.PageMvpContext;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class LinkMicMvpContext extends PageMvpContext {

    @NotNull
    private final com.yy.hiyo.linkmic.base.bean.a l;

    @NotNull
    private final String m;

    @NotNull
    private final j n;

    @NotNull
    private final j o;
    private final boolean p;

    public LinkMicMvpContext(@NotNull com.yy.hiyo.linkmic.base.bean.a r4, @NotNull final LinkMicDataManager r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r5, "dataManager");
        super(r4.a().getContext(), null, 2, null);
        this.l = r4;
        this.m = r4.b();
        this.n = k.b(new LinkMicMvpContext$linkMicModel$2(r5, this));
        this.o = k.b(new LinkMicMvpContext$page$2(this));
        this.p = r4.a().h();
    }

    @NotNull
    public final String g() {
        return this.m;
    }

    @NotNull
    public final com.yy.hiyo.linkmic.data.model.b h() {
        return (com.yy.hiyo.linkmic.data.model.b) this.n.getValue();
    }

    @NotNull
    public final d i() {
        return (d) this.o.getValue();
    }

    @NotNull
    public final com.yy.hiyo.linkmic.base.bean.a k() {
        return this.l;
    }

    public final boolean l() {
        return this.p;
    }
}
