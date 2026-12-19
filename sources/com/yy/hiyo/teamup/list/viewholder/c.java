package com.yy.hiyo.teamup.list.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.teamup.list.bean.FilterContentBean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends BaseVH<FilterContentBean> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.teamup.list.view.e d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.teamup.list.viewholder.c$a$a, reason: collision with other inner class name */
        public static final class C2356a extends BaseItemBinder<FilterContentBean, c> {
            final /* synthetic */ int b;
            final /* synthetic */ com.yy.appbase.common.event.c c;

            C2356a(int r1, com.yy.appbase.common.event.c r2) {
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
            protected c q(@NotNull LayoutInflater r9, @NotNull ViewGroup r10) {
                Intrinsics.checkNotNullParameter(r9, "inflater");
                Intrinsics.checkNotNullParameter(r10, "parent");
                Context r1 = r10.getContext();
                Intrinsics.checkNotNullExpressionValue(r1, "parent.context");
                c r11 = new c(new com.yy.hiyo.teamup.list.view.e(r1, this.b, null, 0, 12, null));
                r11.v(this.c);
                return r11;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<FilterContentBean, c> a(@Nullable com.yy.appbase.common.event.c r2, int r3) {
            return new C2356a(r3, r2);
        }
    }

    static {
        f = new a(null);
    }

    public c(@NotNull com.yy.hiyo.teamup.list.view.e r3) {
        Intrinsics.checkNotNullParameter(r3, "filterItemView");
        super(r3, null, 2, null);
        this.d = r3;
        r3.setOnClickListener(new b(this));
    }

    public static /* synthetic */ void w(c r0, View r1) {
        x(r0, r1);
    }

    private static final void x(c r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.c r4 = r2.s();
        if (r4 == null) goto L8;
        com.yy.appbase.common.event.b r5 = r4.getEventHandler();
        if (r5 == null) goto L9;
        FilterContentBean r6 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r5, new com.yy.hiyo.teamup.list.event.c(r6), null, 2, null);
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((FilterContentBean) r1);
    }

    public void y(@NotNull FilterContentBean r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.d.setData(r2);
    }
}
