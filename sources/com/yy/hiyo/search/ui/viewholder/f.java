package com.yy.hiyo.search.ui.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.newchannellist.TabType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f extends BaseVH<com.yy.hiyo.search.base.data.bean.a> {

    @NotNull
    public static final a d = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.search.ui.viewholder.f$a$a, reason: collision with other inner class name */
        public static final class C2312a extends BaseItemBinder<com.yy.hiyo.search.base.data.bean.a, f> {
            C2312a() {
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
            protected f q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                com.yy.hiyo.aab.b r6 = com.yy.hiyo.aab.b.a;
                Context r0 = r5.getContext();
                Intrinsics.checkNotNullExpressionValue(r0, "parent.context");
                return new f(r6.b(r0, R.layout.search_home_page_more_item, r5, false));
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.search.base.data.bean.a, f> a() {
            return new C2312a();
        }
    }

    static {
        d = new a(null);
    }

    public f(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        r3.setOnClickListener(new e());
        com.yy.weight.press.d.d(r3, true);
    }

    private static final void _init_$lambda$0(View r3) {
        com.yy.hiyo.newhome.v5.d.a.b((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), TabType.HOT, null, 2, null);
        com.yy.hiyo.channel.base.hiido.a.a.k("6");
    }

    public static /* synthetic */ void w(View r0) {
        _init_$lambda$0(r0);
    }
}
