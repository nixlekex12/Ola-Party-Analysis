package com.yy.hiyo.bbs.bussiness.post.postdetail;

import android.util.SparseArray;
import androidx.lifecycle.LiveData;
import com.hiyo.grace.v1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetOriginRespStringCallback;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.c1;
import com.yy.hiyo.bbs.base.bean.d0;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.p0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentReplyPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentReplyReplyPostInfo;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    @NotNull
    public static final a b = null;

    @Nullable
    private com.yy.hiyo.bbs.base.service.g a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void b(@Nullable BasePostInfo r1);

        void onFail(int r1, @Nullable String r2);
    }

    public static final class c implements INetOriginRespStringCallback {
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.a a;

        c(com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(@Nullable com.hiyo.grace.g<?> r1, @Nullable Exception r2, int r3) {
            com.yy.base.logger.m.d("PostDetailModel", "getFullText fail: " + r2, new Object[0]);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(@Nullable String r2, @Nullable BaseResponseBean<String> r3, int r4) {
            com.yy.base.logger.m.l("PostDetailModel", "getFullText success", new Object[0]);
            com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.a r5 = this.a;
            if (r5 == null) goto L6;
            r5.a(r2);
            return;
        }
    }

    public static final class d implements com.yy.hiyo.bbs.base.callback.f {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.f
        public void a(@NotNull String r3, @Nullable String r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "postId");
            com.yy.base.logger.m.l("PostDetailModel", "getPostDetail fail code: " + r5, new Object[0]);
            b r6 = this.a;
            if (r6 == null) goto L6;
            r6.onFail(r5, r4);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.f
        public void b(@NotNull String r3, @Nullable BasePostInfo r4) {
            Intrinsics.checkNotNullParameter(r3, "postId");
            com.yy.base.logger.m.l("PostDetailModel", "getPostDetail success postInfo: " + r4, new Object[0]);
            b r5 = this.a;
            if (r5 == null) goto L6;
            r5.b(r4);
            return;
        }
    }

    static {
        b = new a(null);
    }

    public o() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        com.yy.hiyo.bbs.base.service.g r1 = (com.yy.hiyo.bbs.base.service.g) r0.U(com.yy.hiyo.bbs.base.service.g.class);
    L6:
        this.a = r1;
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void a(@NotNull String r3, @Nullable m0 r4, @NotNull com.yy.hiyo.bbs.base.callback.b r5) {
        Intrinsics.checkNotNullParameter(r3, "postId");
        Intrinsics.checkNotNullParameter(r5, "callback");
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.bbs.base.service.g r1 = (com.yy.hiyo.bbs.base.service.g) r0.U(com.yy.hiyo.bbs.base.service.g.class);
        if (r1 == null) goto L9;
        r1.Fj(r3, r4, r5);
        return;
    L9:
        return;
    }

    public final void b(@NotNull String r4, @Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.a r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        com.yy.base.logger.m.l("PostDetailModel", "getFullText", new Object[0]);
        HttpUtil.httpReq(r4, null, 1, new c(r5));
    }

    public final void c(@Nullable String r3, @Nullable com.yy.hiyo.bbs.base.callback.d r4) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.bbs.base.service.g r1 = (com.yy.hiyo.bbs.base.service.g) r0.U(com.yy.hiyo.bbs.base.service.g.class);
        if (r1 == null) goto L9;
        r1.uD(r3, r4);
        return;
    L9:
        return;
    }

    public final void d(@NotNull String r2, @NotNull com.yy.hiyo.proto.r.d r3, @Nullable com.yy.appbase.common.f<d0> r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "postId");
        Intrinsics.checkNotNullParameter(r3, "page");
        com.yy.hiyo.bbs.base.service.g r0 = (com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class);
        if (r0 == null) goto L6;
        r0.xw(r2, r3, r4, r5);
        return;
    }

    public final void e(@NotNull String r4, @Nullable b r5) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        com.yy.base.logger.m.l("PostDetailModel", "getPostDetail postId: " + r4, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.hz(r4, new d(r5));
        return;
    }

    @Nullable
    public final c1 f(int r6) {
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        c1 r1 = null;
        if (r0 == null) goto L7;
        LiveData<com.yy.hiyo.bbs.base.bean.b> r2 = r0.w1();
        if (r2 == null) goto L7;
        com.yy.hiyo.bbs.base.bean.b r3 = r2.f();
    L9:
        if (r3 != null) goto L14;
        com.yy.base.logger.m.l("PostDetailModel", "getVideoConf cache empty, from = " + r6, new Object[0]);
        com.yy.hiyo.bbs.base.service.g r7 = this.a;
        if (r7 == null) goto L13;
        r7.mc(null, false);
    L13:
        return null;
    L14:
        SparseArray<c1> r4 = r3.y();
        if (r4 == null) goto L17;
        r1 = r4.get(r6);
    L17:
        com.yy.base.logger.m.l("PostDetailModel", "getVideoConf from = " + r6 + ", config = " + r1, new Object[0]);
        return r1;
    L7:
        r3 = null;
        goto L9
    }

    public final void g(@NotNull String r3, boolean r4, @Nullable m0 r5, @NotNull com.yy.hiyo.bbs.base.callback.l r6) {
        Intrinsics.checkNotNullParameter(r3, "postId");
        Intrinsics.checkNotNullParameter(r6, "callback");
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.bbs.base.service.g r1 = (com.yy.hiyo.bbs.base.service.g) r0.U(com.yy.hiyo.bbs.base.service.g.class);
        if (r1 == null) goto L9;
        r1.pe(r3, r4, r5, r6);
        return;
    L9:
        return;
    }

    public final void h(int r8, @Nullable String r9, @Nullable Long r10, @Nullable String r11, @Nullable String r12, @Nullable com.yy.hiyo.bbs.base.callback.s r13) {
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.Ma(r8, r9, r10, r11, r12, r13);
        return;
    }

    public final void i(@NotNull BasePostInfo r5, @NotNull String r6, @Nullable BasePostInfo r7, @NotNull com.yy.hiyo.bbs.base.callback.r r8, @NotNull List<com.yy.hiyo.bbs.base.bean.a> r9, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r5, "postInfo");
        Intrinsics.checkNotNullParameter(r6, "text");
        Intrinsics.checkNotNullParameter(r8, "callback");
        Intrinsics.checkNotNullParameter(r9, "atUserList");
        p0.a r0 = p0.j.a();
        Long r1 = r5.getCreatorUid();
        Intrinsics.e(r1);
        long r2 = r1.longValue();
        String r3 = r5.getCreatorNick();
        Intrinsics.e(r3);
        p0.a r4 = r0.p(r2, r3);
        String r12 = r5.getPostId();
        Intrinsics.e(r12);
        p0.a r13 = r4.m(r12).a(CommonExtensionsKt.A(r5.getActivityId()));
        String r14 = r5.getRootId();
        Intrinsics.e(r14);
        p0.a r15 = r13.o(r14).q(r6, r9, r10);
        m0 r16 = new m0();
        if (r7 == null) goto L6;
        String r17 = r7.getToken();
        if (r17 == null) goto L6;
    L7:
        r16.j(r17);
        r16.f(1);
        p0.a r18 = r15.d(r16);
        if (r7 != null) goto L10;
        r7 = r5;
    L10:
        b1.a.j0(1, r7, r5, r11);
        Integer r19 = r5.getPostType();
        if (r19 != null) goto L14;
    L18:
        Integer r20 = r5.getPostType();
        if (r20 != null) goto L22;
    L27:
        Integer r21 = r5.getPostType();
        if (r21 != null) goto L31;
    L35:
        c0 r22 = ServiceManagerProxy.d();
        Intrinsics.e(r22);
        ((com.yy.hiyo.bbs.base.service.g) r22.U(com.yy.hiyo.bbs.base.service.g.class)).Ty(r18.b(), r8);
        return;
    L31:
        if (r21.intValue() != 4) goto L35;
        if ((r5 instanceof CommentReplyReplyPostInfo) == false) goto L35;
        String r23 = ((CommentReplyReplyPostInfo) r5).getCommentId();
    L26:
        Intrinsics.e(r23);
        r18.c(r23).n(4);
        goto L35
    L22:
        if (r20.intValue() != 3) goto L27;
        if ((r5 instanceof CommentReplyPostInfo) == false) goto L35;
        r23 = r5.getParentId();
        goto L26
    L14:
        if (r19.intValue() != 2) goto L18;
        if (r5.getPostId() == null) goto L35;
        String r24 = r5.getPostId();
        Intrinsics.e(r24);
        r18.c(r24).n(3);
    L6:
        r17 = "";
        goto L7
    }

    public final void j(@NotNull BasePostInfo r5, @NotNull String r6, @NotNull com.yy.hiyo.bbs.base.callback.r r7, @NotNull List<com.yy.hiyo.bbs.base.bean.a> r8, int r9, int r10) {
        Intrinsics.checkNotNullParameter(r5, "postInfo");
        Intrinsics.checkNotNullParameter(r6, "text");
        Intrinsics.checkNotNullParameter(r7, "callback");
        Intrinsics.checkNotNullParameter(r8, "atUserList");
        b1.a.j0(1, r5, r5, r10);
        p0.a r11 = p0.j.a();
        Long r0 = r5.getCreatorUid();
        Intrinsics.e(r0);
        long r2 = r0.longValue();
        String r1 = r5.getCreatorNick();
        Intrinsics.e(r1);
        p0.a r12 = r11.p(r2, r1);
        String r3 = r5.getPostId();
        Intrinsics.e(r3);
        p0.a r13 = r12.m(r3).a(CommonExtensionsKt.A(r5.getActivityId()));
        String r4 = r5.getParentId();
        Intrinsics.e(r4);
        p0.a r14 = r13.o(r4).q(r6, r8, r9).n(2);
        m0 r15 = new m0();
        r15.j(r5.getToken());
        r15.f(1);
        p0 r16 = r14.d(r15).b();
        c0 r17 = ServiceManagerProxy.d();
        Intrinsics.e(r17);
        ((com.yy.hiyo.bbs.base.service.g) r17.U(com.yy.hiyo.bbs.base.service.g.class)).Ty(r16, r7);
    }

    public final void k(@NotNull com.yy.hiyo.proto.r.d r3, @NotNull String r4, int r5, @NotNull com.yy.hiyo.bbs.base.callback.t r6) {
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "postId");
        Intrinsics.checkNotNullParameter(r6, "callback");
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((com.yy.hiyo.bbs.base.service.g) r0.U(com.yy.hiyo.bbs.base.service.g.class)).aM(r4, r5, r3, r6);
    }
}
