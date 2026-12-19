package com.yy.hiyo.bbs.bussiness.post.postmore;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.data.BBSBlockBean;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.bbs.base.bean.ChannelPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PostMoreManager {

    @NotNull
    private final Context a;

    @NotNull
    private BasePostInfo b;
    private final int c;
    private final int d;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.post.postitem.e e;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h f;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postmore.a g;
    private int h;
    private boolean i;
    private boolean j;

    @Nullable
    private ChannelPostInfo k;
    private boolean l;

    @NotNull
    private final e m;

    public static final class a implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ PostMoreManager a;

        a(PostMoreManager r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            ToastUtils.m(this.a.n0(), R.string.channel_post_toast_digest_fail, 0);
        }

        public void a(@Nullable Boolean r10, @NotNull Object... r11) {
            Intrinsics.checkNotNullParameter(r11, "ext");
            ToastUtils.m(this.a.n0(), R.string.channel_post_toast_digest_suc, 0);
            BasePostInfo r12 = this.a.o0();
            BasePostInfo.b r1 = this.a.o0().getExtData();
            String r8 = "";
            if (r1 == null) goto L8;
            String r2 = r1.a();
            if (r2 == null) goto L8;
            String r3 = r2;
        L9:
            BasePostInfo.b r4 = this.a.o0().getExtData();
            if (r4 == null) goto L15;
            String r5 = r4.b();
            if (r5 == null) goto L15;
            String r6 = r5;
        L16:
            BasePostInfo.b r7 = this.a.o0().getExtData();
            if (r7 == null) goto L19;
            boolean r9 = r7.g();
        L20:
            BasePostInfo.b r13 = this.a.o0().getExtData();
            if (r13 == null) goto L23;
            boolean r14 = r13.d();
        L24:
            BasePostInfo.b r15 = this.a.o0().getExtData();
            if (r15 == null) goto L27;
            boolean r16 = r15.f();
        L28:
            r12.setExtData(new BasePostInfo.b(r3, r6, r9, r14, true, r16));
            com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r17 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
            ChannelPostInfo r18 = PostMoreManager.I(this.a);
            if (r18 == null) goto L32;
            String r19 = r18.getMyChannelId();
            if (r19 == null) goto L32;
        L33:
            String r0 = this.a.o0().getPostId();
            if (r0 != null) goto L36;
            r0 = "";
        L36:
            r17.q("3", r19, r0);
            com.yy.framework.core.z r110 = com.yy.framework.core.z.i();
            int r111 = com.yy.hiyo.bbs.a1.a.b();
            String r20 = this.a.o0().getPostId();
            if (r20 == null) goto L40;
            r8 = r20;
        L40:
            r110.l(com.yy.framework.core.y.b(r111, r8));
            return;
        L32:
            r19 = "";
            goto L33
        L27:
            r16 = false;
            goto L28
        L23:
            r14 = false;
            goto L24
        L19:
            r9 = false;
        L15:
            r6 = "";
        L8:
            r3 = "";
            goto L9
        }
    }

    public static final class b implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ PostMoreManager a;

        public static final class a implements com.yy.appbase.callback.b<Boolean> {
            final /* synthetic */ PostMoreManager a;

            a(PostMoreManager r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                ToastUtils.q(this.a.n0(), r2, 0);
            }

            public void a(@Nullable Boolean r9, @NotNull Object... r10) {
                Intrinsics.checkNotNullParameter(r10, "ext");
                ToastUtils.q(this.a.n0(), com.yy.base.utils.x0.k(R.string.set_post_digest_success), 0);
                com.yy.framework.core.z r11 = com.yy.framework.core.z.i();
                int r12 = com.yy.hiyo.bbs.a1.a.j();
                String r1 = this.a.o0().getPostId();
                if (r1 != null) goto L5;
                r1 = "";
            L5:
                r11.l(com.yy.framework.core.y.b(r12, r1));
                BasePostInfo r13 = this.a.o0();
                BasePostInfo.b r2 = this.a.o0().getExtData();
                if (r2 == null) goto L8;
                boolean r4 = r2.g();
            L9:
                BasePostInfo.b r3 = this.a.o0().getExtData();
                if (r3 == null) goto L12;
                boolean r5 = r3.d();
            L13:
                BasePostInfo.b r6 = this.a.o0().getExtData();
                if (r6 == null) goto L16;
                boolean r7 = r6.c();
            L17:
                BasePostInfo.b r8 = this.a.o0().getExtData();
                if (r8 == null) goto L20;
                boolean r14 = r8.f();
            L21:
                r13.setExtData(new BasePostInfo.b("https://o-static.ihago.net/ikxd/c4885a24d29f5d2e2508fcd5ca646c4c/i-c-o-n-_-jing-hua-tie.png", "精华帖", r4, r5, r7, r14));
                return;
            L20:
                r14 = false;
                goto L21
            L16:
                r7 = false;
                goto L17
            L12:
                r5 = false;
                goto L13
            L8:
                r4 = false;
                goto L9
            }
        }

        b(PostMoreManager r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.hiyo.bbs.bussiness.post.postitem.e r0 = PostMoreManager.M(this.a);
            String r1 = this.a.o0().getPostId();
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            r0.c(r1, new a(this.a));
        }
    }

    public static final class c implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ PostMoreManager a;

        public static final class a implements com.yy.hiyo.bbs.base.callback.b {
            final /* synthetic */ PostMoreManager a;

            a(PostMoreManager r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.base.callback.b
            public void onFail(int r2, @Nullable String r3) {
                com.yy.base.logger.m.l("BasePost", "deletePost fail code: " + r2, new Object[0]);
                ToastUtils.l(this.a.n0(), R.string.toast_delete_failed);
            }

            @Override // com.yy.hiyo.bbs.base.callback.b
            public void onSuccess(@Nullable String r4) {
                com.yy.base.logger.m.l("BasePost", "deletePost success postId: " + r4, new Object[0]);
                ToastUtils.l(this.a.n0(), R.string.toast_delete_success);
                if (com.yy.base.utils.r.e(r4) == true) goto L7;
                com.yy.hiyo.bbs.bussiness.post.postmore.a r0 = PostMoreManager.N(this.a);
                if (r0 == null) goto L7;
                Intrinsics.e(r4);
                r0.a(r4);
            L7:
                com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.bbs.a1.a.i(), r4));
            }
        }

        c(PostMoreManager r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.hiyo.bbs.base.bean.m0 r0 = new com.yy.hiyo.bbs.base.bean.m0();
            PostMoreManager r1 = this.a;
            r0.j(r1.o0().getToken());
            r0.f(r1.m0());
            com.yy.hiyo.bbs.bussiness.post.postitem.e r2 = PostMoreManager.M(this.a);
            String r3 = this.a.o0().getPostId();
            Intrinsics.e(r3);
            r2.d(r3, r0, new a(this.a));
            com.yy.hiyo.bbs.b1.a.o0(this.a.m0(), this.a.o0(), PostMoreManager.L(this.a), PostMoreManager.K(this.a));
        }
    }

    public static final class d implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ PostMoreManager a;

        public static final class a implements com.yy.appbase.callback.b<Boolean> {
            final /* synthetic */ PostMoreManager a;

            a(PostMoreManager r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
                Intrinsics.checkNotNullParameter(r4, "ext");
                ToastUtils.q(this.a.n0(), "失败:" + r3, 0);
            }

            public void a(@Nullable Boolean r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                ToastUtils.q(this.a.n0(), "成功", 0);
                com.yy.framework.core.z r4 = com.yy.framework.core.z.i();
                int r5 = com.yy.hiyo.bbs.a1.a.k();
                String r0 = this.a.o0().getPostId();
                if (r0 != null) goto L5;
                r0 = "";
            L5:
                r4.l(com.yy.framework.core.y.b(r5, r0));
            }
        }

        d(PostMoreManager r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.hiyo.bbs.bussiness.post.postitem.e r0 = PostMoreManager.M(this.a);
            String r1 = this.a.o0().getPostId();
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            r0.e(r1, new a(this.a));
        }
    }

    public static final class e implements com.yy.hiyo.bbs.base.callback.s {
        final /* synthetic */ PostMoreManager a;

        e(PostMoreManager r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.s
        public void onFail(int r2, @Nullable String r3) {
            com.yy.base.logger.m.l("BasePost", "reportPost fail code: " + r2, new Object[0]);
            ToastUtils.l(this.a.n0(), R.string.tips_post_report_fail);
        }

        @Override // com.yy.hiyo.bbs.base.callback.s
        public void onSuccess() {
            com.yy.appbase.ui.dialog.n0 r0 = new com.yy.appbase.ui.dialog.n0(R.drawable.img_im_report_success);
            com.yy.framework.core.ui.dialog.frame.h r1 = PostMoreManager.J(this.a);
            Intrinsics.e(r1);
            r1.y(r0);
            String r2 = "";
            if (PostMoreManager.P(this.a) == false) goto L15;
            com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r3 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
            ChannelPostInfo r4 = PostMoreManager.I(this.a);
            if (r4 == null) goto L8;
            String r5 = r4.getMyChannelId();
            if (r5 == null) goto L8;
        L9:
            String r6 = this.a.o0().getPostId();
            if (r6 == null) goto L13;
            r2 = r6;
        L13:
            r3.q("6", r5, r2);
            PostMoreManager.R(this.a, false);
            return;
        L8:
            r5 = "";
            goto L9
        L15:
            if (PostMoreManager.O(this.a) == false) goto L28;
            com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r7 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
            ChannelPostInfo r8 = PostMoreManager.I(this.a);
            if (r8 == null) goto L20;
            String r9 = r8.getMyChannelId();
            if (r9 == null) goto L20;
        L21:
            String r10 = this.a.o0().getPostId();
            if (r10 == null) goto L25;
            r2 = r10;
        L25:
            r7.q("7", r9, r2);
            PostMoreManager.Q(this.a, false);
            return;
        L20:
            r9 = "";
            goto L21
        }
    }

    public static final class f implements com.yy.hiyo.bbs.base.callback.b {
        final /* synthetic */ PostMoreManager a;

        f(PostMoreManager r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.b
        public void onFail(int r2, @Nullable String r3) {
            com.yy.base.logger.m.l("BasePost", "removeChannelPost fail code: " + r2, new Object[0]);
            ToastUtils.l(this.a.n0(), R.string.channel_post_remove_fail);
        }

        @Override // com.yy.hiyo.bbs.base.callback.b
        public void onSuccess(@Nullable String r5) {
            com.yy.base.logger.m.l("BasePost", "removeChannelPost success postId: " + r5, new Object[0]);
            ToastUtils.l(this.a.n0(), R.string.channel_post_remove_suc);
            com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r6 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
            ChannelPostInfo r0 = PostMoreManager.I(this.a);
            String r1 = "";
            if (r0 == null) goto L6;
            String r2 = r0.getMyChannelId();
            if (r2 == null) goto L6;
        L7:
            String r3 = this.a.o0().getPostId();
            if (r3 != null) goto L10;
            r3 = "";
        L10:
            r6.q("5", r2, r3);
            com.yy.framework.core.z r7 = com.yy.framework.core.z.i();
            int r4 = com.yy.hiyo.bbs.a1.a.e();
            String r8 = this.a.o0().getPostId();
            if (r8 == null) goto L14;
            r1 = r8;
        L14:
            r7.l(com.yy.framework.core.y.b(r4, r1));
            return;
        L6:
            r2 = "";
            goto L7
        }
    }

    public static final class g implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ PostMoreManager a;

        g(PostMoreManager r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            ToastUtils.m(this.a.n0(), R.string.channel_post_remove_digest_fail, 0);
        }

        public void a(@Nullable Boolean r10, @NotNull Object... r11) {
            Intrinsics.checkNotNullParameter(r11, "ext");
            ToastUtils.m(this.a.n0(), R.string.channel_post_remove_digest_suc, 0);
            BasePostInfo r12 = this.a.o0();
            BasePostInfo.b r1 = this.a.o0().getExtData();
            String r8 = "";
            if (r1 == null) goto L8;
            String r2 = r1.a();
            if (r2 == null) goto L8;
            String r3 = r2;
        L9:
            BasePostInfo.b r4 = this.a.o0().getExtData();
            if (r4 == null) goto L15;
            String r5 = r4.b();
            if (r5 == null) goto L15;
            String r6 = r5;
        L16:
            BasePostInfo.b r7 = this.a.o0().getExtData();
            if (r7 == null) goto L19;
            boolean r9 = r7.g();
        L20:
            BasePostInfo.b r13 = this.a.o0().getExtData();
            if (r13 == null) goto L23;
            boolean r14 = r13.d();
        L24:
            BasePostInfo.b r15 = this.a.o0().getExtData();
            if (r15 == null) goto L27;
            boolean r16 = r15.f();
        L28:
            r12.setExtData(new BasePostInfo.b(r3, r6, r9, r14, false, r16));
            com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r17 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
            ChannelPostInfo r18 = PostMoreManager.I(this.a);
            if (r18 == null) goto L32;
            String r19 = r18.getMyChannelId();
            if (r19 == null) goto L32;
        L33:
            String r0 = this.a.o0().getPostId();
            if (r0 != null) goto L36;
            r0 = "";
        L36:
            r17.q("4", r19, r0);
            com.yy.framework.core.z r110 = com.yy.framework.core.z.i();
            int r111 = com.yy.hiyo.bbs.a1.a.c();
            String r20 = this.a.o0().getPostId();
            if (r20 == null) goto L40;
            r8 = r20;
        L40:
            r110.l(com.yy.framework.core.y.b(r111, r8));
            return;
        L32:
            r19 = "";
            goto L33
        L27:
            r16 = false;
            goto L28
        L23:
            r14 = false;
            goto L24
        L19:
            r9 = false;
        L15:
            r6 = "";
        L8:
            r3 = "";
            goto L9
        }
    }

    public static final class h implements com.yy.hiyo.bbs.base.callback.n {
        final /* synthetic */ PostMoreManager a;

        h(PostMoreManager r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.n
        public void onFail(int r2, @Nullable String r3) {
            ToastUtils.m(this.a.n0(), R.string.channel_post_remove_top_fail, 0);
        }

        @Override // com.yy.hiyo.bbs.base.callback.n
        public void onSuccess() {
            ToastUtils.m(this.a.n0(), R.string.channel_post_remove_top_suc, 0);
            BasePostInfo r0 = this.a.o0();
            BasePostInfo.b r3 = this.a.o0().getExtData();
            String r10 = "";
            if (r3 == null) goto L8;
            String r4 = r3.a();
            if (r4 == null) goto L8;
            String r5 = r4;
        L9:
            BasePostInfo.b r6 = this.a.o0().getExtData();
            if (r6 == null) goto L15;
            String r7 = r6.b();
            if (r7 == null) goto L15;
            String r8 = r7;
        L16:
            BasePostInfo.b r9 = this.a.o0().getExtData();
            if (r9 == null) goto L19;
            boolean r11 = r9.g();
        L20:
            BasePostInfo.b r12 = this.a.o0().getExtData();
            if (r12 == null) goto L23;
            boolean r13 = r12.c();
        L24:
            BasePostInfo.b r14 = this.a.o0().getExtData();
            if (r14 == null) goto L27;
            boolean r15 = r14.f();
        L28:
            r0.setExtData(new BasePostInfo.b(r5, r8, r11, false, r13, r15));
            com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r1 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
            ChannelPostInfo r2 = PostMoreManager.I(this.a);
            if (r2 == null) goto L32;
            String r16 = r2.getMyChannelId();
            if (r16 == null) goto L32;
        L33:
            String r17 = this.a.o0().getPostId();
            if (r17 != null) goto L36;
            r17 = "";
        L36:
            r1.q("2", r16, r17);
            com.yy.framework.core.z r18 = com.yy.framework.core.z.i();
            int r19 = com.yy.hiyo.bbs.a1.a.g();
            String r20 = this.a.o0().getPostId();
            if (r20 == null) goto L40;
            r10 = r20;
        L40:
            r18.l(com.yy.framework.core.y.b(r19, r10));
            return;
        L32:
            r16 = "";
            goto L33
        L27:
            r15 = false;
            goto L28
        L23:
            r13 = false;
            goto L24
        L19:
            r11 = false;
        L15:
            r8 = "";
        L8:
            r5 = "";
            goto L9
        }
    }

    public static final class i implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ boolean a;
        final /* synthetic */ PostMoreManager b;
        final /* synthetic */ String c;

        public static final class a implements com.yy.hiyo.bbs.base.callback.n {
            final /* synthetic */ PostMoreManager a;

            a(PostMoreManager r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.base.callback.n
            public void onFail(int r3, @Nullable String r4) {
                ToastUtils.q(this.a.n0(), "失败:" + r4, 0);
            }

            @Override // com.yy.hiyo.bbs.base.callback.n
            public void onSuccess() {
                ToastUtils.q(this.a.n0(), "成功", 0);
            }
        }

        public static final class b implements com.yy.hiyo.bbs.base.callback.n {
            final /* synthetic */ PostMoreManager a;

            b(PostMoreManager r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.base.callback.n
            public void onFail(int r3, @Nullable String r4) {
                ToastUtils.q(this.a.n0(), "失败:" + r4, 0);
            }

            @Override // com.yy.hiyo.bbs.base.callback.n
            public void onSuccess() {
                ToastUtils.q(this.a.n0(), "成功", 0);
            }
        }

        i(boolean r1, PostMoreManager r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            if (this.a == false) goto L5;
            PostMoreManager.M(this.b).q(this.c, new a(this.b));
            return;
        L5:
            PostMoreManager.M(this.b).o(this.c, new b(this.b));
        }
    }

    public static final class j implements com.yy.hiyo.bbs.base.callback.n {
        final /* synthetic */ PostMoreManager a;

        j(PostMoreManager r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.n
        public void onFail(int r2, @Nullable String r3) {
            ToastUtils.m(this.a.n0(), R.string.channel_post_top_fail, 0);
        }

        @Override // com.yy.hiyo.bbs.base.callback.n
        public void onSuccess() {
            ToastUtils.m(this.a.n0(), R.string.channel_post_top_suc, 0);
            BasePostInfo r0 = this.a.o0();
            BasePostInfo.b r3 = this.a.o0().getExtData();
            String r10 = "";
            if (r3 == null) goto L8;
            String r4 = r3.a();
            if (r4 == null) goto L8;
            String r5 = r4;
        L9:
            BasePostInfo.b r6 = this.a.o0().getExtData();
            if (r6 == null) goto L15;
            String r7 = r6.b();
            if (r7 == null) goto L15;
            String r8 = r7;
        L16:
            BasePostInfo.b r9 = this.a.o0().getExtData();
            if (r9 == null) goto L19;
            boolean r11 = r9.g();
        L20:
            BasePostInfo.b r12 = this.a.o0().getExtData();
            if (r12 == null) goto L23;
            boolean r13 = r12.c();
        L24:
            BasePostInfo.b r14 = this.a.o0().getExtData();
            if (r14 == null) goto L27;
            boolean r15 = r14.f();
        L28:
            r0.setExtData(new BasePostInfo.b(r5, r8, r11, true, r13, r15));
            com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r1 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
            ChannelPostInfo r2 = PostMoreManager.I(this.a);
            if (r2 == null) goto L32;
            String r16 = r2.getMyChannelId();
            if (r16 == null) goto L32;
        L33:
            String r17 = this.a.o0().getPostId();
            if (r17 != null) goto L36;
            r17 = "";
        L36:
            r1.q("1", r16, r17);
            com.yy.framework.core.z r18 = com.yy.framework.core.z.i();
            int r19 = com.yy.hiyo.bbs.a1.a.f();
            String r20 = this.a.o0().getPostId();
            if (r20 == null) goto L40;
            r10 = r20;
        L40:
            r18.l(com.yy.framework.core.y.b(r19, r10));
            return;
        L32:
            r16 = "";
            goto L33
        L27:
            r15 = false;
            goto L28
        L23:
            r13 = false;
            goto L24
        L19:
            r11 = false;
        L15:
            r8 = "";
        L8:
            r5 = "";
            goto L9
        }
    }

    public static final class k implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ boolean a;
        final /* synthetic */ PostMoreManager b;
        final /* synthetic */ String c;

        public static final class a implements com.yy.hiyo.bbs.base.callback.n {
            final /* synthetic */ PostMoreManager a;

            a(PostMoreManager r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.base.callback.n
            public void onFail(int r3, @Nullable String r4) {
                ToastUtils.q(this.a.n0(), "失败:" + r4, 0);
            }

            @Override // com.yy.hiyo.bbs.base.callback.n
            public void onSuccess() {
                ToastUtils.q(this.a.n0(), "成功", 0);
            }
        }

        public static final class b implements com.yy.hiyo.bbs.base.callback.n {
            final /* synthetic */ PostMoreManager a;

            b(PostMoreManager r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.base.callback.n
            public void onFail(int r3, @Nullable String r4) {
                ToastUtils.q(this.a.n0(), "失败:" + r4, 0);
            }

            @Override // com.yy.hiyo.bbs.base.callback.n
            public void onSuccess() {
                ToastUtils.q(this.a.n0(), "成功", 0);
            }
        }

        k(boolean r1, PostMoreManager r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            if (this.a == false) goto L5;
            PostMoreManager.M(this.b).r(this.c, new a(this.b));
            return;
        L5:
            PostMoreManager.M(this.b).t(this.c, new b(this.b));
        }
    }

    public static final class l implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ View.OnClickListener a;

        l(View.OnClickListener r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            this.a.onClick(null);
        }
    }

    public PostMoreManager(@NotNull Context r2, @NotNull BasePostInfo r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mInfo");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = new com.yy.hiyo.bbs.bussiness.post.postitem.e();
        this.h = -1;
        this.m = new e(this);
    }

    public static /* synthetic */ void A(PostMoreManager r0) {
        d0(r0);
    }

    private static final void A0(PostMoreManager r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.e r5 = r3.e;
        ChannelPostInfo r0 = r3.k;
        String r1 = "";
        if (r0 == null) goto L6;
        String r2 = r0.getMyChannelId();
        if (r2 == null) goto L6;
    L7:
        String r6 = r3.b.getPostId();
        if (r6 == null) goto L11;
        r1 = r6;
    L11:
        r5.p(r2, r1, new j(r3));
        return;
    L6:
        r2 = "";
        goto L7
    }

    public static /* synthetic */ void B(BasePostInfo r0, PostMoreManager r1) {
        S0(r0, r1);
    }

    public static /* synthetic */ void C(PostMoreManager r0) {
        h0(r0);
    }

    public static /* synthetic */ void D(BasePostInfo r0, PostMoreManager r1) {
        U0(r0, r1);
    }

    private final void D0(String r3, boolean r4) {
        if (this.f != null) goto L5;
        this.f = new com.yy.framework.core.ui.dialog.frame.h(this.a);
    L5:
        if (r4 == false) goto L7;
        String r0 = "Confirm stick Post on Activity Page";
    L8:
        com.yy.appbase.ui.dialog.f0 r5 = new com.yy.appbase.ui.dialog.f0.e().e(r0).c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new k(r4, this, r3)).a();
        com.yy.framework.core.ui.dialog.frame.h r6 = this.f;
        if (r6 == null) goto L12;
        r6.x(r5);
        return;
    L12:
        return;
    L7:
        r0 = "Confirm stick to top";
        goto L8
    }

    public static /* synthetic */ void E(BasePostInfo r0, PostMoreManager r1) {
        R0(r0, r1);
    }

    static /* synthetic */ void E0(PostMoreManager r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.D0(r1, r2);
    }

    public static /* synthetic */ void F(BasePostInfo r0, PostMoreManager r1) {
        Z0(r0, r1);
    }

    private final void F0(int r2, View.OnClickListener r3) {
        com.yy.appbase.ui.dialog.f0 r4 = new com.yy.appbase.ui.dialog.f0.e().e(com.yy.base.utils.x0.k(r2)).c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new l(r3)).a();
        l0().x(r4);
    }

    public static /* synthetic */ void G(PostMoreManager r0) {
        k0(r0);
    }

    public static final /* synthetic */ void H(PostMoreManager r0, boolean r1) {
        r0.W(r1);
    }

    private static final void H0(PostMoreManager r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Z();
    }

    public static final /* synthetic */ ChannelPostInfo I(PostMoreManager r0) {
        return r0.k;
    }

    private static final void I0(PostMoreManager r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.U();
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h J(PostMoreManager r0) {
        return r0.f;
    }

    private static final void J0(BasePostInfo r8, PostMoreManager r9) {
        Intrinsics.checkNotNullParameter(r8, "$mInfo");
        Intrinsics.checkNotNullParameter(r9, "this$0");
        if (com.yy.base.utils.r.e(r8.getPostId()) == true) goto L6;
        r9.e.m(33, r8.getPostId(), r8.getCreatorUid(), r8.getCreatorNick(), r8.getCreatorAvatar(), r9.m);
        return;
    }

    public static final /* synthetic */ int K(PostMoreManager r0) {
        return r0.d;
    }

    private static final void K0(BasePostInfo r8, PostMoreManager r9) {
        Intrinsics.checkNotNullParameter(r8, "$mInfo");
        Intrinsics.checkNotNullParameter(r9, "this$0");
        if (com.yy.base.utils.r.e(r8.getPostId()) == true) goto L10;
        com.yy.hiyo.bbs.bussiness.post.postitem.e r1 = r9.e;
        String r2 = r8.getPostId();
        Long r3 = r8.getCreatorUid();
        String r4 = r8.getCreatorNick();
        String r5 = r8.getCreatorAvatar();
        VideoSectionInfo r10 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r8);
        if (r10 == null) goto L7;
        String r11 = r10.getMUrl();
    L8:
        r1.n(r2, r3, r4, r5, r11, r9.m);
        return;
    L7:
        r11 = null;
        goto L8
    }

    public static final /* synthetic */ int L(PostMoreManager r0) {
        return r0.h;
    }

    private static final void L0(PostMoreManager r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        X(r3, false, 1, null);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postitem.e M(PostMoreManager r0) {
        return r0.e;
    }

    private static final void M0(PostMoreManager r2, BasePostInfo r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$mInfo");
        Long r4 = r3.getCreatorUid();
        Intrinsics.e(r4);
        r2.V(r4.longValue());
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postmore.a N(PostMoreManager r0) {
        return r0.g;
    }

    private static final void N0(PostMoreManager r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a1();
    }

    public static final /* synthetic */ boolean O(PostMoreManager r0) {
        return r0.j;
    }

    private static final void O0(PostMoreManager r3, BasePostInfo r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$mInfo");
        r3.v0();
        com.yy.hiyo.bbs.b1 r0 = com.yy.hiyo.bbs.b1.a;
        String r1 = r4.getPostId();
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        int r5 = r3.c;
        String r6 = r4.getToken();
        if (r6 == null) goto L9;
        r2 = r6;
    L9:
        r0.B0(r1, r5, r2);
    }

    public static final /* synthetic */ boolean P(PostMoreManager r0) {
        return r0.i;
    }

    private static final void P0(PostMoreManager r3, BasePostInfo r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$mInfo");
        i0.a.b(r3.e, r4, r3.a, r3.l0());
        com.yy.hiyo.bbs.b1.a.z0(r4, "4");
    }

    public static final /* synthetic */ void Q(PostMoreManager r0, boolean r1) {
        r0.j = r1;
    }

    private static final void Q0(PostMoreManager r3, BasePostInfo r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$mInfo");
        i0.a.a(r3.e, r4, r3.a, r3.l0());
        com.yy.hiyo.bbs.b1.a.z0(r4, "3");
    }

    public static final /* synthetic */ void R(PostMoreManager r0, boolean r1) {
        r0.i = r1;
    }

    private static final void R0(BasePostInfo r3, PostMoreManager r4) {
        Intrinsics.checkNotNullParameter(r3, "$mInfo");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (com.yy.base.utils.r.e(r3.getPostId()) == true) goto L6;
        i0.a.c(r4.e, r3, r4.a, r4.l0());
        com.yy.hiyo.bbs.b1.a.z0(r3, "8");
        return;
    }

    private final void S() {
        F0(R.string.channel_post_dialog_digest_content, new i1(this));
    }

    private static final void S0(BasePostInfo r3, PostMoreManager r4) {
        Intrinsics.checkNotNullParameter(r3, "$mInfo");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (com.yy.base.utils.r.e(r3.getPostId()) == true) goto L6;
        String r5 = r3.getPostId();
        Intrinsics.e(r5);
        E0(r4, r5, false, 2, null);
        return;
    }

    private static final void T(PostMoreManager r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.e r5 = r3.e;
        ChannelPostInfo r0 = r3.k;
        String r1 = "";
        if (r0 == null) goto L6;
        String r2 = r0.getMyChannelId();
        if (r2 == null) goto L6;
    L7:
        String r6 = r3.b.getPostId();
        if (r6 == null) goto L11;
        r1 = r6;
    L11:
        r5.b(r2, r1, new a(r3));
        return;
    L6:
        r2 = "";
        goto L7
    }

    private static final void T0(BasePostInfo r3, PostMoreManager r4) {
        Intrinsics.checkNotNullParameter(r3, "$mInfo");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (com.yy.base.utils.r.e(r3.getPostId()) == true) goto L6;
        String r5 = r3.getPostId();
        Intrinsics.e(r5);
        x0(r4, r5, false, 2, null);
        return;
    }

    private final void U() {
        com.yy.appbase.ui.dialog.f0 r0 = new com.yy.appbase.ui.dialog.f0.e().e("Confirm add to digest").c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new b(this)).a();
        l0().x(r0);
    }

    private static final void U0(BasePostInfo r1, PostMoreManager r2) {
        Intrinsics.checkNotNullParameter(r1, "$mInfo");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.r.e(r1.getPostId()) == true) goto L6;
        r2.Y();
        return;
    }

    private final void V(long r4) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r0.U(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L9;
        r1.l3(r4, new PostMoreManager$blockPerson$1(this), PostMoreManager$blockPerson$2.INSTANCE);
        return;
    L9:
        return;
    }

    private static final void V0(BasePostInfo r1, PostMoreManager r2) {
        Intrinsics.checkNotNullParameter(r1, "$mInfo");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.r.e(r1.getPostId()) == true) goto L6;
        String r3 = r1.getPostId();
        Intrinsics.e(r3);
        r2.D0(r3, true);
        return;
    }

    private final void W(boolean r4) {
        com.yy.appbase.service.o r0 = (com.yy.appbase.service.o) ServiceManagerProxy.getService(com.yy.appbase.service.o.class);
        if (r0 == null) goto L5;
        com.yy.appbase.data.j r1 = r0.Pk(BBSBlockBean.class);
    L6:
        if (r1 == null) goto L8;
        BBSBlockBean r2 = new BBSBlockBean();
        String r3 = this.b.getPostId();
        Intrinsics.e(r3);
        r2.setPostId(r3);
        r1.U(r2, true);
    L8:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.bbs.a1.a.i(), this.b.getPostId()));
        if (r4 == false) goto L12;
        ToastUtils.n(com.yy.base.g.b, com.yy.base.utils.x0.k(R.string.tips_block_post_success));
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void W0(BasePostInfo r1, PostMoreManager r2) {
        Intrinsics.checkNotNullParameter(r1, "$mInfo");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.r.e(r1.getPostId()) == true) goto L6;
        String r3 = r1.getPostId();
        Intrinsics.e(r3);
        r2.w0(r3, true);
        return;
    }

    static /* synthetic */ void X(PostMoreManager r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.W(r1);
    }

    private static final void X0(BasePostInfo r3, PostMoreManager r4) {
        Intrinsics.checkNotNullParameter(r3, "$mInfo");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (com.yy.base.utils.r.e(r3.getPostId()) == true) goto L6;
        i0.a.c(r4.e, r3, r4.a, r4.l0());
        com.yy.hiyo.bbs.b1.a.z0(r3, "8");
        return;
    }

    private final void Y() {
        com.yy.appbase.ui.dialog.f0 r0 = new com.yy.appbase.ui.dialog.f0.e().e(com.yy.base.utils.x0.k(R.string.tip_post_delete_confirm)).c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new c(this)).a();
        com.yy.framework.core.ui.dialog.frame.h r1 = this.f;
        if (r1 == null) goto L6;
        r1.x(r0);
        return;
    }

    private static final void Y0(BasePostInfo r1, PostMoreManager r2) {
        Intrinsics.checkNotNullParameter(r1, "$mInfo");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.r.e(r1.getPostId()) == true) goto L6;
        r2.Y();
        return;
    }

    private final void Z() {
        com.yy.appbase.ui.dialog.f0 r0 = new com.yy.appbase.ui.dialog.f0.e().e("Confirm delete from digest").c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new d(this)).a();
        l0().x(r0);
    }

    private static final void Z0(BasePostInfo r8, PostMoreManager r9) {
        Intrinsics.checkNotNullParameter(r8, "$mInfo");
        Intrinsics.checkNotNullParameter(r9, "this$0");
        if (com.yy.base.utils.r.e(r8.getPostId()) == true) goto L6;
        r9.e.m(27, r8.getPostId(), r8.getCreatorUid(), r8.getCreatorNick(), r8.getCreatorAvatar(), r9.m);
        com.yy.hiyo.bbs.b1.a.G0(r9.c, r8, r9.h, r9.d);
        return;
    }

    public static /* synthetic */ void a(BasePostInfo r0, PostMoreManager r1) {
        J0(r0, r1);
    }

    private final void a0(ArrayList<com.yy.framework.core.ui.dialog.popmenu.a> r6) {
        ChannelPostInfo r0 = this.k;
        boolean r1 = true;
        if (r0 == null) goto L10;
        Integer r2 = r0.getMyChannelRole();
        if (r2 == null) goto L10;
        if (r2.intValue() != 10) goto L10;
        boolean r3 = true;
    L11:
        if (r3 == false) goto L22;
        ChannelPostInfo r4 = this.k;
        if (r4 == null) goto L20;
        Integer r5 = r4.getMyChannelPostOper();
        if (r5 == null) goto L20;
        if (r5.intValue() != 1) goto L20;
        boolean r7 = true;
    L21:
        if (r7 == false) goto L22;
    L32:
        BasePostInfo.b r8 = this.b.getExtData();
        if (r8 != null) goto L35;
    L37:
        r1 = false;
    L38:
        if (r1 == false) goto L40;
        int r9 = R.string.channel_post_oper_digest;
    L41:
        com.yy.framework.core.ui.dialog.popmenu.a r10 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(r9), new a1(this));
    L48:
        r6.add(r10);
        return;
    L40:
        r9 = R.string.channel_post_oper_digest_cancel;
        goto L41
    L35:
        if (r8.c() == true) goto L37;
    L20:
        r7 = false;
    L22:
        ChannelPostInfo r11 = this.k;
        if (r11 == null) goto L30;
        Integer r12 = r11.getMyChannelRole();
        if (r12 == null) goto L30;
        if (r12.intValue() != 15) goto L30;
        boolean r13 = true;
    L31:
        if (r13 == true) goto L32;
        Long r14 = this.b.getCreatorUid();
        long r15 = com.yy.appbase.account.b.n();
        if (r14 != null) goto L46;
    L47:
        r6.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_content_violation_report), new b1(this)));
        r10 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_copyright_infringement_report), new c1(this));
        goto L48
    L46:
        if (r14.longValue() != r15) goto L47;
        return;
    L30:
        r13 = false;
    L10:
        r3 = false;
        goto L11
    }

    private final void a1() {
        RelationInfo r1 = this.b.getRelation();
        if (r1 == null) goto L9;
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L9;
        com.yy.hiyo.relation.base.a r3 = (com.yy.hiyo.relation.base.a) r2.U(com.yy.hiyo.relation.base.a.class);
        if (r3 == null) goto L9;
        com.yy.hiyo.relation.base.a.C2277a.f(r3, r1.getUid(), null, null, 6, null);
    L9:
        com.yy.hiyo.bbs.base.a r10 = com.yy.hiyo.bbs.base.a.a;
        Long r4 = this.b.getCreatorUid();
        if (r4 == null) goto L12;
        long r5 = r4.longValue();
    L13:
        r10.y(r5, "14", this.b.getPostId(), this.b.getToken(), this.c);
        return;
    L12:
        r5 = 0;
        goto L13
    }

    public static /* synthetic */ void b(PostMoreManager r0, BasePostInfo r1) {
        Q0(r0, r1);
    }

    private static final void b0(PostMoreManager r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.r.e(r2.b.getPostId()) == true) goto L27;
        BasePostInfo.b r0 = r2.b.getExtData();
        boolean r1 = false;
        if (r0 != null) goto L7;
    L9:
        String r3 = "";
        if (r1 == false) goto L18;
        r2.S();
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r4 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r5 = r2.k;
        if (r5 == null) goto L17;
        String r6 = r5.getMyChannelId();
        if (r6 == null) goto L17;
        r3 = r6;
    L17:
        String r7 = "3";
    L25:
        r4.p(r7, r3);
        return;
    L18:
        r2.r0();
        r4 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r8 = r2.k;
        if (r8 == null) goto L24;
        String r9 = r8.getMyChannelId();
        if (r9 == null) goto L24;
        r3 = r9;
    L24:
        r7 = "4";
        goto L25
    L7:
        if (r0.c() == true) goto L9;
        r1 = true;
        goto L9
    }

    public static /* synthetic */ void c(PostMoreManager r0) {
        i0(r0);
    }

    private static final void c0(PostMoreManager r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (com.yy.base.utils.r.e(r8.b.getPostId()) == true) goto L11;
        r8.e.m(27, r8.b.getPostId(), r8.b.getCreatorUid(), r8.b.getCreatorNick(), r8.b.getCreatorAvatar(), r8.m);
        r8.i = true;
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r0 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r9 = r8.k;
        if (r9 == null) goto L8;
        String r10 = r9.getMyChannelId();
        if (r10 == null) goto L8;
    L9:
        r0.p("6", r10);
        return;
    L8:
        r10 = "";
        goto L9
    }

    public static /* synthetic */ void d(BasePostInfo r0, PostMoreManager r1) {
        W0(r0, r1);
    }

    private static final void d0(PostMoreManager r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (com.yy.base.utils.r.e(r8.b.getPostId()) == true) goto L11;
        r8.e.m(33, r8.b.getPostId(), r8.b.getCreatorUid(), r8.b.getCreatorNick(), r8.b.getCreatorAvatar(), r8.m);
        r8.j = true;
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r0 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r9 = r8.k;
        if (r9 == null) goto L8;
        String r10 = r9.getMyChannelId();
        if (r10 == null) goto L8;
    L9:
        r0.p("7", r10);
        return;
    L8:
        r10 = "";
        goto L9
    }

    public static /* synthetic */ void e(PostMoreManager r0, View r1) {
        u0(r0, r1);
    }

    private final void e0(ArrayList<com.yy.framework.core.ui.dialog.popmenu.a> r7) {
        ChannelPostInfo r0 = this.k;
        boolean r1 = true;
        if (r0 == null) goto L10;
        Integer r2 = r0.getMyChannelRole();
        if (r2 == null) goto L10;
        if (r2.intValue() != 10) goto L10;
        boolean r3 = true;
    L12:
        if (r3 == false) goto L23;
        ChannelPostInfo r4 = this.k;
        if (r4 == null) goto L21;
        Integer r5 = r4.getMyChannelPostOper();
        if (r5 == null) goto L21;
        if (r5.intValue() != 1) goto L21;
        boolean r6 = true;
    L22:
        if (r6 == false) goto L23;
    L33:
        BasePostInfo.b r8 = this.b.getExtData();
        if (r8 != null) goto L36;
    L38:
        boolean r9 = false;
    L39:
        if (r9 == false) goto L41;
        int r10 = R.string.channel_post_oper_top;
    L42:
        r7.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(r10), new t0(this)));
        BasePostInfo.b r11 = this.b.getExtData();
        if (r11 != null) goto L45;
    L47:
        r1 = false;
    L48:
        if (r1 == false) goto L50;
        int r12 = R.string.channel_post_oper_digest;
    L51:
        r7.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(r12), new v0(this)));
        com.yy.framework.core.ui.dialog.popmenu.a r13 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.channel_post_oper_remove), new w0(this));
    L58:
        r7.add(r13);
        return;
    L50:
        r12 = R.string.channel_post_oper_digest_cancel;
        goto L51
    L45:
        if (r11.c() == true) goto L47;
    L41:
        r10 = R.string.channel_post_oper_top_cancel;
        goto L42
    L36:
        if (r8.d() == true) goto L38;
        r9 = true;
    L21:
        r6 = false;
    L23:
        ChannelPostInfo r14 = this.k;
        if (r14 == null) goto L31;
        Integer r15 = r14.getMyChannelRole();
        if (r15 == null) goto L31;
        if (r15.intValue() != 15) goto L31;
        boolean r16 = true;
    L32:
        if (r16 == true) goto L33;
        Long r17 = this.b.getCreatorUid();
        long r18 = com.yy.appbase.account.b.n();
        if (r17 != null) goto L56;
    L57:
        r7.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_content_violation_report), new x0(this)));
        r13 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_copyright_infringement_report), new y0(this));
        goto L58
    L56:
        if (r17.longValue() != r18) goto L57;
        r13 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.channel_post_oper_remove), new z0(this));
    L31:
        r16 = false;
    L10:
        r3 = false;
        goto L12
    }

    public static /* synthetic */ void f(PostMoreManager r0, View r1) {
        s0(r0, r1);
    }

    private static final void f0(PostMoreManager r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.r.e(r2.b.getPostId()) == true) goto L27;
        BasePostInfo.b r0 = r2.b.getExtData();
        boolean r1 = false;
        if (r0 != null) goto L7;
    L9:
        String r3 = "";
        if (r1 == false) goto L18;
        r2.z0();
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r4 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r5 = r2.k;
        if (r5 == null) goto L17;
        String r6 = r5.getMyChannelId();
        if (r6 == null) goto L17;
        r3 = r6;
    L17:
        String r7 = "1";
    L25:
        r4.p(r7, r3);
        return;
    L18:
        r2.t0();
        r4 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r8 = r2.k;
        if (r8 == null) goto L24;
        String r9 = r8.getMyChannelId();
        if (r9 == null) goto L24;
        r3 = r9;
    L24:
        r7 = "2";
        goto L25
    L7:
        if (r0.d() == true) goto L9;
        r1 = true;
        goto L9
    }

    public static /* synthetic */ void g(BasePostInfo r0, PostMoreManager r1) {
        V0(r0, r1);
    }

    private static final void g0(PostMoreManager r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.r.e(r2.b.getPostId()) == true) goto L27;
        BasePostInfo.b r0 = r2.b.getExtData();
        boolean r1 = false;
        if (r0 != null) goto L7;
    L9:
        String r3 = "";
        if (r1 == false) goto L18;
        r2.S();
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r4 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r5 = r2.k;
        if (r5 == null) goto L17;
        String r6 = r5.getMyChannelId();
        if (r6 == null) goto L17;
        r3 = r6;
    L17:
        String r7 = "3";
    L25:
        r4.p(r7, r3);
        return;
    L18:
        r2.r0();
        r4 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r8 = r2.k;
        if (r8 == null) goto L24;
        String r9 = r8.getMyChannelId();
        if (r9 == null) goto L24;
        r3 = r9;
    L24:
        r7 = "4";
        goto L25
    L7:
        if (r0.c() == true) goto L9;
        r1 = true;
        goto L9
    }

    public static /* synthetic */ void h(PostMoreManager r0) {
        f0(r0);
    }

    private static final void h0(PostMoreManager r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.p0();
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r0 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r3 = r2.k;
        if (r3 == null) goto L6;
        String r4 = r3.getMyChannelId();
        if (r4 == null) goto L6;
    L7:
        r0.p("5", r4);
        return;
    L6:
        r4 = "";
        goto L7
    }

    public static /* synthetic */ void i(PostMoreManager r0) {
        c0(r0);
    }

    private static final void i0(PostMoreManager r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (com.yy.base.utils.r.e(r8.b.getPostId()) == true) goto L11;
        r8.e.m(27, r8.b.getPostId(), r8.b.getCreatorUid(), r8.b.getCreatorNick(), r8.b.getCreatorAvatar(), r8.m);
        r8.i = true;
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r0 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r9 = r8.k;
        if (r9 == null) goto L8;
        String r10 = r9.getMyChannelId();
        if (r10 == null) goto L8;
    L9:
        r0.p("6", r10);
        return;
    L8:
        r10 = "";
        goto L9
    }

    public static /* synthetic */ void j(PostMoreManager r0) {
        g0(r0);
    }

    private static final void j0(PostMoreManager r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (com.yy.base.utils.r.e(r8.b.getPostId()) == true) goto L11;
        r8.e.m(33, r8.b.getPostId(), r8.b.getCreatorUid(), r8.b.getCreatorNick(), r8.b.getCreatorAvatar(), r8.m);
        r8.j = true;
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r0 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r9 = r8.k;
        if (r9 == null) goto L8;
        String r10 = r9.getMyChannelId();
        if (r10 == null) goto L8;
    L9:
        r0.p("7", r10);
        return;
    L8:
        r10 = "";
        goto L9
    }

    public static /* synthetic */ void k(PostMoreManager r0) {
        j0(r0);
    }

    private static final void k0(PostMoreManager r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.p0();
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r0 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r3 = r2.k;
        if (r3 == null) goto L6;
        String r4 = r3.getMyChannelId();
        if (r4 == null) goto L6;
    L7:
        r0.p("5", r4);
        return;
    L6:
        r4 = "";
        goto L7
    }

    public static /* synthetic */ void l(PostMoreManager r0, View r1) {
        q0(r0, r1);
    }

    private final com.yy.framework.core.ui.dialog.frame.h l0() {
        if (this.f != null) goto L5;
        this.f = new com.yy.framework.core.ui.dialog.frame.h(this.a);
    L5:
        com.yy.framework.core.ui.dialog.frame.h r0 = this.f;
        Intrinsics.e(r0);
        return r0;
    }

    public static /* synthetic */ void m(PostMoreManager r0) {
        L0(r0);
    }

    public static /* synthetic */ void n(BasePostInfo r0, PostMoreManager r1) {
        X0(r0, r1);
    }

    public static /* synthetic */ void o(PostMoreManager r0, BasePostInfo r1) {
        M0(r0, r1);
    }

    public static /* synthetic */ void p(BasePostInfo r0, PostMoreManager r1) {
        T0(r0, r1);
    }

    private final void p0() {
        F0(R.string.channel_post_remove_content, new h1(this));
    }

    public static /* synthetic */ void q(BasePostInfo r0, PostMoreManager r1) {
        Y0(r0, r1);
    }

    private static final void q0(PostMoreManager r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.e r5 = r3.e;
        ChannelPostInfo r0 = r3.k;
        String r1 = "";
        if (r0 == null) goto L6;
        String r2 = r0.getMyChannelId();
        if (r2 == null) goto L6;
    L7:
        String r6 = r3.b.getPostId();
        if (r6 == null) goto L11;
        r1 = r6;
    L11:
        r5.i(r2, r1, new f(r3));
        return;
    L6:
        r2 = "";
        goto L7
    }

    public static /* synthetic */ void r(PostMoreManager r0, BasePostInfo r1) {
        O0(r0, r1);
    }

    private final void r0() {
        F0(R.string.channel_post_remove_digest_content, new e1(this));
    }

    public static /* synthetic */ void s(PostMoreManager r0) {
        b0(r0);
    }

    private static final void s0(PostMoreManager r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.e r5 = r3.e;
        ChannelPostInfo r0 = r3.k;
        String r1 = "";
        if (r0 == null) goto L6;
        String r2 = r0.getMyChannelId();
        if (r2 == null) goto L6;
    L7:
        String r6 = r3.b.getPostId();
        if (r6 == null) goto L11;
        r1 = r6;
    L11:
        r5.j(r2, r1, new g(r3));
        return;
    L6:
        r2 = "";
        goto L7
    }

    public static /* synthetic */ void t(PostMoreManager r0) {
        H0(r0);
    }

    private final void t0() {
        F0(R.string.channel_post_remove_top_content, new g1(this));
    }

    public static /* synthetic */ void u(PostMoreManager r0, BasePostInfo r1) {
        P0(r0, r1);
    }

    private static final void u0(PostMoreManager r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.e r5 = r3.e;
        ChannelPostInfo r0 = r3.k;
        String r1 = "";
        if (r0 == null) goto L6;
        String r2 = r0.getMyChannelId();
        if (r2 == null) goto L6;
    L7:
        String r6 = r3.b.getPostId();
        if (r6 == null) goto L11;
        r1 = r6;
    L11:
        r5.k(r2, r1, new h(r3));
        return;
    L6:
        r2 = "";
        goto L7
    }

    public static /* synthetic */ void v(PostMoreManager r0) {
        N0(r0);
    }

    private final void v0() {
        String r0 = this.b.getPostId();
        if (r0 == null) goto L5;
        ((com.yy.hiyo.bbs.base.service.h) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.h.class)).rf(r0);
    L5:
        ToastUtils.m(this.a, R.string.tips_post_uninteresting_click, 0);
    }

    public static /* synthetic */ void w(PostMoreManager r0) {
        I0(r0);
    }

    private final void w0(String r3, boolean r4) {
        if (this.f != null) goto L5;
        this.f = new com.yy.framework.core.ui.dialog.frame.h(this.a);
    L5:
        if (r4 == false) goto L7;
        String r0 = "Confirm hide Post on Activity Page";
    L8:
        com.yy.appbase.ui.dialog.f0 r5 = new com.yy.appbase.ui.dialog.f0.e().e(r0).c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new i(r4, this, r3)).a();
        com.yy.framework.core.ui.dialog.frame.h r6 = this.f;
        if (r6 == null) goto L12;
        r6.x(r5);
        return;
    L12:
        return;
    L7:
        r0 = "Confirm stick to bottom";
        goto L8
    }

    public static /* synthetic */ void x(BasePostInfo r0, PostMoreManager r1) {
        K0(r0, r1);
    }

    static /* synthetic */ void x0(PostMoreManager r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.w0(r1, r2);
    }

    public static /* synthetic */ void y(PostMoreManager r0, View r1) {
        T(r0, r1);
    }

    public static /* synthetic */ void z(PostMoreManager r0, View r1) {
        A0(r0, r1);
    }

    private final void z0() {
        F0(R.string.channel_post_top_content, new d1(this));
    }

    public final void B0(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void C0(@Nullable com.yy.hiyo.bbs.bussiness.post.postmore.a r1) {
        this.g = r1;
    }

    public final void G0() {
        final BasePostInfo r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.bbs.b1 r1 = com.yy.hiyo.bbs.b1.a;
        r1.y0(this.c, r0, this.h, this.d);
        boolean r2 = false;
        this.l = false;
        ArrayList<com.yy.framework.core.ui.dialog.popmenu.a> r3 = new ArrayList();
        int r4 = this.d;
        if (r4 != 17) goto L9;
        a0(r3);
    L92:
        l0().v(r3, true, true);
        r1.C0(r0);
        return;
    L9:
        if (r4 != 13) goto L11;
        e0(r3);
        goto L92
    L11:
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L16;
        com.yy.hiyo.bbs.base.service.g r6 = (com.yy.hiyo.bbs.base.service.g) r5.U(com.yy.hiyo.bbs.base.service.g.class);
        if (r6 == null) goto L16;
        Boolean r7 = Boolean.valueOf(r6.CB());
    L17:
        Intrinsics.e(r7);
        if (r7.booleanValue() == false) goto L31;
        BasePostInfo.b r8 = r0.getExtData();
        if (r8 != null) goto L22;
    L24:
        boolean r9 = false;
    L25:
        if (r9 == false) goto L27;
        com.yy.framework.core.ui.dialog.popmenu.a r10 = new com.yy.framework.core.ui.dialog.popmenu.a("Delete from Digest", new j0(this));
    L28:
        r3.add(r10);
        r3.add(new com.yy.framework.core.ui.dialog.popmenu.a("Stick to top", new l0(r0, this)));
        r3.add(new com.yy.framework.core.ui.dialog.popmenu.a("Stick to bottom", new m0(r0, this)));
        r3.add(new com.yy.framework.core.ui.dialog.popmenu.a("Offline", new n0(r0, this)));
        r3.add(new com.yy.framework.core.ui.dialog.popmenu.a("Stick Post on Activity Page", new o0(r0, this)));
        r3.add(new com.yy.framework.core.ui.dialog.popmenu.a("Hide Post on Activity Page", new p0(r0, this)));
        if (com.yy.hiyo.bbs.base.f.a.g(r0.getTagId()) == true) goto L31;
        r3.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_remove_post_tag), new q0(r0, this)));
        this.l = true;
        goto L31
    L27:
        r10 = new com.yy.framework.core.ui.dialog.popmenu.a("Add to Digest", new k0(this));
        goto L28
    L22:
        if (r8.e() != true) goto L24;
        r9 = true;
    L31:
        Long r11 = r0.getCreatorUid();
        long r12 = com.yy.appbase.account.b.n();
        if (r11 != null) goto L35;
    L38:
        r3.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_content_violation_report), new s0(r0, this)));
        r3.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_copyright_infringement_report), new u0(r0, this)));
        if (com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r0) == null) goto L42;
        r3.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_music_report), new f1(r0, this)));
    L42:
        if (com.yy.base.utils.r.e(r0.getPostId()) == true) goto L50;
        Long r13 = r0.getCreatorUid();
        long r14 = com.yy.appbase.account.b.n();
        if (r13 != null) goto L47;
    L48:
        r3.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.tips_block_post), new j1(this)));
        goto L50
    L47:
        if (r13.longValue() != r14) goto L48;
    L50:
        if (com.yy.base.utils.r.e(r0.getPostId()) == true) goto L57;
        Long r15 = r0.getCreatorUid();
        long r16 = com.yy.appbase.account.b.n();
        if (r15 != null) goto L55;
    L56:
        com.yy.framework.core.ui.dialog.popmenu.a r17 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.add_to_black_list), new k1(this, r0));
    L37:
        r3.add(r17);
        goto L57
    L55:
        if (r15.longValue() != r16) goto L56;
    L57:
        RelationInfo r18 = r0.getRelation();
        if (r18 != null) goto L60;
    L62:
        boolean r19 = false;
    L63:
        if (r19 == false) goto L65;
        r3.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.tips_short_unfollow), new l1(this)));
    L65:
        int r20 = this.d;
        if (r20 != 2) goto L68;
    L69:
        Long r21 = r0.getCreatorUid();
        long r22 = com.yy.appbase.account.b.n();
        if (r21 != null) goto L73;
    L74:
        r3.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.btn_post_unlike), new m1(this, r0)));
    L76:
        if (this.c != 3) goto L92;
        if (((com.yy.hiyo.bbs.base.service.j) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.j.class)).hk(r0.getTagId(), com.yy.appbase.account.b.n()) == false) goto L92;
        BasePostInfo.b r23 = r0.getExtData();
        if (r23 != null) goto L82;
    L84:
        if (r2 == false) goto L86;
        com.yy.framework.core.ui.dialog.popmenu.a r24 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_delete_from_digest), new n1(this, r0));
    L87:
        r3.add(r24);
        if (this.l == true) goto L92;
        if (com.yy.hiyo.bbs.base.f.a.g(r0.getTagId()) == true) goto L92;
        r3.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_remove_post_tag), new p1(r0, this)));
        this.l = true;
        goto L92
    L86:
        r24 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_add_to_digest), new o1(this, r0));
        goto L87
    L82:
        if (r23.f() != true) goto L84;
        r2 = true;
        goto L84
    L73:
        if (r21.longValue() == r22) goto L76;
    L68:
        if (r20 != 19) goto L76;
    L60:
        if (r18.isFollow() != true) goto L62;
        r19 = true;
        goto L63
    L35:
        if (r11.longValue() != r12) goto L38;
        r17 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.btn_post_more_delete), new r0(r0, this));
    L16:
        r7 = null;
        goto L17
    }

    public final int m0() {
        return this.c;
    }

    @NotNull
    public final Context n0() {
        return this.a;
    }

    @NotNull
    public final BasePostInfo o0() {
        return this.b;
    }

    public final void y0(@Nullable ChannelPostInfo r1) {
        this.k = r1;
    }
}
