package com.yy.hiyo.teamup.list.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends BaseVH<com.yy.hiyo.teamup.list.bean.a> {

    @NotNull
    public static final C2354a d = null;

    /* JADX INFO: renamed from: com.yy.hiyo.teamup.list.viewholder.a$a, reason: collision with other inner class name */
    public static final class C2354a {

        /* JADX INFO: renamed from: com.yy.hiyo.teamup.list.viewholder.a$a$a, reason: collision with other inner class name */
        public static final class C2355a extends BaseItemBinder<com.yy.hiyo.teamup.list.bean.a, a> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C2355a(com.yy.appbase.common.event.c r1) {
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
                View r5 = r3.inflate(R.layout.teamup_empty_item_vh, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                a r6 = new a(r5);
                r6.v(this.b);
                return r6;
            }
        }

        private C2354a() {
        }

        public /* synthetic */ C2354a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.teamup.list.bean.a, a> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C2355a(r2);
        }
    }

    static {
        d = new C2354a(null);
    }

    public a(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        ((CommonStatusLayout) r3.findViewById(R.id.statusLayout)).showNoData();
    }
}
