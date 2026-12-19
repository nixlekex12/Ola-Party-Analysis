package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class m extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.e> implements com.yy.appbase.common.helper.c {

    @NotNull
    public static final b l = null;

    @NotNull
    private final RoundImageView d;

    @NotNull
    private final YYRecyclerView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.g> i;

    @NotNull
    private final me.drakeet.multitype.f j;

    @NotNull
    private final com.yy.appbase.common.helper.f k;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ m a;

        a(m r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = r4.getChildAdapterPosition(r3);
            if (r6 != 0) goto L10;
            if (com.yy.base.utils.e0.i() == false) goto L8;
            int r7 = com.yy.base.utils.a1.f().a(4.0f);
            com.yy.base.utils.a1 r8 = com.yy.base.utils.a1.f();
            float r0 = 11.0f;
        L7:
            int r9 = r8.a(r0);
        L17:
            r2.set(r7, 0, r9, 0);
            return;
        L8:
            r7 = com.yy.base.utils.a1.f().b(11);
        L16:
            r9 = com.yy.base.utils.a1.f().a(4.0f);
            goto L17
        L10:
            if (r6 != kotlin.collections.r.o(m.y(this.a))) goto L15;
            r0 = 13.0f;
            if (com.yy.base.utils.e0.i() == false) goto L14;
            r7 = com.yy.base.utils.a1.f().a(13.0f);
            goto L16
        L14:
            r7 = com.yy.base.utils.a1.f().a(4.0f);
            r8 = com.yy.base.utils.a1.f();
            goto L7
        L15:
            r7 = com.yy.base.utils.a1.f().a(4.0f);
            goto L16
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.e, m> {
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
            protected m q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.channel_list_group_chat_theme_room, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                m r6 = new m(r5);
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
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.e, m> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new a(r2);
        }
    }

    static {
        l = new b(null);
    }

    public m(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "itemView");
        super(r8, null, 2, null);
        View r1 = r8.findViewById(R.id.moduleBg);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.moduleBg)");
        this.d = (RoundImageView) r1;
        View r2 = r8.findViewById(R.id.rvList);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.rvList)");
        YYRecyclerView r3 = (YYRecyclerView) r2;
        this.f = r3;
        View r4 = r8.findViewById(R.id.ivMoreArrow);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.ivMoreArrow)");
        YYTextView r5 = (YYTextView) r4;
        this.g = r5;
        View r9 = r8.findViewById(R.id.tvGroupName);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.tvGroupName)");
        this.h = (YYTextView) r9;
        ArrayList r10 = new ArrayList();
        this.i = r10;
        me.drakeet.multitype.f r6 = new me.drakeet.multitype.f(r10);
        this.j = r6;
        com.yy.appbase.common.helper.f r11 = new com.yy.appbase.common.helper.f(0, 1, null);
        this.k = r11;
        r6.w(com.yy.appbase.recommend.bean.g.class, o.k.a(u()));
        r3.setAdapter(r6);
        r3.addItemDecoration(new a(this));
        r5.setOnClickListener(new l(this));
        r11.d(this);
        r11.m(r3);
    }

    public static /* synthetic */ void w(m r0, View r1) {
        x(r0, r1);
    }

    private static final void x(m r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.e r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.r(r5), null, 2, null);
        return;
    }

    public static final /* synthetic */ List y(m r0) {
        return r0.i;
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r3, @NotNull com.yy.appbase.common.helper.i r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        com.yy.appbase.recommend.bean.g r5 = this.i.get(r3);
        com.yy.appbase.common.event.b r1 = t();
        if (r1 == null) goto L13;
        com.yy.hiyo.channel.module.recommend.v2.common.n r2 = new com.yy.hiyo.channel.module.recommend.v2.common.n(r5);
        r2.d(getData());
        r2.e(r4);
        com.yy.appbase.common.event.b.a.a(r1, r2, null, 2, null);
        return;
    L13:
        return;
    L5:
        if (r3 > kotlin.collections.r.o(this.i)) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.appbase.common.vh.BaseVH, com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r3, @Nullable Map<String, ? extends Object> r4) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if ((r3 instanceof com.yy.hiyo.channel.module.recommend.v2.common.m) == false) goto L9;
        com.yy.appbase.common.event.b r5 = t();
        if (r5 == null) goto L11;
        ((com.yy.hiyo.channel.module.recommend.v2.common.m) r3).c(getData());
        com.yy.appbase.common.event.b.a.a(r5, r3, null, 2, null);
        return true;
    L11:
        return true;
    L9:
        return false;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.hiyo.channel.module.recommend.base.bean.e) r1);
    }

    public void z(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.e r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        String r0 = com.yy.base.utils.x0.k(R.string.channel_list_gorup_title_theme_room);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.chann…t_gorup_title_theme_room)");
        r3.k(r0);
        this.h.setText(r3.d());
        this.i.clear();
        Iterator<T> r4 = r3.a().iterator();
    L4:
        if (r4.hasNext() == false) goto L11;
        com.yy.appbase.recommend.bean.c r1 = (com.yy.appbase.recommend.bean.c) r4.next();
        if ((r1 instanceof com.yy.appbase.recommend.bean.g) == false) goto L8;
        com.yy.appbase.recommend.bean.g r2 = (com.yy.appbase.recommend.bean.g) r1;
    L9:
        if (r2 == null) goto L4;
        this.i.add(r2);
        goto L4
    L8:
        r2 = null;
        goto L9
    L11:
        this.j.notifyDataSetChanged();
        com.yy.base.imageloader.g.P(this.d, R.drawable.img_bg_lottery_group);
    }
}
