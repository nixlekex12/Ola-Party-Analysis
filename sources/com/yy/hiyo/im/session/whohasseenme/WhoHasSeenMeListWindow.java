package com.yy.hiyo.im.session.whohasseenme;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.AccessRecordDbBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.v;
import com.yy.hiyo.im.session.databinding.i1;
import com.yy.hiyo.im.session.databinding.k1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class WhoHasSeenMeListWindow extends DefaultWindow {

    @NotNull
    public static final a m = null;

    @NotNull
    private Context a;

    @NotNull
    private final List<AccessRecordDbBean> b;

    @NotNull
    private final Function1<View, Unit> c;

    @NotNull
    private final k1 d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;
    private View k;
    private me.drakeet.multitype.f l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<AccessRecordDbBean, WhoHasSeenMeItemHolder2> {
        b() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected WhoHasSeenMeItemHolder2 q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
            Intrinsics.checkNotNullParameter(r2, "inflater");
            Intrinsics.checkNotNullParameter(r3, "parent");
            i1 r4 = i1.c(r2, r3, false);
            Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
            return new WhoHasSeenMeItemHolder2(r4);
        }
    }

    static {
        m = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WhoHasSeenMeListWindow(@NotNull Context r3, @NotNull g0 r4, @NotNull List<AccessRecordDbBean> r5, @NotNull Function1<? super View, Unit> r6) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "uiCallbacks");
        Intrinsics.checkNotNullParameter(r5, "accessRecords");
        Intrinsics.checkNotNullParameter(r6, "backClick");
        super(r3, r4, "WhoHasSeenMe");
        this.a = r3;
        this.b = r5;
        this.c = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        k1 r9 = k1.c(r8, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(null, Lay…ListPageBinding::inflate)");
        this.d = r9;
        this.f = kotlin.k.b(new WhoHasSeenMeListWindow$statusLayout$2(this));
        this.g = kotlin.k.b(new WhoHasSeenMeListWindow$recyclerView$2(this));
        this.h = kotlin.k.b(new WhoHasSeenMeListWindow$noDataLayout$2(this));
        this.i = kotlin.k.b(new WhoHasSeenMeListWindow$noDataBtn$2(this));
        this.j = kotlin.k.b(new WhoHasSeenMeListWindow$titleBar$2(this));
        Ac();
        setEnableSwipeGesture(true);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = k1.c(r10, null, false);
        goto L7
    }

    private final void Ac() {
        YYLinearLayout r0 = this.d.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        this.k = r0;
        Cc();
        getRecyclerView().setLayoutManager(new LinearLayoutManager(getContext()));
        getRecyclerView().setHasFixedSize(true);
        getRecyclerView().addItemDecoration(new com.yy.hiyo.im.session.whohasseenme.a(x0.b(R.color.color_eeeeee)));
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.l = r1;
        r1.w(AccessRecordDbBean.class, new b());
        me.drakeet.multitype.f r2 = this.l;
        View r3 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("rvAdapter");
        r2 = null;
    L5:
        r2.y(this.b);
        YYRecyclerView r4 = getRecyclerView();
        me.drakeet.multitype.f r5 = this.l;
        if (r5 != null) goto L8;
        Intrinsics.x("rvAdapter");
        r5 = null;
    L8:
        r4.setAdapter(r5);
        getNoDataBtn().setOnClickListener(new s());
        ViewGroup r6 = getBaseLayer();
        View r7 = this.k;
        if (r7 != null) goto L11;
        Intrinsics.x("mRootView");
    L12:
        r6.addView(r3);
        return;
    L11:
        r3 = r7;
        goto L12
    }

    private static final void Bc(View r1) {
        v.r().a(com.yy.hiyo.mixmodule.base.b.p);
        com.yy.hiyo.im.session.base.report.a.a.l();
    }

    private final void Cc() {
        getTitleBar().setLeftTitle(x0.k(R.string.title_who_has_seen_me));
        SimpleTitleBar r0 = getTitleBar();
        final Function1<View, Unit> r1 = this.c;
        r0.C3(R.drawable.icon_nav_back, new t(r1));
    }

    private static final void Ec(Function1 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private final YYTextView getNoDataBtn() {
        return (YYTextView) this.i.getValue();
    }

    private final YYLinearLayout getNoDataLayout() {
        return (YYLinearLayout) this.h.getValue();
    }

    private final YYRecyclerView getRecyclerView() {
        return (YYRecyclerView) this.g.getValue();
    }

    private final CommonStatusLayout getStatusLayout() {
        return (CommonStatusLayout) this.f.getValue();
    }

    private final SimpleTitleBar getTitleBar() {
        return (SimpleTitleBar) this.j.getValue();
    }

    public static /* synthetic */ void uc(View r0) {
        Bc(r0);
    }

    public static /* synthetic */ void wc(Function1 r0, View r1) {
        Ec(r0, r1);
    }

    public static final /* synthetic */ k1 xc(WhoHasSeenMeListWindow r0) {
        return r0.d;
    }

    public final void Fc() {
        boolean r0 = false;
        com.yy.base.logger.m.l("WhoHasSeenMeListWindow", "updateView", new Object[0]);
        getStatusLayout().hideAllStatus();
        me.drakeet.multitype.f r1 = this.l;
        if (r1 != null) goto L5;
        Intrinsics.x("rvAdapter");
        r1 = null;
    L5:
        r1.notifyDataSetChanged();
        List<AccessRecordDbBean> r2 = this.b;
        if (r2 != null) goto L8;
    L9:
        r0 = true;
    L11:
        if (r0 == false) goto L13;
        YYLinearLayout r3 = getNoDataLayout();
        Intrinsics.checkNotNullExpressionValue(r3, "noDataLayout");
        com.yy.weight.extensions.k.Y(r3);
        YYRecyclerView r4 = getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(r4, "recyclerView");
        com.yy.weight.extensions.k.E(r4);
        return;
    L13:
        YYLinearLayout r5 = getNoDataLayout();
        Intrinsics.checkNotNullExpressionValue(r5, "noDataLayout");
        com.yy.weight.extensions.k.E(r5);
        YYRecyclerView r6 = getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(r6, "recyclerView");
        com.yy.weight.extensions.k.Y(r6);
        return;
    L8:
        if (r2.isEmpty() == false) goto L11;
        goto L9
    }

    @NotNull
    public final List<AccessRecordDbBean> getAccessRecords() {
        return this.b;
    }

    @NotNull
    public final Function1<View, Unit> getBackClick() {
        return this.c;
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        View r0 = this.k;
        if (r0 != null) goto L6;
        Intrinsics.x("mRootView");
        return null;
    L6:
        return r0;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    public final void setMContext(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
