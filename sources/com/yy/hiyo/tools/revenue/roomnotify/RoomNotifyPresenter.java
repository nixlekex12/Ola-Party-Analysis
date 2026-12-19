package com.yy.hiyo.tools.revenue.roomnotify;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.g;
import com.yy.hiyo.channel.cbase.publicscreen.callback.i;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.cbase.publicscreen.callback.l;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GrabCusPacketMsg;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.IVirtualGamePresenter;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.tools.revenue.roomfloatmsg.RoomFloatPresenter;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.hiyo.wallet.base.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.comnotify.PopNotifyMsg;
import net.ihago.money.api.comnotify.ResourceType;
import net.ihago.money.api.roomnotify.Button;
import net.ihago.money.api.roomnotify.FloatingMsg;
import net.ihago.money.api.roomnotify.NotifyMsg;
import net.ihago.money.api.roomnotify.NotifyUri;
import net.ihago.money.api.roomnotify.Resource;
import net.ihago.money.api.roomnotify.RichTxt;
import net.ihago.money.api.roomnotify.RoomMsg;
import net.ihago.money.api.roomnotify.RoomMsgType;
import net.ihago.money.api.roomnotify.RoomMsgTypeNormal;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class RoomNotifyPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements l<com.yy.hiyo.channel.cbase.publicscreen.msg.a> {

    @NotNull
    public static final a i = null;

    @NotNull
    private b h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements f<NotifyMsg> {
        final /* synthetic */ RoomNotifyPresenter a;

        b(RoomNotifyPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull NotifyMsg r10) {
            Intrinsics.checkNotNullParameter(r10, "notify");
            boolean r0 = this.a.lf(r10.plugin_types);
            m.l("RoomNotifyPresenter", "onNotify  " + r10.uri + " isNotify " + r0, new Object[0]);
            if (r0 == true) goto L5;
            return;
        L5:
            if (this.a.isDestroyed() == true) goto L42;
            Integer r1 = r10.uri;
            int r2 = NotifyUri.kUriFloatingMsg.getValue();
            if (r1 != null) goto L11;
        L19:
            int r3 = NotifyUri.kUriPopMsg.getValue();
            if (r1 != null) goto L23;
        L29:
            int r4 = NotifyUri.kUriRoomMsg.getValue();
            if (r1 != null) goto L33;
            return;
        L33:
            if (r1.intValue() != r4) goto L41;
            RoomNotifyPresenter r5 = this.a;
            RoomMsg r11 = r10.room_msg;
            Intrinsics.checkNotNullExpressionValue(r11, "notify.room_msg");
            RoomNotifyPresenter.jf(r5, r11);
            return;
        L41:
            return;
        L23:
            if (r1.intValue() != r3) goto L29;
            c0 r6 = ServiceManagerProxy.d();
            if (r6 == null) goto L38;
            s r7 = (s) r6.U(s.class);
            if (r7 == null) goto L39;
            r7.Yy(r10.pop_msg.pop_url, new PopNotifyMsg(r10.pop_msg.pop_url, "", Boolean.FALSE, null, r.m()), net.ihago.money.api.comnotify.NotifyUri.kUriNone);
            return;
        L39:
            return;
        L38:
            return;
        L11:
            if (r1.intValue() != r2) goto L19;
            com.yy.hiyo.tools.revenue.roomnotify.a.C2378a r8 = com.yy.hiyo.tools.revenue.roomnotify.a.y;
            FloatingMsg r12 = r10.floating_msg;
            Intrinsics.checkNotNullExpressionValue(r12, "notify.floating_msg");
            com.yy.hiyo.tools.revenue.roomnotify.a r13 = r8.a(r12);
            if (r13 != null) goto L16;
            return;
        L16:
            if (Intrinsics.c(r13.u(), "net.ihago.money.api.busitask") == false) goto L18;
            r13.d0(((IVirtualGamePresenter) this.a.getPresenter(IVirtualGamePresenter.class)).tf());
        L18:
            ((RoomFloatPresenter) this.a.getPresenter(RoomFloatPresenter.class)).jf(r13, true);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.roomnotify";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((NotifyMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        i = new a(null);
    }

    public RoomNotifyPresenter() {
        this.h = new b(this);
    }

    public static final /* synthetic */ void jf(RoomNotifyPresenter r0, RoomMsg r1) {
        r0.kf(r1);
    }

    private final void kf(RoomMsg r11) {
        j r1 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        ChannelInfo r2 = Ze().baseInfo;
        GrabCusPacketMsg r3 = null;
        if (r2 == null) goto L5;
        String r5 = r2.gid;
    L6:
        Integer r4 = r11.type;
        int r6 = RoomMsgType.kRoomMsgTypeNormal.getValue();
        if (r4 != null) goto L10;
    L12:
        if (r3 == null) goto L16;
        if (r1 == null) goto L17;
        r1.b8(r3);
        return;
    L17:
        return;
    L16:
        return;
    L10:
        if (r4.intValue() != r6) goto L12;
        g r7 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).nf();
        RoomMsgTypeNormal r0 = r11.normal;
        Intrinsics.checkNotNullExpressionValue(r0, "msg.normal");
        r3 = r7.p(r5, nf(r0, r11.source), 0, 0);
        goto L12
    L5:
        r5 = null;
        goto L6
    }

    private final com.yy.hiyo.channel.cbase.publicscreen.msg.a nf(RoomMsgTypeNormal r10, String r11) {
        ArrayList r0 = new ArrayList();
        List<RichTxt> r1 = r10.rich_txts;
        Intrinsics.checkNotNullExpressionValue(r1, "normal.rich_txts");
        Iterator<T> r2 = r1.iterator();
    L3:
        String r3 = null;
        String r4 = "";
        if (r2.hasNext() == false) goto L19;
        RichTxt r5 = (RichTxt) r2.next();
        String r6 = r5.key;
        Intrinsics.checkNotNullExpressionValue(r6, "it.key");
        Resource r7 = r5.value;
        if (r7 == null) goto L8;
        Integer r8 = r7.res_type;
    L9:
        if (r8 != null) goto L11;
        int r9 = -1;
    L12:
        Resource r12 = r5.value;
        if (r12 == null) goto L15;
        r3 = r12.res_value;
    L15:
        if (r3 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue(r3, "it.value?.res_value ?: \"\"");
        r4 = r3;
    L18:
        r0.add(new com.yy.hiyo.channel.cbase.publicscreen.msg.a.c(r6, r9, r4));
        goto L3
    L11:
        Intrinsics.checkNotNullExpressionValue(r8, "it.value?.res_type ?: -1");
        r9 = r8.intValue();
        goto L12
    L8:
        r8 = null;
        goto L9
    L19:
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r13 = com.yy.hiyo.channel.cbase.publicscreen.msg.a.n.a();
        Integer r14 = r10.left_res.res_type;
        ResourceType r15 = ResourceType.kResTypeJPG;
        int r16 = r15.getValue();
        if (r14 != null) goto L23;
    L25:
        String r17 = "";
    L26:
        Intrinsics.checkNotNullExpressionValue(r17, "if (normal.left_res.res_…e\n                else \"\"");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r18 = r13.y(r17);
        String r19 = r10.body;
        Intrinsics.checkNotNullExpressionValue(r19, "normal.body");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r20 = r18.g(r19);
        Integer r21 = r10.right_res.res_type;
        int r22 = r15.getValue();
        if (r21 != null) goto L30;
    L32:
        String r23 = "";
    L33:
        Intrinsics.checkNotNullExpressionValue(r23, "if (normal.right_res.res…e\n                else \"\"");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r24 = r20.u(r23).a(r0);
        Button r25 = r10.button;
        if (r25 == null) goto L36;
        String r26 = r25.btn_txt;
    L37:
        if (r26 != null) goto L39;
        r26 = "";
    L39:
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r27 = r24.e(r26);
        Button r110 = r10.button;
        if (r110 == null) goto L42;
        r3 = r110.jump_url;
    L42:
        if (r3 != null) goto L44;
        r3 = "";
    L44:
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r111 = r27.v(r3);
        if (r11 != null) goto L48;
        r11 = "";
    L48:
        return r111.x("activity_id", r11).w(this).f();
    L36:
        r26 = null;
        goto L37
    L30:
        if (r21.intValue() != r22) goto L32;
        r23 = r10.right_res.res_value;
        goto L33
    L23:
        if (r14.intValue() != r16) goto L25;
        r17 = r10.left_res.res_value;
        goto L26
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        com.yy.hiyo.proto.r.o().B(this.h);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.l
    public /* bridge */ /* synthetic */ void W7(i r1, Object r2) {
        mf((com.yy.hiyo.channel.cbase.publicscreen.msg.a) r1, r2);
    }

    public final boolean lf(@Nullable List<Integer> r3) {
        if (r3 != null) goto L5;
    L10:
        return true;
    L5:
        if ((!r3.isEmpty()) == false) goto L10;
        if (r3.contains(Integer.valueOf(getChannel().R2().yf().mode)) == true) goto L10;
        return false;
    }

    public void mf(@NotNull com.yy.hiyo.channel.cbase.publicscreen.msg.a r9, @Nullable Object r10) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
        m.l("RoomNotifyPresenter", "onClick msg: %s, ext: %s", new Object[]{r9, r10});
        if ((r10 instanceof Integer) == true) goto L5;
    L18:
        c0 r11 = ServiceManagerProxy.d();
        if (r11 == null) goto L25;
        i0 r12 = (i0) r11.U(i0.class);
        if (r12 == null) goto L26;
        r12.nO(r9.h());
        return;
    L26:
        return;
    L25:
        return;
    L5:
        if (Intrinsics.c(r10, 1) == false) goto L18;
        if (r9.m() <= 0) goto L18;
        if (r9.m() > 0) goto L11;
    L16:
        m.d("RoomNotifyPresenter", "onVideoClick uid:" + r9.m(), new Object[0]);
        return;
    L11:
        if (r9.m() == 10000) goto L16;
        if (r9.m() == 10) goto L16;
        ((ProfileCardPresenter) getPresenter(ProfileCardPresenter.class)).Af(r9.m(), OpenProfileFrom.FROM_PUBLICSCREEN);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.proto.r.o().S(this.h);
    }
}
