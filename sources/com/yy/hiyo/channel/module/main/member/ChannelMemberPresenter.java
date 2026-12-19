package com.yy.hiyo.channel.module.main.member;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.callback.h;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.o;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelMemberPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final Map<String, Boolean> h;

    @NotNull
    private final h i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public ChannelMemberPresenter() {
        this.h = new LinkedHashMap();
        this.i = new com.yy.hiyo.channel.module.main.member.a(this);
    }

    public static /* synthetic */ void jf(ChannelMemberPresenter r0, String r1, q r2) {
        lf(r0, r1, r2);
    }

    private final String kf() {
        return e();
    }

    private static final void lf(ChannelMemberPresenter r9, String r10, q r11) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        int r1 = r11.b;
        if (r1 != q.b.g0) goto L22;
        NotifyDataDefine.SetHiddenChannelNick r2 = r11.c.d0;
        m.l("ChannelMemberPresenter", "notify, channleId:%s, data:%s", new Object[]{r10, r11});
        Boolean r12 = r9.h.get(r10);
        m.l("ChannelMemberPresenter", "notify, channleId:%s, olddata:%s", new Object[]{r10, r12});
        if (Intrinsics.c(r12, Boolean.valueOf(r2.hiddenChannelNick)) == true) goto L15;
        l r13 = (l) ServiceManagerProxy.getService(l.class);
        if (r13 == null) goto L15;
        j r14 = r13.tm(r9.kf());
        if (r14 == null) goto L15;
        v0 r3 = r14.u3();
        if (r2.hiddenChannelNick == true) goto L13;
        String r4 = x0.l(R.string.tips_channel_member_switch_open, new Object[]{r2.getOperNick()});
    L14:
        r3.q0(r10, r4);
        o r15 = r14.r3();
        Intrinsics.checkNotNullExpressionValue(r10, RemoteMessageConst.Notification.CHANNEL_ID);
        r15.J7(r10, !r2.hiddenChannelNick);
        goto L15
    L13:
        r4 = x0.l(R.string.tips_channel_member_switch_close, new Object[]{r2.getOperNick()});
    L15:
        l r16 = (l) ServiceManagerProxy.getService(l.class);
        if (r16 == null) goto L20;
        j r17 = r16.tm(r10);
        if (r17 == null) goto L20;
        r17.x().g9(!r2.hiddenChannelNick);
    L20:
        Map<String, Boolean> r18 = r9.h;
        Intrinsics.checkNotNullExpressionValue(r10, RemoteMessageConst.Notification.CHANNEL_ID);
        r18.put(r10, Boolean.valueOf(r2.hiddenChannelNick));
        return;
    L22:
        if (r1 != q.b.h0) goto L30;
        m.l("ChannelMemberPresenter", "notify, channleId:%s, data:%s", new Object[]{r10, r11});
        NotifyDataDefine.SetHiddenChannelTitle r19 = r11.c.e0;
        l r110 = (l) ServiceManagerProxy.getService(l.class);
        if (r110 == null) goto L31;
        j r111 = r110.tm(r10);
        if (r111 == null) goto L32;
        r111.x().T3(r19.showChannelTitle);
        o r112 = r111.r3();
        Intrinsics.checkNotNullExpressionValue(r10, RemoteMessageConst.Notification.CHANNEL_ID);
        r112.L6(r10, r19.showChannelTitle);
        return;
    L32:
        return;
    L31:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        getChannel().r3().Da(e());
        getChannel().r3().L6(e(), getChannel().t().baseInfo.isShowChannelTitle);
        m.l("ChannelMemberPresenter", "onPageAttach", new Object[0]);
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L8;
        l r5 = (l) r4.U(l.class);
        if (r5 == null) goto L9;
        r5.Cb(this.i);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable c r3) {
        super.la(r3);
        m.l("ChannelMemberPresenter", "onPageDetach", new Object[0]);
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L8;
        l r5 = (l) r4.U(l.class);
        if (r5 == null) goto L9;
        r5.Fl(this.i);
        return;
    L9:
        return;
    }
}
