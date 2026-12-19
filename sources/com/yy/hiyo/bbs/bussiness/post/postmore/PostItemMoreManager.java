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
public final class PostItemMoreManager {

    @NotNull
    private final Context a;

    @NotNull
    private BasePostInfo b;
    private final int c;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.post.postitem.e d;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h e;
    private int f;
    private boolean g;
    private boolean h;

    @Nullable
    private ChannelPostInfo i;
    private int j;
    private boolean k;

    @NotNull
    private final f l;

    public static final enum FollowType extends Enum<FollowType> {
        private static final /* synthetic */ FollowType[] $VALUES = null;
        public static final FollowType NONE = null;
        public static final FollowType TAG = null;
        public static final FollowType USER = null;

        private static final /* synthetic */ FollowType[] $values() {
            return new FollowType[]{NONE, USER, TAG};
        }

        static {
            NONE = new FollowType("NONE", 0);
            USER = new FollowType("USER", 1);
            TAG = new FollowType("TAG", 2);
            $VALUES = $values();
        }

        private FollowType(String r1, int r2) {
            super(r1, r2);
        }

        public static FollowType valueOf(String r1) {
            return (FollowType) Enum.valueOf(FollowType.class, r1);
        }

        public static FollowType[] values() {
            return (FollowType[]) $VALUES.clone();
        }
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[FollowType.values().length];
            r0[FollowType.NONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[FollowType.USER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[FollowType.TAG.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ PostItemMoreManager a;

        b(PostItemMoreManager r1) {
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
            ChannelPostInfo r18 = PostItemMoreManager.J(this.a);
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

    public static final class c implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ PostItemMoreManager a;

        public static final class a implements com.yy.appbase.callback.b<Boolean> {
            final /* synthetic */ PostItemMoreManager a;

            a(PostItemMoreManager r1) {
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

            public void a(@Nullable Boolean r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                ToastUtils.q(this.a.n0(), com.yy.base.utils.x0.k(R.string.set_post_digest_success), 0);
                com.yy.framework.core.z r4 = com.yy.framework.core.z.i();
                int r5 = com.yy.hiyo.bbs.a1.a.j();
                String r0 = this.a.o0().getPostId();
                if (r0 != null) goto L5;
                r0 = "";
            L5:
                r4.l(com.yy.framework.core.y.b(r5, r0));
            }
        }

        c(PostItemMoreManager r1) {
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
            com.yy.hiyo.bbs.bussiness.post.postitem.e r0 = PostItemMoreManager.L(this.a);
            String r1 = this.a.o0().getPostId();
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            r0.c(r1, new a(this.a));
        }
    }

    public static final class d implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ PostItemMoreManager a;

        public static final class a implements com.yy.hiyo.bbs.base.callback.b {
            final /* synthetic */ PostItemMoreManager a;

            a(PostItemMoreManager r1) {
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
                com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.bbs.a1.a.i(), r4));
            }
        }

        d(PostItemMoreManager r1) {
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
            PostItemMoreManager r1 = this.a;
            r0.j(r1.o0().getToken());
            r0.f(r1.m0());
            com.yy.hiyo.bbs.bussiness.post.postitem.e r2 = PostItemMoreManager.L(this.a);
            String r3 = this.a.o0().getPostId();
            Intrinsics.e(r3);
            r2.d(r3, r0, new a(this.a));
            com.yy.hiyo.bbs.b1.a.o0(this.a.m0(), this.a.o0(), PostItemMoreManager.K(this.a), PostItemMoreManager.M(this.a));
        }
    }

    public static final class e implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ PostItemMoreManager a;

        public static final class a implements com.yy.appbase.callback.b<Boolean> {
            final /* synthetic */ PostItemMoreManager a;

            a(PostItemMoreManager r1) {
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

        e(PostItemMoreManager r1) {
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
            com.yy.hiyo.bbs.bussiness.post.postitem.e r0 = PostItemMoreManager.L(this.a);
            String r1 = this.a.o0().getPostId();
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            r0.e(r1, new a(this.a));
        }
    }

    public static final class f implements com.yy.hiyo.bbs.base.callback.s {
        final /* synthetic */ PostItemMoreManager a;

        f(PostItemMoreManager r1) {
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
            PostItemMoreManager.I(this.a).y(r0);
            String r2 = "";
            if (PostItemMoreManager.O(this.a) == false) goto L15;
            com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r1 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
            ChannelPostInfo r3 = PostItemMoreManager.J(this.a);
            if (r3 == null) goto L8;
            String r4 = r3.getMyChannelId();
            if (r4 == null) goto L8;
        L9:
            String r5 = this.a.o0().getPostId();
            if (r5 == null) goto L13;
            r2 = r5;
        L13:
            r1.q("6", r4, r2);
            PostItemMoreManager.Q(this.a, false);
            return;
        L8:
            r4 = "";
            goto L9
        L15:
            if (PostItemMoreManager.N(this.a) == false) goto L28;
            com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r6 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
            ChannelPostInfo r7 = PostItemMoreManager.J(this.a);
            if (r7 == null) goto L20;
            String r8 = r7.getMyChannelId();
            if (r8 == null) goto L20;
        L21:
            String r9 = this.a.o0().getPostId();
            if (r9 == null) goto L25;
            r2 = r9;
        L25:
            r6.q("7", r8, r2);
            PostItemMoreManager.P(this.a, false);
            return;
        L20:
            r8 = "";
            goto L21
        }
    }

    public static final class g implements com.yy.hiyo.bbs.base.callback.b {
        final /* synthetic */ PostItemMoreManager a;

        g(PostItemMoreManager r1) {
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
            ChannelPostInfo r0 = PostItemMoreManager.J(this.a);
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

    public static final class h implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ PostItemMoreManager a;

        h(PostItemMoreManager r1) {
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
            ChannelPostInfo r18 = PostItemMoreManager.J(this.a);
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

    public static final class i implements com.yy.hiyo.bbs.base.callback.n {
        final /* synthetic */ PostItemMoreManager a;

        i(PostItemMoreManager r1) {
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
            ChannelPostInfo r2 = PostItemMoreManager.J(this.a);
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

    public static final class j implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ boolean a;
        final /* synthetic */ PostItemMoreManager b;
        final /* synthetic */ String c;

        public static final class a implements com.yy.hiyo.bbs.base.callback.n {
            final /* synthetic */ PostItemMoreManager a;

            a(PostItemMoreManager r1) {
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
            final /* synthetic */ PostItemMoreManager a;

            b(PostItemMoreManager r1) {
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

        j(boolean r1, PostItemMoreManager r2, String r3) {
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
            PostItemMoreManager.L(this.b).q(this.c, new a(this.b));
            return;
        L5:
            PostItemMoreManager.L(this.b).o(this.c, new b(this.b));
        }
    }

    public static final class k implements com.yy.hiyo.bbs.base.callback.n {
        final /* synthetic */ PostItemMoreManager a;

        k(PostItemMoreManager r1) {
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
            ChannelPostInfo r2 = PostItemMoreManager.J(this.a);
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

    public static final class l implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ boolean a;
        final /* synthetic */ PostItemMoreManager b;
        final /* synthetic */ String c;

        public static final class a implements com.yy.hiyo.bbs.base.callback.n {
            final /* synthetic */ PostItemMoreManager a;

            a(PostItemMoreManager r1) {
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
            final /* synthetic */ PostItemMoreManager a;

            b(PostItemMoreManager r1) {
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

        l(boolean r1, PostItemMoreManager r2, String r3) {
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
            PostItemMoreManager.L(this.b).r(this.c, new a(this.b));
            return;
        L5:
            PostItemMoreManager.L(this.b).t(this.c, new b(this.b));
        }
    }

    public static final class m implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ View.OnClickListener a;

        m(View.OnClickListener r1) {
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

    public PostItemMoreManager(@NotNull Context r2, @NotNull BasePostInfo r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mInfo");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = new com.yy.hiyo.bbs.bussiness.post.postitem.e();
        this.f = -1;
        this.l = new f(this);
    }

    public static /* synthetic */ void A(PostItemMoreManager r0, View r1) {
        A0(r0, r1);
    }

    private static final void A0(PostItemMoreManager r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.e r5 = r3.d;
        ChannelPostInfo r0 = r3.i;
        String r1 = "";
        if (r0 == null) goto L6;
        String r2 = r0.getMyChannelId();
        if (r2 == null) goto L6;
    L7:
        String r6 = r3.b.getPostId();
        if (r6 == null) goto L11;
        r1 = r6;
    L11:
        r5.p(r2, r1, new k(r3));
        return;
    L6:
        r2 = "";
        goto L7
    }

    public static /* synthetic */ void B(PostItemMoreManager r0) {
        e0(r0);
    }

    public static /* synthetic */ void C(PostItemMoreManager r0) {
        M0(r0);
    }

    public static /* synthetic */ void D(PostItemMoreManager r0) {
        Z0(r0);
    }

    private final void D0(String r3, boolean r4) {
        if (r4 == false) goto L4;
        String r0 = "Confirm stick Post on Activity Page";
    L5:
        com.yy.appbase.ui.dialog.f0 r5 = new com.yy.appbase.ui.dialog.f0.e().e(r0).c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new l(r4, this, r3)).a();
        l0().x(r5);
        return;
    L4:
        r0 = "Confirm stick to top";
        goto L5
    }

    public static /* synthetic */ void E(PostItemMoreManager r0, View r1) {
        S(r0, r1);
    }

    static /* synthetic */ void E0(PostItemMoreManager r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.D0(r1, r2);
    }

    public static /* synthetic */ void F(PostItemMoreManager r0) {
        V0(r0);
    }

    private final void F0(int r2, View.OnClickListener r3) {
        com.yy.appbase.ui.dialog.f0 r4 = new com.yy.appbase.ui.dialog.f0.e().e(com.yy.base.utils.x0.k(r2)).c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new m(r3)).a();
        l0().x(r4);
    }

    public static /* synthetic */ void G(PostItemMoreManager r0) {
        c0(r0);
    }

    public static final /* synthetic */ void H(PostItemMoreManager r0, boolean r1) {
        r0.V(r1);
    }

    private static final void H0(PostItemMoreManager r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Y();
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h I(PostItemMoreManager r0) {
        return r0.l0();
    }

    private static final void I0(PostItemMoreManager r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.T();
    }

    public static final /* synthetic */ ChannelPostInfo J(PostItemMoreManager r0) {
        return r0.i;
    }

    private static final void J0(PostItemMoreManager r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (com.yy.base.utils.r.e(r8.b.getPostId()) == true) goto L6;
        r8.d.m(27, r8.b.getPostId(), r8.b.getCreatorUid(), r8.b.getCreatorNick(), r8.b.getCreatorAvatar(), r8.l);
        com.yy.hiyo.bbs.b1.a.G0(r8.c, r8.b, r8.f, r8.j);
        return;
    }

    public static final /* synthetic */ int K(PostItemMoreManager r0) {
        return r0.f;
    }

    private static final void K0(PostItemMoreManager r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (com.yy.base.utils.r.e(r8.b.getPostId()) == true) goto L6;
        r8.d.m(33, r8.b.getPostId(), r8.b.getCreatorUid(), r8.b.getCreatorNick(), r8.b.getCreatorAvatar(), r8.l);
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postitem.e L(PostItemMoreManager r0) {
        return r0.d;
    }

    private static final void L0(PostItemMoreManager r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (com.yy.base.utils.r.e(r8.b.getPostId()) == true) goto L10;
        com.yy.hiyo.bbs.bussiness.post.postitem.e r1 = r8.d;
        String r2 = r8.b.getPostId();
        Long r3 = r8.b.getCreatorUid();
        String r4 = r8.b.getCreatorNick();
        String r5 = r8.b.getCreatorAvatar();
        VideoSectionInfo r0 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r8.b);
        if (r0 == null) goto L7;
        String r6 = r0.getMUrl();
    L8:
        r1.n(r2, r3, r4, r5, r6, r8.l);
        return;
    L7:
        r6 = null;
        goto L8
    }

    public static final /* synthetic */ int M(PostItemMoreManager r0) {
        return r0.j;
    }

    private static final void M0(PostItemMoreManager r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.v0();
        com.yy.hiyo.bbs.b1 r0 = com.yy.hiyo.bbs.b1.a;
        String r1 = r4.b.getPostId();
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        int r3 = r4.c;
        String r5 = r4.b.getToken();
        if (r5 == null) goto L9;
        r2 = r5;
    L9:
        r0.B0(r1, r3, r2);
    }

    public static final /* synthetic */ boolean N(PostItemMoreManager r0) {
        return r0.h;
    }

    private static final void N0(PostItemMoreManager r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        W(r3, false, 1, null);
    }

    public static final /* synthetic */ boolean O(PostItemMoreManager r0) {
        return r0.g;
    }

    private static final void O0(PostItemMoreManager r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Long r0 = r2.b.getCreatorUid();
        Intrinsics.e(r0);
        r2.U(r0.longValue());
    }

    public static final /* synthetic */ void P(PostItemMoreManager r0, boolean r1) {
        r0.h = r1;
    }

    private static final void P0(PostItemMoreManager r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        i0.a.b(r5.d, r5.b, r5.a, r5.l0());
        com.yy.hiyo.bbs.b1.a.z0(r5.b, "4");
    }

    public static final /* synthetic */ void Q(PostItemMoreManager r0, boolean r1) {
        r0.g = r1;
    }

    private static final void Q0(PostItemMoreManager r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        i0.a.a(r5.d, r5.b, r5.a, r5.l0());
        com.yy.hiyo.bbs.b1.a.z0(r5.b, "3");
    }

    private final void R() {
        F0(R.string.channel_post_dialog_digest_content, new z(this));
    }

    private static final void R0(PostItemMoreManager r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (com.yy.base.utils.r.e(r5.b.getPostId()) == true) goto L6;
        i0.a.c(r5.d, r5.b, r5.a, r5.l0());
        com.yy.hiyo.bbs.b1.a.z0(r5.b, "8");
        return;
    }

    private static final void S(PostItemMoreManager r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.e r5 = r3.d;
        ChannelPostInfo r0 = r3.i;
        String r1 = "";
        if (r0 == null) goto L6;
        String r2 = r0.getMyChannelId();
        if (r2 == null) goto L6;
    L7:
        String r6 = r3.b.getPostId();
        if (r6 == null) goto L11;
        r1 = r6;
    L11:
        r5.b(r2, r1, new b(r3));
        return;
    L6:
        r2 = "";
        goto L7
    }

    private static final void S0(PostItemMoreManager r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (com.yy.base.utils.r.e(r4.b.getPostId()) == true) goto L6;
        String r0 = r4.b.getPostId();
        Intrinsics.e(r0);
        E0(r4, r0, false, 2, null);
        return;
    }

    private final void T() {
        com.yy.appbase.ui.dialog.f0 r0 = new com.yy.appbase.ui.dialog.f0.e().e("Confirm add to digest").c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new c(this)).a();
        l0().x(r0);
    }

    private static final void T0(PostItemMoreManager r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (com.yy.base.utils.r.e(r4.b.getPostId()) == true) goto L6;
        String r0 = r4.b.getPostId();
        Intrinsics.e(r0);
        x0(r4, r0, false, 2, null);
        return;
    }

    private final void U(long r4) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r0.U(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L9;
        r1.l3(r4, new PostItemMoreManager$blockPerson$1(this), PostItemMoreManager$blockPerson$2.INSTANCE);
        return;
    L9:
        return;
    }

    private static final void U0(PostItemMoreManager r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.r.e(r2.b.getPostId()) == true) goto L6;
        String r0 = r2.b.getPostId();
        Intrinsics.e(r0);
        r2.D0(r0, true);
        return;
    }

    private final void V(boolean r4) {
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.bbs.a1.a.i(), this.b.getPostId()));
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
        if (r4 == false) goto L11;
        ToastUtils.n(com.yy.base.g.b, com.yy.base.utils.x0.k(R.string.tips_block_post_success));
        return;
    L11:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void V0(PostItemMoreManager r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.r.e(r2.b.getPostId()) == true) goto L6;
        String r0 = r2.b.getPostId();
        Intrinsics.e(r0);
        r2.w0(r0, true);
        return;
    }

    static /* synthetic */ void W(PostItemMoreManager r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.V(r1);
    }

    private static final void W0(PostItemMoreManager r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (com.yy.base.utils.r.e(r1.b.getPostId()) == true) goto L6;
        r1.X();
        return;
    }

    private final void X() {
        com.yy.appbase.ui.dialog.f0 r0 = new com.yy.appbase.ui.dialog.f0.e().e(com.yy.base.utils.x0.k(R.string.tip_post_delete_confirm)).c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new d(this)).a();
        l0().x(r0);
    }

    private static final void X0(PostItemMoreManager r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (com.yy.base.utils.r.e(r5.b.getPostId()) == true) goto L6;
        i0.a.c(r5.d, r5.b, r5.a, r5.l0());
        com.yy.hiyo.bbs.b1.a.z0(r5.b, "8");
        return;
    }

    private final void Y() {
        com.yy.appbase.ui.dialog.f0 r0 = new com.yy.appbase.ui.dialog.f0.e().e("Confirm delete from digest").c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new e(this)).a();
        l0().x(r0);
    }

    private static final void Y0(PostItemMoreManager r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a1();
    }

    private final void Z(ArrayList<com.yy.framework.core.ui.dialog.popmenu.a> r6) {
        ChannelPostInfo r0 = this.i;
        boolean r1 = true;
        if (r0 == null) goto L10;
        Integer r2 = r0.getMyChannelRole();
        if (r2 == null) goto L10;
        if (r2.intValue() != 10) goto L10;
        boolean r3 = true;
    L11:
        if (r3 == false) goto L22;
        ChannelPostInfo r4 = this.i;
        if (r4 == null) goto L20;
        Integer r5 = r4.getMyChannelPostOper();
        if (r5 == null) goto L20;
        if (r5.intValue() != 1) goto L20;
        boolean r7 = true;
    L21:
        if (r7 == false) goto L22;
    L32:
        com.yy.framework.core.ui.dialog.popmenu.a r8 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.channel_post_oper_digest_cancel), new com.yy.hiyo.bbs.bussiness.post.postmore.l(this));
    L33:
        r6.add(r8);
        return;
    L20:
        r7 = false;
    L22:
        ChannelPostInfo r9 = this.i;
        if (r9 == null) goto L30;
        Integer r10 = r9.getMyChannelRole();
        if (r10 == null) goto L30;
        if (r10.intValue() != 15) goto L30;
    L31:
        if (r1 == true) goto L32;
        Long r11 = this.b.getCreatorUid();
        long r12 = com.yy.appbase.account.b.n();
        if (r11 != null) goto L38;
    L39:
        r6.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_content_violation_report), new n(this)));
        r8 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_copyright_infringement_report), new o(this));
        goto L33
    L38:
        if (r11.longValue() != r12) goto L39;
        return;
    L30:
        r1 = false;
    L10:
        r3 = false;
        goto L11
    }

