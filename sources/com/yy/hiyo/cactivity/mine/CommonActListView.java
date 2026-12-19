package com.yy.hiyo.cactivity.mine;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import com.yy.hiyo.cactivity.list.ActItemVH;
import com.yy.hiyo.cactivity.mine.base.AbsPageData;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public abstract class CommonActListView extends CommonStatusLayout implements com.yy.hiyo.cactivity.mine.base.b {

    @NotNull
    private final com.yy.hiyo.cactivity.mine.base.a a;

    @NotNull
    private final com.yy.hiyo.cactivity.databinding.i b;

    @NotNull
    private final me.drakeet.multitype.f c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;
    private boolean f;

    @NotNull
    private final com.yy.hiyo.cactivity.base.service.d g;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[KvoListHelper.KvoListChangeType.values().length];
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Replace.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Remove.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Move.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public static final class b extends RecyclerView.l {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            RecyclerView.a0 r6 = r4.findContainingViewHolder(r3);
            if (r6 == null) goto L5;
            int r7 = r6.getAdapterPosition();
        L7:
            if (r7 != 0) goto L9;
            int r0 = 15;
        L10:
            r2.top = CommonExtensionsKt.d(r0).intValue();
            r2.left = CommonExtensionsKt.d(15).intValue();
            r2.right = CommonExtensionsKt.d(15).intValue();
            RecyclerView.Adapter r8 = r4.getAdapter();
            if (r8 == null) goto L13;
            int r9 = r8.getItemCount();
        L15:
            if (r7 != (r9 - 1)) goto L18;
            r2.bottom = CommonExtensionsKt.d(20).intValue();
            return;
        L18:
            return;
        L13:
            r9 = 0;
            goto L15
        L9:
            r0 = 10;
            goto L10
        L5:
            r7 = -1;
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ CommonActListView a;

        public c(CommonActListView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.getBinding().f.r();
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ CommonActListView a;

        public d(CommonActListView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.getBinding().f.w();
        }
    }

    public static final class e extends com.yy.appbase.callback.a<Object> {
        final /* synthetic */ CommonActListView a;

        e(CommonActListView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (CommonActListView.mc(this.a).a().getList().isEmpty() == false) goto L6;
            this.a.showError();
            return;
        }
    }

    @JvmOverloads
    public CommonActListView(@NotNull com.yy.hiyo.cactivity.mine.base.a r3, @NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r3, "listService");
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        this.a = r3;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.cactivity.databinding.i r8 = com.yy.hiyo.cactivity.databinding.i.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…MinePageBinding::inflate)");
        this.b = r8;
        this.c = new me.drakeet.multitype.f();
        this.d = new com.yy.base.event.kvo.helper.a(this);
        this.f = true;
        this.g = (com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class);
        initView();
        Bc();
        uc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.cactivity.databinding.i.b(r9, this);
        goto L7
    }

    public /* synthetic */ CommonActListView(com.yy.hiyo.cactivity.mine.base.a r1, Context r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    private static final void Ac(CommonActListView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.i();
    }

    private final void Bc() {
        this.b.g.setAdapter(this.c);
        this.b.g.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        Ec(this.c);
        this.c.y(this.a.a().getList());
        this.b.g.addItemDecoration(new b());
    }

    private static final void Cc(CommonActListView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i();
    }

    public static /* synthetic */ void gc(CommonActListView r0, com.scwang.smartrefresh.layout.api.i r1) {
        xc(r0, r1);
    }

    private final void h() {
        this.a.c(null);
        u.X(new c(this), 300);
    }

    public static /* synthetic */ void hc(CommonActListView r0) {
        Cc(r0);
    }

    private final void i() {
        this.a.b(new e(this));
        u.X(new d(this), 300);
    }

    public static /* synthetic */ void jc(CommonActListView r0, com.scwang.smartrefresh.layout.api.i r1) {
        wc(r0, r1);
    }

    public static /* synthetic */ void lc(CommonActListView r0, View r1) {
        Ac(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.cactivity.mine.base.a mc(CommonActListView r0) {
        return r0.a;
    }

    public static final /* synthetic */ void pc(CommonActListView r0) {
        r0.i();
    }

    private final void uc() {
        this.b.f.T(new com.yy.hiyo.cactivity.mine.d(this));
        this.b.f.R(new com.yy.hiyo.cactivity.mine.e(this));
        setOnStatusClickListener(new f(this));
        this.d.d(this.a.a());
    }

    private static final void wc(CommonActListView r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.i();
    }

    private static final void xc(CommonActListView r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.h();
    }

    protected void Ec(@NotNull me.drakeet.multitype.f r7) {
        Intrinsics.checkNotNullParameter(r7, "adapter");
        r7.w(com.yy.hiyo.cactivity.base.bean.a.class, ActItemVH.l.a(getSource(), null, new CommonActListView$registerAdapterItems$1(this), new CommonActListView$registerAdapterItems$2(this)));
    }

    protected void Fc() {
        showContent();
    }

    @NotNull
    protected final com.yy.hiyo.cactivity.base.service.d getActService() {
        return this.g;
    }

    @NotNull
    protected final com.yy.hiyo.cactivity.databinding.i getBinding() {
        return this.b;
    }

    @NotNull
    public abstract ActItemSource getSource();

    @Override // com.yy.hiyo.cactivity.mine.base.b
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected void initView() {
        setBackgroundColor(com.yy.base.utils.i.e("#f7f8f8"));
        qc();
    }

    @Override // com.yy.hiyo.cactivity.mine.base.b
    public void onHide() {
    }

    public void onShow() {
        if (this.f == false) goto L5;
        post(new com.yy.hiyo.cactivity.mine.c(this));
    L5:
        this.f = false;
    }

    protected void qc() {
        ViewGroup.MarginLayoutParams r2 = null;
        showNoData(R.drawable.ca_icon_content_empty, x0.k(R.string.ca_activity_list_empty_tip), null);
        View r0 = this.mNoDataStatus.findViewById(R.id.text_status);
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L7:
        if ((r1 instanceof ViewGroup.MarginLayoutParams) == false) goto L9;
        r2 = (ViewGroup.MarginLayoutParams) r1;
    L9:
        if (r2 == null) goto L12;
        r2.topMargin = 0;
    L12:
        showContent();
        return;
    L5:
        r1 = null;
        goto L7
    }

    @KvoMethodAnnotation(name = "kvo_has_more", sourceClass = AbsPageData.class)
    public final void updateHasMore(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "kvoEvent");
        SmartRefreshLayout r0 = this.b.f;
        Object r4 = r3.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r4, "kvoEvent.caseNewValue(false)");
        r0.K(((Boolean) r4).booleanValue());
    }

    @KvoMethodAnnotation(name = "kvo_page_data_list", sourceClass = AbsPageData.class)
    public final void updateListData(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "kvoEvent");
        com.yy.base.event.kvo.list.a r0 = (com.yy.base.event.kvo.list.a) r3.o();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3.i() == false) goto L7;
    L10:
        KvoListHelper.a r1 = KvoListHelper.a(r3);
        KvoListHelper.KvoListChangeType r4 = KvoListHelper.b(r3);
        int r5 = a.a[r4.ordinal()];
        if (r5 != 1) goto L13;
        this.c.notifyItemRangeInserted(r1.a, r1.b);
        return;
    L13:
        if (r5 != 2) goto L15;
        this.c.notifyItemRangeChanged(r1.a, r1.b);
        return;
    L15:
        if (r5 != 3) goto L17;
        this.c.notifyItemRangeRemoved(r1.a, r1.b);
        return;
    L17:
        if (r5 != 4) goto L19;
        this.c.notifyDataSetChanged();
        return;
    L19:
        if (r5 != 5) goto L32;
        me.drakeet.multitype.f r6 = this.c;
        int r2 = r1.a;
        r6.notifyItemMoved(r2, r1.b + r2);
        return;
    L32:
        return;
    L7:
        if (r0.isEmpty() == false) goto L9;
        showNoData();
        goto L10
    L9:
        Fc();
        goto L10
    }
}
