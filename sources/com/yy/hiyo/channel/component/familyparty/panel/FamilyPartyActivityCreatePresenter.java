package com.yy.hiyo.channel.component.familyparty.panel;

import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.proto.callback.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.familyparty.ActType;
import net.ihago.money.api.familyparty.CancelPartyReq;
import net.ihago.money.api.familyparty.CancelPartyRes;
import net.ihago.money.api.familyparty.CreatePartyReq;
import net.ihago.money.api.familyparty.CreatePartyRes;
import net.ihago.money.api.familyparty.ECode;
import net.ihago.money.api.familyparty.FamilyPartyConfigReq;
import net.ihago.money.api.familyparty.FamilyPartyConfigRes;
import net.ihago.money.api.familyparty.GetWeeklyPartyTimesReq;
import net.ihago.money.api.familyparty.GetWeeklyPartyTimesRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyPartyActivityCreatePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    private static final a j = null;

    @Nullable
    private FamilyPartyConfigRes h;

    @NotNull
    private final j i;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<CancelPartyRes> {
        final /* synthetic */ FamilyPartyActivityCreatePresenter g;

        b(FamilyPartyActivityCreatePresenter r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CancelPartyRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.g.getMvpContext()).getContext(), R.string.cancel_activity_error);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CancelPartyRes) r1, r2, r4);
        }

        public void x(@NotNull CancelPartyRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            Long r5 = r3.result.errcode;
            long r7 = ECode.OK.getValue();
            if (r5 != null) goto L6;
        L8:
            long r8 = ECode.UnableCancelPrepareAct.getValue();
            if (r5 != null) goto L12;
        L15:
            long r9 = ECode.UnableCancelBeginningAct.getValue();
            if (r5 != null) goto L19;
        L21:
            FragmentActivity r10 = ((com.yy.hiyo.channel.cbase.context.c) this.g.getMvpContext()).getContext();
            int r11 = R.string.cancel_activity_error;
        L14:
            ToastUtils.l(r10, r11);
            return;
        L19:
            if (r5.longValue() != r9) goto L21;
            r10 = ((com.yy.hiyo.channel.cbase.context.c) this.g.getMvpContext()).getContext();
            r11 = R.string.create_activity_error_cancel_beginning_act;
            goto L14
        L12:
            if (r5.longValue() != r8) goto L15;
            r10 = ((com.yy.hiyo.channel.cbase.context.c) this.g.getMvpContext()).getContext();
            r11 = R.string.create_activity_error_cancel_prepare_act;
            goto L14
        L6:
            if (r5.longValue() != r7) goto L8;
            ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.g.getMvpContext()).getContext(), R.string.cancel_activity_success);
            FamilyPartyActivityCreatePresenter.nf(this.g).n7(this.g.ef());
        }
    }

    public static final class c extends k<CreatePartyRes> {
        final /* synthetic */ FamilyPartyActivityCreatePresenter g;

        c(FamilyPartyActivityCreatePresenter r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CreatePartyRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.g.getMvpContext()).getContext(), R.string.create_activity_error);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CreatePartyRes) r1, r2, r4);
        }

        public void x(@NotNull CreatePartyRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.w(r6, r7, r9);
            Long r0 = r6.result.errcode;
            long r1 = ECode.OK.getValue();
            if (r0 != null) goto L6;
        L8:
            FamilyPartyActivityCreatePresenter.mf(this.g, r6, r7, r9);
            return;
        L6:
            if (r0.longValue() != r1) goto L8;
            FamilyPartyActivityCreatePresenter.nf(this.g).n7(this.g.ef());
        }
    }

    public static final class d extends k<FamilyPartyConfigRes> {
        final /* synthetic */ FamilyPartyActivityCreatePresenter g;
        final /* synthetic */ Function1<FamilyPartyConfigRes, Unit> h;

        /* JADX WARN: Multi-variable type inference failed */
        d(FamilyPartyActivityCreatePresenter r1, Function1<? super FamilyPartyConfigRes, Unit> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((FamilyPartyConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((FamilyPartyConfigRes) r1, r2, r4);
        }

        public void x(@NotNull FamilyPartyConfigRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            FamilyPartyActivityCreatePresenter.qf(this.g, r2);
            Function1<FamilyPartyConfigRes, Unit> r4 = this.h;
            if (r4 == null) goto L6;
            r4.invoke(r2);
            return;
        }
    }

    public static final class e extends k<GetWeeklyPartyTimesRes> {
        final /* synthetic */ FamilyPartyActivityCreatePresenter g;

        e(FamilyPartyActivityCreatePresenter r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetWeeklyPartyTimesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetWeeklyPartyTimesRes) r1, r2, r4);
        }

        public void x(@NotNull GetWeeklyPartyTimesRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            FamilyPartyActivityCreatePresenter.nf(this.g).setWeeklyPartyTime(r2);
        }
    }

    public static final class f implements l.f {
        final /* synthetic */ FamilyPartyActivityCreatePresenter a;

        public static final class a implements a0 {
            final /* synthetic */ ArrayList<MyJoinChannelItem> a;
            final /* synthetic */ FamilyPartyActivityCreatePresenter b;

            a(ArrayList<MyJoinChannelItem> r1, FamilyPartyActivityCreatePresenter r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.service.callback.a0
            public void a(int r3, @Nullable String r4, @Nullable String r5) {
                FamilyPartyActivityPanel r6 = FamilyPartyActivityCreatePresenter.nf(this.b);
                AbsChannelWindow r7 = this.b.ef();
                ArrayList<MyJoinChannelItem> r8 = this.a;
                e0 r0 = ((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getChannel();
                Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.channel");
                r6.K3(r7, r8, r0, FamilyPartyActivityCreatePresenter.pf(this.b));
            }

            @Override // com.yy.appbase.service.callback.a0
            public void b(int r9, @Nullable List<UserInfoKS> r10) {
                if (r.f(r10) == true) goto L15;
                Iterator<MyJoinChannelItem> r11 = this.a.iterator();
            L6:
                if (r11.hasNext() == false) goto L15;
                MyJoinChannelItem r0 = r11.next();
                Intrinsics.e(r10);
                Iterator<UserInfoKS> r1 = r10.iterator();
            L9:
                if (r1.hasNext() == false) goto L6;
                UserInfoKS r2 = r1.next();
                if (r2 == null) goto L9;
                if (r0.ownerUid != r2.uid) goto L9;
                r0.channelAvatar = r2.avatar;
            L15:
                FamilyPartyActivityPanel r12 = FamilyPartyActivityCreatePresenter.nf(this.b);
                AbsChannelWindow r13 = this.b.ef();
                ArrayList<MyJoinChannelItem> r3 = this.a;
                e0 r4 = ((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getChannel();
                Intrinsics.checkNotNullExpressionValue(r4, "mvpContext.channel");
                r12.K3(r13, r3, r4, FamilyPartyActivityCreatePresenter.pf(this.b));
            }

            @Override // com.yy.appbase.service.callback.a0
            public /* synthetic */ int id() {
                return z.a(this);
            }
        }

        f(FamilyPartyActivityCreatePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r1, @Nullable Exception r2) {
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@Nullable ArrayList<MyJoinChannelItem> r6) {
            if (r.f(r6) == true) goto L11;
            ArrayList r0 = new ArrayList();
            Intrinsics.e(r6);
            Iterator<MyJoinChannelItem> r1 = r6.iterator();
        L6:
            if (r1.hasNext() == false) goto L10;
            MyJoinChannelItem r2 = r1.next();
            if (r0.contains(Long.valueOf(r2.ownerUid)) == true) goto L6;
            r0.add(Long.valueOf(r2.ownerUid));
            goto L6
        L10:
            ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r0, new a(r6, this.a));
            return;
        L11:
            FamilyPartyActivityPanel r3 = FamilyPartyActivityCreatePresenter.nf(this.a);
            AbsChannelWindow r4 = this.a.ef();
            e0 r5 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getChannel();
            Intrinsics.checkNotNullExpressionValue(r5, "mvpContext.channel");
            r3.K3(r4, r6, r5, FamilyPartyActivityCreatePresenter.pf(this.a));
        }
    }

    static {
        j = new a(null);
    }

    public FamilyPartyActivityCreatePresenter() {
        this.i = kotlin.k.b(new FamilyPartyActivityCreatePresenter$mConfigurePanel$2(this));
    }

    public static /* synthetic */ Boolean jf(MyJoinChannelItem r0) {
        return yf(r0);
    }

    public static final /* synthetic */ void kf(FamilyPartyActivityCreatePresenter r0, String r1) {
        r0.rf(r1);
    }

    public static final /* synthetic */ void lf(FamilyPartyActivityCreatePresenter r0, com.yy.hiyo.channel.component.familyparty.panel.a r1) {
        r0.sf(r1);
    }

    public static final /* synthetic */ void mf(FamilyPartyActivityCreatePresenter r0, CreatePartyRes r1, long r2, String r4) {
        r0.tf(r1, r2, r4);
    }

    public static final /* synthetic */ FamilyPartyActivityPanel nf(FamilyPartyActivityCreatePresenter r0) {
        return r0.uf();
    }

    public static final /* synthetic */ FamilyPartyConfigRes pf(FamilyPartyActivityCreatePresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void qf(FamilyPartyActivityCreatePresenter r0, FamilyPartyConfigRes r1) {
        r0.h = r1;
    }

    private final void rf(String r3) {
        CancelPartyReq r4 = new CancelPartyReq.Builder().act_id(r3).build();
        com.yy.hiyo.proto.r.o().H(r4, new b(this));
        com.yy.hiyo.channel.base.service.familypartyactivity.b.a.d();
    }

    private final void sf(com.yy.hiyo.channel.component.familyparty.panel.a r6) {
        CreatePartyReq.Builder r0 = new CreatePartyReq.Builder().name(r6.g()).desc(r6.b());
        MyJoinChannelItem r1 = r6.e();
        if (r1 == null) goto L5;
        String r2 = r1.cid;
    L6:
        long r3 = 1000;
        com.yy.hiyo.proto.r.o().H(r0.cid(r2).start_at(Long.valueOf(r6.f() / r3)).end_at(Long.valueOf(r6.c() / r3)).is_notify_all_members(Boolean.valueOf(r6.d())).type(Long.valueOf(ActType.ActTypeParty.getValue())).build(), new c(this));
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void tf(CreatePartyRes r3, long r4, String r6) {
        Long r5 = r3.result.errcode;
        long r7 = ECode.IllegalPartyName.getValue();
        if (r5 != null) goto L6;
    L9:
        long r8 = ECode.RoomIsBooked.getValue();
        if (r5 != null) goto L13;
    L15:
        long r9 = ECode.IllegalPartyDuration.getValue();
        if (r5 != null) goto L19;
    L21:
        long r10 = ECode.IllegalPartyDesc.getValue();
        if (r5 != null) goto L25;
    L27:
        long r11 = ECode.IllegalRoomOwner.getValue();
        if (r5 != null) goto L31;
    L33:
        long r12 = ECode.PartyConflict.getValue();
        if (r5 != null) goto L37;
    L39:
        long r13 = ECode.ExceededMonthlyTimes.getValue();
        if (r5 != null) goto L43;
    L45:
        long r14 = ECode.IllegalPartyTime.getValue();
        if (r5 != null) goto L49;
    L51:
        long r15 = ECode.FamilyNotFound.getValue();
        if (r5 != null) goto L55;
    L57:
        long r16 = ECode.PartyCreateFrozen.getValue();
        if (r5 != null) goto L61;
    L63:
        FragmentActivity r17 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        int r18 = R.string.create_activity_error;
    L8:
        ToastUtils.l(r17, r18);
        return;
    L61:
        if (r5.longValue() != r16) goto L63;
        r17 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        r18 = R.string.tips_family_party_create_frozen;
        goto L8
    L55:
        if (r5.longValue() != r15) goto L57;
        r17 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        r18 = R.string.tips_family_party_create_not_exist;
        goto L8
    L49:
        if (r5.longValue() != r14) goto L51;
        r17 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        r18 = R.string.tips_family_party_time_later_current;
        goto L8
    L43:
        if (r5.longValue() != r13) goto L45;
        r17 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        r18 = R.string.create_activity_error_exceeded_monthly_time;
        goto L8
    L37:
        if (r5.longValue() != r12) goto L39;
        r17 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        r18 = R.string.create_activity_error_party_conflict;
        goto L8
    L31:
        if (r5.longValue() != r11) goto L33;
        r17 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        r18 = R.string.create_activity_error_room_owner;
        goto L8
    L25:
        if (r5.longValue() != r10) goto L27;
        r17 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        r18 = R.string.create_activity_error_illegal_desc;
        goto L8
    L19:
        if (r5.longValue() != r9) goto L21;
        r17 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        r18 = R.string.create_activity_error_illegal_duration;
        goto L8
    L13:
        if (r5.longValue() != r8) goto L15;
        r17 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        r18 = R.string.create_activity_error_room_is_book;
        goto L8
    L6:
        if (r5.longValue() != r7) goto L9;
        r17 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        r18 = R.string.create_activity_error_illegal_name;
        goto L8
    }

    private final FamilyPartyActivityPanel uf() {
        return (FamilyPartyActivityPanel) this.i.getValue();
    }

    private final void wf() {
        GetWeeklyPartyTimesReq r0 = new GetWeeklyPartyTimesReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r0, new e(this));
    }

    private static final Boolean yf(MyJoinChannelItem r4) {
        boolean r0 = false;
        if (r4 == null) goto L9;
        ChannelPluginData r2 = r4.mPluginData;
        if (r2 == null) goto L9;
        if (r2.mode != 1) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == true) goto L31;
        if (r4 == null) goto L16;
        ChannelUser r5 = r4.myRoleData;
        if (r5 == null) goto L16;
        Integer r6 = Integer.valueOf(r5.roleType);
    L18:
        if (r6 == null) goto L24;
        if (r6.intValue() != 10) goto L24;
    L22:
        r0 = true;
    L30:
        return Boolean.valueOf(r0);
    L24:
        if (r6 == null) goto L30;
        if (r6.intValue() != 15) goto L30;
    L16:
        r6 = null;
        goto L18
    L31:
        return Boolean.FALSE;
    L9:
        r3 = false;
        goto L10
    }

    public final void vf(@Nullable Function1<? super FamilyPartyConfigRes, Unit> r4) {
        FamilyPartyConfigReq r0 = new FamilyPartyConfigReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r0, new d(this, r4));
    }

    public final void xf() {
        bf().E();
        ((l) ServiceManagerProxy.getService(l.class)).zu(new f(this), false, new com.yy.hiyo.channel.component.familyparty.panel.b());
        wf();
    }
}
