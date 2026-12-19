package com.yy.hiyo.gamelist.home.adapter.item.favourite;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.gamelist.home.adapter.item.favorite.FavoriteDetailData;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class FavouriteGameListWindow extends DefaultWindow {

    @NotNull
    public static final a g = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public FavouriteGameListWindow(@NotNull final Context r5, @NotNull final h r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "controller");
        super(r5, r6, "HomeGameFavourite");
        this.a = k.b(new FavouriteGameListWindow$mRootView$2(r5));
        this.b = k.b(new FavouriteGameListWindow$mTitleBar$2(this));
        this.c = k.b(new FavouriteGameListWindow$mRecycleView$2(this));
        this.d = k.b(new FavouriteGameListWindow$mStatusView$2(this));
        this.f = k.b(new FavouriteGameListWindow$mAdapter$2(this));
        setBackgroundColor(x0.b(R.color.white));
        getBaseLayer().addView(getMRootView(), new ViewGroup.LayoutParams(-1, -1));
        getMTitleBar().setNavigationOnClickListener(new i(r5, r6));
        getMRecycleView().setLayoutManager(new LinearLayoutManager(r5));
        getMRecycleView().setAdapter(getMAdapter());
        getMStatusView().showLoading();
    }

    public static final /* synthetic */ View Ac(FavouriteGameListWindow r0) {
        return r0.getMRootView();
    }

    private final com.yy.hiyo.gamelist.home.adapter.b getMAdapter() {
        return (com.yy.hiyo.gamelist.home.adapter.b) this.f.getValue();
    }

    private final RecyclerView getMRecycleView() {
        Object r0 = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mRecycleView>(...)");
        return (RecyclerView) r0;
    }

    private final View getMRootView() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mRootView>(...)");
        return (View) r0;
    }

    private final CommonStatusLayout getMStatusView() {
        Object r0 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mStatusView>(...)");
        return (CommonStatusLayout) r0;
    }

    private final YYToolBar getMTitleBar() {
        Object r0 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mTitleBar>(...)");
        return (YYToolBar) r0;
    }

    public static /* synthetic */ void uc(Context r0, h r1, View r2) {
        wc(r0, r1, r2);
    }

    private static final void wc(Context r0, h r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$context");
        Intrinsics.checkNotNullParameter(r1, "$controller");
        ((Activity) r0).onBackPressed();
        r1.tO();
    }

    public static final /* synthetic */ RecyclerView xc(FavouriteGameListWindow r0) {
        return r0.getMRecycleView();
    }

    public final void Bc(@NotNull List<FavoriteDetailData> r2) {
        Intrinsics.checkNotNullParameter(r2, "dataList");
        getMAdapter().setData(r2);
        if (r2.isEmpty() == false) goto L5;
        getMStatusView().showNoData();
        return;
    L5:
        getMStatusView().showContent();
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
    }
}
