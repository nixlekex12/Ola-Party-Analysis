package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k3 extends BaseItemBinder.ViewHolder<com.yy.hiyo.bbs.bussiness.tag.bean.s> {

    @NotNull
    public static final a c = null;
    private final YYTextView b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.k3$a$a, reason: collision with other inner class name */
        public static final class C1157a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.s, k3> {
            C1157a() {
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
            protected k3 q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                YYFrameLayout r5 = com.yy.hiyo.bbs.databinding.e0.c(r3, r4, false).b();
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false).root");
                return new k3(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.s, k3> a() {
            return new C1157a();
        }
    }

    static {
        c = new a(null);
    }

    public k3(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = (YYTextView) r2.findViewById(R.id.nearbyItemShareTimes);
    }

    public void s(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.s r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.b.setText(com.yy.base.utils.x0.l(R.string.tips_invite_remain_times, new Object[]{Integer.valueOf(r4.a())}));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.bbs.bussiness.tag.bean.s r1) {
        s(r1);
    }
}
