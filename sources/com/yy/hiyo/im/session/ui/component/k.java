package com.yy.hiyo.im.session.ui.component;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.LiveData;
import biz.PluginType;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.e6;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.im.session.recommend.ChannelGroupRecommendViewModel;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.EventTracking;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class k extends YYFrameLayout implements com.yy.hiyo.im.session.interfaces.c {

    @NotNull
    private final ChannelGroupRecommendViewModel a;

    @NotNull
    private com.yy.framework.core.ui.dialog.frame.h b;

    @NotNull
    private final androidx.lifecycle.u<com.yy.hiyo.im.session.recommend.h> c;

    @Nullable
    private LiveData<com.yy.hiyo.im.session.recommend.h> d;

    @NotNull
    private final com.yy.hiyo.im.session.databinding.l f;

    public static final class a implements com.yy.appbase.service.callback.d {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            if (k.qc(this.a).b != null) goto L5;
            return;
        L5:
            HagoOfficialLabel r0 = k.qc(this.a).b;
            if (r2 == false) goto L8;
            int r3 = 0;
        L9:
            r0.setVisibility(r3);
            return;
        L8:
            r3 = 8;
            goto L9
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            if (k.qc(this.a).b != null) goto L5;
            return;
        L5:
            HagoOfficialLabel r0 = k.qc(this.a).b;
            if (r0 == null) goto L10;
            r0.setVisibility(8);
            return;
        }
    }

    public k(@NotNull Context r4, @NotNull ChannelGroupRecommendViewModel r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "recommendVM");
        super(r4);
        this.a = r5;
        this.b = new com.yy.framework.core.ui.dialog.frame.h(r4);
        this.c = new g(this);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.im.session.databinding.l r8 = com.yy.hiyo.im.session.databinding.l.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, ImC…omponentBinding::inflate)");
        this.f = r8;
        setOnClickListener(new h(this));
        setOnLongClickListener(new i(this));
        com.yy.weight.extensions.k.E(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.im.session.databinding.l.b(r9, this);
        goto L7
    }

    private static final void Ac(k r1, com.yy.hiyo.im.session.recommend.h r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.uc(r2);
    }

    private final void Bc() {
        ArrayList r0 = new ArrayList(1);
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.button_delete), new j(this)));
        this.b.v(r0, true, true);
    }

    private static final void Cc(k r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        LiveData<com.yy.hiyo.im.session.recommend.h> r0 = r2.d;
        if (r0 == null) goto L5;
        com.yy.hiyo.im.session.recommend.h r1 = r0.f();
    L7:
        if ((r1 instanceof com.yy.hiyo.im.session.recommend.h.a) == false) goto L9;
        String r3 = "35";
    L10:
        com.yy.hiyo.im.session.recommend.g.a.d(r3);
        r2.a.m780if();
        return;
    L9:
        r3 = "34";
        goto L10
    L5:
        r1 = null;
        goto L7
    }

    public static /* synthetic */ void gc(k r0, View r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ void hc(k r0) {
        Cc(r0);
    }

    public static /* synthetic */ void jc(k r0, com.yy.hiyo.im.session.recommend.h r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ boolean lc(k r0, View r1) {
        return pc(r0, r1);
    }

    private static final void mc(k r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.hf();
    }

    private static final boolean pc(k r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        LiveData<com.yy.hiyo.im.session.recommend.h> r4 = r2.d;
        if (r4 == null) goto L12;
        com.yy.hiyo.im.session.recommend.h r5 = r4.f();
        if (r5 == null) goto L12;
        if ((r5 instanceof com.yy.hiyo.im.session.recommend.h.a) == false) goto L10;
        String r6 = "35";
    L11:
        com.yy.hiyo.im.session.recommend.g.a.e(r6);
        r2.Bc();
        goto L12
    L10:
        r6 = "34";
    L12:
        return true;
    }

    public static final /* synthetic */ com.yy.hiyo.im.session.databinding.l qc(k r0) {
        return r0.f;
    }

    private final void setRecommendLiveData(LiveData<com.yy.hiyo.im.session.recommend.h> r3) {
        LiveData<com.yy.hiyo.im.session.recommend.h> r0 = this.d;
        if (r0 == null) goto L5;
        r0.o(this.c);
    L5:
        if (r3 == null) goto L7;
        r3.k(this.c);
    L7:
        this.d = r3;
    }

    @SuppressLint({"SetTextI18n"})
    private final void uc(com.yy.hiyo.im.session.recommend.h r24) {
        if (r24 != null) goto L7;
        com.yy.weight.extensions.k.E(this);
        return;
    L7:
        if ((r24 instanceof com.yy.hiyo.im.session.recommend.h.a) == false) goto L9;
        com.yy.hiyo.im.session.recommend.g.a.b();
        YYConstraintLayout r1 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mDiscoverGroupLayout");
        com.yy.weight.extensions.k.Y(r1);
        YYConstraintLayout r2 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mChannelLayout");
        com.yy.weight.extensions.k.E(r2);
        com.yy.weight.extensions.k.Y(this);
        return;
    L9:
        com.yy.hiyo.im.session.recommend.h.b r3 = (com.yy.hiyo.im.session.recommend.h.b) r24;
        RoomTabItem r6 = r3.a();
        this.f.j.setText(r6.name);
        this.f.k.setText(r6.text);
        com.yy.base.imageloader.g.Q(this.f.i, r6.url);
        boolean r7 = r3 instanceof com.yy.hiyo.im.session.recommend.h.b.a;
        int r8 = 0;
        if (r7 == false) goto L14;
        this.f.l.setText('[' + x0.k(R.string.btn_invite_contact_person) + ']');
        this.f.k.setText(R.string.desc_chat_session_recommend_communicate_room);
        this.f.q.setImageResource(R.drawable.icon_im_recommend_coumunicate_room);
        YYImageView r4 = this.f.q;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.recommendRoomSmallIcon");
    L12:
        r4.setVisibility(r8);
        YYImageView r5 = this.f.p;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.recommendRoomBigIcon");
    L13:
        r5.setVisibility(8);
    L89:
        Boolean r9 = r6.video;
        Intrinsics.checkNotNullExpressionValue(r9, "roomTabItem.video");
        r9.booleanValue();
        this.f.n.setImageResource(R.drawable.im_page_in_room_state);
        if ((r24 instanceof com.yy.hiyo.im.session.recommend.h.b.d) == false) goto L92;
        com.yy.hiyo.im.session.utils.b.a.e();
    L92:
        YYConstraintLayout r10 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.mDiscoverGroupLayout");
        com.yy.weight.extensions.k.E(r10);
        YYConstraintLayout r11 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.mChannelLayout");
        com.yy.weight.extensions.k.Y(r11);
        if ((r3 instanceof com.yy.hiyo.im.session.recommend.h.b.d) == false) goto L96;
        String r12 = "1";
    L95:
        String r14 = r12;
        com.yy.hiyo.im.session.recommend.g r13 = com.yy.hiyo.im.session.recommend.g.a;
        String r15 = r6.gameid;
        Intrinsics.checkNotNullExpressionValue(r15, "roomTabItem.gameid");
        String r16 = r6.id;
        Intrinsics.checkNotNullExpressionValue(r16, "roomTabItem.id");
        String r17 = r3.b();
        if (r6.event_tracking_id != EventTracking.EVENT_TRACKING_COLD_BOOST) goto L110;
        boolean r18 = true;
    L111:
        r13.h(r15, r16, r17, r14, r18);
        r13.f();
        com.yy.weight.extensions.k.Y(this);
        Long r19 = r6.owner;
        Intrinsics.checkNotNullExpressionValue(r19, "roomTabItem.owner");
        Ec(r19.longValue());
        return;
    L110:
        r18 = false;
        goto L111
    L96:
        if (r7 == false) goto L99;
        r12 = "2";
        goto L95
    L99:
        if ((r3 instanceof com.yy.hiyo.im.session.recommend.h.b.c) == false) goto L102;
        r12 = "3";
        goto L95
    L102:
        if ((r3 instanceof com.yy.hiyo.im.session.recommend.h.b.e) == false) goto L105;
        r12 = "4";
        goto L95
    L105:
        if ((r3 instanceof com.yy.hiyo.im.session.recommend.h.b.C1963b) == false) goto L114;
        r12 = "5";
        goto L95
    L114:
        throw new NoWhenBranchMatchedException();
    L14:
        GameInfo r110 = null;
        String r111 = null;
        GameInfo r112 = null;
        r112 = null;
        r110 = null;
        if ((r3 instanceof com.yy.hiyo.im.session.recommend.h.b.c) == false) goto L34;
        this.f.l.setText('[' + x0.k(R.string.btn_invite_contact_person) + ']');
        this.f.k.setText(R.string.desc_chat_session_recommend_ganp_up_room);
        com.yy.appbase.unifyconfig.config.a r20 = UnifyConfig.INSTANCE.getConfigData(BssCode.IM_SOCIAL_ROOM_RECOMMEND_GANG_UP_ICON);
        if ((r20 instanceof e6) == false) goto L19;
        e6 r21 = (e6) r20;
    L20:
        if (r21 == null) goto L22;
        String r113 = r6.gameid;
        Intrinsics.checkNotNullExpressionValue(r113, "roomTabItem.gameid");
        r111 = r21.c(r113);
    L22:
        String r114 = r111;
        if (r114 != null) goto L25;
    L28:
        boolean r22 = true;
    L29:
        if (r22 == false) goto L31;
        YYImageView r23 = this.f.p;
        Intrinsics.checkNotNullExpressionValue(r23, "binding.recommendRoomBigIcon");
        r23.setVisibility(8);
    L32:
        r5 = this.f.q;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.recommendRoomSmallIcon");
        goto L13
    L31:
        com.yy.base.imageloader.g.Q(this.f.p, CommonExtensionsKt.C(r114, 50, 50, false, 4, null));
        YYImageView r25 = this.f.p;
        Intrinsics.checkNotNullExpressionValue(r25, "binding.recommendRoomBigIcon");
        r25.setVisibility(0);
        goto L32
    L25:
        if (kotlin.text.h.C(r114) == true) goto L28;
        r22 = false;
        goto L29
    L19:
        r21 = null;
        goto L20
    L34:
        if ((r3 instanceof com.yy.hiyo.im.session.recommend.h.b.d) == false) goto L82;
        Integer r115 = r6.plugin_type;
        int r116 = PluginType.PT_CHAT.getValue();
        if (r115 != null) goto L39;
    L42:
        int r26 = PluginType.PT_MAKEFRIENDS.getValue();
        if (r115 != null) goto L46;
    L48:
        int r27 = PluginType.PT_KTV.getValue();
        String r117 = "";
        if (r115 != null) goto L52;
    L64:
        int r28 = PluginType.PT_RADIO.getValue();
        if (r115 != null) goto L68;
    L70:
        c0 r29 = ServiceManagerProxy.d();
        if (r29 == null) goto L75;
        com.yy.hiyo.game.service.i r30 = (com.yy.hiyo.game.service.i) r29.U(com.yy.hiyo.game.service.i.class);
        if (r30 == null) goto L75;
        r110 = r30.getGameInfoByGid(r6.gameid);
    L75:
        this.f.l.setText(R.string.chat_session_recommend_plugin_game);
        YYTextView r31 = this.f.k;
        if (r110 != null) goto L77;
    L63:
        r31.setText(r117);
    L80:
        YYImageView r32 = this.f.q;
        int r33 = R.drawable.icon_im_chat_session_hot;
    L84:
        r32.setImageResource(r33);
        YYImageView r34 = this.f.q;
        Intrinsics.checkNotNullExpressionValue(r34, "binding.recommendRoomSmallIcon");
        r34.setVisibility(0);
        YYImageView r35 = this.f.p;
        Intrinsics.checkNotNullExpressionValue(r35, "binding.recommendRoomBigIcon");
        r35.setVisibility(8);
        goto L89
    L77:
        String r36 = r110.getGname();
        if (r36 == null) goto L63;
    L62:
        r117 = r36;
        goto L63
    L68:
        if (r115.intValue() != r28) goto L70;
        this.f.l.setText('[' + x0.k(R.string.chat_session_recommend_plugin_live) + ']');
        YYTextView r37 = this.f.k;
        int r38 = R.string.chat_session_recommend_plugin_lve_name;
    L41:
        r37.setText(r38);
        goto L80
    L52:
        if (r115.intValue() != r27) goto L64;
        c0 r39 = ServiceManagerProxy.d();
        if (r39 == null) goto L58;
        com.yy.hiyo.game.service.i r40 = (com.yy.hiyo.game.service.i) r39.U(com.yy.hiyo.game.service.i.class);
        if (r40 == null) goto L58;
        r112 = r40.getGameInfoByGid(r6.gameid);
    L58:
        this.f.l.setText(R.string.chat_session_recommend_plugin_sing);
        r31 = this.f.k;
        if (r112 == null) goto L63;
        r36 = r112.getGname();
        if (r36 == null) goto L63;
    L46:
        if (r115.intValue() != r26) goto L48;
        this.f.l.setText(R.string.chat_session_recommend_plugin_date);
        r37 = this.f.k;
        r38 = R.string.chat_session_recommend_plugin_date_name;
        goto L41
    L39:
        if (r115.intValue() != r116) goto L42;
        this.f.l.setText(R.string.chat_session_recommend_plugin_chat);
        r37 = this.f.k;
        r38 = R.string.chat_session_recommend_plugin_chat_name;
        goto L41
    L82:
        if ((r3 instanceof com.yy.hiyo.im.session.recommend.h.b.e) == false) goto L86;
        this.f.l.setText(R.string.chat_session_recommend_plugin_party3d_tag);
        this.f.k.setText(R.string.chat_session_recommend_plugin_party3d);
        r32 = this.f.q;
        r33 = R.drawable.icon_recommend_room_3d;
        goto L84
    L86:
        if ((r3 instanceof com.yy.hiyo.im.session.recommend.h.b.C1963b) == false) goto L89;
        this.f.l.setText('[' + x0.k(R.string.chat_session_recommend_plugin_paid_live_tag) + ']');
        this.f.k.setText(R.string.chat_session_recommend_plugin_paid_live);
        this.f.q.setImageResource(R.drawable.icon_im_chat_session_paid_live);
        r4 = this.f.q;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.recommendRoomSmallIcon");
        r8 = 0;
        goto L12
    }

    public final void Ec(long r3) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r3, new a(this));
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public /* bridge */ /* synthetic */ View getRoot() {
        return getRoot();
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    @NotNull
    public k getRoot() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void i1() {
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void i3() {
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public /* bridge */ /* synthetic */ void setPageCallback(LiveData r1) {
        com.yy.hiyo.im.session.interfaces.b.a(this, r1);
    }

    public final void wc() {
        setRecommendLiveData(null);
    }

    public final void xc() {
        setRecommendLiveData(ChannelGroupRecommendViewModel.lf(this.a, false, 1, null));
    }
}
