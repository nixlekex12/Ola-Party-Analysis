package com.yy.hiyo.channel.service.channelgroup;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import biz.IMSecType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.account.b;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.s1;
import com.yy.hiyo.channel.base.bean.BubbleData;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.GroupPlayData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.o0;
import com.yy.hiyo.channel.base.service.u0;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.base.service.w0;
import com.yy.hiyo.channel.cbase.publicscreen.msg.BigFaceMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameChallengeMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.IndieGameMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.OutsideGameInviteMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.LinkedList;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MsgBubbleService implements u0, v0.b {

    @NotNull
    public static final a h = null;
    private static final long i = 0;

    @NotNull
    private final j a;
    private final o0 b;
    private final v0 c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @NotNull
    private final LinkedList<BaseImMsg> f;

    @NotNull
    private final Handler g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final long a() {
            return MsgBubbleService.c();
        }
    }

    static {
        h = new a(null);
        i = s1.f.c(3);
    }

    public MsgBubbleService(@NotNull com.yy.hiyo.channel.base.service.j r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        this.a = k.a(LazyThreadSafetyMode.NONE, MsgBubbleService$data$2.INSTANCE);
        this.b = r3.v3();
        this.c = r3.u3();
        this.d = new com.yy.base.event.kvo.helper.a(this);
        this.f = new LinkedList();
        this.g = new Handler(Looper.getMainLooper(), new com.yy.hiyo.channel.service.channelgroup.a(this));
        d();
    }

    public static /* synthetic */ boolean b(MsgBubbleService r0, Message r1) {
        return i(r0, r1);
    }

    public static final /* synthetic */ long c() {
        return i;
    }

    private final void d() {
        this.d.d(this.b.a());
    }

    private final BubbleData f() {
        return (BubbleData) this.a.getValue();
    }

    private final void g(BaseImMsg r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (h(r5) == true) goto L10;
        m.l("MsgBubbleService", "onReceiveMsg msgId: " + r5.getMsgId(), new Object[0]);
        if (this.f.size() < 5) goto L9;
        this.f.poll();
        m.l("MsgBubbleService", "out of range, removeHeader", new Object[0]);
    L9:
        this.f.offer(r5);
        m.l("MsgBubbleService", "pendingMsgs size = " + this.f.size(), new Object[0]);
        m();
        return;
    L10:
        m.l("MsgBubbleService", "onReceive unSupport msgType = " + r5.getMsgType(), new Object[0]);
    }

    private final boolean h(BaseImMsg r7) {
        if (com.yy.hiyo.channel.component.textgroup.a.a(r7.getFlags(), 2) == false) goto L5;
        return true;
    L5:
        int r0 = r7.getMsgType();
        if (r0 == IMSecType.IST_TAT.getValue()) goto L10;
        if (r0 == IMSecType.IST_TEXT.getValue()) goto L10;
    L13:
        if (r0 != IMSecType.IST_IMAGE.getValue()) goto L15;
    L36:
        return false;
    L15:
        if (r0 == IMSecType.IST_AUDIO.getValue()) goto L36;
        if (r0 == IMSecType.IST_VIDEO.getValue()) goto L36;
        if (r0 == IMSecType.IST_GAME_INVITE.getValue()) goto L36;
        if ((r7 instanceof OutsideGameInviteMsg) == true) goto L36;
        if ((r7 instanceof GameLobbyMatchMsg) == true) goto L36;
        if ((r7 instanceof IndieGameMsg) == true) goto L36;
        if ((r7 instanceof GameChallengeMsg) == true) goto L36;
        if ((r7 instanceof BigFaceMsg) == true) goto L36;
        if (r0 == IMSecType.IST_SHARE_TO_TOP_CHANNEL.getValue()) goto L36;
        if (r0 == IMSecType.IST_CHANNEL_YOUTU_SHARE.getValue()) goto L36;
        return true;
    L10:
        if (com.yy.hiyo.channel.component.textgroup.a.a(r7.getFlags(), 1) == true) goto L13;
        return false;
    }

    private static final boolean i(MsgBubbleService r1, Message r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        if (r2.what != 1) goto L5;
        r1.l();
    L5:
        return true;
    }

    private final void l() {
        BaseImMsg r0 = this.f.poll();
        StringBuilder r1 = new StringBuilder();
        r1.append("next msg = ");
        if (r0 == null) goto L5;
        String r2 = r0.getMsgId();
    L6:
        r1.append(r2);
        m.b("MsgBubbleService", r1.toString(), new Object[0]);
        f().setValue("kvo_bubble_msg", r0);
        if (r0 != null) goto L9;
        n();
        return;
    L9:
        this.g.sendEmptyMessageDelayed(1, i);
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void m() {
        if (this.g.hasMessages(1) == true) goto L6;
        this.g.sendEmptyMessage(1);
        return;
    }

    private final void n() {
        this.g.removeCallbacksAndMessages(null);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void Hb(BaseImMsg r1, long r2, String r4) {
        w0.f(this, r1, r2, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void He(BaseImMsg r1, BaseImMsg r2, int r3) {
        w0.e(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void S(boolean r1) {
        w0.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ boolean Ud(String r1, BaseImMsg r2) {
        return w0.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public void W(@Nullable BaseImMsg r8, int r9) {
        boolean r1 = false;
        if (r8 != null) goto L5;
    L7:
        if (r1 == false) goto L11;
        if (r9 != 1) goto L12;
        g(r8);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        if (r8.getFrom() != b.n()) goto L7;
        r1 = true;
        goto L7
    }

    @Override // com.yy.hiyo.channel.base.service.u0
    @NotNull
    public BubbleData a() {
        return f();
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void af(String r1, long r2) {
        w0.i(this, r1, r2);
    }

    public void e() {
        this.c.Fc(this);
        n();
        this.f.clear();
        this.d.a();
    }

    public void j(boolean r1, @NotNull ChannelDetailInfo r2, @NotNull x r3) {
        Intrinsics.checkNotNullParameter(r2, "info");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        d();
    }

    public void k() {
        this.c.Fc(this);
        n();
        this.f.clear();
        this.d.a();
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void lg(String r1, String r2) {
        w0.c(this, r1, r2);
    }

    @KvoMethodAnnotation(name = "kvo_channel_group_panel_real_status", sourceClass = GroupPlayData.class)
    public final void updatePanelState(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        Boolean r5 = (Boolean) r4.o();
        if (com.yy.appbase.extension.a.a(r5) == false) goto L5;
        BubbleData.State r0 = BubbleData.State.SHOW;
    L6:
        f().setValue("kvo_bubble_state", r0);
        if (com.yy.appbase.extension.a.a(r5) == false) goto L9;
        this.c.n0(this);
        return;
    L9:
        this.c.Fc(this);
        n();
        this.f.clear();
        return;
    L5:
        r0 = BubbleData.State.HIDE;
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ boolean y(int r1) {
        return w0.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public void ye(@Nullable BaseImMsg r1) {
        g(r1);
    }
}
