package com.yy.hiyo.bbs.bussiness.tag.tagcreate;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class TagCreateVM extends BasePresenter<com.yy.hiyo.mvp.base.h> {

    @NotNull
    private final androidx.lifecycle.t<TagCreateWindow.a> a;

    @Nullable
    private h b;

    @NotNull
    private final androidx.lifecycle.t<TagBean> c;

    @NotNull
    private final androidx.lifecycle.t<Boolean> d;

    @NotNull
    private final androidx.lifecycle.t<CharSequence> f;

    @NotNull
    private final androidx.lifecycle.t<CharSequence> g;

    @NotNull
    private final androidx.lifecycle.t<String> h;
    private boolean i;

    public static final class a implements f0.a {
        final /* synthetic */ TagCreateVM a;

        a(TagCreateVM r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagcreate.f0.a
        public void a(int r3, @Nullable Exception r4) {
            StringBuilder r0 = new StringBuilder();
            r0.append("upload img failed errorCode:");
            r0.append(r3);
            r0.append(" errorMsg:");
            if (r4 == null) goto L5;
            String r5 = r4.getMessage();
        L6:
            r0.append(r5);
            com.yy.base.logger.m.d("TagCreateVM", r0.toString(), new Object[0]);
            ToastUtils.m(this.a.getMvpContext().getContext(), R.string.check_network_and_retry, 0);
            this.a.df().n(Boolean.FALSE);
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagcreate.f0.a
        public void onSuccess(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            TagCreateVM.Ye(this.a, r2);
        }
    }

    public static final class b implements com.yy.hiyo.bbs.base.callback.a {
        final /* synthetic */ TagCreateVM a;
        final /* synthetic */ String b;

        b(TagCreateVM r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.base.callback.a
        public void b(long r5, @Nullable String r7) {
            boolean r0 = false;
            com.yy.base.logger.m.d("TagCreateVM", "upload tag failed errorCode:" + r5 + " reason:" + r7, new Object[0]);
            this.a.df().n(Boolean.FALSE);
            if (r5 != ECode.E_CODE_SENSITIVE.getValue()) goto L6;
        L4:
            r0 = true;
        L8:
            Context r6 = this.a.getMvpContext().getContext();
            if (r0 == false) goto L11;
            int r8 = R.string.tip_create_tag_not_approved;
        L12:
            ToastUtils.l(r6, r8);
            return;
        L11:
            r8 = R.string.check_network_and_retry;
            goto L12
        L6:
            if (r5 != ECode.E_CODE_ALMOST_SENSITIVE.getValue()) goto L8;
            goto L8
        }

        @Override // com.yy.hiyo.bbs.base.callback.a
        public void c(@Nullable String r4) {
            this.a.lf(false);
            this.a.df().n(Boolean.FALSE);
            if (r4 == null) goto L6;
            TagBean r5 = new TagBean.a().Y(r4).h();
            this.a.ef().n(r5);
            return;
        L6:
            com.yy.base.logger.m.w("TagCreateVM", "upload tag failed with E_CODE_TAG_IS_EXISTS, but searching result return null!!", new Object[0]);
        }

        @Override // com.yy.hiyo.bbs.base.callback.a
        public void onSuccess(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "tagId");
            this.a.lf(false);
            this.a.df().n(Boolean.FALSE);
            TagCreateVM r0 = this.a;
            TagBean.a r5 = TagBean.Companion.a().Y(r4).d0(false).o0(String.valueOf(this.a.gf().f())).l(String.valueOf(this.a.ff().f()));
            String r1 = this.b;
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            r0.m722if(r5.Z(r1).h());
        }
    }

    public TagCreateVM() {
        this.a = new androidx.lifecycle.t();
        this.c = new androidx.lifecycle.t();
        this.d = new androidx.lifecycle.t();
        this.f = new androidx.lifecycle.t();
        this.g = new androidx.lifecycle.t();
        this.h = new androidx.lifecycle.t();
        this.i = true;
        jf();
    }

    public static /* synthetic */ void Xe(TagCreateVM r0, com.yy.hiyo.bbs.base.bean.b r1) {
        kf(r0, r1);
    }

    public static final /* synthetic */ void Ye(TagCreateVM r0, String r1) {
        r0.af(r1);
    }

    private final void af(String r6) {
        String.valueOf(this.f.f());
        String.valueOf(this.g.f());
        com.yy.hiyo.bbs.base.service.j r0 = (com.yy.hiyo.bbs.base.service.j) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.j.class);
        String r1 = String.valueOf(this.f.f());
        String r2 = String.valueOf(this.g.f());
        if (r6 != null) goto L5;
        String r3 = "";
    L6:
        r0.Yp(r1, r2, r3, new b(this, r6));
        return;
    L5:
        r3 = r6;
        goto L6
    }

    private static final void kf(TagCreateVM r2, com.yy.hiyo.bbs.base.bean.b r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        androidx.lifecycle.t<TagCreateWindow.a> r4 = r2.a;
        Intrinsics.checkNotNullExpressionValue(r3, "config");
        r4.q(new TagCreateWindow.a.C1128a(r3));
    }

    public final void Ze() {
        this.d.n(Boolean.TRUE);
        String r0 = this.h.f();
        if (r0 != null) goto L5;
    L10:
        r0 = null;
    L11:
        if (r0 != null) goto L14;
        this.d.n(Boolean.FALSE);
        this.h.q(null);
        return;
    L14:
        return;
    L5:
        if (new File(r0).exists() == true) goto L8;
        r0 = null;
    L8:
        if (r0 == null) goto L10;
        f0.a.c(r0, new a(this));
        goto L11
    }

    public final boolean bf() {
        return this.i;
    }

    @NotNull
    public final androidx.lifecycle.t<TagCreateWindow.a> cf() {
        return this.a;
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> df() {
        return this.d;
    }

    @NotNull
    public final androidx.lifecycle.t<TagBean> ef() {
        return this.c;
    }

    @NotNull
    public final androidx.lifecycle.t<CharSequence> ff() {
        return this.g;
    }

    @NotNull
    public final androidx.lifecycle.t<CharSequence> gf() {
        return this.f;
    }

    @NotNull
    public final androidx.lifecycle.t<String> hf() {
        return this.h;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void m722if(@NotNull TagBean r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.TAG);
        if ((this.b instanceof h.b) == false) goto L5;
        com.yy.framework.core.v.r().a(com.yy.appbase.a.s.h);
        h r0 = this.b;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagcreate.TagCreateFrom.POST");
        ((h.b) r0).a().invoke(r10);
    L6:
        com.yy.framework.core.y r1 = com.yy.framework.core.y.a(a1.a.t());
        r1.b = r10.getMId();
        com.yy.framework.core.z.i().l(r1);
        return;
    L5:
        com.yy.framework.core.v r2 = com.yy.framework.core.v.r();
        r2.a(com.yy.appbase.a.s.h);
        r2.e(com.yy.appbase.a.s.a, new w0(r10.getMId(), 8, false, 4, null));
        goto L6
    }

    public final void jf() {
        this.a.q(TagCreateWindow.a.c.a);
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.g.class)).mc(new k(this), true);
    }

    public final void lf(boolean r1) {
        this.i = r1;
    }

    public final void mf(@Nullable h r1) {
        this.b = r1;
    }
}
