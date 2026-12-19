package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.HmsMessageService;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.event.CommonEventHandlerProvider;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.TagBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class TagModuleVH extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.y> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.f0 d;

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.tag.bean.z> f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @NotNull
    private final Function1<TagBean, Unit> h;
    private GridLayoutManager i;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.TagModuleVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1144a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.y, TagModuleVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1144a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void i(RecyclerView.a0 r1) {
                r((TagModuleVH) r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void p(BaseItemBinder.ViewHolder r1) {
                r((TagModuleVH) r1);
            }

            @NotNull
            protected TagModuleVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.bbs.databinding.f0 r8 = com.yy.hiyo.bbs.databinding.f0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                TagModuleVH r9 = new TagModuleVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.bbs.databinding.f0.c(r10, r6, false);
                goto L7
            }

            protected void r(@NotNull TagModuleVH r2) {
                Intrinsics.checkNotNullParameter(r2, "holder");
                super.p(r2);
                r2.C();
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.y, TagModuleVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1144a(r2);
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
            r2.bottom = CommonExtensionsKt.d(10).intValue();
            RecyclerView.a0 r6 = r4.findContainingViewHolder(r3);
            if (r6 == null) goto L19;
            int r7 = r6.getAdapterPosition();
            boolean r8 = false;
            if (r7 >= 0) goto L7;
        L9:
            boolean r9 = com.yy.base.utils.e0.f();
            if (r8 == false) goto L14;
            int r10 = 15;
            if (r9 == true) goto L16;
        L17:
            r2.right = CommonExtensionsKt.d(Integer.valueOf(r10)).intValue();
            return;
        L16:
            r2.left = CommonExtensionsKt.d(Integer.valueOf(r10)).intValue();
            return;
        L14:
            r10 = 60;
            if (r9 == false) goto L17;
        L7:
            if (r7 >= 3) goto L9;
            r8 = true;
            goto L9
        }
    }

    static {
        j = new a(null);
    }

    public TagModuleVH(@NotNull com.yy.hiyo.bbs.databinding.f0 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYLinearLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        ArrayList r1 = new ArrayList();
        this.f = r1;
        me.drakeet.multitype.f r2 = new me.drakeet.multitype.f(r1);
        this.g = r2;
        this.h = new TagModuleVH$singleTagCallback$1(this);
        B();
        r4.f.setAdapter(r2);
        r4.g.setOnClickListener(new x3(this));
    }

    private final List<com.yy.hiyo.bbs.bussiness.tag.bean.z> A(List<TagBean> r7, String r8) {
        ArrayList r0 = new ArrayList();
        int r1 = r7.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        com.yy.hiyo.bbs.bussiness.tag.bean.z r3 = new com.yy.hiyo.bbs.bussiness.tag.bean.z(r7.get(r2), z(r2));
        r3.c(r8);
        r0.add(r3);
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    private final void B() {
        this.d.b.setImageResource(R.drawable.bbs_icon_tag_large);
        this.d.c.setText(com.yy.base.utils.x0.k(R.string.title_bbs_tag_module));
        GridLayoutManager r0 = new GridLayoutManager(this.itemView.getContext(), 3, 0, false);
        this.i = r0;
        this.d.f.setLayoutManager(r0);
        this.g.w(com.yy.hiyo.bbs.bussiness.tag.bean.z.class, o0.j.a(this.h));
        this.d.f.addItemDecoration(new b());
    }

    public static /* synthetic */ void w(TagModuleVH r0, View r1) {
        x(r0, r1);
    }

    private static final void x(TagModuleVH r13, View r14) {
        Intrinsics.checkNotNullParameter(r13, "this$0");
        if (r13.f.size() > 0) goto L5;
    L10:
        String r15 = null;
    L11:
        com.yy.framework.core.v.r().e(com.yy.appbase.a.s.l, new com.yy.hiyo.bbs.base.bean.b1(FromType.TAG_MODULE, r15, false, null, null, null, 60, null));
        com.yy.appbase.common.event.b r1 = r13.u().getEventHandler();
        if (r1 == null) goto L14;
        com.yy.appbase.common.event.b.a.a(r1, com.yy.hiyo.bbs.bussiness.tag.event.x.a, null, 2, null);
    L14:
        com.yy.hiyo.bbs.bussiness.tag.square.g1 r0 = com.yy.hiyo.bbs.bussiness.tag.square.g1.a;
        String r2 = com.yy.base.utils.x0.k(R.string.title_bbs_tag_module);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.title_bbs_tag_module)");
        String r16 = r13.getData().c();
        if (r15 != null) goto L17;
        r15 = "";
    L17:
        r0.k(r2, r16, r15);
        return;
    L5:
        if (r13.f.get(0).a().getMTopicId().length() <= 0) goto L7;
        boolean r17 = true;
    L8:
        if (r17 == false) goto L10;
        r15 = r13.f.get(0).a().getMTopicId();
        goto L11
    L7:
        r17 = false;
        goto L8
    }

    public static final /* synthetic */ CommonEventHandlerProvider y(TagModuleVH r0) {
        return r0.u();
    }

    private final Drawable z(int r4) {
        int r5 = r4 % 5;
        String r0 = "getDrawable(R.drawable.bg_circle_color_007cfe)";
        if (r5 != 0) goto L5;
    L12:
        Drawable r6 = com.yy.base.utils.x0.e(R.drawable.bg_circle_color_007cfe);
    L13:
        Intrinsics.checkNotNullExpressionValue(r6, r0);
        return r6;
    L5:
        if (r5 != 1) goto L7;
        r6 = com.yy.base.utils.x0.e(R.drawable.bg_circle_color_7052ff);
        r0 = "getDrawable(R.drawable.bg_circle_color_7052ff)";
        goto L13
    L7:
        if (r5 != 2) goto L9;
        r6 = com.yy.base.utils.x0.e(R.drawable.bg_circle_color_ffb000);
        r0 = "getDrawable(R.drawable.bg_circle_color_ffb000)";
        goto L13
    L9:
        if (r5 != 3) goto L11;
        r6 = com.yy.base.utils.x0.e(R.drawable.bg_circle_color_00c96a);
        r0 = "getDrawable(R.drawable.bg_circle_color_00c96a)";
        goto L13
    L11:
        if (r5 != 4) goto L12;
        r6 = com.yy.base.utils.x0.e(R.drawable.bg_circle_color_ff5c5c);
        r0 = "getDrawable(R.drawable.bg_circle_color_ff5c5c)";
        goto L13
    }

    public final void C() {
        GridLayoutManager r0 = this.i;
        GridLayoutManager r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mLayoutManager");
        r0 = null;
    L5:
        int r2 = r0.findFirstVisibleItemPosition();
        GridLayoutManager r3 = this.i;
        if (r3 != null) goto L8;
        Intrinsics.x("mLayoutManager");
    L9:
        int r4 = r1.findLastVisibleItemPosition();
        if (r2 >= 0) goto L12;
        return;
    L12:
        if (r4 >= this.f.size()) goto L19;
        if (r2 > r4) goto L20;
    L14:
        com.yy.hiyo.bbs.bussiness.tag.bean.z r5 = this.f.get(r2);
        com.yy.hiyo.bbs.bussiness.tag.square.g1 r6 = com.yy.hiyo.bbs.bussiness.tag.square.g1.a;
        String r7 = com.yy.base.utils.x0.k(R.string.title_bbs_tag_module);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.title_bbs_tag_module)");
        r6.j(r7, r5.a().getToken(), r5.a().getMId());
        if (r2 == r4) goto L21;
        r2 = r2 + 1;
        goto L14
    L21:
        return;
    L20:
        return;
    L19:
        return;
    L8:
        r1 = r3;
        goto L9
    }

    public void D(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.y r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        this.f.clear();
        this.f.addAll(A(r6.b(), r6.a()));
        this.g.notifyDataSetChanged();
        if ((!r6.b().isEmpty()) == false) goto L9;
        StringBuilder r0 = new StringBuilder();
        if (r6.b().size() < 3) goto L7;
        r0.append(r6.b().get(0).getMId());
        r0.append("#");
        r0.append(r6.b().get(1).getMId());
        r0.append("#");
        r0.append(r6.b().get(2).getMId());
    L7:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_enter_show").p(HmsMessageService.SUBJECT_ID, r6.b().get(0).getMTopicId()).p("num_id", String.valueOf(r6.b().size())).p("tab_type", r6.b().get(0).getMTopicId()).p("tag_id", r0.toString()));
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((com.yy.hiyo.bbs.bussiness.tag.bean.y) r1);
    }
}
