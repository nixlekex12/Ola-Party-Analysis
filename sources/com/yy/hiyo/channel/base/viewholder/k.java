package com.yy.hiyo.channel.base.viewholder;

import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.channel.base.bean.w;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends BaseVH<w> {

    @NotNull
    public static final a d = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.base.viewholder.k$a$a, reason: collision with other inner class name */
        public static final class C1228a extends BaseItemBinder<w, k> {
            C1228a() {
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
            protected k q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_my_channel_list_discovery, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…discovery, parent, false)");
                return new k(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<w, k> a() {
            return new C1228a();
        }
    }

    static {
        d = new a(null);
    }

    public k(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4, null, 2, null);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_discoverygroup_show").p("discoverd_group_source", String.valueOf(DiscoveryChannelParams.From.CONTACT_GROUP_PAGE.getIndex())));
        r4.setOnClickListener(new j());
        com.yy.weight.press.d.d(r4, true);
    }

    private static final void _init_$lambda$0(View r3) {
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.channel.b.g;
        DiscoveryChannelParams.From r1 = DiscoveryChannelParams.From.CONTACT_GROUP_PAGE;
        r4.obj = new DiscoveryChannelParams(r1);
        v.r().v(r4);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_discoverygroup_click").p("discoverd_group_source", String.valueOf(r1.getIndex())));
    }

    public static /* synthetic */ void w(View r0) {
        _init_$lambda$0(r0);
    }
}
