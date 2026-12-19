package com.yy.hiyo.component.publicscreen.chat.notify;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.cbase.publicscreen.callback.i;
import com.yy.hiyo.channel.cbase.publicscreen.callback.l;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GrabCusPacketMsg;
import com.yy.hiyo.channel.component.barrage.BarragePresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.PublicScreenPresenter;
import com.yy.hiyo.component.publicscreen.SimpleMsgPresenter;
import com.yy.hiyo.component.publicscreen.j;
import com.yy.hiyo.mvp.base.e;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.comnotify.ResourceType;
import net.ihago.money.api.roommsg.BulletScreenBroadCast;
import net.ihago.money.api.roommsg.Button;
import net.ihago.money.api.roommsg.MoneyRoomMsg;
import net.ihago.money.api.roommsg.MsgBroadCastUri;
import net.ihago.money.api.roommsg.MsgItem;
import net.ihago.money.api.roommsg.MuchMsgItem;
import net.ihago.money.api.roommsg.RoomIdOnlineMuchMsgBroadCast;
import net.ihago.money.api.roommsg.RoomMsgBroadCast;
import net.ihago.money.api.roommsg.RoomMsgStyle;
import net.ihago.money.api.roommsg.RoomMsgStyleNormal;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class a implements l<com.yy.hiyo.channel.cbase.publicscreen.msg.a> {

    @NotNull
    public static final C1785a c = null;

    @NotNull
    private final e a;

    @NotNull
    private final b b;

    /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.chat.notify.a$a, reason: collision with other inner class name */
    public static final class C1785a {
        private C1785a() {
        }

        public /* synthetic */ C1785a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.callback.forwardjoinnotify.a {
        final /* synthetic */ e a;
        final /* synthetic */ a b;

        b(e r1, a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.callback.forwardjoinnotify.a
        public void u(@NotNull Object r6) {
            Intrinsics.checkNotNullParameter(r6, "notify");
            if ((r6 instanceof MoneyRoomMsg) == true) goto L5;
            return;
        L5:
            if (Intrinsics.c(Boolean.TRUE, this.a.isDestroyData().f()) == false) goto L8;
            m.d("MoneyMsgNotify", "room had been destroy", new Object[0]);
            return;
        L8:
            MoneyRoomMsg r7 = (MoneyRoomMsg) r6;
            if (r7.uri.getValue() != MsgBroadCastUri.kUriRoomIdOnline.getValue()) goto L15;
            String r0 = ((PublicScreenPresenter) this.a.getPresenter(PublicScreenPresenter.class)).Ze().baseInfo.gid;
            if (Intrinsics.c(r0, r7.roomid_msg.room_id) == false) goto L13;
            a r1 = this.b;
            List<MsgItem> r8 = r7.roomid_msg.items;
        L17:
            a.a(r1, r8);
            return;
        L13:
            m.d("MoneyMsgNotify", "roomidMsg curRoomId: %s, notify roomId: %s", new Object[]{r0, r7.roomid_msg.room_id});
            return;
        L15:
            if (r7.uri.getValue() != MsgBroadCastUri.kUriAllRoomOnline.getValue()) goto L19;
            r1 = this.b;
            r8 = r7.all_room_msg.items;
            goto L17
        L19:
            if (r7.uri.getValue() != MsgBroadCastUri.KUriNewComerSendMsgOnline.getValue()) goto L28;
            RoomIdOnlineMuchMsgBroadCast r9 = r7.every_room_much_msg;
            if (r9 == null) goto L43;
            List<MuchMsgItem> r10 = r9.items;
            if (r10 == null) goto L44;
            a r2 = this.b;
            if ((!r10.isEmpty()) == false) goto L45;
            MuchMsgItem r3 = r10.get(0);
            Intrinsics.checkNotNullExpressionValue(r3, "it[0]");
            a.b(r2, r3);
            m.l("MoneyMsgNotify", "KUriNewComerSendMsgOnline, senderUid=" + r10.get(0).sender_uid, new Object[0]);
            return;
        L45:
            return;
        L44:
            return;
        L43:
            return;
        L28:
            if (r7.getUriValue() != MsgBroadCastUri.kUriNewComerOnline.getValue()) goto L30;
            return;
        L30:
            if (r7.getUriValue() != MsgBroadCastUri.kUriRoomMsg.getValue()) goto L35;
            RoomMsgBroadCast r11 = r7.room_msg;
            if (r11 == null) goto L48;
            a.c(this.b, r11);
            return;
        L48:
            return;
        L35:
            if (r7.getUriValue() != MsgBroadCastUri.kUriBulletScreen.getValue()) goto L50;
            BarragePresenter r4 = (BarragePresenter) this.a.getPresenter(BarragePresenter.class);
            if (r4 == null) goto L51;
            BulletScreenBroadCast r12 = r7.bullet_screen;
            Intrinsics.checkNotNullExpressionValue(r12, "notify.bullet_screen");
            r4.rf(new com.yy.hiyo.channel.base.bean.barrage.b(r12));
            return;
        L51:
            return;
        }
    }

    static {
        c = new C1785a(null);
    }

    public a(@NotNull e r3) {
        Intrinsics.checkNotNullParameter(r3, "presenter");
        b r0 = new b(r3, this);
        this.b = r0;
        this.a = r3;
        ((PublicScreenPresenter) r3.getPresenter(PublicScreenPresenter.class)).getChannel().N2().D(r0);
    }

    public static final /* synthetic */ void a(a r0, List r1) {
        r0.e(r1);
    }

    public static final /* synthetic */ void b(a r0, MuchMsgItem r1) {
        r0.f(r1);
    }

    public static final /* synthetic */ void c(a r0, RoomMsgBroadCast r1) {
        r0.g(r1);
    }

    @Deprecated
    private final void e(List<MsgItem> r8) {
        PublicScreenPresenter r0 = (PublicScreenPresenter) this.a.getPresenter(PublicScreenPresenter.class);
        if (ChannelDefine.a(r0.getChannel().R2().yf().getMode()) == false) goto L5;
        return;
    L5:
        if (r8 == null) goto L16;
        Iterator<T> r9 = r8.iterator();
    L8:
        if (r9.hasNext() == false) goto L20;
        MsgItem r1 = (MsgItem) r9.next();
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r2 = com.yy.hiyo.channel.cbase.publicscreen.msg.a.n.a();
        String r3 = r1.sender_avatar;
        Intrinsics.checkNotNullExpressionValue(r3, "it.sender_avatar");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r4 = r2.y(r3);
        Long r5 = r1.sender_uid;
        Intrinsics.checkNotNullExpressionValue(r5, "it.sender_uid");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r6 = r4.z(r5.longValue());
        String r7 = r1.body_msg;
        Intrinsics.checkNotNullExpressionValue(r7, "it.body_msg");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r10 = r6.g(r7);
        String r11 = r1.bg_url;
        Intrinsics.checkNotNullExpressionValue(r11, "it.bg_url");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r12 = r10.c(r11);
        String r13 = r1.icon_url;
        Intrinsics.checkNotNullExpressionValue(r13, "it.icon_url");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r14 = r12.u(r13);
        String r15 = r1.btn_msg;
        Intrinsics.checkNotNullExpressionValue(r15, "it.btn_msg");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r16 = r14.e(r15);
        String r17 = r1.btn_url;
        Intrinsics.checkNotNullExpressionValue(r17, "it.btn_url");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r18 = r16.v(r17);
        String r19 = r1.btn_icon;
        Intrinsics.checkNotNullExpressionValue(r19, "it.btn_icon");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r20 = r18.d(r19);
        String r21 = r1.bg_color;
        Intrinsics.checkNotNullExpressionValue(r21, "it.bg_color");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r22 = r20.b(r21);
        String r23 = r1.activity_id;
        Intrinsics.checkNotNullExpressionValue(r23, "it.activity_id");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r24 = r22.x("activity_id", r23);
        String r25 = r1.btn_url;
        Intrinsics.checkNotNullExpressionValue(r25, "it.btn_url");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a r26 = r24.x("activity_url", r25).w(this).f();
        ChannelDetailInfo r27 = r0.Ze();
        if (r27 == null) goto L14;
        ChannelInfo r28 = r27.baseInfo;
        if (r28 == null) goto L14;
        String r29 = r28.gid;
    L15:
        Long r30 = r1.sender_uid;
        Intrinsics.checkNotNullExpressionValue(r30, "it.sender_uid");
        GrabCusPacketMsg r31 = j.q(r29, r26, r30.longValue(), 0);
        Intrinsics.checkNotNullExpressionValue(r31, RemoteMessageConst.MessageBody.MSG);
        r0.b8(r31);
    L14:
        r29 = null;
        goto L15
    L20:
        return;
    }

    private final void f(MuchMsgItem r9) {
        List<String> r1 = r9.body_msg;
        if (r1 != null) goto L5;
    L11:
        List<String> r2 = r9.reply_body_msg;
        if (r2 != null) goto L14;
        return;
    L14:
        if ((!r2.isEmpty()) == true) goto L16;
        return;
    L16:
        if (r2.size() != 1) goto L18;
        SimpleMsgPresenter r0 = (SimpleMsgPresenter) this.a.getPresenter(SimpleMsgPresenter.class);
        Long r10 = r9.sender_uid;
        Intrinsics.checkNotNullExpressionValue(r10, "msg.sender_uid");
        r0.Ff(r10.longValue(), r2.get(0));
        return;
    L18:
        SimpleMsgPresenter r3 = (SimpleMsgPresenter) this.a.getPresenter(SimpleMsgPresenter.class);
        Long r11 = r9.sender_uid;
        Intrinsics.checkNotNullExpressionValue(r11, "msg.sender_uid");
        r3.Ff(r11.longValue(), r2.get(1));
        return;
    L5:
        if ((!r1.isEmpty()) == false) goto L11;
        if (r1.size() != 1) goto L9;
        SimpleMsgPresenter r5 = (SimpleMsgPresenter) this.a.getPresenter(SimpleMsgPresenter.class);
        Long r6 = r9.sender_uid;
        Intrinsics.checkNotNullExpressionValue(r6, "msg.sender_uid");
        long r7 = r6.longValue();
        String r4 = r1.get(0);
    L10:
        r5.Ef(r7, r4);
        goto L11
    L9:
        r5 = (SimpleMsgPresenter) this.a.getPresenter(SimpleMsgPresenter.class);
        Long r8 = r9.sender_uid;
        Intrinsics.checkNotNullExpressionValue(r8, "msg.sender_uid");
        r7 = r8.longValue();
        r4 = r1.get(1);
        goto L10
    }

    private final void g(RoomMsgBroadCast r9) {
        PublicScreenPresenter r0 = (PublicScreenPresenter) this.a.getPresenter(PublicScreenPresenter.class);
        BaseImMsg r1 = null;
        if (r0 == null) goto L9;
        ChannelDetailInfo r2 = r0.Ze();
        if (r2 == null) goto L9;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L9;
        String r4 = r3.gid;
    L10:
        Integer r5 = r9.style;
        int r6 = RoomMsgStyle.kRoomMsgStyleNormal.getValue();
        if (r5 != null) goto L14;
    L16:
        int r7 = RoomMsgStyle.kRoomMsgStyleBottom.getValue();
        if (r5 != null) goto L20;
    L22:
        int r8 = RoomMsgStyle.kRoomMsgStyleBody.getValue();
        if (r5 != null) goto L26;
    L28:
        if (r1 == null) goto L32;
        if (r0 == null) goto L33;
        r0.b8(r1);
        return;
    L33:
        return;
    L32:
        return;
    L26:
        if (r5.intValue() != r8) goto L28;
        r1 = j.Q(r4, 0, r9.body);
        goto L28
    L20:
        if (r5.intValue() != r7) goto L22;
        r1 = j.R(r4, 0, r9.bottom);
        goto L28
    L14:
        if (r5.intValue() != r6) goto L16;
        RoomMsgStyleNormal r10 = r9.normal;
        Intrinsics.checkNotNullExpressionValue(r10, "msg.normal");
        r1 = j.q(r4, i(r10), 0, 0);
    L9:
        r4 = null;
        goto L10
    }

    private final com.yy.hiyo.channel.cbase.publicscreen.msg.a i(RoomMsgStyleNormal r6) {
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r0 = com.yy.hiyo.channel.cbase.publicscreen.msg.a.n.a();
        Integer r1 = r6.left_res.res_type;
        ResourceType r2 = ResourceType.kResTypeJPG;
        int r3 = r2.getValue();
        String r4 = "";
        if (r1 != null) goto L6;
    L8:
        String r5 = "";
    L9:
        Intrinsics.checkNotNullExpressionValue(r5, "if (normal.left_res.res_…e\n                else \"\"");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r7 = r0.y(r5);
        String r8 = r6.body;
        Intrinsics.checkNotNullExpressionValue(r8, "normal.body");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r9 = r7.g(r8);
        Integer r10 = r6.right_res.res_type;
        int r11 = r2.getValue();
        if (r10 != null) goto L13;
    L15:
        String r12 = "";
    L16:
        Intrinsics.checkNotNullExpressionValue(r12, "if (normal.right_res.res…e\n                else \"\"");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r13 = r9.u(r12);
        Button r14 = r6.button;
        String r15 = null;
        if (r14 == null) goto L19;
        String r16 = r14.btn_txt;
    L20:
        if (r16 != null) goto L22;
        r16 = "";
    L22:
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r17 = r13.e(r16);
        Button r18 = r6.button;
        if (r18 == null) goto L25;
        r15 = r18.jump_url;
    L25:
        if (r15 == null) goto L29;
        r4 = r15;
    L29:
        return r17.v(r4).w(this).f();
    L19:
        r16 = null;
        goto L20
    L13:
        if (r10.intValue() != r11) goto L15;
        r12 = r6.right_res.res_value;
        goto L16
    L6:
        if (r1.intValue() != r3) goto L8;
        r5 = r6.left_res.res_value;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.l
    public /* bridge */ /* synthetic */ void W7(i r1, Object r2) {
        h((com.yy.hiyo.channel.cbase.publicscreen.msg.a) r1, r2);
    }

    public final void d() {
        ((PublicScreenPresenter) this.a.getPresenter(PublicScreenPresenter.class)).getChannel().N2().dd(this.b);
    }

    public void h(@NotNull com.yy.hiyo.channel.cbase.publicscreen.msg.a r5, @Nullable Object r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        m.l("MoneyMsgNotify", "onClick msg: %s, ext: %s", new Object[]{r5, r6});
        if ((r6 instanceof Integer) == true) goto L5;
    L9:
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L16;
        i0 r8 = (i0) r7.U(i0.class);
        if (r8 == null) goto L17;
        r8.nO(r5.h());
        return;
    L17:
        return;
    L16:
        return;
    L5:
        if (Intrinsics.c(r6, 1) == false) goto L9;
        if (r5.m() <= 0) goto L9;
        ((PublicScreenPresenter) this.a.getPresenter(PublicScreenPresenter.class)).kh(r5.m());
    }
}