    private static final void Z0(PostItemMoreManager r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.k0();
    }

    public static /* synthetic */ void a(PostItemMoreManager r0) {
        K0(r0);
    }

    private static final void a0(PostItemMoreManager r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.r0();
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r0 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r3 = r2.i;
        if (r3 == null) goto L6;
        String r4 = r3.getMyChannelId();
        if (r4 == null) goto L6;
    L7:
        r0.p("4", r4);
        return;
    L6:
        r4 = "";
        goto L7
    }

    private final void a1() {
        if (this.b.getCreatorUid() != null) goto L5;
        return;
    L5:
        if (this.b.getRelation() == null) goto L21;
        RelationInfo r1 = this.b.getRelation();
        if (r1 == null) goto L14;
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L14;
        com.yy.hiyo.relation.base.a r3 = (com.yy.hiyo.relation.base.a) r2.U(com.yy.hiyo.relation.base.a.class);
        if (r3 == null) goto L14;
        com.yy.hiyo.relation.base.a.C2277a.f(r3, r1.getUid(), null, null, 6, null);
    L14:
        com.yy.hiyo.bbs.base.a r10 = com.yy.hiyo.bbs.base.a.a;
        Long r4 = this.b.getCreatorUid();
        if (r4 == null) goto L17;
        long r5 = r4.longValue();
    L18:
        r10.y(r5, "14", this.b.getPostId(), this.b.getToken(), this.c);
        return;
    L17:
        r5 = 0;
        goto L18
    }

