package com.yy.hiyo.bbs.bussiness.post.postitem;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.callback.i;
import com.yy.hiyo.bbs.base.callback.l;
import com.yy.hiyo.bbs.base.callback.n;
import com.yy.hiyo.bbs.base.callback.s;
import com.yy.hiyo.bbs.base.service.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    private static final a d = null;

    @Nullable
    private final com.yy.hiyo.bbs.base.service.g a;

    @Nullable
    private final j b;
    private boolean c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements l {
        final /* synthetic */ boolean a;
        final /* synthetic */ e b;
        final /* synthetic */ l c;
        final /* synthetic */ String d;

        b(boolean r1, e r2, l r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void a(@NotNull String r5, @Nullable String r6, int r7) {
            Intrinsics.checkNotNullParameter(r5, "pid");
            m.l("PostModel", "likePost fail code:" + r7 + ", like: " + this.a + ", postId: " + this.d, new Object[0]);
            e.a(this.b, false);
            l r0 = this.c;
            if (r0 == null) goto L6;
            r0.a(r5, r6, r7);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void c(@NotNull String r5, long r6) {
            Intrinsics.checkNotNullParameter(r5, "pid");
            m.l("PostModel", "likePost success like: " + this.a + ", postId: " + r5 + ", nums: " + r6, new Object[0]);
            e.a(this.b, false);
            l r0 = this.c;
            if (r0 == null) goto L6;
            r0.c(r5, r6);
            return;
        }
    }

    static {
        d = new a(null);
    }

    public e() {
        c0 r0 = ServiceManagerProxy.d();
        j r1 = null;
        if (r0 == null) goto L5;
        com.yy.hiyo.bbs.base.service.g r2 = (com.yy.hiyo.bbs.base.service.g) r0.U(com.yy.hiyo.bbs.base.service.g.class);
    L6:
        this.a = r2;
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L9;
        r1 = (j) r3.U(j.class);
    L9:
        this.b = r1;
        return;
    L5:
        r2 = null;
        goto L6
    }

    public static final /* synthetic */ void a(e r0, boolean r1) {
        r0.c = r1;
    }

    public final void b(@NotNull String r4, @NotNull String r5, @Nullable com.yy.appbase.callback.b<Boolean> r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "postId");
        m.l("PostModel", "addChannelPostDigest cid: " + r4 + ",  postId: " + r5, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.lt(r4, r5, r6);
        return;
    }

    public final void c(@NotNull String r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        m.l("PostModel", "addToDigest postId: " + r4, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.kJ(r4, r5);
        return;
    }

    public final void d(@NotNull String r4, @Nullable m0 r5, @Nullable com.yy.hiyo.bbs.base.callback.b r6) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        m.l("PostModel", "deletePost postId: " + r4, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.Fj(r4, r5, r6);
        return;
    }

    public final void e(@NotNull String r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        m.l("PostModel", "addToDigest postId: " + r4, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.u8(r4, r5);
        return;
    }

    public final void f(@NotNull String r4, @Nullable com.yy.hiyo.bbs.base.callback.g r5) {
        Intrinsics.checkNotNullParameter(r4, "tagId");
        m.l("PostModel", "getTagInfo tagId: " + r4, new Object[0]);
        j r0 = this.b;
        if (r0 == null) goto L6;
        r0.tD(r4, r5);
        return;
    }

    public final void g(@NotNull TagBean r4, @Nullable i r5) {
        Intrinsics.checkNotNullParameter(r4, "tagBean");
        m.l("PostModel", "getTopicInfoByTag tagInfo: " + r4, new Object[0]);
        j r0 = this.b;
        if (r0 == null) goto L6;
        r0.Bv(r4.getMId(), r5);
        return;
    }

    public final void h(@NotNull String r4, boolean r5, @Nullable m0 r6, @Nullable l r7) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        m.l("PostModel", "likePost like: " + r5 + ", postId: " + r4 + ", isLikeRequesting: " + this.c, new Object[0]);
        if (this.c == false) goto L5;
        return;
    L5:
        this.c = true;
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L9;
        r0.pe(r4, r5, r6, new b(r5, this, r7, r4));
        return;
    }

    public final void i(@NotNull String r4, @NotNull String r5, @Nullable com.yy.hiyo.bbs.base.callback.b r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "postId");
        m.l("PostModel", "removeChannelPost cid: " + r4 + ",  postId: " + r5, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.qO(r4, r5, r6);
        return;
    }

    public final void j(@NotNull String r4, @NotNull String r5, @Nullable com.yy.appbase.callback.b<Boolean> r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "postId");
        m.l("PostModel", "removeChannelPostFromDigest cid: " + r4 + ",  postId: " + r5, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.Oy(r4, r5, r6);
        return;
    }

    public final void k(@NotNull String r4, @NotNull String r5, @Nullable n r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "postId");
        m.l("PostModel", "removeChannelPostFromTop cid: " + r4 + ",  postId: " + r5, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.kB(r4, r5, r6);
        return;
    }

    public final void l(@NotNull String r4, @Nullable com.yy.appbase.callback.b<String> r5) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        m.l("PostModel", "removePostTag postId: " + r4, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.rn(r4, r5);
        return;
    }

    public final void m(int r8, @Nullable String r9, @Nullable Long r10, @Nullable String r11, @Nullable String r12, @Nullable s r13) {
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.Ma(r8, r9, r10, r11, r12, r13);
        return;
    }

    public final void n(@Nullable String r8, @Nullable Long r9, @Nullable String r10, @Nullable String r11, @Nullable String r12, @Nullable s r13) {
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.TJ(r8, r9, r10, r11, r12, r13);
        return;
    }

    public final void o(@NotNull String r4, @Nullable n r5) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        m.l("PostModel", "setTop setBottom: " + r4, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.Ie(r4, r5);
        return;
    }

    public final void p(@NotNull String r4, @NotNull String r5, @Nullable n r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "postId");
        m.l("PostModel", "setChannelPostToTop cid: " + r4 + ",  postId: " + r5, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.Mv(r4, r5, r6);
        return;
    }

    public final void q(@NotNull String r4, @Nullable n r5) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        m.l("PostModel", "setTop setBottom: " + r4, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.M8(r4, r5);
        return;
    }

    public final void r(@NotNull String r4, @Nullable n r5) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        m.l("PostModel", "setTop postId: " + r4, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.hu(r4, r5);
        return;
    }

    public final void s(@NotNull String r4, @NotNull String r5, boolean r6, @Nullable com.yy.appbase.callback.b<Boolean> r7) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        Intrinsics.checkNotNullParameter(r5, "tagId");
        m.l("PostModel", "setTagPostDigest postId: " + r4, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.mb(r4, r5, r6, r7);
        return;
    }

    public final void t(@NotNull String r4, @Nullable n r5) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        m.l("PostModel", "setTop postId: " + r4, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.OK(r4, r5);
        return;
    }

    public final void u(@NotNull BasePostInfo r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "postInfo");
        m.l("PostModel", "sharePost " + r4, new Object[0]);
        ((com.yy.hiyo.bbs.base.service.c) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.c.class)).nE(r4, r5);
    }

    public final void v(@NotNull BasePostInfo r4, @Nullable com.yy.hiyo.share.base.bean.c r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "postInfo");
        m.l("PostModel", "sharePostToIm " + r4, new Object[0]);
        ((com.yy.hiyo.bbs.base.service.c) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.c.class)).Cj(r4, r5, r6);
    }

    public final void w(@NotNull BasePostInfo r4, @NotNull com.yy.hiyo.share.base.bean.c r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "postInfo");
        Intrinsics.checkNotNullParameter(r5, "sharePersonBean");
        m.l("PostModel", "sharePostToPlatform " + r4, new Object[0]);
        ((com.yy.hiyo.bbs.base.service.c) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.c.class)).cB(r4, r5, r6);
    }
}
