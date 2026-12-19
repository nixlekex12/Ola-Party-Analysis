package com.yy.hiyo.pk.video.business;

import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.presenter.PkBasePresenter;
import com.yy.hiyo.pk.video.data.PkDataManager;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class VideoPkMvpContext extends PageMvpContext {

    @NotNull
    public static final a n = null;
    private boolean l;
    private boolean m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        n = new a(null);
    }

    public VideoPkMvpContext(@NotNull FragmentActivity r2, @NotNull PkDataManager r3, @NotNull VideoPkCreateParam r4, @NotNull IHandlerCallback r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "dataManager");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r2, "FTPKCtx", new com.yy.hiyo.pk.video.business.a(r3, r4, r5));
    }

    public final boolean g() {
        return this.m;
    }

    public final boolean h() {
        return this.l;
    }

    public final void i(long r5, long r7) {
        if (com.yy.appbase.account.b.n() != r5) goto L5;
    L7:
        boolean r6 = false;
    L8:
        this.m = r6;
        this.l = true;
        return;
    L5:
        if (com.yy.appbase.account.b.n() == r7) goto L7;
        r6 = true;
        goto L8
    }

    public final void k(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "pkId");
        List<com.yy.hiyo.mvp.base.e> r0 = d().g();
        Intrinsics.checkNotNullExpressionValue(r0, "presenterProvider.all");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        com.yy.hiyo.mvp.base.e r2 = (com.yy.hiyo.mvp.base.e) r1.next();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.pk.video.business.presenter.PkBasePresenter");
        ((PkBasePresenter) r2).onPhaseChanged(r4, r5, r6);
        goto L4
    }

    public final void l(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "pkId");
        List<com.yy.hiyo.mvp.base.e> r0 = d().g();
        Intrinsics.checkNotNullExpressionValue(r0, "presenterProvider.all");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        com.yy.hiyo.mvp.base.e r2 = (com.yy.hiyo.mvp.base.e) r1.next();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.pk.video.business.presenter.PkBasePresenter");
        ((PkBasePresenter) r2).onPkEnd(r4);
        goto L4
    }

    public final void m(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "pkId");
        List<com.yy.hiyo.mvp.base.e> r0 = d().g();
        Intrinsics.checkNotNullExpressionValue(r0, "presenterProvider.all");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        com.yy.hiyo.mvp.base.e r2 = (com.yy.hiyo.mvp.base.e) r1.next();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.pk.video.business.presenter.PkBasePresenter");
        ((PkBasePresenter) r2).onPkPunish(r4);
        goto L4
    }

    public final void n(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "pkId");
        List<com.yy.hiyo.mvp.base.e> r0 = d().g();
        Intrinsics.checkNotNullExpressionValue(r0, "presenterProvider.all");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        com.yy.hiyo.mvp.base.e r2 = (com.yy.hiyo.mvp.base.e) r1.next();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.pk.video.business.presenter.PkBasePresenter");
        ((PkBasePresenter) r2).onPkShowResult(r4);
        goto L4
    }

    public final void o(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "pkId");
        List<com.yy.hiyo.mvp.base.e> r0 = d().g();
        Intrinsics.checkNotNullExpressionValue(r0, "presenterProvider.all");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        com.yy.hiyo.mvp.base.e r2 = (com.yy.hiyo.mvp.base.e) r1.next();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.pk.video.business.presenter.PkBasePresenter");
        ((PkBasePresenter) r2).onPkStart(r4);
        goto L4
    }

    public final void p(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "pkId");
        List<com.yy.hiyo.mvp.base.e> r0 = d().g();
        Intrinsics.checkNotNullExpressionValue(r0, "presenterProvider.all");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        com.yy.hiyo.mvp.base.e r2 = (com.yy.hiyo.mvp.base.e) r1.next();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.pk.video.business.presenter.PkBasePresenter");
        ((PkBasePresenter) r2).onPking(r4);
        goto L4
    }

    public final void r(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "pkId");
        List<com.yy.hiyo.mvp.base.e> r0 = d().g();
        Intrinsics.checkNotNullExpressionValue(r0, "presenterProvider.all");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        com.yy.hiyo.mvp.base.e r2 = (com.yy.hiyo.mvp.base.e) r1.next();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.pk.video.business.presenter.PkBasePresenter");
        ((PkBasePresenter) r2).onResume(r4, r5);
        goto L4
    }
}
