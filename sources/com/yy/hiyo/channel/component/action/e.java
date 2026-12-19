package com.yy.hiyo.channel.component.action;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends BaseVH<com.yy.hiyo.channel.base.bean.b> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final c d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.action.e$a$a, reason: collision with other inner class name */
        public static final class C1245a extends BaseItemBinder<com.yy.hiyo.channel.base.bean.b, e> {
            final /* synthetic */ c b;

            C1245a(c r1) {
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
            protected e q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.layout_bottom_empty_view, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…mpty_view, parent, false)");
                return new e(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.base.bean.b, e> a(@NotNull c r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new C1245a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public e(@NotNull View r3, @NotNull c r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "listener");
        super(r3, null, 2, null);
        this.d = r4;
    }
}
