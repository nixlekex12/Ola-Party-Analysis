package com.yy.hiyo.teamup.list.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.base.utils.y0;
import com.yy.hiyo.channel.base.bean.a2;
import com.yy.hiyo.channel.base.bean.b2;
import com.yy.hiyo.teamup.list.bean.FilterCategoryBean;
import com.yy.hiyo.teamup.list.bean.FilterContentBean;
import com.yy.hiyo.teamup.list.bean.FilterItemBean;
import com.yy.hiyo.teamup.list.bean.Match;
import com.yy.hiyo.teamup.list.bean.None;
import com.yy.hiyo.teamup.list.bean.TeamUpFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class d extends YYConstraintLayout {
    private final int d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @NotNull
    private final RecyclerView g;
    public TeamUpFilter h;

    @Nullable
    private com.yy.hiyo.teamup.list.d i;

    @Nullable
    private com.yy.hiyo.teamup.list.c j;

    public static final class a implements com.yy.appbase.common.event.c {
        final /* synthetic */ d a;

        /* JADX INFO: renamed from: com.yy.hiyo.teamup.list.view.d$a$a, reason: collision with other inner class name */
        public static final class C2352a implements com.yy.appbase.common.event.b {
            final /* synthetic */ d a;

            C2352a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.event.b
            public void ne(@NotNull com.yy.appbase.common.event.a r1, @Nullable Map<String, ? extends Object> r2) {
                Intrinsics.checkNotNullParameter(r1, "event");
                if ((r1 instanceof com.yy.hiyo.teamup.list.event.e) == false) goto L6;
                d.y3(this.a, ((com.yy.hiyo.teamup.list.event.e) r1).a());
                this.a.D3();
                return;
            }
        }

        a(d r1) {
            this.a = r1;
        }

        @NotNull
        public C2352a a() {
            return new C2352a(this.a);
        }

        @Override // com.yy.appbase.common.event.c
        public /* bridge */ /* synthetic */ com.yy.appbase.common.event.b getEventHandler() {
            return a();
        }
    }

    public d(@NotNull Context r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.d = r4;
        this.f = new me.drakeet.multitype.f();
        LayoutInflater.from(r2).inflate(r3, this);
        View r5 = getRootView().findViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(r5, "rootView.findViewById(R.id.rv_list)");
        this.g = (RecyclerView) r5;
        B3();
        View r6 = getRootView().findViewById(R.id.iv_close);
        if (r6 == null) goto L5;
        r6.setOnClickListener(new com.yy.hiyo.teamup.list.view.a(this));
    L5:
        getRootView().findViewById(R.id.tv_reset).setOnClickListener(new b(this));
        getRootView().findViewById(R.id.tv_confirm).setOnClickListener(new c(this));
    }

    public /* synthetic */ d(Context r1, int r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = R.layout.layout_filter_panel;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void B3() {
        LinearLayoutManager r0 = new LinearLayoutManager(getContext());
        r0.setOrientation(1);
        this.g.setLayoutManager(r0);
        a r1 = new a(this);
        this.f.w(FilterCategoryBean.class, com.yy.hiyo.teamup.list.viewholder.g.i.a(r1, this.d));
        this.g.setAdapter(this.f);
    }

    private final void C3() {
        Iterator<FilterItemBean> r0 = getFilterData().getMDataList().iterator();
    L4:
        if (r0.hasNext() == false) goto L15;
        Iterator<FilterCategoryBean> r1 = r0.next().getCategoryList().iterator();
    L7:
        if (r1.hasNext() == false) goto L4;
        Iterator<FilterContentBean> r4 = r1.next().getContentList().iterator();
    L10:
        if (r4.hasNext() == false) goto L7;
        FilterContentBean r5 = r4.next();
        if ((r5 instanceof None) == true) goto L13;
        r5.select(false);
        goto L10
    L13:
        r5.select(true);
        goto L10
    L15:
        Iterator<FilterItemBean> r2 = getFilterData().getMDataList().iterator();
    L17:
        if (r2.hasNext() == false) goto L24;
        FilterItemBean r3 = r2.next();
        if (r3.getType() != FilterItemBean.Type.MATCH) goto L21;
        boolean r6 = true;
    L22:
        if (r6 == false) goto L17;
    L25:
        FilterItemBean r7 = r3;
        if (r7 == null) goto L30;
        com.yy.base.event.kvo.list.a<FilterCategoryBean> r8 = r7.getCategoryList();
        if (r8 == null) goto L30;
        r8.clear();
    L30:
        D3();
        return;
    L21:
        r6 = false;
        goto L22
    L24:
        r3 = null;
        goto L25
    }

    public static /* synthetic */ void r3(d r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void s3(d r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void t3(d r0, View r1) {
        w3(r0, r1);
    }

    private static final void u3(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.teamup.list.c r2 = r0.j;
        if (r2 == null) goto L6;
        r2.onDismiss();
        return;
    }

    private static final void v3(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.C3();
    }

    private static final void w3(d r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.teamup.list.c r6 = r4.j;
        if (r6 == null) goto L6;
        r6.onDismiss();
    L6:
        if (r4.getFilterData().noneSelect() == false) goto L8;
        TeamUpFilter r7 = r4.getFilterData();
        String r0 = x0.k(R.string.teamup_filter_title);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.teamup_filter_title)");
        r7.setText(r0);
    L26:
        com.yy.hiyo.teamup.list.d r8 = r4.i;
        if (r8 == null) goto L39;
        r8.a(r4.getFilterData());
        return;
    L39:
        return;
    L8:
        StringBuilder r9 = new StringBuilder();
        List<?> r1 = r4.f.s();
        Intrinsics.checkNotNullExpressionValue(r1, "adapter.items");
        Iterator<T> r2 = r1.iterator();
    L10:
        if (r2.hasNext() == false) goto L25;
        Object r3 = r2.next();
        if ((r3 instanceof FilterCategoryBean) == false) goto L10;
        Iterator<FilterContentBean> r10 = ((FilterCategoryBean) r3).getContentList().iterator();
    L15:
        if (r10.hasNext() == false) goto L10;
        FilterContentBean r11 = r10.next();
        if (r11.isSelect() == false) goto L15;
        if (r9.length() <= 0) goto L21;
        boolean r12 = true;
    L22:
        if (r12 == false) goto L24;
        r9.append("｜");
    L24:
        r9.append(r11.getName());
        goto L15
    L21:
        r12 = false;
        goto L22
    L25:
        TeamUpFilter r13 = r4.getFilterData();
        String r14 = r9.toString();
        Intrinsics.checkNotNullExpressionValue(r14, "builder.toString()");
        r13.setText(r14);
        goto L26
    }

    public static final /* synthetic */ void y3(d r0, FilterContentBean r1) {
        r0.z3(r1);
    }

    private final void z3(FilterContentBean r15) {
        Iterator<FilterItemBean> r0 = getFilterData().getMDataList().iterator();
    L3:
        Boolean r2 = null;
        if (r0.hasNext() == false) goto L11;
        FilterItemBean r1 = r0.next();
        if (r1.getType() != FilterItemBean.Type.MATCH) goto L8;
        boolean r5 = true;
    L9:
        if (r5 == false) goto L3;
    L12:
        FilterItemBean r3 = r1;
        if (r3 != null) goto L15;
        return;
    L15:
        r3.getCategoryList().clear();
        if ((r15 instanceof None) == true) goto L64;
        String r4 = r15.getFiled();
        y0<List<a2>> r6 = getFilterData().getMatchConfigMap().get(r4);
        if (r6 == null) goto L21;
        r2 = Boolean.valueOf(r6.b());
    L21:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L48;
        Intrinsics.e(r6);
        List<a2> r7 = r6.a();
        StringBuilder r8 = new StringBuilder();
        if (r7 == null) goto L46;
        Iterator<T> r9 = r7.iterator();
    L26:
        if (r9.hasNext() == false) goto L46;
        a2 r10 = (a2) r9.next();
        if (Intrinsics.c(r10.e(), "selector") == true) goto L31;
        if (Intrinsics.c(r10.e(), "multi_selector") == false) goto L26;
    L31:
        com.yy.base.event.kvo.list.a<FilterCategoryBean> r11 = r3.getCategoryList();
        FilterCategoryBean r12 = new FilterCategoryBean();
        r12.setType(FilterItemBean.Type.MATCH);
        r12.setField(r10.c());
        r12.setText(r10.d());
        r12.setFieldType(r10.e());
        r12.getContentList().clear();
        Iterator<T> r13 = r10.b().iterator();
        int r14 = 0;
    L33:
        if (r13.hasNext() == false) goto L39;
        Object r16 = r13.next();
        int r17 = r14 + 1;
        if (r14 >= 0) goto L37;
        r.v();
    L37:
        b2 r18 = (b2) r16;
        r12.getContentList().add(new Match(r18.e(), r18.d(), false, r18.c()));
        r14 = r17;
        goto L33
    L39:
        if (r8.length() <= 0) goto L41;
        boolean r19 = true;
    L42:
        if (r19 == false) goto L44;
        r8.append("｜");
    L44:
        r8.append(r12.getText());
        r11.add(r12);
        goto L26
    L41:
        r19 = false;
    L46:
        if ((!r3.getCategoryList().isEmpty()) == false) goto L65;
        String r20 = r8.toString();
        Intrinsics.checkNotNullExpressionValue(r20, "builder.toString()");
        r3.setCurText(r20);
        r3.setGid(r15.getFiled());
        r3.notifySelectChange();
        return;
    L65:
        return;
    L48:
        getFilterData().refreshMatchConfig(r4);
        return;
    L64:
        return;
    L8:
        r5 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    public final void D3() {
        ArrayList r0 = new ArrayList();
        Iterator<FilterItemBean> r1 = getFilterData().getMDataList().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.addAll(r1.next().getCategoryList());
        goto L4
    L6:
        this.f.y(r0);
        this.f.notifyDataSetChanged();
    }

    @Nullable
    public final com.yy.hiyo.teamup.list.d getClickListener() {
        return this.i;
    }

    @Nullable
    public final com.yy.hiyo.teamup.list.c getDismissCallback() {
        return this.j;
    }

    @NotNull
    public final TeamUpFilter getFilterData() {
        TeamUpFilter r0 = this.h;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("filterData");
        return null;
    }

    public final int getStyle() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setClickListener(@Nullable com.yy.hiyo.teamup.list.d r1) {
        this.i = r1;
    }

    public final void setDismissCallback(@Nullable com.yy.hiyo.teamup.list.c r1) {
        this.j = r1;
    }

    public final void setFilterData(@NotNull TeamUpFilter r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }
}
