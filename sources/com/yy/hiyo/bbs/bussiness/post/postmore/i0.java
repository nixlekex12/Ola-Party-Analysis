package com.yy.hiyo.bbs.bussiness.post.postmore;

import android.content.Context;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class i0 {

    @NotNull
    public static final i0 a = null;

    public static final class a implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postitem.e a;
        final /* synthetic */ BasePostInfo b;
        final /* synthetic */ Context c;

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postmore.i0$a$a, reason: collision with other inner class name */
        public static final class C1112a implements com.yy.appbase.callback.b<Boolean> {
            final /* synthetic */ Context a;
            final /* synthetic */ BasePostInfo b;

            C1112a(Context r1, BasePostInfo r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                ToastUtils.m(this.a, R.string.channel_post_toast_digest_fail, 0);
            }

            public void a(@Nullable Boolean r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                ToastUtils.m(this.a, R.string.channel_post_toast_digest_suc, 0);
                com.yy.framework.core.z r4 = com.yy.framework.core.z.i();
                int r5 = com.yy.hiyo.bbs.a1.a.r();
                String r0 = this.b.getPostId();
                if (r0 != null) goto L5;
                r0 = "";
            L5:
                r4.l(com.yy.framework.core.y.b(r5, r0));
            }
        }

        a(com.yy.hiyo.bbs.bussiness.post.postitem.e r1, BasePostInfo r2, Context r3) {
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
            com.yy.hiyo.bbs.bussiness.post.postitem.e r0 = this.a;
            String r1 = this.b.getPostId();
            Intrinsics.e(r1);
            r0.s(r1, this.b.getTagId(), true, new C1112a(this.c, this.b));
        }
    }

    public static final class b implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postitem.e a;
        final /* synthetic */ BasePostInfo b;
        final /* synthetic */ Context c;

        public static final class a implements com.yy.appbase.callback.b<Boolean> {
            final /* synthetic */ Context a;
            final /* synthetic */ BasePostInfo b;

            a(Context r1, BasePostInfo r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                ToastUtils.m(this.a, R.string.channel_post_remove_digest_fail, 0);
            }

            public void a(@Nullable Boolean r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                ToastUtils.m(this.a, R.string.channel_post_remove_digest_suc, 0);
                com.yy.framework.core.z r4 = com.yy.framework.core.z.i();
                int r5 = com.yy.hiyo.bbs.a1.a.s();
                String r0 = this.b.getPostId();
                if (r0 != null) goto L5;
                r0 = "";
            L5:
                r4.l(com.yy.framework.core.y.b(r5, r0));
            }
        }

        b(com.yy.hiyo.bbs.bussiness.post.postitem.e r1, BasePostInfo r2, Context r3) {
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
            com.yy.hiyo.bbs.bussiness.post.postitem.e r0 = this.a;
            String r1 = this.b.getPostId();
            Intrinsics.e(r1);
            r0.s(r1, this.b.getTagId(), false, new a(this.c, this.b));
        }
    }

    public static final class c implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postitem.e a;
        final /* synthetic */ BasePostInfo b;
        final /* synthetic */ Context c;

        public static final class a implements com.yy.appbase.callback.b<String> {
            final /* synthetic */ BasePostInfo a;
            final /* synthetic */ Context b;

            a(BasePostInfo r1, Context r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                com.yy.base.logger.m.l("BasePost", "deletePost fail code: " + r1, new Object[0]);
            }

            public void a(@Nullable String r3, @NotNull Object... r4) {
                Intrinsics.checkNotNullParameter(r4, "ext");
                StringBuilder r5 = new StringBuilder();
                r5.append("removePostTag success postId: ");
                String r0 = this.a.getPostId();
                Intrinsics.e(r0);
                r5.append(r0);
                r5.append(", ");
                r5.append(r3);
                com.yy.base.logger.m.l("BasePost", r5.toString(), new Object[0]);
                ToastUtils.l(this.b, R.string.tip_remove_post_tag_success);
                String r1 = this.a.getPostId();
                if (r1 != null) goto L5;
                r1 = "";
            L5:
                if (r3 != null) goto L7;
                r3 = "";
            L7:
                com.yy.hiyo.bbs.bussiness.common.f0 r6 = new com.yy.hiyo.bbs.bussiness.common.f0(r1, r3);
                com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.bbs.a1.a.n(), r6));
            }
        }

        c(com.yy.hiyo.bbs.bussiness.post.postitem.e r1, BasePostInfo r2, Context r3) {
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
            com.yy.hiyo.bbs.bussiness.post.postitem.e r0 = this.a;
            String r1 = this.b.getPostId();
            Intrinsics.e(r1);
            r0.l(r1, new a(this.b, this.c));
        }
    }

    static {
        a = new i0();
    }

    private i0() {
    }

    public final void a(@NotNull com.yy.hiyo.bbs.bussiness.post.postitem.e r3, @NotNull BasePostInfo r4, @NotNull Context r5, @NotNull com.yy.framework.core.ui.dialog.frame.h r6) {
        Intrinsics.checkNotNullParameter(r3, "model");
        Intrinsics.checkNotNullParameter(r4, "info");
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "dialogLinkManager");
        r6.x(new com.yy.appbase.ui.dialog.f0.e().e(com.yy.base.utils.x0.k(R.string.tips_confirm_add_to_digest)).c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new a(r3, r4, r5)).a());
    }

    public final void b(@NotNull com.yy.hiyo.bbs.bussiness.post.postitem.e r3, @NotNull BasePostInfo r4, @NotNull Context r5, @NotNull com.yy.framework.core.ui.dialog.frame.h r6) {
        Intrinsics.checkNotNullParameter(r3, "model");
        Intrinsics.checkNotNullParameter(r4, "info");
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "dialogLinkManager");
        r6.x(new com.yy.appbase.ui.dialog.f0.e().e(com.yy.base.utils.x0.k(R.string.tips_confirm_delete_from_digest)).c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new b(r3, r4, r5)).a());
    }

    public final void c(@NotNull com.yy.hiyo.bbs.bussiness.post.postitem.e r3, @NotNull BasePostInfo r4, @NotNull Context r5, @NotNull com.yy.framework.core.ui.dialog.frame.h r6) {
        Intrinsics.checkNotNullParameter(r3, "model");
        Intrinsics.checkNotNullParameter(r4, "info");
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "dialogLinkManager");
        r6.x(new com.yy.appbase.ui.dialog.f0.e().e(com.yy.base.utils.x0.k(R.string.tip_remove_post_tag_confirm)).c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new c(r3, r4, r5)).a());
    }
}
