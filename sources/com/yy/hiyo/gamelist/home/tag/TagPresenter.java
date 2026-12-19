package com.yy.hiyo.gamelist.home.tag;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.gamelist.base.bean.GameExtraInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class TagPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements r, com.yy.hiyo.gamelist.home.statistics.h.a, com.yy.framework.core.t {
    public com.yy.hiyo.gamelist.base.bean.f a;

    @NotNull
    private LiveData<Boolean> b;

    @NotNull
    private final com.yy.appbase.safelivedata.a<String> c;

    @NotNull
    private final kotlin.j d;
    private LiveData<List<PageInfo>> f;

    @NotNull
    private LiveData<List<m>> g;

    @Nullable
    private PageInfo h;

    public TagPresenter() {
        this.b = new com.yy.appbase.safelivedata.a();
        this.c = new com.yy.appbase.safelivedata.a();
        LiveData<Boolean> r0 = W0();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.appbase.safelivedata.SafeLiveData<kotlin.Boolean>");
        ((com.yy.appbase.safelivedata.a) r0).q(Boolean.TRUE);
        com.yy.hiyo.gamelist.home.statistics.h.f.h(this);
        this.d = kotlin.k.b(new TagPresenter$pageInfo$2(this));
        LiveData<List<m>> r1 = androidx.lifecycle.c0.a(GameTagModel.a.t(), new g0());
        Intrinsics.checkNotNullExpressionValue(r1, "map(GameTagModel.getTags…map result.toList()\n    }");
        this.g = r1;
    }

    public static /* synthetic */ void Xe(TagPresenter r0) {
        m779if(r0);
    }

    public static /* synthetic */ List Ye(TagPresenter r0, GameCategoryListModuleData r1, m r2, List r3) {
        return ef(r0, r1, r2, r3);
    }

    public static /* synthetic */ List Ze(int r0, TagPresenter r1, GameCategoryListModuleData r2, List r3) {
        return hf(r0, r1, r2, r3);
    }

    public static /* synthetic */ List af(List r0) {
        return mf(r0);
    }

    public static final /* synthetic */ LiveData bf(TagPresenter r0, m r1, int r2, GameCategoryListModuleData r3) {
        return r0.df(r1, r2, r3);
    }

    public static final /* synthetic */ LiveData cf(TagPresenter r0) {
        return r0.g;
    }

    private final LiveData<List<AItemData>> df(final m r6, int r7, final GameCategoryListModuleData r8) {
        if (r6.a().length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L11;
        GameTagModel r1 = GameTagModel.a;
        if (Intrinsics.c(r1.s().a(), r6.a()) == true) goto L11;
        LiveData<List<AItemData>> r9 = r1.p(false, r6.a(), r7);
    L12:
        LiveData<List<AItemData>> r10 = androidx.lifecycle.c0.a(r9, new h0(this, r8, r6));
        Intrinsics.checkNotNullExpressionValue(r10, "map(if (tag.id.isEmpty()…  return@map it\n        }");
        return r10;
    L11:
        r9 = GameTagModel.a.p(true, r6.a(), r7);
        goto L12
    L5:
        r0 = false;
        goto L6
    }

    private static final List ef(TagPresenter r4, GameCategoryListModuleData r5, m r6, List r7) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$tag");
        LiveData<Boolean> r8 = r4.W0();
        Intrinsics.f(r8, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Boolean>");
        ((androidx.lifecycle.t) r8).q(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r7, "it");
        Iterator r9 = r7.iterator();
        int r0 = 0;
    L4:
        if (r9.hasNext() == false) goto L15;
        Object r1 = r9.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        AItemData r3 = (AItemData) r1;
        r3.moduleRow = r0 / 2;
        r3.moduleColumn = r0 % 2;
        if (r5 == null) goto L12;
        r3.moduleData = r5;
    L12:
        if ((r3 instanceof AGameItemData) == false) goto L14;
        Map<String, m> r10 = kotlin.collections.j0.e(kotlin.o.a(r6.a(), r6));
        ((AGameItemData) r3).tag = r10;
    L14:
        r0 = r2;
        goto L4
    L15:
        return r7;
    }

    private final LiveData<List<PageInfo>> ff() {
        Object r0 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-pageInfo>(...)");
        return (LiveData) r0;
    }

    private static final List hf(final int r5, final TagPresenter r6, final GameCategoryListModuleData r7, List r8) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullExpressionValue(r8, "list");
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r8, 10));
        Iterator r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        r0.add(new PageInfo((m) r9.next(), Integer.valueOf(r5), new TagPresenter$getPageInfoList$2$1$1(r6, r5, r7)));
        goto L4
    L6:
        return r0;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private static final void m779if(TagPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.lf(r2.x().e(), r2.x().b());
    }

    private final void lf(String r4, GameExtraInfo r5) {
        com.yy.base.logger.m.l("TagGamePageModule", "startGame " + r4, new Object[0]);
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.HOME_START_GAME;
        Bundle r1 = new Bundle();
        r1.putString("gid", r4);
        if (r5 == null) goto L5;
        r1.putSerializable("game_ext", r5);
    L5:
        r0.setData(r1);
        com.yy.framework.core.v.r().v(r0);
    }

    private static final List mf(List r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        List r3 = kotlin.collections.r.X0(r2);
        r3.add(0, GameTagModel.a.s());
        return kotlin.collections.r.U0(r3);
    }

    @Override // com.yy.hiyo.gamelist.home.tag.r
    public void Qa() {
        vc().q("");
    }

    @Override // com.yy.hiyo.gamelist.home.tag.r
    @NotNull
    public LiveData<List<PageInfo>> S4() {
        return ff();
    }

    @Override // com.yy.hiyo.gamelist.home.tag.r
    public int Sa() {
        List<m> r0 = this.g.f();
        if (r0 == null) goto L12;
        Iterator<m> r1 = r0.iterator();
        int r2 = 0;
    L6:
        if (r1.hasNext() == false) goto L11;
        if (Intrinsics.c(r1.next().a(), x().c()) == true) goto L13;
        r2 = r2 + 1;
    L13:
        if (r2 >= 0) goto L15;
        return 0;
    L15:
        return r2;
    L11:
        r2 = -1;
        goto L13
    L12:
        r2 = 0;
        goto L13
    }

    @Override // com.yy.hiyo.gamelist.home.tag.r
    @NotNull
    public LiveData<Boolean> W0() {
        return this.b;
    }

    @Override // com.yy.hiyo.gamelist.home.statistics.h.a
    public void X3(@Nullable AItemData r2, @Nullable com.yy.yylite.commonbase.hiido.a r3) {
        PageInfo r4 = this.h;
        if (r4 == null) goto L9;
        if (r3 == null) goto L6;
        r3.p("label_id", r4.c().a());
    L6:
        if (r3 == null) goto L10;
        r3.p("topentrance_gid", x().a());
        return;
    L10:
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.tag.r
    public void b9(@NotNull PageInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "pageInfo");
        this.h = r2;
    }

    @Override // com.yy.hiyo.gamelist.home.tag.r
    @NotNull
    public LiveData<List<m>> gb() {
        return this.g;
    }

    @NotNull
    public LiveData<List<PageInfo>> gf(final int r3, @Nullable final GameCategoryListModuleData r4) {
        if (this.f != null) goto L5;
        LiveData<List<PageInfo>> r5 = androidx.lifecycle.c0.a(this.g, new j0(r3, this, r4));
        Intrinsics.checkNotNullExpressionValue(r5, "map(tagList) { list ->\n …          }\n            }");
        this.f = r5;
    L5:
        LiveData<List<PageInfo>> r6 = this.f;
        if (r6 != null) goto L9;
        Intrinsics.x("mLimitedPageInfo");
        return null;
    L9:
        return r6;
    }

    public final void jf(@NotNull com.yy.hiyo.gamelist.base.bean.f r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        kf(r3);
        LiveData<Boolean> r0 = W0();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Boolean>");
        ((androidx.lifecycle.t) r0).q(Boolean.valueOf(!GameTagModel.a.u()));
        vc().n(r3.e());
        GameExtraInfo r4 = r3.b();
        if (r4 == null) goto L5;
        Boolean r5 = Boolean.valueOf(r4.isAutoStart());
    L7:
        if (com.yy.appbase.extension.a.a(r5) == false) goto L10;
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.j, this);
        return;
    L10:
        return;
    L5:
        r5 = null;
        goto L7
    }

    public void kf(@NotNull com.yy.hiyo.gamelist.base.bean.f r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r4) {
        Intrinsics.checkNotNullParameter(r4, "notify");
        if (r4.a != com.yy.appbase.notify.a.j) goto L14;
        com.yy.base.logger.m.l("TagGamePageModule", "notify NotificationIdDef.GAME_DOWNLOAD_FINISH", new Object[0]);
        Object r5 = r4.b;
        String r1 = null;
        if ((r5 instanceof GameInfo) == false) goto L7;
        GameInfo r6 = (GameInfo) r5;
    L8:
        if (r6 == null) goto L11;
        r1 = r6.gid;
    L11:
        if (Intrinsics.c(r1, x().e()) == false) goto L15;
        com.yy.base.taskexecutor.u.X(new i0(this), 500);
        return;
    L15:
        return;
    L7:
        r6 = null;
        goto L8
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.gamelist.home.statistics.h.f.w(this);
        com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.j, this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.j, this);
    }

    @Override // com.yy.hiyo.gamelist.home.tag.r
    @NotNull
    public com.yy.appbase.safelivedata.a<String> vc() {
        return this.c;
    }

    @Override // com.yy.hiyo.gamelist.home.tag.r
    @NotNull
    public com.yy.hiyo.gamelist.base.bean.f x() {
        com.yy.hiyo.gamelist.base.bean.f r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x(RemoteMessageConst.MessageBody.PARAM);
        return null;
    }
}
