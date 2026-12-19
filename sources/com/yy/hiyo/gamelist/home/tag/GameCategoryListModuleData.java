package com.yy.hiyo.gamelist.home.tag;

import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GameCategoryListModuleData extends AModuleData {

    @NotNull
    private List<PageInfo> categoryList;

    @Nullable
    private TagPresenter mPresenter;
    private int showLimit;

    public GameCategoryListModuleData() {
        this.categoryList = kotlin.collections.r.m();
        AModuleData.a r0 = this.contentMargin;
        r0.d = AModuleData.DP_5;
    }

    public static /* synthetic */ void b(Object r0, GameCategoryListModuleData r1, String r2) {
        initPresenter$lambda$3$lambda$2$lambda$1(r0, r1, r2);
    }

    public static /* synthetic */ void c(GameCategoryListModuleData r0, String r1) {
        initPresenter$lambda$3$lambda$2$lambda$1$lambda$0(r0, r1);
    }

    public static /* synthetic */ void e(GameCategoryListModuleData r0, Function0 r1, Object r2, List r3) {
        initPresenter$lambda$3(r0, r1, r2, r3);
    }

    private static final void initPresenter$lambda$3(final GameCategoryListModuleData r1, Function0 r2, final Object r3, List r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$callback");
        if (r4 == null) goto L6;
        r1.categoryList = r4;
        r2.invoke();
        TagPresenter r5 = (TagPresenter) r3;
        r5.vc().j(r5.mo770getLifeCycleOwner(), new e(r3, r1));
        return;
    }

    private static final void initPresenter$lambda$3$lambda$2$lambda$1(Object r1, final GameCategoryListModuleData r2, final String r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullExpressionValue(r3, "gid");
        if (r3.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        ((TagPresenter) r1).Qa();
        com.yy.base.taskexecutor.u.X(new c(r2, r3), 2000);
        return;
    L9:
        return;
    L5:
        r0 = false;
        goto L6
    }

    private static final void initPresenter$lambda$3$lambda$2$lambda$1$lambda$0(GameCategoryListModuleData r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PageInfo r3 = (PageInfo) kotlin.collections.r.k0(r1.categoryList, 0);
        if (r3 == null) goto L8;
        x r4 = r3.b();
        if (r4 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r2, "gid");
        r4.xc(r2);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData
    public int calTotalRow() {
        return 1;
    }

    @NotNull
    public final List<PageInfo> getCategoryList() {
        return this.categoryList;
    }

    @Nullable
    public final TagPresenter getPresenter() {
        return this.mPresenter;
    }

    public final int getShowLimit() {
        return this.showLimit;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    public boolean hasMore() {
        return true;
    }

    public final void initPresenter(@NotNull final Function0<Unit> r13) {
        Intrinsics.checkNotNullParameter(r13, "callback");
        if (this.mPresenter != null) goto L8;
        final Object r0 = com.yy.framework.core.v.r().m(com.yy.appbase.a.m.c, new com.yy.hiyo.gamelist.base.bean.f(GameTagModel.a.s().a(), null, null, null, 0, 30, null));
        if ((r0 instanceof TagPresenter) == false) goto L9;
        TagPresenter r1 = (TagPresenter) r0;
        this.mPresenter = r1;
        r1.gf(this.showLimit, this).j(r1.mo770getLifeCycleOwner(), new d(this, r13, r0));
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    @Nullable
    public AModuleData morePageData() {
        return null;
    }

    public final void setCategoryList(@NotNull List<PageInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.categoryList = r2;
    }

    public final void setShowLimit(int r1) {
        this.showLimit = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 10027;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData, com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public boolean visible() {
        if (this.mPresenter != null) goto L5;
    L7:
        return false;
    L5:
        if ((!this.categoryList.isEmpty()) == false) goto L7;
        return true;
    }
}
