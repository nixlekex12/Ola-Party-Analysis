package com.yy.hiyo.share.hagoshare.selectpage.channellist.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.share.databinding.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends BaseItemBinder.a<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final c b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.share.hagoshare.selectpage.channellist.ui.viewholder.b$a$a, reason: collision with other inner class name */
        public static final class C2329a extends BaseItemBinder<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a, b> {
            final /* synthetic */ com.yy.base.callback.a<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a> b;

            C2329a(com.yy.base.callback.a<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a> r1) {
                this.b = r1;
            }

            public static /* synthetic */ void q(com.yy.base.callback.a r0, com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a r1, View r2) {
                s(r0, r1, r2);
            }

            private static final void s(com.yy.base.callback.a r0, com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a r1, View r2) {
                Intrinsics.checkNotNullParameter(r0, "$callback");
                Intrinsics.checkNotNullParameter(r1, "$item");
                r0.onResponse(r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                r((b) r1, (com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a r2) {
                r((b) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            protected void r(@NotNull b r3, @NotNull final com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a r4) {
                Intrinsics.checkNotNullParameter(r3, "holder");
                Intrinsics.checkNotNullParameter(r4, "item");
                super.l(r3, r4);
                final com.yy.base.callback.a<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a> r0 = this.b;
                r3.u(new com.yy.hiyo.share.hagoshare.selectpage.channellist.ui.viewholder.a(r0, r4));
            }

            @NotNull
            protected b t(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                c r4 = c.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new b(r4);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a, b> a(@NotNull com.yy.base.callback.a<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a> r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C2329a(r2);
        }
    }

    static {
        c = new a(null);
    }

    public b(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a) r1);
    }

    public void v(@NotNull com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        g.R(this.b.b, r5.a() + x1.s(50), R.drawable.ico_default_channel_cover);
        this.b.c.setText(r5.c());
        if (r5.d().length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        this.b.d.setText(x0.l(R.string.title_channel_item_vid, new Object[]{r5.d()}));
        return;
    L9:
        return;
    L5:
        r0 = false;
        goto L6
    }
}
