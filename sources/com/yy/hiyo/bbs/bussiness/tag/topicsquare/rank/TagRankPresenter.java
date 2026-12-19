package com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.bbs.bussiness.tag.bean.v;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class TagRankPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.a {

    @NotNull
    private static final a i = null;

    @NotNull
    private final com.yy.appbase.safelivedata.a<d> a;

    @NotNull
    private final com.yy.appbase.safelivedata.a<List<e>> b;

    @NotNull
    private final com.yy.appbase.safelivedata.a<List<e>> c;

    @NotNull
    private final com.yy.appbase.safelivedata.a<List<e>> d;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> f;

    @NotNull
    private final v g;
    private k h;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public TagRankPresenter() {
        this.a = new com.yy.appbase.safelivedata.a();
        this.b = new com.yy.appbase.safelivedata.a();
        this.c = new com.yy.appbase.safelivedata.a();
        this.d = new com.yy.appbase.safelivedata.a();
        this.f = new com.yy.appbase.safelivedata.a();
        this.g = new v();
    }

    public static final /* synthetic */ void Xe(TagRankPresenter r0, List r1) {
        r0.Ze(r1);
    }

    public static final /* synthetic */ void Ye(TagRankPresenter r0, v r1) {
        r0.ff(r1);
    }

    private final void Ze(List<e> r3) {
        TagRankModel.a.f(r3, new TagRankPresenter$fetchCreator$1(this));
    }

    private final void ff(v r4) {
        m.l("Bbs.TagSquare.TagRank.Presenter", "updatePage from " + this.g + ", to " + r4, new Object[0]);
        this.g.i(r4.d());
        this.g.g(r4.b());
        this.g.h(r4.c());
        ef().q(Boolean.valueOf(r4.e() ^ true));
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.a
    public /* bridge */ /* synthetic */ LiveData J8() {
        return df();
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.a
    public void M6(long r4) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r4));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r0.setSource(17);
        com.yy.framework.core.v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, 1, -1, r0);
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.a
    public /* bridge */ /* synthetic */ LiveData M8() {
        return cf();
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.a
    public /* bridge */ /* synthetic */ LiveData Me() {
        return ef();
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.a
    public void Tb(@NotNull final k r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        m.l("Bbs.TagSquare.TagRank.Presenter", "preload " + this.g + ", " + r4, new Object[0]);
        this.h = r4;
        d r0 = r4.b();
        if (r0 == null) goto L5;
        af().n(r0);
    L5:
        TagRankModel.a.d(this.g, r4, new TagRankPresenter$preload$2(this, r4));
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.a
    public /* bridge */ /* synthetic */ LiveData ae() {
        return af();
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<d> af() {
        return this.a;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<List<e>> bf() {
        return this.b;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<List<e>> cf() {
        return this.c;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<List<e>> df() {
        return this.d;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Boolean> ef() {
        return this.f;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.a
    public void loadMore() {
        StringBuilder r0 = new StringBuilder();
        r0.append("loadMore ");
        r0.append(this.g);
        r0.append(", ");
        k r1 = this.h;
        k r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x(RemoteMessageConst.MessageBody.PARAM);
        r1 = null;
    L5:
        r0.append(r1);
        m.l("Bbs.TagSquare.TagRank.Presenter", r0.toString(), new Object[0]);
        TagRankModel r3 = TagRankModel.a;
        v r4 = this.g;
        k r5 = this.h;
        if (r5 != null) goto L8;
        Intrinsics.x(RemoteMessageConst.MessageBody.PARAM);
    L9:
        r3.d(r4, r2, new AnonymousClass1(this));
        return;
    L8:
        r2 = r5;
        goto L9
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        b1 r0 = b1.a;
        k r1 = this.h;
        if (r1 != null) goto L5;
        Intrinsics.x(RemoteMessageConst.MessageBody.PARAM);
        r1 = null;
    L5:
        r0.E1(r1.a());
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.a
    public void u8(@NotNull e r9) {
        Intrinsics.checkNotNullParameter(r9, "item");
        ((com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class)).Fe(new w0(r9.e(), 7, false, 4, null));
        b1 r0 = b1.a;
        k r1 = this.h;
        if (r1 != null) goto L5;
        Intrinsics.x(RemoteMessageConst.MessageBody.PARAM);
        r1 = null;
    L5:
        r0.F1(r1.a(), r9.e());
    }
}
