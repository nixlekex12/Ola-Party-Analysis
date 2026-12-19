package com.yy.hiyo.teamup.list.viewholder;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.y0;
import com.yy.hiyo.channel.base.bean.a2;
import com.yy.hiyo.channel.base.bean.b2;
import com.yy.hiyo.teamup.list.bean.Female;
import com.yy.hiyo.teamup.list.bean.FilterCategoryBean;
import com.yy.hiyo.teamup.list.bean.FilterContentBean;
import com.yy.hiyo.teamup.list.bean.FilterItemBean;
import com.yy.hiyo.teamup.list.bean.Male;
import com.yy.hiyo.teamup.list.bean.Match;
import com.yy.hiyo.teamup.list.bean.None;
import com.yy.hiyo.teamup.list.bean.TeamUpFilter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class i extends BaseVH<TeamUpFilter> {

    @NotNull
    public static final b h = null;

    @NotNull
    private final RecyclerView d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    public static final class a extends RecyclerView.l {
        private final int a;
        private final int b;
        final /* synthetic */ i c;

        a(i r1) {
            this.c = r1;
            this.a = w0.d(20.0f);
            this.b = w0.d(30.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = r4.getChildAdapterPosition(r3);
            if (e0.i() == false) goto L11;
            if (r6 != 0) goto L7;
            int r7 = this.b;
            int r8 = this.a;
        L13:
            r2.set(r7, 0, r8, 0);
            return;
        L7:
            if (r6 != kotlin.collections.r.o(this.c.getData().getMDataList())) goto L9;
            int r9 = this.a;
        L10:
            r2.set(r9, 0, 0, 0);
            return;
        L9:
            r9 = this.b;
            goto L10
        L11:
            if (r6 != 0) goto L15;
            r7 = this.a;
            r8 = this.b;
            goto L13
        L15:
            if (r6 != kotlin.collections.r.o(this.c.getData().getMDataList())) goto L17;
            int r10 = this.a;
        L18:
            r2.set(0, 0, r10, 0);
            return;
        L17:
            r10 = this.b;
            goto L18
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<TeamUpFilter, i> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            a(com.yy.appbase.common.event.c r1) {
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
            protected i q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.teamup_filter_vh, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                i r6 = new i(r5);
                r6.v(this.b);
                return r6;
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<TeamUpFilter, i> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new a(r2);
        }
    }

    public /* synthetic */ class c {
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

    public static final class d implements com.yy.appbase.common.event.c {
        final /* synthetic */ i a;

        public static final class a implements com.yy.appbase.common.event.b {
            final /* synthetic */ i a;

            /* JADX INFO: renamed from: com.yy.hiyo.teamup.list.viewholder.i$d$a$a, reason: collision with other inner class name */
            public static final class C2358a implements com.yy.hiyo.teamup.list.view.n.b {
                final /* synthetic */ com.yy.appbase.common.event.a a;
                final /* synthetic */ Ref$ObjectRef<String> b;
                final /* synthetic */ i c;

                C2358a(com.yy.appbase.common.event.a r1, Ref$ObjectRef<String> r2, i r3) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.yy.hiyo.teamup.list.view.n.b
                public void a(@NotNull FilterContentBean r3) {
                    Intrinsics.checkNotNullParameter(r3, "item");
                    if (((com.yy.hiyo.teamup.list.event.a) this.a).a().getType() != FilterItemBean.Type.GAME) goto L11;
                    String r0 = this.b.element;
                    FilterContentBean r1 = ((com.yy.hiyo.teamup.list.event.a) this.a).a().getSelectedItem();
                    if (r1 == null) goto L7;
                    String r2 = r1.getFiled();
                L9:
                    if (p1.m(r0, r2) == true) goto L11;
                    i.x(this.c, ((com.yy.hiyo.teamup.list.event.a) this.a).a());
                    goto L11
                L7:
                    r2 = null;
                L11:
                    ((com.yy.hiyo.teamup.list.event.a) this.a).a().notifySelectChange();
                    i.y(this.c, ((com.yy.hiyo.teamup.list.event.a) this.a).a(), r3);
                }

                @Override // com.yy.hiyo.teamup.list.view.n.b
                public void b() {
                    ((com.yy.hiyo.teamup.list.event.a) this.a).a().notifySelectChange();
                }
            }

            a(i r1) {
                this.a = r1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.yy.appbase.common.event.b
            public void ne(@NotNull com.yy.appbase.common.event.a r5, @Nullable Map<String, ? extends Object> r6) {
                Intrinsics.checkNotNullParameter(r5, "event");
                if ((r5 instanceof com.yy.hiyo.teamup.list.event.a) == false) goto L13;
                Ref$ObjectRef r7 = new Ref$ObjectRef();
                com.yy.hiyo.teamup.list.event.a r0 = (com.yy.hiyo.teamup.list.event.a) r5;
                if (r0.a().getType() != FilterItemBean.Type.GAME) goto L11;
                FilterContentBean r1 = r0.a().getSelectedItem();
                if (r1 == null) goto L9;
                T r2 = r1.getFiled();
            L10:
                r7.element = r2;
                goto L11
            L9:
                r2 = 0;
            L11:
                i.z(this.a, r0.a(), new C2358a(r5, r7, this.a));
                return;
            }
        }

        d(i r1) {
            this.a = r1;
        }

        @NotNull
        public a a() {
            return new a(this.a);
        }

        @Override // com.yy.appbase.common.event.c
        public /* bridge */ /* synthetic */ com.yy.appbase.common.event.b getEventHandler() {
            return a();
        }
    }

    static {
        h = new b(null);
    }

    public i(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        super(r7, null, 2, null);
        View r0 = r7.findViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.rv_list)");
        RecyclerView r1 = (RecyclerView) r0;
        this.d = r1;
        me.drakeet.multitype.f r2 = new me.drakeet.multitype.f();
        this.f = r2;
        this.g = new com.yy.base.event.kvo.helper.a(this);
        com.yy.base.logger.m.l("FilterVH", "init " + this, new Object[0]);
        LinearLayoutManager r3 = new LinearLayoutManager(r7.getContext());
        r3.setOrientation(0);
        r1.setLayoutManager(r3);
        r1.addItemDecoration(new a(this));
        r2.w(FilterItemBean.class, e.g.a(new d(this)));
        r1.setAdapter(r2);
    }

    private final void A(FilterItemBean r20) {
        Iterator<FilterItemBean> r0 = getData().getMDataList().iterator();
    L3:
        String r3 = null;
        if (r0.hasNext() == false) goto L11;
        FilterItemBean r1 = r0.next();
        if (r1.getType() != FilterItemBean.Type.MATCH) goto L8;
        boolean r5 = true;
    L9:
        if (r5 == false) goto L3;
    L12:
        FilterItemBean r2 = r1;
        if (r2 != null) goto L15;
        return;
    L15:
        r2.getCategoryList().clear();
        FilterContentBean r4 = r20.getSelectedItem();
        if ((r4 instanceof None) == true) goto L68;
        Intrinsics.e(r4);
        String r6 = r4.getFiled();
        y0<List<a2>> r7 = getData().getMatchConfigMap().get(r6);
        if (r7 == null) goto L20;
        Boolean r8 = Boolean.valueOf(r7.b());
    L22:
        if (com.yy.appbase.extension.a.a(r8) == false) goto L52;
        Intrinsics.e(r7);
        List<a2> r9 = r7.a();
        StringBuilder r10 = new StringBuilder();
        if (r9 == null) goto L47;
        Iterator<T> r11 = r9.iterator();
    L27:
        if (r11.hasNext() == false) goto L47;
        a2 r12 = (a2) r11.next();
        if (Intrinsics.c(r12.e(), "selector") == true) goto L32;
        if (Intrinsics.c(r12.e(), "multi_selector") == false) goto L27;
    L32:
        com.yy.base.event.kvo.list.a<FilterCategoryBean> r13 = r2.getCategoryList();
        FilterCategoryBean r14 = new FilterCategoryBean();
        r14.setType(FilterItemBean.Type.MATCH);
        r14.setField(r12.c());
        r14.setText(r12.d());
        r14.setFieldType(r12.e());
        r14.getContentList().clear();
        Iterator<T> r15 = r12.b().iterator();
        int r16 = 0;
    L34:
        if (r15.hasNext() == false) goto L40;
        Object r17 = r15.next();
        int r18 = r16 + 1;
        if (r16 >= 0) goto L38;
        kotlin.collections.r.v();
    L38:
        b2 r19 = (b2) r17;
        r14.getContentList().add(new Match(r19.e(), r19.d(), false, r19.c(), 4, null));
        r16 = r18;
        goto L34
    L40:
        if (r10.length() <= 0) goto L42;
        boolean r21 = true;
    L43:
        if (r21 == false) goto L45;
        r10.append("｜");
    L45:
        r10.append(r14.getText());
        r13.add(r14);
        goto L27
    L42:
        r21 = false;
    L47:
        if ((!r2.getCategoryList().isEmpty()) == false) goto L69;
        String r22 = r10.toString();
        Intrinsics.checkNotNullExpressionValue(r22, "builder.toString()");
        r2.setCurText(r22);
        FilterContentBean r23 = r20.getSelectedItem();
        if (r23 == null) goto L51;
        r3 = r23.getFiled();
    L51:
        r2.setGid(r3);
        r2.notifySelectChange();
        return;
    L69:
        return;
    L52:
        getData().refreshMatchConfig(r6);
        return;
    L20:
        r8 = null;
        goto L22
    L68:
        return;
    L8:
        r5 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    private final void B(FilterItemBean r3, FilterContentBean r4) {
        if (r3.getType() != FilterItemBean.Type.GENDER) goto L12;
        if ((r4 instanceof Male) == false) goto L9;
        com.yy.hiyo.teamup.list.o r5 = com.yy.hiyo.teamup.list.o.a;
        boolean r6 = true;
    L7:
        r5.j(r6);
        return;
    L9:
        if ((r4 instanceof Female) == false) goto L16;
        r5 = com.yy.hiyo.teamup.list.o.a;
        r6 = false;
        goto L7
    L16:
        return;
    L12:
        if (r3.getType() != FilterItemBean.Type.GAME) goto L17;
        com.yy.hiyo.teamup.list.o.a.f(r4.getFiled());
        return;
    }

    private final void D(final FilterItemBean r6, com.yy.hiyo.teamup.list.view.n.b r7) {
        int[] r1 = new int[2];
        this.d.getLocationInWindow(r1);
        int r2 = (r1[1] + this.d.getHeight()) - w0.d(2);
        Context r3 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.context");
        com.yy.hiyo.teamup.list.view.n r0 = new com.yy.hiyo.teamup.list.view.n(r3, -1, a1.f().e() - r2);
        r0.l(r6);
        r0.k(r7);
        r0.setOnDismissListener(new h(r6, this));
        r0.showAsDropDown(this.d);
        r6.setArrowUp(true);
    }

    private static final void E(FilterItemBean r2, i r3) {
        Intrinsics.checkNotNullParameter(r2, "$data");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r2.setArrowUp(false);
        com.yy.appbase.common.event.b r4 = r3.t();
        if (r4 == null) goto L6;
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.teamup.list.event.b(), null, 2, null);
        return;
    }

    public static /* synthetic */ void w(FilterItemBean r0, i r1) {
        E(r0, r1);
    }

    public static final /* synthetic */ void x(i r0, FilterItemBean r1) {
        r0.A(r1);
    }

    public static final /* synthetic */ void y(i r0, FilterItemBean r1, FilterContentBean r2) {
        r0.B(r1, r2);
    }

    public static final /* synthetic */ void z(i r0, FilterItemBean r1, com.yy.hiyo.teamup.list.view.n.b r2) {
        r0.D(r1, r2);
    }

    public void C(@NotNull TeamUpFilter r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.f.y(r3.getMDataList());
        this.g.d(r3);
    }

    @KvoMethodAnnotation(name = "kvo_team_up_filter_list", sourceClass = TeamUpFilter.class)
    public final void onListChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "kvoEvent");
        if (((com.yy.base.event.kvo.list.a) r3.o()) == null) goto L21;
        KvoListHelper.a r0 = KvoListHelper.a(r3);
        KvoListHelper.KvoListChangeType r4 = KvoListHelper.b(r3);
        int r5 = c.a[r4.ordinal()];
        if (r5 != 1) goto L7;
        this.f.notifyItemRangeInserted(r0.a, r0.b);
        return;
    L7:
        if (r5 != 2) goto L9;
        this.f.notifyItemRangeChanged(r0.a, r0.b);
        return;
    L9:
        if (r5 != 3) goto L11;
        this.f.notifyItemRangeRemoved(r0.a, r0.b);
        return;
    L11:
        if (r5 != 4) goto L13;
        this.f.notifyDataSetChanged();
        return;
    L13:
        if (r5 != 5) goto L26;
        me.drakeet.multitype.f r6 = this.f;
        int r1 = r0.a;
        r6.notifyItemMoved(r1, r0.b + r1);
        return;
    L26:
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        C((TeamUpFilter) r1);
    }
}
