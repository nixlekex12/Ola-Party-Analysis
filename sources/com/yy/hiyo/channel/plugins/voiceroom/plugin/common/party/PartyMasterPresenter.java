package com.yy.hiyo.channel.plugins.voiceroom.plugin.common.party;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.g0;
import com.yy.appbase.util.z;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.g;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.module.recommend.base.bean.r0;
import com.yy.hiyo.mvp.base.h;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import net.ihago.room.api.rrec.FoundPartyMasterNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class PartyMasterPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements t, com.yy.hiyo.channel.plugins.voiceroom.plugin.common.party.a {

    @NotNull
    public static final a j = null;
    private long h;

    @NotNull
    private final com.yy.hiyo.channel.plugins.voiceroom.plugin.common.party.b i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements a0 {
        final /* synthetic */ PartyMasterPresenter a;

        b(PartyMasterPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r18, @Nullable List<UserInfoKS> r19) {
            Integer r2 = null;
            if (r19 == null) goto L5;
            UserInfoKS r1 = r19.get(0);
        L6:
            UserInfoKS r4 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
            Intrinsics.checkNotNullExpressionValue(r4, "getService(\n            …nfo(AccountUtil.getUid())");
            if (r1 == null) goto L43;
            j r5 = ((l) ServiceManagerProxy.getService(l.class)).T0();
            if (r5 == null) goto L13;
            h1 r6 = r5.T2();
            if (r6 == null) goto L13;
            Integer r7 = Integer.valueOf(r6.Eb(PartyMasterPresenter.jf(this.a)));
        L14:
            String r10 = z.b('@' + r4.nick + ' ', 15);
            StringBuilder r8 = new StringBuilder();
            r8.append(r10);
            boolean r9 = true;
            if (r7 != null) goto L18;
        L19:
            d0 r11 = d0.a;
            String r12 = x0.k(R.string.tips_party_master_welcome_on_seat);
            Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.tips_…y_master_welcome_on_seat)");
            String r13 = String.format(r12, Arrays.copyOf(new Object[]{r7}, 1));
            Intrinsics.checkNotNullExpressionValue(r13, "format(format, *args)");
        L21:
            r8.append(r13);
            String r14 = r8.toString();
            c0 r15 = ServiceManagerProxy.d();
            if (r15 == null) goto L26;
            com.yy.hiyo.relation.base.a r16 = (com.yy.hiyo.relation.base.a) r15.U(com.yy.hiyo.relation.base.a.class);
            if (r16 == null) goto L26;
            RelationInfo r17 = r16.zE(PartyMasterPresenter.jf(this.a));
        L27:
            StringBuilder r20 = new StringBuilder();
            r20.append("notifyEnterUser, masterUid = ");
            r20.append(PartyMasterPresenter.jf(this.a));
            r20.append(",followStatus = ");
            if (r17 == null) goto L32;
            Relation r21 = r17.getRelation();
            if (r21 == null) goto L32;
            r2 = Integer.valueOf(r21.getValue());
        L32:
            r20.append(r2);
            m.l("PartyMasterPresenter", r20.toString(), new Object[0]);
            if (r17 != null) goto L35;
        L37:
            r9 = false;
        L38:
            if (r9 == false) goto L40;
            int r3 = R.string.btn_profile_card_following;
        L41:
            ((IRevenueToolsModulePresenter) this.a.getPresenter(IRevenueToolsModulePresenter.class)).kf(new r0(0, r14, r10, r1.avatar + x1.j(75), PartyMasterPresenter.jf(this.a), 6000, x0.k(r3)));
            return;
        L40:
            r3 = R.string.btn_profile_card_follow;
            goto L41
        L35:
            if (r17.isFollow() != true) goto L37;
        L26:
            r17 = null;
            goto L27
        L18:
            if (r7.intValue() != (-1)) goto L19;
            r13 = x0.k(R.string.tips_party_master_welcome_under_seat);
        L13:
            r7 = null;
            goto L14
        L43:
            return;
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return com.yy.appbase.service.callback.z.a(this);
        }
    }

    public static final class c implements d1.f {
        final /* synthetic */ FoundPartyMasterNotify a;
        final /* synthetic */ PartyMasterPresenter b;

        c(FoundPartyMasterNotify r1, PartyMasterPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r11, int r12) {
            UserInfoKS r9 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
            Intrinsics.checkNotNullExpressionValue(r9, "getService(\n            …nfo(AccountUtil.getUid())");
            FoundPartyMasterNotify r0 = this.a;
            PartyMasterPresenter r1 = this.b;
            String r5 = x0.k(R.string.tips_found_party_master);
            g r3 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
            Long r2 = r0.sender_uid;
            Intrinsics.checkNotNullExpressionValue(r2, "data.sender_uid");
            PureTextMsg r13 = r3.j0(r11, r5, r12, r2.longValue(), r9);
            com.yy.hiyo.channel.cbase.publicscreen.callback.j r14 = ((IPublicScreenModulePresenter) r1.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r14 == null) goto L6;
            r14.b8(r13);
            return;
        }
    }

    static {
        j = new a(null);
    }

    public PartyMasterPresenter() {
        this.i = new com.yy.hiyo.channel.plugins.voiceroom.plugin.common.party.b();
    }

    public static final /* synthetic */ long jf(PartyMasterPresenter r2) {
        return r2.h;
    }

    private final void kf() {
        com.yy.appbase.kvomodule.module.c r0 = (com.yy.appbase.kvomodule.module.c) e.i(com.yy.appbase.kvomodule.module.c.class);
        if (r0 == null) goto L6;
        r0.p(this.h, new b(this));
        return;
    }

    private final void lf() {
        this.i.c(this.h);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.party.a
    public void Cc(@NotNull FoundPartyMasterNotify r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        j r0 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        if (r0 == null) goto L8;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        r1.wd(new c(r3, this));
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        if (getChannel().v() != null) goto L5;
    L14:
        this.i.d(this);
        this.i.b();
        return;
    L5:
        if (getChannel().v().entry != 52) goto L14;
        Object r4 = getChannel().v().extra.get("party_master_uid");
        if ((r4 instanceof Long) == false) goto L9;
        Long r5 = (Long) r4;
    L10:
        if (r5 == null) goto L12;
        long r0 = r5.longValue();
    L13:
        this.h = r0;
        lf();
        kf();
        goto L14
    L12:
        r0 = 0;
        goto L13
    L9:
        r5 = null;
        goto L10
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        Long r0 = null;
        if (r3 == null) goto L5;
        Integer r4 = Integer.valueOf(r3.a);
    L6:
        int r1 = com.yy.appbase.notify.a.H;
        if (r4 != null) goto L10;
        return;
    L10:
        if (r4.intValue() == r1) goto L12;
        return;
    L12:
        if (getChannel().v().entry != 52) goto L22;
        Object r5 = getChannel().v().extra.get("party_master_uid");
        if ((r5 instanceof Long) == false) goto L16;
        r0 = (Long) r5;
    L16:
        if (r0 == null) goto L18;
        long r2 = r0.longValue();
    L19:
        this.h = r2;
        lf();
        kf();
        return;
    L18:
        r2 = 0;
        goto L19
    L22:
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.i.e();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
