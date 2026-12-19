package com.yy.hiyo.bbs.bussiness.notice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class BbsLikeListWindow extends DefaultWindow {

    @NotNull
    private Context a;

    @Nullable
    private g0 b;
    private RecyclerView c;
    private me.drakeet.multitype.f d;

    @Nullable
    private LinearLayout f;

    @Nullable
    private a g;

    public interface a {
        void d();

        void jx(@Nullable Long r1);
    }

    public static final class b extends BaseItemBinder<UserInfoKS, com.yy.hiyo.channel.component.setting.adapter.viewholder.b> {
        final /* synthetic */ BbsLikeListWindow b;

        b(BbsLikeListWindow r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((com.yy.hiyo.channel.component.setting.adapter.viewholder.b) r1, (UserInfoKS) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, UserInfoKS r2) {
            q((com.yy.hiyo.channel.component.setting.adapter.viewholder.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull com.yy.hiyo.channel.component.setting.adapter.viewholder.b r2, @NotNull UserInfoKS r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.u(BbsLikeListWindow.wc(this.b));
        }

        @NotNull
        protected com.yy.hiyo.channel.component.setting.adapter.viewholder.b r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_notice_like);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,….layout.item_notice_like)");
            return new com.yy.hiyo.channel.component.setting.adapter.viewholder.b(r5);
        }
    }

    public BbsLikeListWindow(@NotNull Context r2, @Nullable g0 r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        super(r2, r3, r4);
        this.a = r2;
        this.b = r3;
        initView();
    }

    private static final void Ac(BbsLikeListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.g;
        if (r2 == null) goto L6;
        r2.d();
        return;
    }

    private final void initView() {
        setBackgroundColor(x0.b(R.color.white));
        YYLinearLayout r1 = new YYLinearLayout(getContext());
        this.f = r1;
        r1.setOrientation(1);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-1, -1);
        LinearLayout r4 = this.f;
        if (r4 == null) goto L6;
        r4.setLayoutParams(r2);
    L6:
        xc();
        YYRecyclerView r3 = new YYRecyclerView(this.a, "BbsLikeListWindow");
        this.c = r3;
        r3.setBackgroundColor(x0.b(R.color.white));
        RecyclerView r0 = this.c;
        RecyclerView r5 = null;
        if (r0 != null) goto L9;
        Intrinsics.x("mChannelListView");
        r0 = null;
    L9:
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        RecyclerView r6 = this.c;
        if (r6 != null) goto L12;
        Intrinsics.x("mChannelListView");
        r6 = null;
    L12:
        r6.setLayoutManager(new LinearLayoutManager(this.a));
        RecyclerView r7 = this.c;
        if (r7 != null) goto L15;
        Intrinsics.x("mChannelListView");
        r7 = null;
    L15:
        r7.setHasFixedSize(true);
        me.drakeet.multitype.f r8 = new me.drakeet.multitype.f();
        this.d = r8;
        r8.w(UserInfoKS.class, new b(this));
        RecyclerView r9 = this.c;
        if (r9 != null) goto L18;
        Intrinsics.x("mChannelListView");
        r9 = null;
    L18:
        me.drakeet.multitype.f r10 = this.d;
        if (r10 != null) goto L21;
        Intrinsics.x("mAdapter");
        r10 = null;
    L21:
        r9.setAdapter(r10);
        LinearLayout r11 = this.f;
        if (r11 == null) goto L28;
        RecyclerView r12 = this.c;
        if (r12 != null) goto L26;
        Intrinsics.x("mChannelListView");
    L27:
        r11.addView(r5);
        goto L28
    L26:
        r5 = r12;
    L28:
        getBaseLayer().addView(this.f);
    }

    public static /* synthetic */ void uc(BbsLikeListWindow r0, View r1) {
        Ac(r0, r1);
    }

    public static final /* synthetic */ a wc(BbsLikeListWindow r0) {
        return r0.g;
    }

    private final void xc() {
        SimpleTitleBar r0 = new SimpleTitleBar(getContext());
        r0.setLayoutParams(new LinearLayout.LayoutParams(-1, w0.d(48.0f)));
        r0.C3(R.drawable.icon_nav_back, new d(this));
        r0.setBottomLineVisibility(true);
        r0.setLeftTitle(x0.k(R.string.title_square_notifaction));
        LinearLayout r1 = this.f;
        if (r1 == null) goto L6;
        r1.addView(r0);
        return;
    }

    public final void Bc(@NotNull List<UserInfoKS> r4) {
        Intrinsics.checkNotNullParameter(r4, "userInfoKSList");
        me.drakeet.multitype.f r0 = this.d;
        me.drakeet.multitype.f r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mAdapter");
        r0 = null;
    L5:
        r0.y(r4);
        me.drakeet.multitype.f r5 = this.d;
        if (r5 != null) goto L8;
        Intrinsics.x("mAdapter");
    L9:
        r1.notifyDataSetChanged();
        return;
    L8:
        r1 = r5;
        goto L9
    }

    @Nullable
    public final g0 getMCallback() {
        return this.b;
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    public final void setListener(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.g = r2;
    }

    public final void setMCallback(@Nullable g0 r1) {
        this.b = r1;
    }

    public final void setMContext(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
