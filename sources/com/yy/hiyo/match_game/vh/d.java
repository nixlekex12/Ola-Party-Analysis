package com.yy.hiyo.match_game.vh;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.match_game.base.bean.MatchGameItemBean;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d extends BaseVH<com.yy.hiyo.match_game.base.bean.a> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.match_game.databinding.a d;

    @NotNull
    private final me.drakeet.multitype.f f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.match_game.vh.d$a$a, reason: collision with other inner class name */
        public static final class C2077a extends BaseItemBinder<com.yy.hiyo.match_game.base.bean.a, d> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C2077a(com.yy.appbase.common.event.c r1) {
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
            protected d q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                com.yy.hiyo.match_game.databinding.a r4 = com.yy.hiyo.match_game.databinding.a.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                d r5 = new d(r4);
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
        public final BaseItemBinder<com.yy.hiyo.match_game.base.bean.a, d> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C2077a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public d(@NotNull com.yy.hiyo.match_game.databinding.a r6) {
        Intrinsics.checkNotNullParameter(r6, "binding");
        YYLinearLayout r0 = r6.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r6;
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.f = r1;
        r1.w(MatchGameItemBean.class, c.f.a(u()));
        r6.b.setLayoutManager(new GridLayoutManager(this.itemView.getContext(), 4));
        r6.b.setAdapter(r1);
    }

    @Override // com.yy.appbase.common.vh.BaseVH, com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r5, @Nullable Map<String, ? extends Object> r6) {
        Intrinsics.checkNotNullParameter(r5, "event");
        if ((r5 instanceof com.yy.hiyo.match_game.base.bean.b) == false) goto L20;
        com.yy.hiyo.match_game.base.bean.b r7 = (com.yy.hiyo.match_game.base.bean.b) r5;
        if (r7.a().getSelected() == true) goto L20;
        List<?> r8 = this.f.s();
        Intrinsics.checkNotNullExpressionValue(r8, "gameAdapter.items");
        Iterator<T> r9 = r8.iterator();
        int r1 = 0;
    L8:
        if (r9.hasNext() == false) goto L16;
        Object r2 = r9.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L13;
        r.v();
    L13:
        if ((r2 instanceof MatchGameItemBean) == false) goto L15;
        ((MatchGameItemBean) r2).setSelected(false);
    L15:
        r1 = r3;
        goto L8
    L16:
        r7.a().setSelected(true);
        this.f.notifyDataSetChanged();
        YYTextView r10 = this.d.d;
        if (r10 == null) goto L20;
        r10.setText(r7.a().getName());
    L20:
        return false;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.match_game.base.bean.a) r1);
    }

    public void w(@NotNull com.yy.hiyo.match_game.base.bean.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.f.y(r2.a());
    }
}
