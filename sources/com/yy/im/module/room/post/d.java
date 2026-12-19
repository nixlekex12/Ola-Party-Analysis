package com.yy.im.module.room.post;

import android.util.Pair;
import com.yy.appbase.data.ChatSessionDBBean;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.callback.l;
import com.yy.hiyo.bbs.base.service.g;
import com.yy.hiyo.im.n;
import com.yy.hiyo.im.r;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import net.ihago.bbs.srv.entity.Post;
import net.ihago.bbs.srv.mgr.PostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends BasePostItemComponent {

    @NotNull
    private final PostItemVersion b;

    @SourceDebugExtension
    public static final class a implements com.yy.appbase.callback.b<PostInfo> {
        final /* synthetic */ Function1<BasePostInfo, Unit> a;
        final /* synthetic */ d b;
        final /* synthetic */ j<ChatSessionDBBean> c;
        final /* synthetic */ ChatSessionDBBean d;
        final /* synthetic */ g f;
        final /* synthetic */ long g;

        /* JADX INFO: renamed from: com.yy.im.module.room.post.d$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC2619a implements Runnable {
            final /* synthetic */ d a;
            final /* synthetic */ j b;
            final /* synthetic */ ChatSessionDBBean c;
            final /* synthetic */ g d;
            final /* synthetic */ long f;
            final /* synthetic */ PostInfo g;
            final /* synthetic */ Function1 h;

            public RunnableC2619a(d r1, j r2, ChatSessionDBBean r3, g r4, long r5, PostInfo r7, Function1 r8) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.f = r5;
                this.g = r7;
                this.h = r8;
            }

            @Override // java.lang.Runnable
            public final void run() {
                d r0 = this.a;
                j r1 = this.b;
                ChatSessionDBBean r2 = this.c;
                Intrinsics.checkNotNullExpressionValue(this.d, "postService");
                d.n(r0, r1, r2, this.d, this.f, this.g, this.h);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super BasePostInfo, Unit> r1, d r2, j<ChatSessionDBBean> r3, ChatSessionDBBean r4, g r5, long r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(PostInfo r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.d(this.b.g(), "fetchPostForImPage onFail code: " + r2, new Object[0]);
            this.a.invoke(null);
        }

        public void a(@Nullable PostInfo r11, @NotNull Object... r12) {
            Intrinsics.checkNotNullParameter(r12, "ext");
            if (r11 != null) goto L6;
            this.a.invoke(null);
            return;
        L6:
            d r13 = this.b;
            j<ChatSessionDBBean> r2 = this.c;
            ChatSessionDBBean r3 = this.d;
            g r4 = this.f;
            long r5 = this.g;
            Function1<BasePostInfo, Unit> r8 = this.a;
            if (u.O() == false) goto L9;
            u.S(new RunnableC2619a(r13, r2, r3, r4, r5, r11, r8));
            return;
        L9:
            Intrinsics.checkNotNullExpressionValue(r4, "postService");
            d.n(r13, r2, r3, r4, r5, r11, r8);
        }
    }

    public static final class b implements l {
        final /* synthetic */ d a;
        final /* synthetic */ ImMessageDBBean b;

        b(d r1, ImMessageDBBean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void a(@NotNull String r3, @Nullable String r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "pid");
            m.d(this.a.g(), "like post onFail pid: " + r3 + " , code: " + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void c(@NotNull String r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "pid");
            m.l(this.a.g(), "like post success pid: " + r2, new Object[0]);
            d.o(this.a, this.b);
        }
    }

    public d(@NotNull PostItemVersion r2) {
        Intrinsics.checkNotNullParameter(r2, "version");
        this.b = r2;
    }

    public /* synthetic */ d(PostItemVersion r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = PostItemVersion.V2;
    L5:
        this(r1);
    }

    public static /* synthetic */ void m(ImMessageDBBean r0) {
        r(r0);
    }

    public static final /* synthetic */ void n(d r0, j r1, ChatSessionDBBean r2, g r3, long r4, PostInfo r6, Function1 r7) {
        r0.p(r1, r2, r3, r4, r6, r7);
    }

    public static final /* synthetic */ void o(d r0, ImMessageDBBean r1) {
        r0.q(r1);
    }

    private final void p(j<ChatSessionDBBean> r7, ChatSessionDBBean r8, g r9, long r10, PostInfo r12, Function1<? super BasePostInfo, Unit> r13) {
        Post r0 = r12.post;
        boolean r3 = false;
        m.l(g(), "post id: " + r0.post_id, new Object[0]);
        String r1 = r0.post_id;
        if (r1 != null) goto L5;
    L8:
        boolean r2 = true;
    L10:
        if (r2 == false) goto L13;
        r13.invoke(null);
        return;
    L13:
        Long r4 = r0.created_time;
        Integer r5 = r0.visibility;
        if (r5 != null) goto L17;
    L19:
        Intrinsics.checkNotNullExpressionValue(r4, "createTime");
        if (r4.longValue() <= r10) goto L29;
        if (r3 == false) goto L29;
        Long r11 = r12.post.created_time;
        Intrinsics.checkNotNullExpressionValue(r11, "postInfo.post.created_time");
        r8.w(r11.longValue());
        r7.U(r8, true);
        BasePostInfo r14 = r9.wh(r12);
        if (r14 != null) goto L27;
        r13.invoke(null);
        return;
    L27:
        r13.invoke(r14);
        return;
    L29:
        r13.invoke(null);
        return;
    L17:
        if (r5.intValue() != 0) goto L19;
        r3 = true;
        goto L19
    L5:
        if (h.C(r1) == true) goto L8;
        r2 = false;
        goto L10
    }

    private final void q(final ImMessageDBBean r2) {
        u.q(new c(r2));
    }

    private static final void r(ImMessageDBBean r7) {
        Intrinsics.checkNotNullParameter(r7, "$postMsg");
        j r0 = ((o) ServiceManagerProxy.getService(o.class)).Pk(ImMessageDBBean.class);
        r7.setPostLiked(true);
        if (r0 == null) goto L16;
        r0.U(r7, false);
        long r1 = r7.getToUserId();
        String r8 = r7.getPostId();
        if (r8 != null) goto L7;
        r8 = "";
    L9:
        if (h.C(r8) == true) goto L17;
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r9 = n.a.y(r1, r8);
        r r2 = (r) ServiceManagerProxy.getService(r.class);
        if (r2 == null) goto L18;
        com.yy.hiyo.im.l r3 = r2.wx();
        if (r3 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue(r3, "sendService");
        com.yy.hiyo.im.l.a.a(r3, (com.yy.hiyo.im.base.m) r9.first, (ImMessageDBBean) r9.second, null, 4, null);
        return;
    L19:
        return;
    L18:
        return;
    L17:
        return;
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "postMsg.postId ?: \"\"");
        goto L9
    }

    @Override // com.yy.im.module.room.post.BasePostItemComponent
    protected void c(long r11, @NotNull j<ChatSessionDBBean> r13, @NotNull ChatSessionDBBean r14, long r15, @NotNull Function1<? super BasePostInfo, Unit> r17) {
        Intrinsics.checkNotNullParameter(r13, "db");
        Intrinsics.checkNotNullParameter(r14, "dbBean");
        Intrinsics.checkNotNullParameter(r17, "result");
        g r8 = (g) ServiceManagerProxy.getService(g.class);
        if (r8 != null) goto L6;
        r17.invoke(null);
        return;
    L6:
        r8.IH(r11, new a(r17, this, r13, r14, r8, r15));
    }

    @Override // com.yy.im.module.room.post.BasePostItemComponent
    @NotNull
    protected PostItemVersion h() {
        return this.b;
    }

    @Override // com.yy.im.module.room.post.BasePostItemComponent
    public void i(@NotNull ImMessageDBBean r7) {
        Intrinsics.checkNotNullParameter(r7, "postMessage");
        String r0 = r7.getPostId();
        Object r1 = r7.getExtObj();
        if ((r1 instanceof BasePostInfo) == false) goto L5;
        BasePostInfo r2 = (BasePostInfo) r1;
    L7:
        if (r0 != null) goto L9;
    L12:
        boolean r3 = true;
    L13:
        if (r3 == false) goto L15;
        return;
    L15:
        m0 r4 = new m0();
        r4.f(25);
        if (r2 == null) goto L19;
        String r5 = r2.getToken();
        if (r5 == null) goto L19;
    L20:
        r4.j(r5);
        g r6 = (g) ServiceManagerProxy.getService(g.class);
        Intrinsics.checkNotNullExpressionValue(r0, "postId");
        r6.pe(r0, true, r4, new b(this, r7));
        if (r2 == null) goto L24;
        com.yy.im.module.room.post.b.a.c(r2);
        return;
    L24:
        return;
    L19:
        r5 = "";
        goto L20
    L9:
        if (h.C(r0) == true) goto L12;
        r3 = false;
        goto L13
    L5:
        r2 = null;
        goto L7
    }
}
