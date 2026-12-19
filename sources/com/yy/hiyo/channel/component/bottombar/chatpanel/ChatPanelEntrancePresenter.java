package com.yy.hiyo.channel.component.bottombar.chatpanel;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.abtest.newab.d;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.im.q;
import com.yy.hiyo.im.session.base.RedPoint;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChatPanelEntrancePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements t {

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    @NotNull
    private final RedPoint i;

    @Nullable
    private Map<Long, Long> j;

    public static final class a implements com.yy.appbase.service.callback.t {
        final /* synthetic */ Function1<String, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super String, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            Function1<String, Unit> r0 = this.a;
            UserInfoKS r3 = (UserInfoKS) r.j0(r2);
            if (r3 == null) goto L5;
            String r4 = r3.avatar;
        L6:
            if (r4 != null) goto L8;
            r4 = "";
        L8:
            r0.invoke(r4);
            return;
        L5:
            r4 = null;
            goto L6
        }
    }

    public static final class b extends com.google.gson.reflect.a<Map<Long, Long>> {
        b() {
        }
    }

    public ChatPanelEntrancePresenter() {
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.i = ((com.yy.hiyo.im.session.base.b) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.b.class)).M().getPanelRedPoint();
    }

    public static /* synthetic */ void jf(ChatPanelEntrancePresenter r0, Function1 r1) {
        qf(r0, r1);
    }

    public static final /* synthetic */ void kf(ChatPanelEntrancePresenter r0, long r1, Function1 r3) {
        r0.nf(r1, r3);
    }

    public static final /* synthetic */ Map lf(ChatPanelEntrancePresenter r0) {
        return r0.j;
    }

    private final void mf() {
        m.l("ChatPanelEntrancePresenter_TAG", "cleanRedPoint", new Object[0]);
        boolean r1 = getChannel().x().z0();
        BottomPresenter r0 = (BottomPresenter) getPresenter(BottomPresenter.class);
        if (r1 == false) goto L5;
        r0.Xh(-1);
        return;
    L5:
        r0.Rh(ToolsID.IM_PANEL.getId(), -1);
    }

    private final void nf(long r4, Function1<? super String, Unit> r6) {
        String r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r4).avatar;
        if (CommonExtensionsKt.k(r1) == false) goto L5;
        Intrinsics.checkNotNullExpressionValue(r1, "avatar");
        r6.invoke(r1);
        return;
    L5:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r4, new a(r6));
    }

    private final void pf(final Function1<? super Map<Long, Long>, Unit> r2) {
        u.q(new com.yy.hiyo.channel.component.bottombar.chatpanel.a(this, r2));
    }

    private static final void qf(ChatPanelEntrancePresenter r5, Function1 r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$callback");
        if (r5.j != null) goto L8;
        Map<Long, Long> r0 = (Map) com.yy.base.utils.json.a.l(com.yy.base.utils.filestorage.b.l().t(true, "key_shield_im_float_msg_uid" + com.yy.appbase.account.b.n()), new b().getType());
        if (r0 != null) goto L7;
        r0 = new LinkedHashMap();
    L7:
        r5.j = r0;
    L8:
        Map<Long, Long> r7 = r5.j;
        Intrinsics.e(r7);
        r6.invoke(r7);
    }

    private final void rf(ImMessageDBBean r2, Function1<? super Boolean, Unit> r3) {
        pf(new ChatPanelEntrancePresenter$isShield$1(r3, r2));
    }

    private final void sf(ImMessageDBBean r6) {
        if (g.t == true) goto L6;
        return;
    L6:
        if (r6.isSendByMe() == false) goto L8;
        return;
    L8:
        if (com.yy.appbase.account.b.n() > 0) goto L10;
        return;
    L10:
        if (r6.getUid() <= 100) goto L16;
        rf(r6, new ChatPanelEntrancePresenter$onReceiveImMessage$1(this, r6));
        return;
    }

    private final void tf() {
        z.i().p(q.a, this);
    }

    private final void uf() {
        z.i().t(q.a, this);
    }

    private final void vf(RedPoint r3) {
        int r4 = r3.getCount();
        boolean r1 = getChannel().x().z0();
        BottomPresenter r0 = (BottomPresenter) getPresenter(BottomPresenter.class);
        if (r1 == false) goto L5;
        r0.Xh(r4);
    L6:
        m.l("ChatPanelEntrancePresenter_TAG", "onRedPoint change cur: " + r4, new Object[0]);
        return;
    L5:
        r0.Rh(ToolsID.IM_PANEL.getId(), r4);
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (ChannelDefine.l(B()) == true) goto L6;
        return;
    L6:
        if (d.l.x().matchB() == false) goto L14;
        this.h.a();
        uf();
        if (com.yy.appbase.push.a.c.a() == false) goto L12;
        this.h.d(this.i);
        if (getChannel().x().z0() == true) goto L15;
        tf();
        return;
    L15:
        return;
    L12:
        mf();
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        if (r3.a != q.a) goto L15;
        Object r4 = r3.b;
        if ((r4 instanceof ImMessageDBBean) == false) goto L8;
        sf((ImMessageDBBean) r4);
        return;
    L8:
        if ((r4 instanceof List) == false) goto L18;
        List r5 = (List) r4;
        if (r5.isEmpty() == true) goto L19;
        Iterator r6 = r5.iterator();
    L13:
        if (r6.hasNext() == false) goto L20;
        sf((ImMessageDBBean) r6.next());
        goto L13
    L20:
        return;
    L19:
        return;
    L18:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h.a();
        z.i().t(q.a, this);
    }

    @KvoMethodAnnotation(name = "kvo_show_red_point", sourceClass = RedPoint.class)
    public final void onRedPoint(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (r2.i() == false) goto L5;
        return;
    L5:
        e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<RedPoint>()");
        vf((RedPoint) r3);
    }

    @KvoMethodAnnotation(name = "kvo_red_point_count", sourceClass = RedPoint.class)
    public final void onRedPointCount(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<RedPoint>()");
        vf((RedPoint) r3);
    }

    @KvoMethodAnnotation(name = "kvo_red_point_type", sourceClass = RedPoint.class)
    public final void onRedPointType(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (r2.i() == false) goto L5;
        return;
    L5:
        e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<RedPoint>()");
        vf((RedPoint) r3);
    }
}
