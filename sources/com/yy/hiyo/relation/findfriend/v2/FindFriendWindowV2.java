package com.yy.hiyo.relation.findfriend.v2;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.relation.findfriend.v2.data.d;
import com.yy.hiyo.relation.findfriend.v2.data.e;
import com.yy.hiyo.relation.findfriend.v2.data.g;
import com.yy.hiyo.relation.findfriend.v2.data.h;
import com.yy.hiyo.relation.findfriend.v2.data.i;
import com.yy.hiyo.relation.findfriend.v2.data.l;
import com.yy.hiyo.relation.findfriend.v2.data.m;
import com.yy.hiyo.relation.findfriend.v2.data.n;
import com.yy.hiyo.relation.findfriend.v2.data.o;
import com.yy.hiyo.relation.findfriend.v2.ui.SearchFriendViewHolder;
import com.yy.hiyo.relation.findfriend.v2.ui.viewholder.ContactPersonViewHolder;
import com.yy.hiyo.relation.findfriend.v2.ui.viewholder.FollowingUserChannelViewHolder;
import com.yy.hiyo.relation.findfriend.v2.ui.viewholder.FollowingUserGameViewHolder;
import com.yy.hiyo.relation.findfriend.v2.ui.viewholder.FollowingUserViewHolder;
import com.yy.hiyo.relation.findfriend.v2.ui.viewholder.GuideAuthorizeViewHolder;
import com.yy.hiyo.relation.findfriend.v2.ui.viewholder.NoHagoFriendViewHolder;
import com.yy.hiyo.relation.findfriend.v2.ui.viewholder.RecommendFriendViewHolder;
import com.yy.hiyo.relation.findfriend.v2.ui.viewholder.ShareChannelViewHolder;
import com.yy.hiyo.relation.findfriend.v2.ui.viewholder.ShareLinkViewHolder;
import com.yy.hiyo.relation.findfriend.v2.ui.viewholder.SlidableAuthViewHolder;
import com.yy.hiyo.relation.findfriend.v2.ui.viewholder.UnfollowUserChannelViewHolder;
import com.yy.hiyo.relation.findfriend.v2.ui.viewholder.UnfollowUserGameViewHolder;
import com.yy.hiyo.relation.findfriend.v2.ui.viewholder.UnfollowUserViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
public final class FindFriendWindowV2 extends DefaultWindow {

    @NotNull
    private final FragmentActivity a;

    @NotNull
    private final g0 b;
    private SimpleTitleBar c;
    private CommonStatusLayout d;
    private YYRecyclerView f;

    @NotNull
    private final List<e0> g;

    @NotNull
    private final j h;

