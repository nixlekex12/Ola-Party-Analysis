package com.yy.hiyo.im.session.noticestart;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.NoticeStartShowDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.module.recommend.base.e;
import com.yy.hiyo.channel.module.recommend.base.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class NoticeStartShowWindow extends DefaultWindow {

    @NotNull
    public static final a j = null;

    @NotNull
    private Context a;

    @NotNull
    private final Function1<View, Unit> b;

    @NotNull
    private final List<NoticeStartShowDBBean> c;
    private View d;
    private f f;
    private YYRecyclerView g;
    private SimpleTitleBar h;
    private YYTextView i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<NoticeStartShowDBBean, com.yy.hiyo.im.session.noticestart.b> {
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
        protected com.yy.hiyo.im.session.noticestart.b q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_notice_start_show_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…t_notice_start_show_item)");
            return new com.yy.hiyo.im.session.noticestart.b(r5);
        }
    }

    static {
        j = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NoticeStartShowWindow(@NotNull Context r2, @NotNull g0 r3, @NotNull Function1<? super View, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "uiCallbacks");
        Intrinsics.checkNotNullParameter(r4, "backClick");
        super(r2, r3, "NoticeStartShowWindow");
        this.a = r2;
        this.b = r4;
        this.c = new ArrayList();
        xc();
    }

    private final void Ac() {
        c0 r0 = ServiceManagerProxy.d();
        e r1 = null;
        if (r0 == null) goto L5;
        i r2 = (i) r0.U(i.class);
    L6:
        if (r0 == null) goto L8;
        r1 = (e) r0.U(e.class);
    L8:
        e r3 = r1;
        if (r2 == null) goto L13;
        if (r3 == null) goto L14;
        r3.CG(r2.sG().f(), 0, "", "", false);
        return;
    L14:
        return;
    L13:
        return;
    L5:
        r2 = null;
        goto L6
    }

    private static final void Bc(NoticeStartShowWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Ac();
    }

    private final void Cc() {
        SimpleTitleBar r0 = this.h;
        SimpleTitleBar r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("titleBar");
        r0 = null;
    L5:
        r0.setLeftTitle(x0.k(R.string.im_notice_anchor_start_show_title));
        SimpleTitleBar r2 = this.h;
        if (r2 != null) goto L8;
        Intrinsics.x("titleBar");
    L9:
        final Function1<View, Unit> r3 = this.b;
        r1.C3(R.drawable.icon_nav_back, new c(r3));
        return;
    L8:
        r1 = r2;
        goto L9
    }

    private static final void Ec(Function1 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private final void initView() {
        View r0 = this.d;
        YYTextView r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mRootView");
        r0 = null;
    L5:
        View r1 = r0.findViewById(R.id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(r1, "mRootView.findViewById(R.id.recycler_view)");
        this.g = (YYRecyclerView) r1;
        View r3 = this.d;
        if (r3 != null) goto L8;
        Intrinsics.x("mRootView");
        r3 = null;
    L8:
        View r4 = r3.findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(r4, "mRootView.findViewById(R.id.title_bar)");
        this.h = (SimpleTitleBar) r4;
        View r5 = this.d;
        if (r5 != null) goto L11;
        Intrinsics.x("mRootView");
        r5 = null;
    L11:
        View r6 = r5.findViewById(R.id.openStartBt);
        Intrinsics.checkNotNullExpressionValue(r6, "mRootView.findViewById(R.id.openStartBt)");
        YYTextView r7 = (YYTextView) r6;
        this.i = r7;
        if (r7 != null) goto L14;
        Intrinsics.x("openStartBt");
    L15:
        r2.setOnClickListener(new d(this));
        return;
    L14:
        r2 = r7;
        goto L15
    }

    public static /* synthetic */ void uc(Function1 r0, View r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ void wc(NoticeStartShowWindow r0, View r1) {
        Bc(r0, r1);
    }

    private final void xc() {
        View r2 = null;
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.layout_notice_start_show_list_page, null);
        Intrinsics.checkNotNullExpressionValue(r0, "from(mContext).inflate(R…art_show_list_page, null)");
        this.d = r0;
        initView();
        Cc();
        YYRecyclerView r1 = this.g;
        if (r1 != null) goto L5;
        Intrinsics.x("rlv");
        r1 = null;
    L5:
        r1.setLayoutManager(new LinearLayoutManager(getContext()));
        YYRecyclerView r3 = this.g;
        if (r3 != null) goto L8;
        Intrinsics.x("rlv");
        r3 = null;
    L8:
        r3.setHasFixedSize(true);
        YYRecyclerView r4 = this.g;
        if (r4 != null) goto L11;
        Intrinsics.x("rlv");
        r4 = null;
    L11:
        r4.addItemDecoration(new com.yy.hiyo.im.session.whohasseenme.a(x0.b(R.color.color_eeeeee)));
        f r5 = new f();
        this.f = r5;
        r5.w(NoticeStartShowDBBean.class, new b());
        f r6 = this.f;
        if (r6 != null) goto L14;
        Intrinsics.x("rvAdapter");
        r6 = null;
    L14:
        r6.y(this.c);
        YYRecyclerView r7 = this.g;
        if (r7 != null) goto L17;
        Intrinsics.x("rlv");
        r7 = null;
    L17:
        f r8 = this.f;
        if (r8 != null) goto L20;
        Intrinsics.x("rvAdapter");
        r8 = null;
    L20:
        r7.setAdapter(r8);
        ViewGroup r9 = getBaseLayer();
        View r10 = this.d;
        if (r10 != null) goto L23;
        Intrinsics.x("mRootView");
    L24:
        r9.addView(r2);
        return;
    L23:
        r2 = r10;
        goto L24
    }

    @NotNull
    public final Function1<View, Unit> getBackClick() {
        return this.b;
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        SimpleTitleBar r0 = this.h;
        if (r0 != null) goto L6;
        Intrinsics.x("titleBar");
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

    public final void setData(@NotNull List<NoticeStartShowDBBean> r2) {
        Intrinsics.checkNotNullParameter(r2, "dates");
        this.c.clear();
        this.c.addAll(r2);
        f r3 = this.f;
        if (r3 != null) goto L5;
        Intrinsics.x("rvAdapter");
        r3 = null;
    L5:
        r3.notifyDataSetChanged();
    }

    public final void setMContext(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
