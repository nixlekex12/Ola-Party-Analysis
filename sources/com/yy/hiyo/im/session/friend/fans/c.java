package com.yy.hiyo.im.session.friend.fans;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.im.session.friend.base.i;
import com.yy.hiyo.im.session.friend.base.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends i {

    @NotNull
    public static final a v = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.friend.fans.c$a$a, reason: collision with other inner class name */
        public static final class C1956a extends BaseItemBinder<com.yy.hiyo.im.session.friend.bean.a, c> {
            final /* synthetic */ int b;
            final /* synthetic */ l c;

            C1956a(int r1, l r2) {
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
            protected c q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.fan_follow_list_item, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                c r6 = new c(r5, this.b, false);
                r6.O(this.c);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.im.session.friend.bean.a, c> a(@Nullable l r2, int r3) {
            return new C1956a(r3, r2);
        }
    }

    static {
        v = new a(null);
    }

    public c(@NotNull View r2, int r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3, r4);
    }

    @Override // com.yy.hiyo.im.session.friend.base.i
    public void N(@NotNull com.yy.hiyo.im.session.friend.bean.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.N(r2);
        V();
        Q();
    }

    @Override // com.yy.hiyo.im.session.friend.base.i, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.im.session.friend.bean.a r1) {
        N(r1);
    }
}
