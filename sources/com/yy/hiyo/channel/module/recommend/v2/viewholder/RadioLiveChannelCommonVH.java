package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import biz.ChannelCarouselType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.hiyo.channel.base.bean.ChannelCommonConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RadioLiveChannelCommonVH extends d<com.yy.hiyo.channel.module.recommend.base.bean.y0> {

    @NotNull
    public static final a l = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.b0 f;
    private boolean g;

    @Nullable
    private q1<Map<Long, com.yy.hiyo.channel.base.bean.k1>> h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    @Nullable
    private String k;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.RadioLiveChannelCommonVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1454a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.y0, RadioLiveChannelCommonVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1454a(com.yy.appbase.common.event.c r1) {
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
            protected RadioLiveChannelCommonVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.b0 r8 = com.yy.hiyo.channel.module.recommend.databinding.b0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                RadioLiveChannelCommonVH r9 = new RadioLiveChannelCommonVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.b0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.y0, RadioLiveChannelCommonVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1454a(r2);
        }
    }

    static {
        l = new a(null);
    }

    public RadioLiveChannelCommonVH(@NotNull com.yy.hiyo.channel.module.recommend.databinding.b0 r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.f = r3;
        this.i = kotlin.k.b(new RadioLiveChannelCommonVH$coverWidth$2(this));
        this.j = kotlin.k.b(RadioLiveChannelCommonVH$coverHeight$2.INSTANCE);
        this.itemView.setOnClickListener(new h2(this));
        YYTextView r4 = r3.q;
        if (r4 == null) goto L5;
        com.yy.weight.extensions.k.H(r4);
    L5:
        com.yy.weight.press.d.d(this.itemView, true);
    }

    private final void A(com.yy.hiyo.channel.module.recommend.base.bean.y0 r5) {
        if (this.g == true) goto L23;
        GlobalNationManager r0 = GlobalNationManager.a;
        if (r0.k() == false) goto L25;
        UserInfoKS r1 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        String r2 = null;
        if (r1 == null) goto L10;
        String r3 = r1.country;
    L11:
        if (r3 != null) goto L14;
        r3 = "";
    L14:
        if (com.yy.appbase.util.r.a(r3, r5.getOwnerCountry()) == false) goto L21;
        String r6 = r5.getOwnerCountry();
        if (r6 == null) goto L19;
        r2 = r0.f(r6);
    L19:
        if (CommonExtensionsKt.k(r2) == false) goto L21;
        this.f.h.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.f.h, r2 + com.yy.base.utils.x1.s(20));
        return;
    L21:
        this.f.h.setVisibility(8);
        return;
    L10:
        r3 = null;
        goto L11
    L25:
        return;
    }

    private final void B(com.yy.hiyo.channel.module.recommend.base.bean.y0 r12) {
        this.g = false;
        String r1 = null;
        Long r2 = null;
        if (r12 == null) goto L5;
        Boolean r3 = Boolean.valueOf(r12.isVideoPkConnected());
    L6:
        boolean r4 = com.yy.appbase.extension.a.a(r3);
        if (r12 == null) goto L9;
        Boolean r5 = Boolean.valueOf(r12.isUserLinkMic());
    L10:
        boolean r6 = com.yy.appbase.extension.a.a(r5);
        if (r12 == null) goto L13;
        Boolean r7 = Boolean.valueOf(r12.isDeepLinkFlag());
    L14:
        boolean r8 = com.yy.appbase.extension.a.a(r7);
        if (r12 == null) goto L17;
        long r9 = r12.getRecomTagId();
    L19:
        if (r9 <= 0) goto L55;
        if (r4 == true) goto L55;
        if (r6 == true) goto L55;
        if (r8 == true) goto L55;
        if (r12 == null) goto L26;
        com.yy.hiyo.channel.base.bean.k1 r10 = ChannelLabelBox.a.i(r12.getRecomTagId());
    L27:
        boolean r11 = true;
        if (r10 == null) goto L40;
        this.g = true;
        String r13 = r10.b();
        this.f.f.setVisibility(0);
        com.yy.base.imageloader.g.R(this.f.f, r13, R.drawable.ic_default_live_cover);
        if (TextUtils.isEmpty(r10.d()) == true) goto L32;
        com.yy.base.imageloader.g.R(this.f.n, r10.d(), R.drawable.ic_default_live_cover);
        this.f.n.setVisibility(0);
    L33:
        this.f.h.setVisibility(8);
        YYTextView r14 = this.f.m;
        Map<String, String> r15 = r10.e();
        if (r15 == null) goto L38;
        String r16 = r15.get(SystemUtils.f());
        if (r16 == null) goto L38;
    L39:
        r14.setText(r16);
    L41:
        StringBuilder r17 = new StringBuilder();
        r17.append("loadRoomTag : channel = ");
        if (r12 == null) goto L44;
        String r18 = r12.getId();
    L45:
        r17.append(r18);
        r17.append(", tagid =");
        if (r12 == null) goto L48;
        r2 = Long.valueOf(r12.getRecomTagId());
    L48:
        r17.append(r2);
        r17.append(" tagMeta is null : ");
        if (r10 == null) goto L52;
        r11 = false;
    L52:
        r17.append(r11);
        com.yy.base.logger.m.l("RadioLiveChannelVH", r17.toString(), new Object[0]);
        return;
    L44:
        r18 = null;
    L38:
        r16 = "";
        goto L39
    L32:
        this.f.n.setVisibility(8);
        goto L33
    L40:
        z();
        goto L41
    L26:
        r10 = null;
    L55:
        if (com.yy.base.utils.g.e() == false) goto L60;
        StringBuilder r19 = new StringBuilder();
        r19.append("error!! loadRoomTag channel = ");
        if (r12 == null) goto L59;
        r1 = r12.getId();
    L59:
        r19.append(r1);
        r19.append(", recomTagId is <=0 pkShow,linkMicShow,isDeepLinkShow = ");
        r19.append(r4);
        r19.append(',');
        r19.append(r6);
        r19.append(',');
        r19.append(r8);
        com.yy.base.logger.m.l("RadioLiveChannelVH", r19.toString(), new Object[0]);
    L60:
        z();
        return;
    L17:
        r9 = 0;
        goto L19
    L13:
        r7 = null;
        goto L14
    L9:
        r5 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    private final void C() {
        this.f.h.setVisibility(8);
        this.f.d.setVisibility(8);
        this.f.s.setVisibility(8);
        this.f.k.setVisibility(8);
        this.f.c.setVisibility(8);
        this.f.g.setVisibility(8);
    }

    private final boolean E(com.yy.hiyo.channel.module.recommend.base.bean.y0 r5) {
        if (CommonExtensionsKt.k(r5.b()) == false) goto L8;
        String r0 = r5.b();
        com.yy.framework.core.ui.svga.i.m(this.f.c, r0, true);
        this.f.c.setVisibility(0);
        if (r5.getCarouselType() != ChannelCarouselType.CCT_OFFICIAL.getValue()) goto L7;
        this.f.g.setVisibility(0);
    L7:
        return true;
    L8:
        return false;
    }

    private final boolean F(com.yy.hiyo.channel.module.recommend.base.bean.y0 r3) {
        if (r3.isDeepLinkFlag() == false) goto L6;
        this.f.d.setVisibility(0);
    L6:
        return r3.isDeepLinkFlag();
    }

    private final boolean G(com.yy.hiyo.channel.module.recommend.base.bean.y0 r3) {
        if (r3.isUserLinkMic() == false) goto L6;
        this.f.s.setVisibility(0);
    L6:
        return r3.isUserLinkMic();
    }

    private final boolean H(com.yy.hiyo.channel.module.recommend.base.bean.y0 r3) {
        if (r3.isVideoPkConnected() == false) goto L6;
        this.f.k.setVisibility(0);
    L6:
        return r3.isVideoPkConnected();
    }

    public static /* synthetic */ void x(RadioLiveChannelCommonVH r0, View r1) {
        y(r0, r1);
    }

    private static final void y(RadioLiveChannelCommonVH r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (com.yy.base.utils.r.e(r3.k) == true) goto L5;
        LinkedHashMap r5 = new LinkedHashMap();
        String r0 = r3.k;
        Intrinsics.e(r0);
        r5.put("live_cover_url", r0);
    L6:
        com.yy.appbase.common.event.b r1 = r3.t();
        if (r1 == null) goto L10;
        com.yy.hiyo.channel.module.recommend.base.bean.y0 r6 = r3.getData();
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.DATA);
        r1.ne(new com.yy.appbase.recommend.common.c(r6), r5);
        return;
    L10:
        return;
    L5:
        r5 = null;
        goto L6
    }

    private final void z() {
        this.f.n.setVisibility(8);
        this.f.f.setVisibility(8);
        this.f.m.setText("");
    }

    public void D(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.y0 r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        boolean r2 = false;
        if (kotlin.text.h.C(r6.getSong()) == false) goto L5;
        this.f.r.setVisibility(8);
        this.f.j.setVisibility(8);
        this.f.p.setText(r6.getName());
        this.f.p.setVisibility(0);
    L6:
        this.f.q.setText(String.valueOf(r6.getPlayerNum()));
        this.k = r6.f() + com.yy.base.utils.x1.u();
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_COMMON);
        if ((r0 instanceof com.yy.hiyo.channel.base.bean.l) == false) goto L9;
        com.yy.hiyo.channel.base.bean.l r1 = (com.yy.hiyo.channel.base.bean.l) r0;
    L10:
        if (r1 == null) goto L14;
        ChannelCommonConfig r3 = r1.c();
        if (r3 == null) goto L14;
        r2 = r3.getEnableLiveCoverGif();
    L14:
        com.yy.base.imageloader.g.s0(this.f.i, this.k).g(r2).p(R.drawable.ic_default_live_cover).h(R.drawable.ic_default_live_cover).m();
        if (TextUtils.isEmpty(r6.getContentTagName()) == false) goto L17;
    L19:
        YYTextView r4 = this.f.o;
        String r5 = "";
    L20:
        r4.setText(r5);
        w();
        z();
        C();
        if (E(r6) == false) goto L24;
        return;
    L24:
        if (F(r6) == false) goto L27;
        return;
    L27:
        if (G(r6) == false) goto L30;
        return;
    L30:
        if (H(r6) == false) goto L32;
        return;
    L32:
        B(r6);
        A(r6);
        return;
    L17:
        if (r6.getVideo() == false) goto L19;
        r4 = this.f.o;
        r5 = "# " + r6.getContentTagName();
        goto L20
    L9:
        r1 = null;
        goto L10
    L5:
        this.f.r.setText(r6.getSong());
        this.f.r.setVisibility(0);
        this.f.j.setVisibility(0);
        this.f.p.setVisibility(8);
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d, com.yy.hiyo.channel.module.recommend.v2.viewholder.c1
    public void a() {
        B(getData());
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        if (this.h != null) goto L5;
        q1<Map<Long, com.yy.hiyo.channel.base.bean.k1>> r0 = new q1();
        this.h = r0;
        r0.a(this);
    L5:
        androidx.lifecycle.t<Map<Long, com.yy.hiyo.channel.base.bean.k1>> r1 = ChannelLabelBox.a.j();
        q1<Map<Long, com.yy.hiyo.channel.base.bean.k1>> r2 = this.h;
        Intrinsics.e(r2);
        r1.k(r2);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        if (this.h == null) goto L6;
        androidx.lifecycle.t<Map<Long, com.yy.hiyo.channel.base.bean.k1>> r0 = ChannelLabelBox.a.j();
        q1<Map<Long, com.yy.hiyo.channel.base.bean.k1>> r1 = this.h;
        Intrinsics.e(r1);
        r0.o(r1);
        this.h = null;
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((com.yy.hiyo.channel.module.recommend.base.bean.y0) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
        ChannelLabelBox r0 = ChannelLabelBox.a;
        com.yy.hiyo.channel.module.recommend.base.bean.y0 r1 = getData();
        if (r1 == null) goto L5;
        int r2 = r1.getLabel();
    L6:
        String r3 = r0.g(r2);
        com.yy.base.imageloader.g.R(this.f.l, r3, -1);
        return;
    L5:
        r2 = -1;
        goto L6
    }
}