    public static /* synthetic */ void b(PostItemMoreManager r0) {
        Q0(r0);
    }

    private static final void b0(PostItemMoreManager r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (com.yy.base.utils.r.e(r8.b.getPostId()) == true) goto L11;
        r8.d.m(27, r8.b.getPostId(), r8.b.getCreatorUid(), r8.b.getCreatorNick(), r8.b.getCreatorAvatar(), r8.l);
        r8.g = true;
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r0 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r9 = r8.i;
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

    public static /* synthetic */ void c(PostItemMoreManager r0) {
        Y0(r0);
    }

    private static final void c0(PostItemMoreManager r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (com.yy.base.utils.r.e(r8.b.getPostId()) == true) goto L11;
        r8.d.m(33, r8.b.getPostId(), r8.b.getCreatorUid(), r8.b.getCreatorNick(), r8.b.getCreatorAvatar(), r8.l);
        r8.h = true;
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r0 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r9 = r8.i;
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

    public static /* synthetic */ void d(PostItemMoreManager r0) {
        a0(r0);
    }

    private final void d0(ArrayList<com.yy.framework.core.ui.dialog.popmenu.a> r7) {
        ChannelPostInfo r0 = this.i;
        boolean r1 = true;
        if (r0 == null) goto L10;
        Integer r2 = r0.getMyChannelRole();
        if (r2 == null) goto L10;
        if (r2.intValue() != 10) goto L10;
        boolean r3 = true;
    L12:
        if (r3 == false) goto L23;
        ChannelPostInfo r4 = this.i;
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
        r7.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(r10), new p(this)));
        BasePostInfo.b r11 = this.b.getExtData();
        if (r11 != null) goto L45;
    L47:
        r1 = false;
    L48:
        if (r1 == false) goto L50;
        int r12 = R.string.channel_post_oper_digest;
    L51:
        r7.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(r12), new q(this)));
        com.yy.framework.core.ui.dialog.popmenu.a r13 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.channel_post_oper_remove), new r(this));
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
        ChannelPostInfo r14 = this.i;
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
        r7.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_content_violation_report), new s(this)));
        r13 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_copyright_infringement_report), new t(this));
        goto L58
    L56:
        if (r17.longValue() != r18) goto L57;
        r13 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.channel_post_oper_remove), new u(this));
    L31:
        r16 = false;
    L10:
        r3 = false;
        goto L12
    }

    public static /* synthetic */ void e(PostItemMoreManager r0) {
        U0(r0);
    }

    private static final void e0(PostItemMoreManager r2) {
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
        ChannelPostInfo r5 = r2.i;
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
        ChannelPostInfo r8 = r2.i;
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

    public static /* synthetic */ void f(PostItemMoreManager r0) {
        S0(r0);
    }

    private static final void f0(PostItemMoreManager r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.r.e(r2.b.getPostId()) == true) goto L27;
        BasePostInfo.b r0 = r2.b.getExtData();
        boolean r1 = false;
        if (r0 != null) goto L7;
    L9:
        String r3 = "";
        if (r1 == false) goto L18;
        r2.R();
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r4 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r5 = r2.i;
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
        ChannelPostInfo r8 = r2.i;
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

    public static /* synthetic */ void g(PostItemMoreManager r0, View r1) {
        u0(r0, r1);
    }

    private static final void g0(PostItemMoreManager r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.p0();
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r0 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r3 = r2.i;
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

    public static /* synthetic */ void h(PostItemMoreManager r0) {
        I0(r0);
    }

    private static final void h0(PostItemMoreManager r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (com.yy.base.utils.r.e(r8.b.getPostId()) == true) goto L11;
        r8.d.m(27, r8.b.getPostId(), r8.b.getCreatorUid(), r8.b.getCreatorNick(), r8.b.getCreatorAvatar(), r8.l);
        r8.g = true;
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r0 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r9 = r8.i;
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

    public static /* synthetic */ void i(PostItemMoreManager r0) {
        W0(r0);
    }

    private static final void i0(PostItemMoreManager r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (com.yy.base.utils.r.e(r8.b.getPostId()) == true) goto L11;
        r8.d.m(33, r8.b.getPostId(), r8.b.getCreatorUid(), r8.b.getCreatorNick(), r8.b.getCreatorAvatar(), r8.l);
        r8.h = true;
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r0 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r9 = r8.i;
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

    public static /* synthetic */ void j(PostItemMoreManager r0) {
        b0(r0);
    }

    private static final void j0(PostItemMoreManager r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.p0();
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r0 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r3 = r2.i;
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

    public static /* synthetic */ void k(PostItemMoreManager r0) {
        j0(r0);
    }

    private final void k0() {
        RelationInfo r0 = this.b.getRelation();
        if (this.b.getCreatorUid() == null) goto L36;
        if (r0 == null) goto L37;
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L11;
        com.yy.hiyo.relation.base.a r7 = (com.yy.hiyo.relation.base.a) r1.U(com.yy.hiyo.relation.base.a.class);
        if (r7 == null) goto L11;
        com.yy.hiyo.relation.base.a.C2277a.b(r7, r0.getUid(), com.yy.hiyo.relation.base.follow.c.a.b("14"), null, null, 12, null);
    L11:
        com.yy.hiyo.bbs.b1 r2 = com.yy.hiyo.bbs.b1.a;
        String r3 = this.b.getPostId();
        String r4 = "";
        if (r3 != null) goto L14;
        r3 = "";
    L14:
        int r5 = this.c;
        String r6 = this.b.getToken();
        if (r6 != null) goto L17;
        r6 = "";
    L17:
        r2.A0(r3, r5, r6);
        if (this.c != 10) goto L30;
        com.yy.appbase.service.c0 r8 = ServiceManagerProxy.d();
        String r9 = null;
        if (r8 == null) goto L24;
        com.yy.hiyo.bbs.base.service.b r10 = (com.yy.hiyo.bbs.base.service.b) r8.U(com.yy.hiyo.bbs.base.service.b.class);
        if (r10 == null) goto L24;
        com.yy.hiyo.bbs.base.bean.a0 r11 = r10.Z7();
    L25:
        if (r11 == null) goto L27;
        r9 = r11.b;
    L27:
        if (r9 == null) goto L30;
        r4 = r9;
    L24:
        r11 = null;
    L30:
        String r12 = r4;
        com.yy.hiyo.bbs.base.a r13 = com.yy.hiyo.bbs.base.a.a;
        BasePostInfo r14 = this.b;
        Long r15 = r14.getCreatorUid();
        if (r15 == null) goto L33;
        long r16 = r15.longValue();
    L34:
        r13.n(r14, r16, "14", this.c, this.j, r12);
        return;
    L33:
        r16 = 0;
        goto L34
    L37:
        return;
    }

    public static /* synthetic */ void l(PostItemMoreManager r0) {
        O0(r0);
    }

    private final com.yy.framework.core.ui.dialog.frame.h l0() {
        if (this.e != null) goto L5;
        this.e = new com.yy.framework.core.ui.dialog.frame.h(this.a);
    L5:
        com.yy.framework.core.ui.dialog.frame.h r0 = this.e;
        Intrinsics.e(r0);
        return r0;
    }

    public static /* synthetic */ void m(PostItemMoreManager r0, View r1) {
        s0(r0, r1);
    }

    public static /* synthetic */ void n(PostItemMoreManager r0) {
        R0(r0);
    }

    public static /* synthetic */ void o(PostItemMoreManager r0) {
        g0(r0);
    }

    public static /* synthetic */ void p(PostItemMoreManager r0) {
        i0(r0);
    }

    private final void p0() {
        F0(R.string.channel_post_remove_content, new y(this));
    }

    public static /* synthetic */ void q(PostItemMoreManager r0) {
        H0(r0);
    }

    private static final void q0(PostItemMoreManager r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.e r5 = r3.d;
        ChannelPostInfo r0 = r3.i;
        String r1 = "";
        if (r0 == null) goto L6;
        String r2 = r0.getMyChannelId();
        if (r2 == null) goto L6;
    L7:
        String r6 = r3.b.getPostId();
        if (r6 == null) goto L11;
        r1 = r6;
    L11:
        r5.i(r2, r1, new g(r3));
        return;
    L6:
        r2 = "";
        goto L7
    }

    public static /* synthetic */ void r(PostItemMoreManager r0) {
        T0(r0);
    }

    private final void r0() {
        F0(R.string.channel_post_remove_digest_content, new a0(this));
    }

    public static /* synthetic */ void s(PostItemMoreManager r0) {
        J0(r0);
    }

    private static final void s0(PostItemMoreManager r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.e r5 = r3.d;
        ChannelPostInfo r0 = r3.i;
        String r1 = "";
        if (r0 == null) goto L6;
        String r2 = r0.getMyChannelId();
        if (r2 == null) goto L6;
    L7:
        String r6 = r3.b.getPostId();
        if (r6 == null) goto L11;
        r1 = r6;
    L11:
        r5.j(r2, r1, new h(r3));
        return;
    L6:
        r2 = "";
        goto L7
    }

    public static /* synthetic */ void t(PostItemMoreManager r0) {
        L0(r0);
    }

    private final void t0() {
        F0(R.string.channel_post_remove_top_content, new v(this));
    }

    public static /* synthetic */ void u(PostItemMoreManager r0, View r1) {
        q0(r0, r1);
    }

    private static final void u0(PostItemMoreManager r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.e r5 = r3.d;
        ChannelPostInfo r0 = r3.i;
        String r1 = "";
        if (r0 == null) goto L6;
        String r2 = r0.getMyChannelId();
        if (r2 == null) goto L6;
    L7:
        String r6 = r3.b.getPostId();
        if (r6 == null) goto L11;
        r1 = r6;
    L11:
        r5.k(r2, r1, new i(r3));
        return;
    L6:
        r2 = "";
        goto L7
    }

    public static /* synthetic */ void v(PostItemMoreManager r0) {
        h0(r0);
    }

    private final void v0() {
        String r0 = this.b.getPostId();
        if (r0 == null) goto L5;
        ((com.yy.hiyo.bbs.base.service.h) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.h.class)).rf(r0);
    L5:
        ToastUtils.m(this.a, R.string.tips_post_uninteresting_click, 0);
    }

    public static /* synthetic */ void w(PostItemMoreManager r0) {
        f0(r0);
    }

    private final void w0(String r3, boolean r4) {
        if (r4 == false) goto L4;
        String r0 = "Confirm hide Post on Activity Page";
    L5:
        com.yy.appbase.ui.dialog.f0 r5 = new com.yy.appbase.ui.dialog.f0.e().e(r0).c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new j(r4, this, r3)).a();
        l0().x(r5);
        return;
    L4:
        r0 = "Confirm stick to bottom";
        goto L5
    }

    public static /* synthetic */ void x(PostItemMoreManager r0) {
        P0(r0);
    }

    static /* synthetic */ void x0(PostItemMoreManager r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.w0(r1, r2);
    }

    public static /* synthetic */ void y(PostItemMoreManager r0) {
        X0(r0);
    }

    public static /* synthetic */ void z(PostItemMoreManager r0) {
        N0(r0);
    }

    private final void z0() {
        F0(R.string.channel_post_top_content, new w(this));
    }

    public final void B0(int r1) {
        this.f = r1;
    }

    public final void C0(int r1) {
        this.j = r1;
    }

    public final void G0(@NotNull FollowType r11) {
        Intrinsics.checkNotNullParameter(r11, "followType");
        com.yy.hiyo.bbs.b1 r0 = com.yy.hiyo.bbs.b1.a;
        r0.y0(this.c, this.b, this.f, this.j);
        boolean r1 = false;
        this.k = false;
        ArrayList<com.yy.framework.core.ui.dialog.popmenu.a> r2 = new ArrayList();
        int r3 = this.c;
        if (r3 == 6) goto L38;
        if (r3 == 21) goto L38;
        com.yy.appbase.service.c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L10;
        com.yy.hiyo.bbs.base.service.g r5 = (com.yy.hiyo.bbs.base.service.g) r4.U(com.yy.hiyo.bbs.base.service.g.class);
        if (r5 == null) goto L10;
        Boolean r6 = Boolean.valueOf(r5.CB());
    L11:
        Intrinsics.e(r6);
        if (r6.booleanValue() == false) goto L26;
        BasePostInfo.b r7 = this.b.getExtData();
        if (r7 != null) goto L16;
    L18:
        boolean r8 = false;
    L19:
        if (r8 == false) goto L21;
        com.yy.framework.core.ui.dialog.popmenu.a r9 = new com.yy.framework.core.ui.dialog.popmenu.a("Delete from Digest", new com.yy.hiyo.bbs.bussiness.post.postmore.b(this));
    L22:
        r2.add(r9);
        r2.add(new com.yy.framework.core.ui.dialog.popmenu.a("Stick to top", new com.yy.hiyo.bbs.bussiness.post.postmore.d(this)));
        r2.add(new com.yy.framework.core.ui.dialog.popmenu.a("Stick to bottom", new com.yy.hiyo.bbs.bussiness.post.postmore.e(this)));
        r2.add(new com.yy.framework.core.ui.dialog.popmenu.a("Stick Post on Activity Page", new com.yy.hiyo.bbs.bussiness.post.postmore.f(this)));
        r2.add(new com.yy.framework.core.ui.dialog.popmenu.a("Hide Post on Activity Page", new com.yy.hiyo.bbs.bussiness.post.postmore.g(this)));
        r2.add(new com.yy.framework.core.ui.dialog.popmenu.a("Offline", new com.yy.hiyo.bbs.bussiness.post.postmore.h(this)));
        if (com.yy.hiyo.bbs.base.f.a.g(this.b.getTagId()) == true) goto L26;
        r2.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_remove_post_tag), new com.yy.hiyo.bbs.bussiness.post.postmore.i(this)));
        this.k = true;
        goto L26
    L21:
        r9 = new com.yy.framework.core.ui.dialog.popmenu.a("Add to Digest", new com.yy.hiyo.bbs.bussiness.post.postmore.c(this));
        goto L22
    L16:
        if (r7.e() != true) goto L18;
        r8 = true;
    L26:
        if (a.a[r11.ordinal()] != 2) goto L38;
        RelationInfo r12 = this.b.getRelation();
        if (r12 != null) goto L31;
    L33:
        boolean r13 = false;
    L34:
        if (r13 == false) goto L36;
        com.yy.framework.core.ui.dialog.popmenu.a r14 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.btn_post_unfollow), new com.yy.hiyo.bbs.bussiness.post.postmore.j(this));
    L37:
        r2.add(r14);
        goto L38
    L36:
        r14 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.btn_post_follow), new com.yy.hiyo.bbs.bussiness.post.postmore.k(this));
        goto L37
    L31:
        if (r12.isFollow() != true) goto L33;
        r13 = true;
    L10:
        r6 = null;
    L38:
        int r15 = this.c;
        if (r15 != 6) goto L41;
        d0(r2);
    L80:
        l0().v(r2, true, true);
        r0.C0(this.b);
        return;
    L41:
        if (r15 != 21) goto L43;
        Z(r2);
        goto L80
    L43:
        r2.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_content_violation_report), new com.yy.hiyo.bbs.bussiness.post.postmore.m(this)));
        r2.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_copyright_infringement_report), new x(this)));
        if (com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(this.b) == null) goto L46;
        r2.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_music_report), new b0(this)));
    L46:
        r2.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.btn_post_unlike), new c0(this)));
        if (com.yy.base.utils.r.e(this.b.getPostId()) == true) goto L55;
        Long r16 = this.b.getCreatorUid();
        long r10 = com.yy.appbase.account.b.n();
        if (r16 != null) goto L52;
    L53:
        r2.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.tips_block_post), new d0(this)));
        goto L55
    L52:
        if (r16.longValue() != r10) goto L53;
    L55:
        if (com.yy.base.utils.r.e(this.b.getPostId()) == true) goto L63;
        Long r17 = this.b.getCreatorUid();
        long r18 = com.yy.appbase.account.b.n();
        if (r17 != null) goto L60;
    L61:
        r2.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.add_to_black_list), new e0(this)));
        goto L63
    L60:
        if (r17.longValue() != r18) goto L61;
    L63:
        if (this.c != 3) goto L80;
        if (((com.yy.hiyo.bbs.base.service.j) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.j.class)).hk(this.b.getTagId(), com.yy.appbase.account.b.n()) == false) goto L80;
        BasePostInfo.b r19 = this.b.getExtData();
        if (r19 == null) goto L72;
        if (r19.f() != true) goto L72;
        r1 = true;
    L72:
        if (r1 == false) goto L74;
        com.yy.framework.core.ui.dialog.popmenu.a r110 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_delete_from_digest), new f0(this));
    L75:
        r2.add(r110);
        if (this.k == true) goto L80;
        if (com.yy.hiyo.bbs.base.f.a.g(this.b.getTagId()) == true) goto L80;
        r2.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_remove_post_tag), new h0(this)));
        this.k = true;
        goto L80
    L74:
        r110 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.title_add_to_digest), new g0(this));
        goto L75
    }

    public final void b1(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        this.b = r2;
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
        this.i = r1;
    }
}
