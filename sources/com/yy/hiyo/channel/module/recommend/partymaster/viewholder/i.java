package com.yy.hiyo.channel.module.recommend.partymaster.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.recommend.bean.n;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.module.recommend.base.bean.t0;
import com.yy.hiyo.channel.module.recommend.databinding.s1;
import com.yy.hiyo.channel.module.recommend.databinding.v1;
import com.yy.hiyo.channel.module.recommend.v2.common.m;
import com.yy.hiyo.channel.module.recommend.v2.data.l;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class i extends BaseVH<t0> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final s1 d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.partymaster.viewholder.i$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1445a extends BaseItemBinder<t0, i> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1445a(com.yy.appbase.common.event.c r1) {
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
            protected i q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                s1 r8 = s1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
                i r9 = new i(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = s1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<t0, i> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1445a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public i(@NotNull s1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        r4.b.b().setOnClickListener(new f(this));
        r4.d.b().setOnClickListener(new g(this));
        r4.c.b().setOnClickListener(new h(this));
    }

    private static final void A(i r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.appbase.common.event.b r5 = r3.t();
        if (r5 == null) goto L6;
        m r0 = new m(r3.getData().a().get(1));
        r0.c(r3.getData());
        com.yy.appbase.common.event.b.a.a(r5, r0, null, 2, null);
        return;
    }

    private static final void B(i r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.appbase.common.event.b r5 = r3.t();
        if (r5 == null) goto L6;
        m r0 = new m(r3.getData().a().get(2));
        r0.c(r3.getData());
        com.yy.appbase.common.event.b.a.a(r5, r0, null, 2, null);
        return;
    }

    private final String C(n r2) {
        int r3 = r2.c();
        if (r3 != 0) goto L5;
        String r4 = x0.k(R.string.short_tips_party_master_extra_at_seat);
        String r0 = "{\n                Resour…ra_at_seat)\n            }";
    L9:
        Intrinsics.checkNotNullExpressionValue(r4, r0);
        return r4;
    L5:
        if (r3 == 1) goto L7;
        r4 = x0.k(R.string.short_tips_party_master_extra_audience);
        r0 = "{\n                Resour…a_audience)\n            }";
        goto L9
    L7:
        r4 = x0.k(R.string.short_tips_party_master_extra_host);
        r0 = "{\n                Resour…extra_host)\n            }";
        goto L9
    }

    private final void E(n r8, v1 r9) {
        long r0 = r8.getDistance();
        YYTextView r1 = r9.m;
        if (r0 > 0) goto L5;
        r1.setVisibility(0);
        r9.d.setVisibility(8);
        YYTextView r10 = r9.m;
    L6:
        r10.setText(C(r8));
        return;
    L5:
        r1.setVisibility(8);
        r9.d.setVisibility(0);
        r9.j.setText(com.yy.appbase.util.e.a(r8.getDistance()));
        r10 = r9.l;
        goto L6
    }

    private final void F(n r4, v1 r5) {
        com.yy.base.imageloader.g.R(r5.b, r4.getOwnerAvatar(), R.drawable.icon_default_photo);
        r5.h.setText(String.valueOf(r4.a()));
        r5.k.setText(r4.getOwnerNick());
        int r0 = r4.b();
        if (r0 != 0) goto L5;
        r5.f.setImageResource(R.drawable.icon_female);
        YYLinearLayout r1 = r5.g;
        int r2 = R.drawable.shape_bg_female_party_master;
    L9:
        r1.setBackgroundResource(r2);
    L10:
        r5.c.setVisibility(8);
        if (TextUtils.isEmpty(r4.getGid()) == true) goto L15;
        GameInfo r3 = l.a.a(r4.getGid());
        if (r3 == null) goto L15;
        r5.c.setVisibility(0);
        com.yy.base.imageloader.g.Q(r5.c, r3.getIconUrl() + x1.s(75));
    L15:
        E(r4, r5);
        return;
    L5:
        if (r0 != 1) goto L10;
        r5.f.setImageResource(R.drawable.icon_male);
        r1 = r5.g;
        r2 = R.drawable.shape_bg_male_party_master;
        goto L9
    }

    public static /* synthetic */ void w(i r0, View r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void x(i r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void y(i r0, View r1) {
        B(r0, r1);
    }

    private static final void z(i r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.appbase.common.event.b r5 = r3.t();
        if (r5 == null) goto L6;
        m r0 = new m(r3.getData().a().get(0));
        r0.c(r3.getData());
        com.yy.appbase.common.event.b.a.a(r5, r0, null, 2, null);
        return;
    }

    public void D(@NotNull t0 r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        int r0 = r.t(r7.a());
        int r1 = 0;
        if (1 <= r0) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L21;
        int r3 = r7.a().size();
    L10:
        if (r1 >= r3) goto L25;
        s1 r4 = this.d;
        if (r1 == 0) goto L16;
        if (r1 == 1) goto L15;
        v1 r5 = r4.c;
    L17:
        Intrinsics.checkNotNullExpressionValue(r5, "when (index) {\n         …ree\n                    }");
        if (r5 == null) goto L20;
        com.yy.appbase.recommend.bean.c r6 = r7.a().get(r1);
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.appbase.recommend.bean.PartyMaster");
        F((n) r6, r5);
    L20:
        r1 = r1 + 1;
        goto L10
    L15:
        r5 = r4.d;
        goto L17
    L16:
        r5 = r4.b;
        goto L17
    L25:
        return;
    L21:
        return;
    L5:
        if (r0 >= 4) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((t0) r1);
    }
}
