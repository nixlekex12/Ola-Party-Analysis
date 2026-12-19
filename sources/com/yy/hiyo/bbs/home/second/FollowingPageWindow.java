package com.yy.hiyo.bbs.home.second;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.bbs.databinding.l3;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FollowingPageWindow extends DefaultWindow {

    @NotNull
    public static final a h = null;

    @Nullable
    private Context a;

    @Nullable
    private v b;
    private View c;
    private me.drakeet.multitype.f d;

    @NotNull
    private List<Object> f;

    @NotNull
    private final l3 g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public FollowingPageWindow(@Nullable Context r4, @Nullable v r5, @Nullable String r6) {
        super(r4, r5, r6);
        this.a = r4;
        this.b = r5;
        this.f = new ArrayList();
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        l3 r8 = l3.c(r1, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(null, Win…ticePageBinding::inflate)");
        this.g = r8;
        Ac();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = l3.c(r9, null, false);
        goto L7
    }

    public /* synthetic */ FollowingPageWindow(Context r1, v r2, String r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = "followingPageWindow";
    L5:
        this(r1, r2, r3);
    }

    private final void Ac() {
        YYLinearLayout r0 = this.g.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        this.c = r0;
        Fc();
        this.g.d.setLayoutManager(new LinearLayoutManager(getContext()));
        this.g.d.setHasFixedSize(true);
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.d = r1;
        r1.y(this.f);
        me.drakeet.multitype.f r2 = this.d;
        View r3 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("mAdapter");
        r2 = null;
    L5:
        r2.w(com.yy.hiyo.bbs.home.bean.b.class, new FollowingPageWindow$createView$1(this));
        YYRecyclerView r4 = this.g.d;
        me.drakeet.multitype.f r5 = this.d;
        if (r5 != null) goto L8;
        Intrinsics.x("mAdapter");
        r5 = null;
    L8:
        r4.setAdapter(r5);
        this.g.b.L(false);
        this.g.b.R(new n(this));
        this.g.c.setOnStatusClickListener(new o(this));
        ViewGroup r6 = getBaseLayer();
        View r7 = this.c;
        if (r7 != null) goto L11;
        Intrinsics.x("mRootView");
    L12:
        r6.addView(r3);
        this.g.c.showLoading();
        return;
    L11:
        r3 = r7;
        goto L12
    }

    private static final void Bc(FollowingPageWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        v r3 = r1.b;
        if (r3 == null) goto L6;
        r3.loadMore();
        return;
    }

    private static final void Cc(FollowingPageWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g.c.showLoading();
        v r2 = r0.b;
        if (r2 == null) goto L6;
        r2.refresh();
        return;
    }

    private final void Fc() {
        this.g.f.setLeftTitle(x0.k(R.string.title_you_are_following));
        this.g.f.C3(R.drawable.icon_nav_back, new p(this));
    }

    private static final void Ic(FollowingPageWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        v r2 = r0.b;
        if (r2 == null) goto L6;
        r2.onBack();
        return;
    }

    public static /* synthetic */ void uc(FollowingPageWindow r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void wc(FollowingPageWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void xc(FollowingPageWindow r0, View r1) {
        Ic(r0, r1);
    }

    public final void Ec() {
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        this.g.b.v();
    }

    public final void Jc(@NotNull List<com.yy.hiyo.bbs.home.bean.b> r3) {
        Intrinsics.checkNotNullParameter(r3, "datas");
        if (com.yy.appbase.util.u.j(this) == false) goto L6;
        return;
    L6:
        if ((!r3.isEmpty()) == false) goto L11;
        this.f.addAll(r3);
        me.drakeet.multitype.f r0 = this.d;
        if (r0 != null) goto L10;
        Intrinsics.x("mAdapter");
        r0 = null;
    L10:
        r0.notifyItemInserted(this.f.size() - r3.size());
    L11:
        this.g.b.r();
    }

    @Nullable
    public final v getMCallback() {
        return this.b;
    }

    @Nullable
    public final Context getMContext() {
        return this.a;
    }

    public final void setData(@NotNull List<com.yy.hiyo.bbs.home.bean.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        CommonStatusLayout r0 = this.g.c;
        if (r0 == null) goto L9;
        r0.hideAllStatus();
    L9:
        if ((!r2.isEmpty()) == false) goto L14;
        this.f.clear();
        this.f.addAll(r2);
        me.drakeet.multitype.f r3 = this.d;
        if (r3 != null) goto L13;
        Intrinsics.x("mAdapter");
        r3 = null;
    L13:
        r3.notifyDataSetChanged();
        return;
    L14:
        showError();
    }

    public final void setMCallback(@Nullable v r1) {
        this.b = r1;
    }

    public final void setMContext(@Nullable Context r1) {
        this.a = r1;
    }

    public final void showError() {
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        CommonStatusLayout r0 = this.g.c;
        if (r0 == null) goto L9;
        r0.showError();
        return;
    }
}
