package com.yy.hiyo.channel.component.channelactivity.entrance;

import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.i1;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.bottombar.toolsItem.items.ChannelActivityEvent;
import com.yy.hiyo.channel.component.guide.RoomBubblePresenter;
import com.yy.hiyo.channel.databinding.h4;
import com.yy.hiyo.mvp.base.callback.n;
import com.yy.hiyo.proto.p0;
import com.yy.weight.YYPlaceHolderView;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.ActMsg;
import net.ihago.channel.srv.callact.BatchGetRoomLatestActsReq;
import net.ihago.channel.srv.callact.FeedbackSource;
import net.ihago.channel.srv.callact.GetFeedbackInfoReq;
import net.ihago.channel.srv.callact.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class RoomActivityEntrancePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a p = null;
    private static final long q = 0;

    @Nullable
    private View h;

    @Nullable
    private View i;

    @Nullable
    private com.yy.weight.bubble.g j;
    private boolean k;

    @NotNull
    private final i1 l;
    private final boolean m;

    @NotNull
    private final b n;

    @Nullable
    private Runnable o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.proto.callback.f<ActMsg> {
        final /* synthetic */ RoomActivityEntrancePresenter a;

        b(RoomActivityEntrancePresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(RoomActivityEntrancePresenter r0, ActMsg r1) {
            c(r0, r1);
        }

        private static final void c(RoomActivityEntrancePresenter r1, ActMsg r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$notify");
            String r3 = r2.feedback_msg.act_id;
            Intrinsics.checkNotNullExpressionValue(r3, "notify.feedback_msg.act_id");
            RoomActivityEntrancePresenter.xf(r1, r3);
            RoomActivityEntrancePresenter.uf(r1, null);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void b(@NotNull final ActMsg r7) {
            Intrinsics.checkNotNullParameter(r7, "notify");
            if (Intrinsics.c(this.a.e(), r7.header.roomid) == true) goto L5;
            return;
        L5:
            m.l("RoomActivityEntrance_TAG", "onNotify " + r7.uri, new Object[0]);
            int r0 = r7.uri.intValue();
            if (r0 != Uri.UriActCreate.getValue()) goto L14;
            long r2 = com.yy.appbase.account.b.n();
            Long r1 = r7.act_create_msg.act_info.uid;
            if (r1 != null) goto L11;
        L12:
            RoomActivityEntrancePresenter r3 = this.a;
            ActInfo r8 = r7.act_create_msg.act_info;
            Intrinsics.checkNotNullExpressionValue(r8, "notify.act_create_msg.act_info");
            RoomActivityEntrancePresenter.wf(r3, 0, r8, false);
            return;
        L11:
            if (r2 != r1.longValue()) goto L12;
            return;
        L14:
            if (r0 != Uri.UriActPrepare.getValue()) goto L18;
            ActInfo r9 = r7.act_prepare_msg.act_info;
            RoomActivityEntrancePresenter r4 = this.a;
            Intrinsics.checkNotNullExpressionValue(r9, "actInfo");
            RoomActivityEntrancePresenter.wf(r4, 1, r9, true);
        L16:
            RoomActivityEntrancePresenter.sf(this.a).putBoolean(r9.act_id, true);
            return;
        L18:
            if (r0 != Uri.UriActStart.getValue()) goto L21;
            r9 = r7.act_start_msg.act_info;
            RoomActivityEntrancePresenter r5 = this.a;
            Intrinsics.checkNotNullExpressionValue(r9, "actInfo");
            RoomActivityEntrancePresenter.wf(r5, 2, r9, true);
            goto L16
        L21:
            if (r0 != Uri.UriActEnd.getValue()) goto L27;
            ActInfo r10 = r7.act_end_msg.act_info;
            RoomActivityEntrancePresenter r6 = this.a;
            Intrinsics.checkNotNullExpressionValue(r10, "actInfo");
            RoomActivityEntrancePresenter.wf(r6, 3, r10, true);
            if (RoomActivityEntrancePresenter.qf(this.a) == null) goto L35;
            u.Y(RoomActivityEntrancePresenter.qf(this.a));
        L25:
            u.X(RoomActivityEntrancePresenter.qf(this.a), 10000);
            return;
        L35:
            return;
        L27:
            if (r0 == Uri.UriFeedback.getValue()) goto L29;
            return;
        L29:
            if (this.a.getChannel().t3().S1() == false) goto L31;
            return;
        L31:
            final RoomActivityEntrancePresenter r11 = this.a;
            RoomActivityEntrancePresenter.uf(r11, n.f(r11, new j(r11, r7)));
            goto L25
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.channel.srv.callact";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            b((ActMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        p = new a(null);
        q = s1.a.a(2);
    }

    public RoomActivityEntrancePresenter() {
        this.l = i1.b.a(com.yy.appbase.account.b.n() + "_roomAct");
        ABConfig<com.yy.appbase.abtest.i> r0 = com.yy.appbase.abtest.newab.d.s0;
        if (r0.matchB() == false) goto L5;
    L8:
        boolean r1 = true;
    L9:
        this.m = r1;
        this.n = new b(this);
        return;
    L5:
        if (r0.matchC() == true) goto L8;
        r1 = false;
        goto L9
    }

    private static final void Af(RoomActivityEntrancePresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.i == null) goto L6;
        RoomBubblePresenter r0 = (RoomBubblePresenter) r3.getPresenter(RoomBubblePresenter.class);
        View r4 = r3.i;
        Intrinsics.e(r4);
        String r1 = x0.k(R.string.tips_room_activity_guide);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_room_activity_guide)");
        r0.lf(r4, r1, RoomActivityEntrancePresenter$checkShowGuide$2$1.INSTANCE);
        return;
    }

    private final void Bf() {
        BatchGetRoomLatestActsReq r0 = new BatchGetRoomLatestActsReq.Builder().cids(r.e(e())).recent_start(Long.valueOf(s1.d.c(5))).ret_user_booked(Boolean.TRUE).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((com.yy.hiyo.proto.l) r2)).b(r0).a().a(new RoomActivityEntrancePresenter$checkShowNotify$1(this)).a(RoomActivityEntrancePresenter$checkShowNotify$2.INSTANCE);
    }

    private final void Cf() {
        ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).Q().c(e(), new RoomActivityEntrancePresenter$checkVisibility$1(this));
    }

    private final void Df() {
        long r4 = com.yy.appbase.account.a.a().getLong("key_last_clear_roomNotify_time", 0);
        if (r4 != 0) goto L6;
    L4:
        com.yy.appbase.account.a.a().putLong("key_last_clear_roomNotify_time", System.currentTimeMillis());
        return;
    L6:
        if ((System.currentTimeMillis() - r4) <= q) goto L9;
        this.l.clear();
        goto L4
    }

    private final void Ef(YYPlaceHolderView r8) {
        if (ChannelDefine.l(B()) == true) goto L5;
        return;
    L5:
        View r0 = ((BottomPresenter) getPresenter(BottomPresenter.class)).fg();
        this.h = r0;
        View r2 = null;
        ViewGroup r3 = null;
        if (this.m == false) goto L11;
        LayoutInflater r1 = LayoutInflater.from(r8.getContext());
        ViewParent r4 = r8.getParent();
        if ((r4 instanceof ViewGroup) == false) goto L10;
        r3 = (ViewGroup) r4;
    L10:
        YYFrameLayout r5 = h4.c(r1, r3, false).b();
        this.i = r5;
        Intrinsics.e(r5);
        r8.c(r5);
        View r9 = this.i;
        Intrinsics.e(r9);
        r9.setOnClickListener(new i(this));
        com.yy.hiyo.cactivity.base.report.a.f(com.yy.hiyo.cactivity.base.report.a.a, "entrance_show", e(), null, 4, null);
    L14:
        Cf();
        return;
    L11:
        if (r0 == null) goto L13;
        r2 = r0.findViewById(R.id.add_container);
    L13:
        this.i = r2;
        goto L14
    }

    private static final void Ff(RoomActivityEntrancePresenter r8, View r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).F3().c(new com.yy.hiyo.cactivity.base.param.d(r8.e()));
        com.yy.hiyo.cactivity.base.report.a.f(com.yy.hiyo.cactivity.base.report.a.a, "entrance_click", r8.e(), null, 4, null);
    }

    private final void Gf(final int r4, final ActInfo r5, final boolean r6) {
        if (this.k == false) goto L7;
        m.l("RoomActivityEntrance_TAG", "showingNotify return", new Object[0]);
        return;
    L7:
        if (bf().t() == true) goto L10;
        m.l("RoomActivityEntrance_TAG", "page isInvisible return", new Object[0]);
        return;
    L10:
        View r0 = this.i;
        if (r0 == null) goto L14;
        r0.post(new h(this, r4, r5, r6));
        return;
    }

    private static final void Hf(RoomActivityEntrancePresenter r1, int r2, ActInfo r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$actInfo");
        if (r1.m == false) goto L5;
        View r0 = r1.i;
        Intrinsics.e(r0);
        r1.Kf(r2, r3, r4, r0);
        return;
    L5:
        r1.Jf(r2, r3, r4, r1.i);
    }

    private final void If(String r3) {
        if (bf().t() == true) goto L6;
        m.l("RoomActivityEntrance_TAG", "showFeedbackDialog page isInvisible return", new Object[0]);
        return;
    L6:
        GetFeedbackInfoReq r4 = new GetFeedbackInfoReq.Builder().act_id(r3).source(Integer.valueOf(FeedbackSource.FS_ROOM.getValue())).build();
        p0.a r0 = p0.a;
        Object r1 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r4, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((com.yy.hiyo.proto.l) r1)).l(r4).a().a(new RoomActivityEntrancePresenter$showFeedbackDialog$1(this)).a(RoomActivityEntrancePresenter$showFeedbackDialog$2.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Jf(final int r5, final ActInfo r6, boolean r7, View r8) {
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        final ActNotifyView r0 = new ActNotifyView(r1, null, 2, null == true ? 1 : 0);
        int r2 = a1.f().m() - (CommonExtensionsKt.d(10).intValue() * 2);
        if (r5 != 2) goto L5;
    L7:
        r2 = a1.f().m() - CommonExtensionsKt.d(100).intValue();
    L8:
        r0.getBinding().b().getLayoutParams().width = r2;
        r0.lc(r5, r6, r7);
        r0.setFillColor(-1);
        r0.setCornerRadius(CommonExtensionsKt.d(Float.valueOf(5.0f)).floatValue());
        r0.setArrowWidth(CommonExtensionsKt.d(Float.valueOf(10.0f)).floatValue());
        r0.setArrowHeight(CommonExtensionsKt.d(Float.valueOf(6.0f)).floatValue());
        RoomBubblePresenter r9 = (RoomBubblePresenter) getPresenter(RoomBubblePresenter.class);
        Intrinsics.e(r8);
        r9.mf(r8, r0, new RoomActivityEntrancePresenter$showNotifyV1$1(r5, this, r0, r6));
        return;
    L5:
        if (r5 == 3) goto L7;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Kf(int r5, final ActInfo r6, boolean r7, View r8) {
        if (r5 != 3) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        AttributeSet r3 = null;
        final ActNotifyViewV2 r0 = new ActNotifyViewV2(r1, r3, 2, 0 == true ? 1 : 0);
        r0.jc(r5, r6, r7);
        r0.setFillColor(-1);
        r0.setCornerRadius(CommonExtensionsKt.d(Float.valueOf(5.0f)).floatValue());
        r0.setArrowWidth(CommonExtensionsKt.d(Float.valueOf(10.0f)).floatValue());
        r0.setArrowHeight(CommonExtensionsKt.d(Float.valueOf(6.0f)).floatValue());
        if (ChannelDefine.e(B()) == true) goto L8;
    L10:
        if (r8 != null) goto L12;
        return;
    L12:
        if (r8.isShown() == false) goto L16;
        ((RoomBubblePresenter) getPresenter(RoomBubblePresenter.class)).mf(r8, r0, new RoomActivityEntrancePresenter$showNotifyV2$1(r0, this, r6));
        return;
    L16:
        return;
    L8:
        if (r8.isShown() == true) goto L10;
        r8 = bf().m(R.id.topExpandIv);
        goto L10
    }

    public static /* synthetic */ void jf(RoomActivityEntrancePresenter r0, View r1) {
        Ff(r0, r1);
    }

    public static /* synthetic */ void kf(RoomActivityEntrancePresenter r0, int r1, ActInfo r2, boolean r3) {
        Hf(r0, r1, r2, r3);
    }

    public static /* synthetic */ void lf(RoomActivityEntrancePresenter r0, Ref$ObjectRef r1) {
        zf(r0, r1);
    }

    public static /* synthetic */ void mf(RoomActivityEntrancePresenter r0) {
        Af(r0);
    }

    public static final /* synthetic */ boolean nf(RoomActivityEntrancePresenter r0) {
        return r0.yf();
    }

    public static final /* synthetic */ void pf(RoomActivityEntrancePresenter r0) {
        r0.Bf();
    }

    public static final /* synthetic */ Runnable qf(RoomActivityEntrancePresenter r0) {
        return r0.o;
    }

    public static final /* synthetic */ b rf(RoomActivityEntrancePresenter r0) {
        return r0.n;
    }

    public static final /* synthetic */ i1 sf(RoomActivityEntrancePresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ void tf(RoomActivityEntrancePresenter r0, YYPlaceHolderView r1) {
        r0.Ef(r1);
    }

    public static final /* synthetic */ void uf(RoomActivityEntrancePresenter r0, Runnable r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void vf(RoomActivityEntrancePresenter r0, boolean r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void wf(RoomActivityEntrancePresenter r0, int r1, ActInfo r2, boolean r3) {
        r0.Gf(r1, r2, r3);
    }

    public static final /* synthetic */ void xf(RoomActivityEntrancePresenter r0, String r1) {
        r0.If(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, android.view.View] */
    private final boolean yf() {
        if (this.m == false) goto L16;
        if (d1.g("key_room_activity_guide_showed_v2", false) == true) goto L28;
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = this.i;
        if (ChannelDefine.e(B()) == false) goto L11;
        View r2 = this.i;
        Intrinsics.e(r2);
        if (r2.isShown() == true) goto L11;
        r0.element = bf().m(R.id.topExpandIv);
    L11:
        View r3 = (View) r0.element;
        if (r3 == null) goto L14;
        r3.post(new f(this, r0));
    L14:
        return true;
    L28:
        return false;
    L16:
        if (d1.g("key_room_activity_guide_showed", false) == true) goto L28;
        View r1 = this.i;
        if (r1 == null) goto L20;
        Boolean r4 = Boolean.valueOf(r1.isShown());
    L22:
        if (com.yy.appbase.extension.a.a(r4) == false) goto L28;
        View r5 = this.i;
        if (r5 == null) goto L26;
        r5.post(new g(this));
    L26:
        com.yy.hiyo.cactivity.base.report.a.f(com.yy.hiyo.cactivity.base.report.a.a, "activity_remind", e(), null, 4, null);
        return true;
    L20:
        r4 = null;
        goto L22
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void zf(RoomActivityEntrancePresenter r2, Ref$ObjectRef r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$targetView");
        RoomBubblePresenter r4 = (RoomBubblePresenter) r2.getPresenter(RoomBubblePresenter.class);
        View r5 = (View) r3.element;
        String r0 = x0.k(R.string.tips_room_activity_guide_v2);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.tips_room_activity_guide_v2)");
        r4.lf(r5, r0, RoomActivityEntrancePresenter$checkShowGuide$1$1.INSTANCE);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.proto.r.o().S(this.n);
        com.yy.weight.bubble.g r0 = this.j;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        Runnable r1 = this.o;
        if (r1 == null) goto L8;
        u.Z(r1);
        this.o = null;
    L8:
        Df();
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull final View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        ChannelActivityEvent.e.c(getChannel(), new RoomActivityEntrancePresenter$setContainer$1(this, r4));
    }
}
