package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.hiyo.channel.base.bean.ChannelCommonConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.CarouselCoverStyle;
import net.ihago.room.api.rrec.UserInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class RadioLiveChannelVH extends d<com.yy.hiyo.channel.module.recommend.base.bean.y0> {

    @NotNull
    public static final a l = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.c0 f;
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

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.RadioLiveChannelVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1455a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.y0, RadioLiveChannelVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1455a(com.yy.appbase.common.event.c r1) {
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
            protected RadioLiveChannelVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.c0 r8 = com.yy.hiyo.channel.module.recommend.databinding.c0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                RadioLiveChannelVH r9 = new RadioLiveChannelVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.c0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.y0, RadioLiveChannelVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1455a(r2);
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ RadioLiveChannelVH a;
        final /* synthetic */ String b;

        b(RadioLiveChannelVH r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r9) {
            int r0 = 112;
            int r1 = 28;
            if ((this.a.z().c.getDrawable() instanceof BitmapDrawable) == false) goto L12;
            Drawable r10 = this.a.z().c.getDrawable();
            Intrinsics.f(r10, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap r11 = ((BitmapDrawable) r10).getBitmap();
            if (r11 == null) goto L12;
            if (r11.getWidth() <= 0) goto L10;
            r0 = r11.getWidth();
        L10:
            if (r11.getHeight() <= 0) goto L12;
            r1 = r11.getHeight();
        L12:
            YYSvgaImageView r12 = this.a.z().c;
            Intrinsics.checkNotNullExpressionValue(r12, "binding.carouselFlagImg");
            String r2 = this.b;
            ViewGroup.LayoutParams r3 = r12.getLayoutParams();
            if (r3 == null) goto L21;
            if (kotlin.text.h.y(r2, ".svga", false, 2, null) == false) goto L17;
            int r4 = (int) ChannelLabelBox.a.h(com.yy.appbase.f.u);
        L18:
            r3.width = r4;
            r12.setLayoutParams(r3);
            this.a.z().c.A();
            return;
        L17:
            r4 = (com.yy.appbase.f.u * r0) / r1;
            goto L18
        L21:
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }

    static {
        l = new a(null);
    }

    public RadioLiveChannelVH(@NotNull com.yy.hiyo.channel.module.recommend.databinding.c0 r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.f = r3;
        this.i = kotlin.k.b(new RadioLiveChannelVH$coverWidth$2(this));
        this.j = kotlin.k.b(RadioLiveChannelVH$coverHeight$2.INSTANCE);
        this.itemView.setOnClickListener(new i2(this));
        YYTextView r4 = r3.u;
        if (r4 == null) goto L5;
        com.yy.weight.extensions.k.H(r4);
    L5:
        com.yy.weight.press.d.d(this.itemView, true);
    }

    private final void A() {
        this.f.v.setVisibility(8);
        this.f.k.setVisibility(8);
        this.f.t.setVisibility(8);
    }

    private final void B() {
        this.f.o.setVisibility(8);
        this.f.g.setVisibility(8);
        this.f.n.setText("");
    }

    private final void C(com.yy.hiyo.channel.module.recommend.base.bean.y0 r2) {
        w();
        B();
        F();
        if (L(r2) == false) goto L6;
        return;
    L6:
        if (H(r2) == false) goto L9;
        return;
    L9:
        if (I(r2) == false) goto L12;
        return;
    L12:
        if (J(r2) == false) goto L15;
        return;
    L15:
        if (K(r2) == false) goto L17;
        return;
    L17:
        E(r2);
        D(r2);
    }

    private final void D(com.yy.hiyo.channel.module.recommend.base.bean.y0 r5) {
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
        this.f.i.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.f.i, r2 + com.yy.base.utils.x1.s(20));
        return;
    L21:
        this.f.i.setVisibility(8);
        return;
    L10:
        r3 = null;
        goto L11
    L25:
        return;
    }

    private final void E(com.yy.hiyo.channel.module.recommend.base.bean.y0 r18) {
        this.g = false;
        String r2 = null;
        Long r3 = null;
        if (r18 == null) goto L5;
        Boolean r4 = Boolean.valueOf(r18.isVideoPkConnected());
    L6:
        boolean r5 = com.yy.appbase.extension.a.a(r4);
        if (r18 == null) goto L9;
        Boolean r6 = Boolean.valueOf(r18.isUserLinkMic());
    L10:
        boolean r7 = com.yy.appbase.extension.a.a(r6);
        if (r18 == null) goto L13;
        Boolean r8 = Boolean.valueOf(r18.isDeepLinkFlag());
    L14:
        boolean r9 = com.yy.appbase.extension.a.a(r8);
        if (r18 == null) goto L17;
        long r10 = r18.getRecomTagId();
    L19:
        if (r10 <= 0) goto L60;
        if (r5 == true) goto L60;
        if (r7 == true) goto L60;
        if (r9 == true) goto L60;
        if (r18 == null) goto L26;
        com.yy.hiyo.channel.base.bean.k1 r11 = ChannelLabelBox.a.i(r18.getRecomTagId());
    L27:
        boolean r12 = true;
        if (r11 != null) goto L30;
        B();
    L46:
        StringBuilder r13 = new StringBuilder();
        r13.append("loadRoomTag : channel = ");
        if (r18 == null) goto L49;
        String r14 = r18.getId();
    L50:
        r13.append(r14);
        r13.append(", tagid =");
        if (r18 == null) goto L53;
        r3 = Long.valueOf(r18.getRecomTagId());
    L53:
        r13.append(r3);
        r13.append(" tagMeta is null : ");
        if (r11 == null) goto L57;
        r12 = false;
    L57:
        r13.append(r12);
        com.yy.base.logger.m.l("RadioLiveChannelVH", r13.toString(), new Object[0]);
        return;
    L49:
        r14 = null;
        goto L50
    L30:
        if (r11.g() != 1) goto L34;
        B();
        this.f.s.setData(r11);
        this.f.s.setVisibility(0);
        if (CommonExtensionsKt.k(r11.a()) == false) goto L46;
        com.yy.base.imageloader.g.Q(this.f.h, CommonExtensionsKt.C(r11.a(), 100, 0, false, 6, null));
        this.f.h.setVisibility(0);
        goto L46
    L34:
        this.g = true;
        String r15 = r11.b();
        this.f.g.setVisibility(0);
        com.yy.base.imageloader.g.R(this.f.g, r15, R.drawable.ic_default_live_cover);
        if (TextUtils.isEmpty(r11.d()) == true) goto L37;
        com.yy.base.imageloader.g.R(this.f.o, r11.d(), R.drawable.ic_default_live_cover);
        this.f.o.setVisibility(0);
    L38:
        this.f.i.setVisibility(8);
        YYTextView r16 = this.f.n;
        Map<String, String> r17 = r11.e();
        if (r17 == null) goto L43;
        String r19 = r17.get(SystemUtils.f());
        if (r19 == null) goto L43;
    L44:
        r16.setText(r19);
    L43:
        r19 = "";
        goto L44
    L37:
        this.f.o.setVisibility(8);
        goto L38
    L26:
        r11 = null;
    L60:
        if (com.yy.base.utils.g.e() == false) goto L65;
        StringBuilder r20 = new StringBuilder();
        r20.append("error!! loadRoomTag channel = ");
        if (r18 == null) goto L64;
        r2 = r18.getId();
    L64:
        r20.append(r2);
        r20.append(", recomTagId is <=0 pkShow,linkMicShow,isDeepLinkShow = ");
        r20.append(r5);
        r20.append(',');
        r20.append(r7);
        r20.append(',');
        r20.append(r9);
        com.yy.base.logger.m.l("RadioLiveChannelVH", r20.toString(), new Object[0]);
    L65:
        B();
        return;
    L17:
        r10 = 0;
        goto L19
    L13:
        r8 = null;
        goto L14
    L9:
        r6 = null;
        goto L10
    L5:
        r4 = null;
        goto L6
    }

    private final void F() {
        this.f.d.setVisibility(8);
        this.f.i.setVisibility(8);
        this.f.f.setVisibility(8);
        this.f.w.setVisibility(8);
        this.f.l.setVisibility(8);
        this.f.c.setVisibility(8);
        this.f.h.setVisibility(8);
        this.f.s.setVisibility(8);
    }

    private final boolean H(com.yy.hiyo.channel.module.recommend.base.bean.y0 r5) {
        if (CommonExtensionsKt.k(r5.b()) == false) goto L9;
        String r0 = r5.b();
        com.yy.framework.core.ui.svga.i.l(this.f.c, r0, new b(this, r0));
        this.f.c.setVisibility(0);
        if (r5.getCarouselType() != ChannelCarouselType.CCT_OFFICIAL.getValue()) goto L10;
        this.f.h.setVisibility(0);
        return true;
    L10:
        return true;
    L9:
        return false;
    }

    private final boolean I(com.yy.hiyo.channel.module.recommend.base.bean.y0 r3) {
        if (r3.isDeepLinkFlag() == false) goto L6;
        this.f.f.setVisibility(0);
    L6:
        return r3.isDeepLinkFlag();
    }

    private final boolean J(com.yy.hiyo.channel.module.recommend.base.bean.y0 r3) {
        if (r3.isUserLinkMic() == false) goto L6;
        this.f.w.setVisibility(0);
    L6:
        return r3.isUserLinkMic();
    }

    private final boolean K(com.yy.hiyo.channel.module.recommend.base.bean.y0 r3) {
        if (r3.isVideoPkConnected() == false) goto L6;
        this.f.l.setVisibility(0);
    L6:
        return r3.isVideoPkConnected();
    }

    private final boolean L(com.yy.hiyo.channel.module.recommend.base.bean.y0 r2) {
        if (r2.isSameState() == false) goto L6;
        this.f.d.setVisibility(0);
        return true;
    L6:
        return false;
    }

    public static /* synthetic */ void x(RadioLiveChannelVH r0, View r1) {
        y(r0, r1);
    }

    private static final void y(RadioLiveChannelVH r3, View r4) {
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

    public void G(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.y0 r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        this.f.p.setVisibility(4);
        this.f.q.setVisibility(8);
        this.k = r10.f();
        List<UserInfo> r0 = r10.e();
        boolean r3 = true;
        boolean r4 = false;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        com.yy.hiyo.channel.base.bean.l r7 = null;
        if (r1 == true) goto L11;
    L41:
        List<UserInfo> r2 = r10.e();
        if (r2 != null) goto L44;
    L46:
        r3 = false;
    L47:
        if (r3 == false) goto L70;
        if (r10.a() != CarouselCoverStyle.PURE_ANCHOR_PROFILE.getValue()) goto L70;
        if (r10.g() == false) goto L70;
        this.f.p.setVisibility(4);
        this.f.q.setVisibility(0);
        List<UserInfo> r5 = r10.e();
        if (r5 == null) goto L57;
        UserInfo r6 = (UserInfo) kotlin.collections.r.h0(r5);
        if (r6 == null) goto L57;
        String r8 = r6.avatar;
    L58:
        this.k = r8;
        YYTextView r9 = this.f.q;
        List<UserInfo> r11 = r10.e();
        if (r11 == null) goto L63;
        UserInfo r12 = (UserInfo) kotlin.collections.r.h0(r11);
        if (r12 == null) goto L63;
        String r13 = r12.nick;
    L64:
        r9.setText(r13);
        YYTextView r14 = this.f.q;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.ownerNick");
        ViewGroup.LayoutParams r15 = r14.getLayoutParams();
        if (r15 == null) goto L68;
        ConstraintLayout.LayoutParams r16 = (ConstraintLayout.LayoutParams) r15;
        int r17 = com.yy.appbase.f.a;
    L38:
        r16.setMarginStart(r17);
        r14.setLayoutParams(r16);
        A();
    L73:
        this.f.u.setText(String.valueOf(r10.getPlayerNum()));
        com.yy.appbase.unifyconfig.config.a r18 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_COMMON);
        if ((r18 instanceof com.yy.hiyo.channel.base.bean.l) == false) goto L76;
        r7 = (com.yy.hiyo.channel.base.bean.l) r18;
    L76:
        if (r7 == null) goto L80;
        ChannelCommonConfig r19 = r7.c();
        if (r19 == null) goto L80;
        r4 = r19.getEnableLiveCoverGif();
    L80:
        com.yy.base.imageloader.g.s0(this.f.j, this.k + com.yy.base.utils.x1.u()).g(r4).p(R.drawable.ic_default_live_cover).h(R.drawable.ic_default_live_cover).m();
        if (TextUtils.isEmpty(r10.getContentTagName()) == false) goto L83;
    L85:
        YYTextView r20 = this.f.r;
        String r21 = "";
    L86:
        r20.setText(r21);
        C(r10);
        return;
    L83:
        if (r10.getVideo() == false) goto L85;
        r20 = this.f.r;
        r21 = "# " + r10.getContentTagName();
        goto L86
    L68:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L63:
        r13 = null;
    L57:
        r8 = null;
    L70:
        if (kotlin.text.h.C(r10.getSong()) == false) goto L72;
        this.f.v.setVisibility(8);
        this.f.k.setVisibility(8);
        this.f.t.setText(r10.getName());
        this.f.t.setVisibility(0);
        goto L73
    L72:
        this.f.v.setText(r10.getSong());
        this.f.v.setVisibility(0);
        this.f.k.setVisibility(0);
        this.f.t.setVisibility(8);
        goto L73
    L44:
        if ((!r2.isEmpty()) != true) goto L46;
    L11:
        if (r10.a() != CarouselCoverStyle.SMALL_ANCHOR_PROFILE.getValue()) goto L41;
        List<UserInfo> r22 = r10.e();
        if (r22 == null) goto L17;
        UserInfo r23 = (UserInfo) kotlin.collections.r.h0(r22);
        if (r23 == null) goto L17;
        String r24 = r23.avatar;
    L19:
        if (CommonExtensionsKt.k(r24) == true) goto L21;
    L29:
        this.f.q.setVisibility(0);
        YYTextView r25 = this.f.q;
        List<UserInfo> r26 = r10.e();
        if (r26 == null) goto L34;
        UserInfo r27 = (UserInfo) kotlin.collections.r.h0(r26);
        if (r27 == null) goto L34;
        String r28 = r27.nick;
    L35:
        r25.setText(r28);
        r14 = this.f.q;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.ownerNick");
        ViewGroup.LayoutParams r29 = r14.getLayoutParams();
        if (r29 == null) goto L40;
        r16 = (ConstraintLayout.LayoutParams) r29;
        r17 = com.yy.appbase.f.d + com.yy.appbase.f.E;
        goto L38
    L40:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L34:
        r28 = null;
        goto L35
    L21:
        if (Intrinsics.c(r24, this.k) == true) goto L29;
        this.f.p.setVisibility(0);
        StringBuilder r30 = new StringBuilder();
        List<UserInfo> r31 = r10.e();
        if (r31 == null) goto L27;
        UserInfo r32 = (UserInfo) kotlin.collections.r.h0(r31);
        if (r32 == null) goto L27;
        String r33 = r32.avatar;
    L28:
        r30.append(r33);
        r30.append(com.yy.base.utils.x1.s(22));
        com.yy.base.imageloader.g.Q(this.f.p, r30.toString());
    L27:
        r33 = null;
    L17:
        r24 = null;
        goto L19
    L5:
        if ((!r0.isEmpty()) != true) goto L7;
        r1 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d, com.yy.hiyo.channel.module.recommend.v2.viewholder.c1
    public void a() {
        if (com.yy.base.utils.g.e() == false) goto L5;
        com.yy.base.logger.m.l("RadioLiveChannelVH", "onChange:%s", new Object[]{this});
    L5:
        com.yy.hiyo.channel.module.recommend.base.bean.y0 r0 = getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        C(r0);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        if (this.h != null) goto L5;
        q1<Map<Long, com.yy.hiyo.channel.base.bean.k1>> r0 = new q1();
        this.h = r0;
        r0.a(this);
    L5:
        this.f.c.A();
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
        G((com.yy.hiyo.channel.module.recommend.base.bean.y0) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
        ChannelLabelBox r0 = ChannelLabelBox.a;
        com.yy.hiyo.channel.module.recommend.base.bean.y0 r1 = getData();
        if (r1 == null) goto L5;
        int r2 = r1.getLabel();
    L6:
        String r3 = r0.g(r2);
        com.yy.base.imageloader.g.R(this.f.m, r3, -1);
        return;
    L5:
        r2 = -1;
        goto L6
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.databinding.c0 z() {
        return this.f;
    }
}
