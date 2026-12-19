package com.yy.hiyo.channel.component.profile.honor;

import androidx.lifecycle.t;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.bean.h0;
import com.yy.hiyo.channel.base.bean.u1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.medal.MedalNotify;
import net.ihago.money.api.noble.NobleBroadCastURI;
import net.ihago.money.api.noble.NobleNotify;
import net.ihago.money.api.nobleprize.GetUserCardBgReq;
import net.ihago.money.api.nobleprize.GetUserCardBgRes;
import net.ihago.money.api.paylevel.PayLevelBroadCastURI;
import net.ihago.money.api.paylevel.PayLevelNotify;
import net.ihago.money.api.usercard.ECardType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class HonorPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a l = null;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final com.yy.hiyo.mvp.base.j.a<MedalNotify> i;

    @NotNull
    private b j;

    @NotNull
    private c k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.proto.callback.f<NobleNotify> {
        b() {
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull NobleNotify r13) {
            Intrinsics.checkNotNullParameter(r13, "notify");
            com.yy.base.logger.m.l("HonorPresenter", "uri =" + r13.uri, new Object[0]);
            if (r13.uri != NobleBroadCastURI.URINobleChangeNotify) goto L38;
            Long r1 = r13.change.uid;
            long r2 = com.yy.appbase.account.b.n();
            if (r1 != null) goto L8;
            return;
        L8:
            if (r1.longValue() != r2) goto L39;
            c0 r3 = ServiceManagerProxy.d();
            if (r3 == null) goto L14;
            com.yy.hiyo.channel.base.service.l r4 = (com.yy.hiyo.channel.base.service.l) r3.U(com.yy.hiyo.channel.base.service.l.class);
            if (r4 == null) goto L14;
            t<List<u1>> r5 = r4.gt();
        L15:
            ArrayList r6 = new ArrayList();
            if (r5 == null) goto L26;
            List<u1> r7 = r5.f();
            if (r7 == null) goto L26;
            Iterator<T> r8 = r7.iterator();
        L21:
            if (r8.hasNext() == false) goto L26;
            u1 r9 = (u1) r8.next();
            if (r9.b() == ECardType.CARD_TYPE_NOBLE.getValue()) goto L24;
            r6.add(r9);
            goto L21
        L24:
            r6.add(new u1(r9.b(), (int) r13.change.vip_level.longValue(), "", "", r13.change.sub_type));
        L26:
            c0 r14 = ServiceManagerProxy.d();
            if (r14 == null) goto L40;
            com.yy.hiyo.channel.base.service.l r15 = (com.yy.hiyo.channel.base.service.l) r14.U(com.yy.hiyo.channel.base.service.l.class);
            if (r15 == null) goto L41;
            r15.xy(r6);
            return;
        L41:
            return;
        L40:
            return;
        L14:
            r5 = null;
            goto L15
        L39:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.noble";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((NobleNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.proto.callback.f<PayLevelNotify> {
        c() {
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull PayLevelNotify r13) {
            Intrinsics.checkNotNullParameter(r13, "notify");
            if (r13.uri != PayLevelBroadCastURI.URIPayLevelChangeNotify) goto L38;
            Long r1 = r13.change.uid;
            long r2 = com.yy.appbase.account.b.n();
            if (r1 != null) goto L8;
            return;
        L8:
            if (r1.longValue() != r2) goto L39;
            c0 r3 = ServiceManagerProxy.d();
            if (r3 == null) goto L14;
            com.yy.hiyo.channel.base.service.l r4 = (com.yy.hiyo.channel.base.service.l) r3.U(com.yy.hiyo.channel.base.service.l.class);
            if (r4 == null) goto L14;
            t<List<u1>> r5 = r4.gt();
        L15:
            ArrayList r6 = new ArrayList();
            if (r5 == null) goto L26;
            List<u1> r7 = r5.f();
            if (r7 == null) goto L26;
            Iterator<T> r8 = r7.iterator();
        L21:
            if (r8.hasNext() == false) goto L26;
            u1 r9 = (u1) r8.next();
            if (r9.b() == ECardType.CARD_TYPE_PAY_LEVEL.getValue()) goto L24;
            r6.add(r9);
            goto L21
        L24:
            r6.add(new u1(r9.b(), (int) r13.change.vip_level.longValue(), "", "", r13.change.sub_type));
        L26:
            c0 r14 = ServiceManagerProxy.d();
            if (r14 == null) goto L40;
            com.yy.hiyo.channel.base.service.l r15 = (com.yy.hiyo.channel.base.service.l) r14.U(com.yy.hiyo.channel.base.service.l.class);
            if (r15 == null) goto L41;
            r15.xy(r6);
            return;
        L41:
            return;
        L40:
            return;
        L14:
            r5 = null;
            goto L15
        L39:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.paylevel";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((PayLevelNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<GetUserCardBgRes> {
        final /* synthetic */ com.yy.appbase.callback.b<com.yy.hiyo.channel.component.profile.profilecard.b> g;

        d(com.yy.appbase.callback.b<com.yy.hiyo.channel.component.profile.profilecard.b> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetUserCardBgRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.appbase.callback.b<com.yy.hiyo.channel.component.profile.profilecard.b> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetUserCardBgRes) r1, r2, r4);
        }

        public void x(@NotNull GetUserCardBgRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            if (r.u(r5) == false) goto L8;
            com.yy.appbase.callback.b<com.yy.hiyo.channel.component.profile.profilecard.b> r6 = this.g;
            if (r6 == null) goto L9;
            Boolean r8 = r4.has;
            Intrinsics.checkNotNullExpressionValue(r8, "res.has");
            boolean r9 = r8.booleanValue();
            Integer r0 = r4.prize_id;
            Intrinsics.checkNotNullExpressionValue(r0, "res.prize_id");
            int r1 = r0.intValue();
            String r2 = r4.bg_url_head;
            Intrinsics.checkNotNullExpressionValue(r2, "res.bg_url_head");
            String r10 = r4.bg_url_body;
            Intrinsics.checkNotNullExpressionValue(r10, "res.bg_url_body");
            r6.O1(new com.yy.hiyo.channel.component.profile.profilecard.b(r9, r1, r2, r10), new Object[0]);
            return;
        L9:
            return;
        }
    }

    static {
        l = new a(null);
    }

    public HonorPresenter() {
        this.h = kotlin.k.b(HonorPresenter$mRoomHonorNotifyDispatchService$2.INSTANCE);
        this.i = new l();
        this.j = new b();
        this.k = new c();
    }

    public static /* synthetic */ void jf(MedalNotify r0) {
        mf(r0);
    }

    private final m lf() {
        return (m) this.h.getValue();
    }

    private static final void mf(MedalNotify r9) {
        if (r9 != null) goto L7;
        com.yy.base.featurelog.d.b("FTHonor", "onHandleNotify notify null", new Object[0]);
        return;
    L7:
        if (r9.header.__isDefaultInstance() == false) goto L11;
        com.yy.base.featurelog.d.b("FTHonor", "onHandleNotify header null", new Object[0]);
        return;
    L11:
        if (r9.medal_updated.__isDefaultInstance() == false) goto L14;
        com.yy.base.featurelog.d.b("FTHonor", "receive medal null", new Object[0]);
        return;
    L14:
        Long r2 = r9.medal_updated.uid;
        long r4 = com.yy.appbase.account.b.n();
        if (r2 != null) goto L18;
    L19:
        com.yy.base.featurelog.d.b("FTHonor", "receive Medal notify not self:%s, self:%s", new Object[]{r9.medal_updated.uid, Long.valueOf(com.yy.appbase.account.b.n())});
        return;
    L18:
        if (r2.longValue() != r4) goto L19;
        List<Integer> r10 = r9.medal_updated.medal_ids;
        com.yy.base.featurelog.d.b("FTHonor", "receive medal %s", new Object[]{r10});
        if (r10 != null) goto L25;
        com.yy.base.featurelog.d.b("FTHonor", "receive medal null", new Object[0]);
        return;
    L25:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L31;
        com.yy.hiyo.channel.base.service.l r1 = (com.yy.hiyo.channel.base.service.l) r0.U(com.yy.hiyo.channel.base.service.l.class);
        if (r1 == null) goto L32;
        r1.uH(r10);
        return;
    L32:
        return;
    }

    private final void nf() {
        r.o().B(this.j);
        r.o().B(this.k);
        lf().a(this.i);
        r.o().B(lf());
    }

    private final void qf() {
        r.o().S(this.j);
        r.o().S(this.k);
        r.o().S(lf());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r9, "page");
        super.Fc(r9, r10);
        if (r10 == true) goto L15;
        nf();
        c0 r11 = ServiceManagerProxy.d();
        if (r11 == null) goto L9;
        com.yy.hiyo.channel.base.service.l r1 = (com.yy.hiyo.channel.base.service.l) r11.U(com.yy.hiyo.channel.base.service.l.class);
        if (r1 == null) goto L9;
        com.yy.hiyo.channel.base.service.l.a.a(r1, com.yy.appbase.account.b.n(), UserTagLocation.LOCATION_MSG_APP.getLocation(), null, 4, null);
    L9:
        c0 r12 = ServiceManagerProxy.d();
        if (r12 == null) goto L16;
        com.yy.hiyo.channel.base.service.l r13 = (com.yy.hiyo.channel.base.service.l) r12.U(com.yy.hiyo.channel.base.service.l.class);
        if (r13 == null) goto L17;
        r13.sJ(com.yy.appbase.account.b.n());
        return;
    L17:
        return;
    L16:
        return;
    }

    @Nullable
    public final List<com.yy.hiyo.channel.cbase.publicscreen.b> kf(@Nullable List<Integer> r5) {
        if (r5 != null) goto L5;
        com.yy.base.featurelog.d.b("FTHonor", "getHonorChatBeanList null", new Object[0]);
        return null;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<Integer> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L15;
        int r1 = r6.next().intValue();
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L7;
        com.yy.hiyo.channel.base.service.l r3 = (com.yy.hiyo.channel.base.service.l) r2.U(com.yy.hiyo.channel.base.service.l.class);
        if (r3 == null) goto L7;
        h0 r4 = r3.Si(r1);
        if (r4 == null) goto L7;
        com.yy.hiyo.channel.cbase.publicscreen.b r7 = new com.yy.hiyo.channel.cbase.publicscreen.b();
        r7.g(r4.d());
        r7.i(r4.g());
        r7.j(r4.h());
        r7.f(r4.c());
        r7.h(r4.e());
        r0.add(r7);
        goto L7
    L15:
        return r0;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        qf();
    }

    public final void pf(long r2, @Nullable com.yy.appbase.callback.b<com.yy.hiyo.channel.component.profile.profilecard.b> r4) {
        GetUserCardBgReq r3 = new GetUserCardBgReq(Long.valueOf(r2)).newBuilder().build();
        r.o().M(r3, new d(r4));
    }
}
