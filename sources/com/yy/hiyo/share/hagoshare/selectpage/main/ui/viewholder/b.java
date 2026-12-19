package com.yy.hiyo.share.hagoshare.selectpage.main.ui.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.share.hagoshare.selectpage.main.ui.SelectItemView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends BaseItemBinder.a<com.yy.hiyo.share.hagoshare.selectpage.main.data.a> {

    @NotNull
    public static final a b = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.share.hagoshare.selectpage.main.ui.viewholder.b$a$a, reason: collision with other inner class name */
        public static final class C2333a extends BaseItemBinder<com.yy.hiyo.share.hagoshare.selectpage.main.data.a, b> {
            final /* synthetic */ com.yy.base.callback.a<com.yy.hiyo.share.hagoshare.selectpage.main.data.a> b;

            C2333a(com.yy.base.callback.a<com.yy.hiyo.share.hagoshare.selectpage.main.data.a> r1) {
                this.b = r1;
            }

            public static /* synthetic */ void q(com.yy.base.callback.a r0, com.yy.hiyo.share.hagoshare.selectpage.main.data.a r1, View r2) {
                s(r0, r1, r2);
            }

            private static final void s(com.yy.base.callback.a r0, com.yy.hiyo.share.hagoshare.selectpage.main.data.a r1, View r2) {
                Intrinsics.checkNotNullParameter(r0, "$callback");
                Intrinsics.checkNotNullParameter(r1, "$item");
                r0.onResponse(r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                r((b) r1, (com.yy.hiyo.share.hagoshare.selectpage.main.data.a) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.share.hagoshare.selectpage.main.data.a r2) {
                r((b) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            protected void r(@NotNull b r3, @NotNull final com.yy.hiyo.share.hagoshare.selectpage.main.data.a r4) {
                Intrinsics.checkNotNullParameter(r3, "holder");
                Intrinsics.checkNotNullParameter(r4, "item");
                super.l(r3, r4);
                final com.yy.base.callback.a<com.yy.hiyo.share.hagoshare.selectpage.main.data.a> r0 = this.b;
                r3.u(new com.yy.hiyo.share.hagoshare.selectpage.main.ui.viewholder.a(r0, r4));
            }

            @NotNull
            protected b t(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                Context r4 = r3.getContext();
                Intrinsics.checkNotNullExpressionValue(r4, "parent.context");
                return new b(r4);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.share.hagoshare.selectpage.main.data.a, b> a(@NotNull com.yy.base.callback.a<com.yy.hiyo.share.hagoshare.selectpage.main.data.a> r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C2333a(r2);
        }
    }

    static {
        b = new a(null);
    }

    public b(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(new SelectItemView(r8, null, 0, 6, null));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((com.yy.hiyo.share.hagoshare.selectpage.main.data.a) r1);
    }

    public void v(@NotNull com.yy.hiyo.share.hagoshare.selectpage.main.data.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        View r0 = this.itemView;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.share.hagoshare.selectpage.main.ui.SelectItemView");
        ((SelectItemView) r0).s3(r3);
    }
}
