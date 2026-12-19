package com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class TagRankModule extends com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.a<a, b> {

    @NotNull
    private final kotlin.j b;

    public TagRankModule(@NotNull final com.yy.hiyo.mvp.base.h r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = kotlin.k.b(new TagRankModule$page$2(r2, this));
    }

    private final TagRankPage e() {
        return (TagRankPage) this.b.getValue();
    }

    @NotNull
    public a f() {
        return (a) a().getPresenter(TagRankPresenter.class);
    }

    @NotNull
    public b g() {
        return e();
    }
}
