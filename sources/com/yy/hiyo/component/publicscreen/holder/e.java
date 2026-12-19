package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.bean.MedalConfig;
import com.yy.hiyo.component.publicscreen.bean.MsgExtInfo;
import com.yy.hiyo.component.publicscreen.widge.BaseUserTitleView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class e<Msg extends BaseImMsg> extends d<Msg> {

    @NotNull
    private BaseUserTitleView r;

    public static final class a implements com.yy.hiyo.component.publicscreen.widge.i {
        a() {
        }

        @Override // com.yy.hiyo.component.publicscreen.widge.i
        public boolean a(@Nullable BaseImMsg r6) {
            com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r0 == null) goto L5;
            Intrinsics.e(r6);
            com.yy.hiyo.channel.base.service.j r1 = r0.tm(r6.getCid());
        L7:
            if (r1 == null) goto L15;
            com.yy.hiyo.channel.base.service.d1 r2 = r1.t3();
            Intrinsics.e(r6);
            if (r2.O(r6.getFrom()) == false) goto L12;
            return false;
        L12:
            if (r1.x().a1() == null) goto L15;
            ChannelDetailInfo r7 = r1.x().a1();
            Intrinsics.e(r7);
            return r7.baseInfo.isShowChannelTitle;
        L15:
            return false;
        L5:
            r1 = null;
            goto L7
        }

        @Override // com.yy.hiyo.component.publicscreen.widge.i
        @NotNull
        public String b(@Nullable BaseImMsg r6) {
            Intrinsics.e(r6);
            if (r6.getFrom() != com.yy.appbase.account.b.n()) goto L19;
            if (com.yy.appbase.account.b.n() <= 0) goto L19;
            com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r6.getCid());
            if (r0 == null) goto L11;
            com.yy.hiyo.channel.base.service.o r1 = r0.r3();
            if (r1 == null) goto L11;
            String r2 = r6.getCid();
            Intrinsics.checkNotNullExpressionValue(r2, "baseImMsg!!.getCid()");
            ChannelUser r3 = r1.D4(r2);
        L12:
            if (r3 == null) goto L19;
            if (com.yy.base.utils.p1.E(r6.getChannelNick()) == false) goto L19;
            ChannelDetailInfo r4 = r0.x().a1();
            r6.setChannelNick(r3.remark);
            if (r4 == null) goto L19;
            r6.setShowChannelNick(r4.baseInfo.isShowChannelNick);
        L11:
            r3 = null;
        L19:
            if (r6.isShowChannelNick() == false) goto L22;
            String r7 = r6.getChannelNick();
            Intrinsics.checkNotNullExpressionValue(r7, "baseImMsg.channelNick");
            return r7;
        L22:
            return "";
        }

        @Override // com.yy.hiyo.component.publicscreen.widge.i
        @NotNull
        public String c(@Nullable BaseImMsg r7) {
            com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            Intrinsics.e(r7);
            com.yy.hiyo.channel.base.service.j r1 = r0.tm(r7.getCid());
            if (r1 != null) goto L5;
        L17:
            if (r1 != null) goto L19;
            return "";
        L19:
            return r1.V2().xG(r7.getChannelTitle());
        L5:
            if (r7.getFrom() != com.yy.appbase.account.b.n()) goto L17;
            if (com.yy.appbase.account.b.n() <= 0) goto L17;
            com.yy.hiyo.channel.base.service.o r2 = r1.r3();
            String r3 = r7.getCid();
            Intrinsics.checkNotNullExpressionValue(r3, "baseImMsg!!.getCid()");
            ChannelUser r4 = r2.D4(r3);
            if (r4 == null) goto L17;
            if (r7.getChannelTitle() != 0) goto L17;
            if (com.yy.base.utils.p1.E(r7.getChannelTitleName()) == false) goto L17;
            com.yy.hiyo.channel.base.service.s r5 = r1.V2();
            String r6 = r7.getCid();
            Intrinsics.checkNotNullExpressionValue(r6, "baseImMsg!!.cid");
            String r8 = r5.xM(r6, r4.title);
            if (com.yy.base.utils.r.e(r8) == true) goto L17;
            r7.setChannelTitleName(r8);
            r7.setChannelTitle(r4.title);
            goto L17
        }
    }

    public e(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "v");
        this(r2, r3, -1);
    }

    public e(@NotNull View r2, boolean r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "v");
        super(r2, r3, r4);
        View r5 = this.itemView.findViewById(R.id.butv_c);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.butv_c)");
        this.r = (BaseUserTitleView) r5;
    }

    private final boolean f0(long r5, Integer r7) {
        if (r5 != D()) goto L5;
        return false;
    L5:
        if (r7 != null) goto L8;
        return false;
    L8:
        if (r7.intValue() != 14) goto L15;
        Intrinsics.checkNotNullExpressionValue(((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r5), "getService(IUserInfoServ…a).getUserInfo(anchorUid)");
        Intrinsics.checkNotNullExpressionValue(((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n()), "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        return true;
    L15:
        return false;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void B(@NotNull Msg r11, @Nullable Msg r12, int r13) {
        Intrinsics.checkNotNullParameter(r11, "newData");
        super.B(r11, r12, r13);
        boolean r14 = false;
        this.r.setVisibility(0);
        this.r.setTheme(this.f);
        this.r.setExtendInfo(this.h);
        this.r.setActionHandler(this.d);
        com.yy.hiyo.component.publicscreen.callback.e r15 = this.d;
        Boolean r1 = null;
        if (r15 == null) goto L5;
        Object r16 = r15.c("Rank", new Object[]{r11});
    L6:
        com.yy.hiyo.component.publicscreen.callback.e r2 = this.d;
        if (r2 == null) goto L9;
        Object r3 = r2.c("pluginMode", new Object[0]);
    L11:
        if ((r3 instanceof Integer) == false) goto L13;
        Integer r4 = (Integer) r3;
    L14:
        com.yy.hiyo.component.publicscreen.callback.e r5 = this.d;
        if (r5 == null) goto L17;
        Object r6 = r5.c("FansBadge", new Object[]{r11});
    L19:
        if ((r6 instanceof FansBadgeBean) == false) goto L21;
        FansBadgeBean r7 = (FansBadgeBean) r6;
    L22:
        com.yy.hiyo.component.publicscreen.callback.e r8 = this.d;
        if (r8 == null) goto L25;
        Object r9 = r8.c("isAnchor", new Object[]{r11});
    L26:
        com.yy.hiyo.component.publicscreen.callback.e r10 = this.d;
        if (r10 == null) goto L29;
        Object r17 = r10.c("MedalConfig", new Object[0]);
    L30:
        com.yy.hiyo.component.publicscreen.callback.e r18 = this.d;
        if (r18 == null) goto L33;
        Object r0 = r18.c("anchorUid", new Object[]{r11});
    L35:
        if ((r0 instanceof Long) == false) goto L37;
        Long r19 = (Long) r0;
    L39:
        if ((r17 instanceof MedalConfig) == false) goto L41;
        this.r.setShowConfig((MedalConfig) r17);
    L41:
        BaseUserTitleView r20 = this.r;
        if ((r16 instanceof MsgExtInfo) == false) goto L44;
        MsgExtInfo r110 = (MsgExtInfo) r16;
    L45:
        r20.setMsgExtInfo(r110);
        BaseUserTitleView r111 = this.r;
        if (r19 != null) goto L48;
        Long r21 = null;
    L49:
        long r22 = 0;
        if (r21 == null) goto L52;
        long r23 = r21.longValue();
    L53:
        r111.setChannelOwnerUid(r23);
        if (r19 == null) goto L57;
        r22 = r19.longValue();
    L57:
        if (f0(r22, r4) == false) goto L59;
        this.r.setFansBadgeBean(r7);
    L59:
        BaseUserTitleView r112 = this.r;
        if ((r9 instanceof Boolean) == false) goto L62;
        r1 = (Boolean) r9;
    L62:
        if (r1 == null) goto L64;
        r14 = r1.booleanValue();
    L64:
        r112.setAnchor(r14);
        this.r.P(r11, new a());
        return;
    L52:
        r23 = 0;
        goto L53
    L48:
        r21 = r19;
        goto L49
    L44:
        r110 = null;
        goto L45
    L37:
        r19 = null;
        goto L39
    L33:
        r0 = null;
        goto L35
    L29:
        r17 = null;
        goto L30
    L25:
        r9 = null;
        goto L26
    L21:
        r7 = null;
        goto L22
    L17:
        r6 = null;
        goto L19
    L13:
        r4 = null;
        goto L14
    L9:
        r3 = null;
        goto L11
    L5:
        r16 = null;
        goto L6
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void R(long r2) {
        super.R(r2);
        this.r.setFromUid(r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected void d0(@NotNull com.yy.hiyo.component.publicscreen.theme.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "themeRes");
        super.d0(r2, r3);
        if ((r2 instanceof com.yy.hiyo.component.publicscreen.theme.d) == false) goto L5;
        boolean r4 = ((com.yy.hiyo.component.publicscreen.theme.d) r2).b();
    L6:
        g0(r4);
        return;
    L5:
        r4 = true;
        goto L6
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void destroy() {
        super.destroy();
        this.r.destroy();
    }

    @NotNull
    public final BaseUserTitleView e0() {
        return this.r;
    }

    public final void g0(boolean r2) {
        View r0 = this.r.getAvatar();
        if (r0 == null) goto L10;
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    public final void h0(boolean r2) {
        this.r.setSingleLine(r2);
    }
}
