package com.yy.hiyo.teamup.list.viewholder;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.hiyo.teamup.list.bean.FilterCategoryBean;
import com.yy.hiyo.teamup.list.bean.FilterContentBean;
import com.yy.hiyo.teamup.list.bean.FilterItemBean;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class g extends BaseVH<FilterCategoryBean> {

    @NotNull
    public static final c i = null;

    @NotNull
    private final View d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @NotNull
    private final YYTextView h;

    public static final class a extends RecyclerView.l {
        private final int a;

        a() {
            this.a = w0.d(11.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            if (e0.i() == false) goto L5;
            r2.set(this.a, 0, 0, 0);
        L6:
            r2.top = CommonExtensionsKt.d(10).intValue();
            return;
        L5:
            r2.set(0, 0, this.a, 0);
            goto L6
        }
    }

    public static final class b implements com.yy.appbase.common.event.c {
        final /* synthetic */ g a;

        @SourceDebugExtension
        public static final class a implements com.yy.appbase.common.event.b {
            final /* synthetic */ g a;

            a(g r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.event.b
            public void ne(@NotNull com.yy.appbase.common.event.a r5, @Nullable Map<String, ? extends Object> r6) {
                Intrinsics.checkNotNullParameter(r5, "event");
                if ((r5 instanceof com.yy.hiyo.teamup.list.event.c) == false) goto L37;
                com.yy.hiyo.teamup.list.event.c r7 = (com.yy.hiyo.teamup.list.event.c) r5;
                if (Intrinsics.c(this.a.getData().getFieldType(), "selector") == false) goto L23;
                if (r7.a().isSelect() == true) goto L55;
                Iterator<FilterContentBean> r8 = this.a.getData().getContentList().iterator();
            L10:
                if (r8.hasNext() == false) goto L16;
                FilterContentBean r2 = r8.next();
                if (Intrinsics.c(r7.a(), r2) == true) goto L13;
                r2.select(false);
                goto L10
            L13:
                r2.select(true);
                goto L10
            L16:
                if (this.a.getData().getType() != FilterItemBean.Type.GAME) goto L56;
                com.yy.appbase.common.event.c r9 = this.a.s();
                if (r9 == null) goto L57;
                com.yy.appbase.common.event.b r10 = r9.getEventHandler();
                if (r10 == null) goto L58;
                com.yy.appbase.common.event.b.a.a(r10, new com.yy.hiyo.teamup.list.event.e(r7.a()), null, 2, null);
                return;
            L58:
                return;
            L57:
                return;
            L56:
                return;
            L55:
                return;
            L23:
                if (com.yy.appbase.extension.a.a(Boolean.valueOf(r7.a().getLimitless())) == false) goto L31;
                Iterator<FilterContentBean> r11 = this.a.getData().getContentList().iterator();
            L26:
                if (r11.hasNext() == false) goto L60;
                FilterContentBean r3 = r11.next();
                if (Intrinsics.c(r7.a(), r3) == true) goto L29;
                r3.select(false);
                goto L26
            L29:
                r3.select(true);
                goto L26
            L60:
                return;
            L31:
                FilterContentBean r12 = r7.a();
                r12.select(!r12.isSelect());
                Iterator<FilterContentBean> r13 = this.a.getData().getContentList().iterator();
            L33:
                if (r13.hasNext() == false) goto L61;
                FilterContentBean r14 = r13.next();
                if (r14.getLimitless() == false) goto L33;
                r14.select(false);
                goto L33
            L61:
                return;
            }
        }

        b(g r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.event.c
        @NotNull
        public com.yy.appbase.common.event.b getEventHandler() {
            return new a(this.a);
        }
    }

    public static final class c {

        public static final class a extends BaseItemBinder<FilterCategoryBean, g> {
            final /* synthetic */ int b;
            final /* synthetic */ com.yy.appbase.common.event.c c;

            a(int r1, com.yy.appbase.common.event.c r2) {
                this.b = r1;
                this.c = r2;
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
            protected g q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.teamup_filter_panel_item_vh, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                g r6 = new g(r5, this.b);
                r6.v(this.c);
                return r6;
            }
        }

        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<FilterCategoryBean, g> a(@Nullable com.yy.appbase.common.event.c r2, int r3) {
            return new a(r3, r2);
        }
    }

    public /* synthetic */ class d {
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

    static {
        i = new c(null);
    }

    public g(@NotNull View r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        super(r7, null, 2, null);
        this.d = r7;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.g = r1;
        RecyclerView r2 = (RecyclerView) r7.findViewById(R.id.rv_list);
        View r3 = r7.findViewById(R.id.tv_category);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.tv_category)");
        YYTextView r4 = (YYTextView) r3;
        this.h = r4;
        FlexboxLayoutManager r5 = new FlexboxLayoutManager(r7.getContext());
        if (r8 != 1) goto L5;
        FontUtils.d(r4, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        r4.setTextSize(16.0f);
        r4.setTextColor(com.yy.base.utils.i.e("#050505"));
        r4.setCompoundDrawables(null, null, null, null);
    L5:
        r5.setFlexDirection(0);
        r5.setFlexWrap(1);
        r5.setJustifyContent(0);
        r2.setLayoutManager(r5);
        r2.setAdapter(r1);
        r2.addItemDecoration(new a());
        r1.w(FilterContentBean.class, com.yy.hiyo.teamup.list.viewholder.c.f.a(new b(this), r8));
    }

    public static /* synthetic */ void w(g r0) {
        x(r0);
    }

    private static final void x(g r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g.notifyDataSetChanged();
    }

    @KvoMethodAnnotation(name = "kvo_filter_category_content_list", sourceClass = FilterCategoryBean.class)
    public final void listChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "kvoEvent");
        if (((com.yy.base.event.kvo.list.a) r3.o()) == null) goto L22;
        KvoListHelper.a r0 = KvoListHelper.a(r3);
        KvoListHelper.KvoListChangeType r4 = KvoListHelper.b(r3);
        int r5 = d.a[r4.ordinal()];
        if (r5 != 1) goto L7;
        this.g.notifyItemRangeInserted(r0.a, r0.b);
        return;
    L7:
        if (r5 != 2) goto L9;
        this.g.notifyItemRangeChanged(r0.a, r0.b);
        return;
    L9:
        if (r5 != 3) goto L11;
        this.g.notifyItemRangeRemoved(r0.a, r0.b);
        return;
    L11:
        if (r5 != 4) goto L13;
        this.d.post(new f(this));
        return;
    L13:
        if (r5 != 5) goto L16;
        me.drakeet.multitype.f r6 = this.g;
        int r1 = r0.a;
        r6.notifyItemMoved(r1, r0.b + r1);
        return;
    L16:
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((FilterCategoryBean) r1);
    }

    @KvoMethodAnnotation(name = "kvo_filter_category_text", sourceClass = FilterCategoryBean.class)
    public final void titleChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEvent");
        this.h.setText((CharSequence) r2.o());
    }

    public void y(@NotNull FilterCategoryBean r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.g.y(r3.getContentList());
        this.f.d(r3);
    }
}
