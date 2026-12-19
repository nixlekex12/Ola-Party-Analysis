package com.yy.hiyo.share.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.mvp.base.x;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class RecentChatView extends YYFrameLayout {
    public Function1<? super Long, Unit> a;

    @Nullable
    private final YYRecyclerView b;

    public static final class a extends BaseItemBinder<b, c> {
        final /* synthetic */ RecentChatView b;

        a(RecentChatView r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(RecentChatView r0, b r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(RecentChatView r0, b r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            r0.getOnUserClick().invoke(Long.valueOf(r1.c()));
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((c) r1, (b) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, b r2) {
            r((c) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull c r3, @NotNull final b r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            View r5 = r3.itemView;
            final RecentChatView r0 = this.b;
            r5.setOnClickListener(new d(r0, r4));
        }

        @NotNull
        protected c t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.share_recent_chat_item_view);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView");
            com.yy.weight.extensions.k.O(r5, 0.0f, 1, null);
            return new c(r5);
        }
    }

    @JvmOverloads
    public RecentChatView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public RecentChatView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View.inflate(r2, R.layout.share_recent_chat_view, this);
        this.b = (YYRecyclerView) findViewById(R.id.recyclerView);
    }

    public /* synthetic */ RecentChatView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @NotNull
    public final Function1<Long, Unit> getOnUserClick() {
        Function1 r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("onUserClick");
        return null;
    }

    @Nullable
    public final YYRecyclerView getRecyclerView() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull LiveData<List<b>> r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        final me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        r0.w(b.class, new a(this));
        YYRecyclerView r1 = this.b;
        if (r1 == null) goto L6;
        r1.setAdapter(r0);
    L6:
        r4.j(x.c.a(this), new com.yy.hiyo.mvp.base.a.u(new RecentChatView$setData$$inlined$observe$1(this, r0)));
    }

    public final void setOnUserClick(@NotNull Function1<? super Long, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