    public FindFriendWindowV2(@NotNull FragmentActivity r2, @NotNull g0 r3) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Intrinsics.checkNotNullParameter(r3, "callbacks");
        super(r2, r3, "FindFriendsWindowV2");
        this.a = r2;
        this.b = r3;
        this.g = new ArrayList();
        this.h = k.a(LazyThreadSafetyMode.NONE, new FindFriendWindowV2$listAdapter$2(this));
        Ac();
    }

    private final void Ac() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_find_friends_window_v2, getBaseLayer(), true);
        initView();
        Cc();
        Fc();
        Bc();
    }

    private final void Bc() {
        YYRecyclerView r0 = this.f;
        if (r0 != null) goto L5;
        Intrinsics.x("listView");
        r0 = null;
    L5:
        r0.setAdapter(getListAdapter());
    }

    private final void Cc() {
        SimpleTitleBar r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("titleBar");
        r0 = null;
    L5:
        r0.setNavOnClickListener(new b(this));
    }

    private static final void Ec(FindFriendWindowV2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.onWindowExitEvent(true);
    }

    private final void Fc() {
        f r0 = getListAdapter();
        r0.w(g.class, GuideAuthorizeViewHolder.g.a(this.a));
        r0.w(i.class, NoHagoFriendViewHolder.g.a(this.a));
        r0.w(h.class, com.yy.hiyo.relation.findfriend.v2.ui.viewholder.c.b.a());
        r0.w(n.class, SlidableAuthViewHolder.h.a(this.a));
        r0.w(com.yy.hiyo.relation.findfriend.v2.data.k.class, SearchFriendViewHolder.b.a());
        r0.w(m.class, ShareLinkViewHolder.b.a());
        r0.w(l.class, ShareChannelViewHolder.f.a());
        r0.w(e.class, com.yy.hiyo.relation.findfriend.v2.ui.viewholder.b.b.a());
        r0.w(o.class, com.yy.hiyo.relation.findfriend.v2.ui.viewholder.f.c.a());
        r0.w(d.class, ContactPersonViewHolder.h.a());
        r0.w(com.yy.hiyo.relation.findfriend.v2.data.c.a.class, FollowingUserViewHolder.i.a());
        r0.w(com.yy.hiyo.relation.findfriend.v2.data.c.b.class, UnfollowUserViewHolder.i.a());
        r0.w(com.yy.hiyo.relation.findfriend.v2.data.a.C2285a.class, FollowingUserChannelViewHolder.i.a());
        r0.w(com.yy.hiyo.relation.findfriend.v2.data.a.b.class, UnfollowUserChannelViewHolder.j.a());
        r0.w(com.yy.hiyo.relation.findfriend.v2.data.j.class, RecommendFriendViewHolder.i.a());
        r0.w(com.yy.hiyo.relation.findfriend.v2.data.b.a.class, FollowingUserGameViewHolder.g.a());
        r0.w(com.yy.hiyo.relation.findfriend.v2.data.b.C2286b.class, UnfollowUserGameViewHolder.h.a());
    }

    private final f getListAdapter() {
        return (f) this.h.getValue();
    }

    private final void initView() {
        View r0 = findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.title_bar)");
        this.c = (SimpleTitleBar) r0;
        View r1 = findViewById(R.id.status_layout);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.status_layout)");
        this.d = (CommonStatusLayout) r1;
        View r2 = findViewById(R.id.list_view);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.list_view)");
        this.f = (YYRecyclerView) r2;
    }

    public static /* synthetic */ void uc(FindFriendWindowV2 r0, View r1) {
        Ec(r0, r1);
    }

    public static final /* synthetic */ List wc(FindFriendWindowV2 r0) {
        return r0.g;
    }

    @NotNull
    public final FragmentActivity getActivity() {
        return this.a;
    }

    @NotNull
    public final g0 getCallbacks() {
        return this.b;
    }

    public final void setDataList(@NotNull List<? extends e0> r4) {
        Intrinsics.checkNotNullParameter(r4, "itemList");
        CommonStatusLayout r0 = this.d;
        CommonStatusLayout r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("statusLayout");
        r0 = null;
    L6:
        if (r0.isShowLoading() == false) goto L12;
        CommonStatusLayout r2 = this.d;
        if (r2 != null) goto L10;
        Intrinsics.x("statusLayout");
    L11:
        r1.hideAllStatus();
        goto L12
    L10:
        r1 = r2;
    L12:
        this.g.clear();
        this.g.addAll(r4);
        getListAdapter().notifyDataSetChanged();
    }

    public final void showLoading() {
        CommonStatusLayout r0 = this.d;
        CommonStatusLayout r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("statusLayout");
        r0 = null;
    L6:
        if (r0.isShowLoading() == false) goto L8;
        return;
    L8:
        if ((!this.g.isEmpty()) == true) goto L17;
        CommonStatusLayout r2 = this.d;
        if (r2 != null) goto L13;
        Intrinsics.x("statusLayout");
    L14:
        r1.showLoading();
        return;
    L13:
        r1 = r2;
        goto L14
    }

    public final void xc(@NotNull List<? extends e0> r4) {
        Intrinsics.checkNotNullParameter(r4, "appendList");
        int r0 = this.g.size();
        int r1 = r4.size();
        this.g.addAll(r4);
        getListAdapter().notifyItemRangeInserted(r0, r1);
    }
}
