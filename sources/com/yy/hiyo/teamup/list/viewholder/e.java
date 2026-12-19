package com.yy.hiyo.teamup.list.viewholder;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.teamup.list.bean.FilterCategoryBean;
import com.yy.hiyo.teamup.list.bean.FilterContentBean;
import com.yy.hiyo.teamup.list.bean.FilterItemBean;
import com.yy.hiyo.teamup.list.bean.None;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class e extends BaseVH<FilterItemBean> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.teamup.list.databinding.a d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.teamup.list.viewholder.e$a$a, reason: collision with other inner class name */
        public static final class C2357a extends BaseItemBinder<FilterItemBean, e> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C2357a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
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
            protected e q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                com.yy.hiyo.teamup.list.databinding.a r4 = com.yy.hiyo.teamup.list.databinding.a.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                e r5 = new e(r4);
                r5.v(this.b);
                return r5;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<FilterItemBean, e> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C2357a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public e(@NotNull com.yy.hiyo.teamup.list.databinding.a r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYFrameLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        this.itemView.setOnClickListener(new d(this));
    }

    private final void A() {
        if (getData().getType() == FilterItemBean.Type.MATCH) goto L5;
        FilterContentBean r0 = getData().getSelectedItem();
        if (r0 != null) goto L12;
        return;
    L12:
        if ((r0 instanceof None) == false) goto L14;
        this.d.b.setText(((FilterCategoryBean) kotlin.collections.r.h0(getData().getCategoryList())).getText());
        YYTextView r1 = this.d.b;
        int r2 = Color.parseColor("#333333");
    L15:
        r1.setTextColor(r2);
        return;
    L14:
        this.d.b.setText(r0.getName());
        r1 = this.d.b;
        r2 = Color.parseColor("#FFC102");
        goto L15
    L5:
        if (getData().hasSelect() == false) goto L7;
        YYTextView r3 = this.d.b;
        int r4 = Color.parseColor("#FFC102");
    L8:
        r3.setTextColor(r4);
        this.d.b.setText(getData().getCurText());
        return;
    L7:
        r3 = this.d.b;
        r4 = Color.parseColor("#333333");
        goto L8
    }

    public static /* synthetic */ void w(e r0, View r1) {
        x(r0, r1);
    }

    private static final void x(e r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.appbase.common.event.b r6 = r4.t();
        if (r6 == null) goto L6;
        FilterItemBean r2 = r4.getData();
        Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r6, new com.yy.hiyo.teamup.list.event.a(r2), null, 2, null);
    L6:
        if (r4.getData().getType() != FilterItemBean.Type.GENDER) goto L9;
        com.yy.hiyo.teamup.list.o.a.h();
        return;
    L9:
        if (r4.getData().getType() != FilterItemBean.Type.GAME) goto L12;
        com.yy.hiyo.teamup.list.o.a.d();
        return;
    L12:
        if (r4.getData().getType() != FilterItemBean.Type.MATCH) goto L17;
        com.yy.hiyo.teamup.list.o.m(com.yy.hiyo.teamup.list.o.a, null, 1, null);
        return;
    }

    private final void y(boolean r4, FilterContentBean r5) {
        if (getData().getType() != FilterItemBean.Type.MATCH) goto L6;
        boolean r6 = getData().hasSelect();
    L9:
        if (r6 == false) goto L13;
        if (r4 == false) goto L12;
        int r7 = R.drawable.icon_teamup_arrow_selected_up;
    L16:
        Drawable r8 = x0.e(r7);
        r8.setBounds(0, 0, r8.getMinimumWidth(), r8.getMinimumHeight());
        this.d.b.setCompoundDrawablesRelative(null, null, r8, null);
        return;
    L12:
        r7 = R.drawable.icon_teamup_arrow_selected;
        goto L16
    L13:
        if (r4 == false) goto L15;
        r7 = R.drawable.icon_teamup_arrow_unselect_up;
        goto L16
    L15:
        r7 = R.drawable.icon_teamup_arrow_unselect;
        goto L16
    L6:
        if ((r5 instanceof None) == true) goto L8;
        r6 = true;
        goto L9
    L8:
        r6 = false;
        goto L9
    }

    @KvoMethodAnnotation(name = "kvo_arrow_up", sourceClass = FilterItemBean.class)
    public final void arrowChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "kvoEventIntent.caseNewValue(false)");
        y(((Boolean) r3).booleanValue(), getData().getSelectedItem());
    }

    @KvoMethodAnnotation(name = "kvo_category_list", sourceClass = FilterItemBean.class)
    public final void listChange(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "kvoEventIntent");
        com.yy.base.event.kvo.list.a r7 = (com.yy.base.event.kvo.list.a) r6.o();
        View r0 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r0, "itemView");
        boolean r2 = true;
        if (r0.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        View r4 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r4, "itemView");
        if (r7 != null) goto L9;
    L12:
        boolean r8 = true;
    L14:
        if ((!r8) == false) goto L16;
        int r9 = 0;
    L17:
        r4.setVisibility(r9);
        if (getData().getType() != FilterItemBean.Type.MATCH) goto L27;
        if (r1 == true) goto L28;
        View r10 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r10, "itemView");
        if (r10.getVisibility() == 0) goto L24;
        r2 = false;
    L24:
        if (r2 == false) goto L29;
        com.yy.hiyo.teamup.list.o.a.n(getData().getGid());
        return;
    L29:
        return;
    L28:
        return;
    L27:
        return;
    L16:
        r9 = 8;
        goto L17
    L9:
        if (r7.isEmpty() == true) goto L12;
        r8 = false;
        goto L14
    L5:
        r1 = false;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_select_change", sourceClass = FilterItemBean.class)
    public final void selectChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
        A();
        y(getData().getArrowUp(), getData().getSelectedItem());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((FilterItemBean) r1);
    }

    public void z(@NotNull FilterItemBean r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.f.d(r3);
        A();
        if (r3.getType() != FilterItemBean.Type.GENDER) goto L6;
        com.yy.hiyo.teamup.list.o.a.i();
        return;
    L6:
        if (r3.getType() != FilterItemBean.Type.GAME) goto L10;
        com.yy.hiyo.teamup.list.o.a.e();
        return;
    }
}
