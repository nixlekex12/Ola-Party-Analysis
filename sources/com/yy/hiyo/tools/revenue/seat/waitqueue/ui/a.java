package com.yy.hiyo.tools.revenue.seat.waitqueue.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends BaseItemBinder.ViewHolder<com.yy.hiyo.tools.revenue.seat.waitqueue.data.a> {

    @NotNull
    public static final C2379a d = null;

    @NotNull
    private final View b;

    @NotNull
    private final com.yy.hiyo.tools.revenue.seat.waitqueue.a c;

    /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.seat.waitqueue.ui.a$a, reason: collision with other inner class name */
    public static final class C2379a {

        /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.seat.waitqueue.ui.a$a$a, reason: collision with other inner class name */
        public static final class C2380a extends BaseItemBinder<com.yy.hiyo.tools.revenue.seat.waitqueue.data.a, a> {
            final /* synthetic */ com.yy.hiyo.tools.revenue.seat.waitqueue.a b;

            C2380a(com.yy.hiyo.tools.revenue.seat.waitqueue.a r1) {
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
            protected a q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_pick_me_empty_item, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new a(r5, this.b);
            }
        }

        private C2379a() {
        }

        public /* synthetic */ C2379a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.tools.revenue.seat.waitqueue.data.a, a> a(@NotNull com.yy.hiyo.tools.revenue.seat.waitqueue.a r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C2380a(r2);
        }
    }

    static {
        d = new C2379a(null);
    }

    public a(@NotNull View r2, @NotNull com.yy.hiyo.tools.revenue.seat.waitqueue.a r3) {
        Intrinsics.checkNotNullParameter(r2, "itemLayout");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.b = r2;
        this.c = r3;
    }
}
