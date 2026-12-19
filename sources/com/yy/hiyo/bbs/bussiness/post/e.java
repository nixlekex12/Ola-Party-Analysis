package com.yy.hiyo.bbs.bussiness.post;

import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.tag.event.p;
import com.yy.hiyo.bbs.bussiness.tag.event.t;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements b {

    @NotNull
    private final com.yy.appbase.common.event.b a;

    @NotNull
    private BasePostInfo b;

    public e(@NotNull com.yy.appbase.common.event.b r2, @NotNull BasePostInfo r3) {
        Intrinsics.checkNotNullParameter(r2, "eventHandler");
        Intrinsics.checkNotNullParameter(r3, "postInfo");
        this.a = r2;
        this.b = r3;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.b
    public void a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        com.yy.appbase.common.event.b.a.a(this.a, new t(r4), null, 2, null);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.b
    public void b(boolean r4, @Nullable Integer r5) {
        com.yy.appbase.common.event.b.a.a(this.a, new p(this.b, r4, r5), null, 2, null);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.b
    public void c(boolean r4, int r5, @Nullable Integer r6) {
        this.a.ne(new p(this.b, r4, r6), j0.e(o.a("bbs_post_detail_entry_imageIndex", Integer.valueOf(r5))));
    }

    public final void d(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }
}
