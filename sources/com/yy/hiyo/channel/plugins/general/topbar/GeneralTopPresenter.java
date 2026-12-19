package com.yy.hiyo.channel.plugins.general.topbar;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.BbsNoticeDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.o;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.v;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.a0;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.certification.CertificationItem;
import com.yy.hiyo.channel.base.service.f1;
import com.yy.hiyo.channel.base.service.g0;
import com.yy.hiyo.channel.base.service.i0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.family.base.component.FamilyBadgeView;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.base.s;
import com.yy.hiyo.channel.plugins.general.family.FamilyOfficialPresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.GameOpenChannelPresenter;
import com.yy.hiyo.channel.plugins.general.party.entrance.PartyEntrancePresenterV2;
import com.yy.hiyo.channel.v2;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.FamilyLvConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GeneralTopPresenter extends TopPresenter {

    @NotNull
    private final g A;

    @NotNull
    private final com.yy.hiyo.channel.base.callback.h B;

    @NotNull
    private final t C;

    @NotNull
    private final j D;
    private List<? extends com.yy.hiyo.channel.component.setting.manager.redpoint.f> E;

    @NotNull
    private final Runnable F;
    private boolean z;

    @SourceDebugExtension
    public static final class a implements com.yy.appbase.callback.b<com.yy.hiyo.channel.plugins.family.base.c> {
        final /* synthetic */ GeneralTopPresenter a;

        a(GeneralTopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.plugins.family.base.c r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@NotNull com.yy.hiyo.channel.plugins.family.base.c r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2.m() == false) goto L5;
            s r4 = new s(this.a.e());
            r4.f("4");
            r4.d(true);
            ((n) ServiceManagerProxy.getService(n.class)).Gp(r4);
            return;
        L5:
            GeneralTopPresenter.Fg(this.a);
        }
    }

    public static final class b extends com.yy.appbase.callback.a<com.yy.hiyo.channel.plugins.family.base.c> {
        final /* synthetic */ GeneralTopPresenter a;

        public static final class a implements i0 {
            final /* synthetic */ com.yy.hiyo.channel.plugins.family.base.c a;
            final /* synthetic */ GeneralTopPresenter b;

            a(com.yy.hiyo.channel.plugins.family.base.c r1, GeneralTopPresenter r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.a
            public void a(int r4, @NotNull String r5) {
                Intrinsics.checkNotNullParameter(r5, "errorMsg");
                m.d(com.yy.appbase.extensions.b.a(this), "getFamilyByUid error errcode:" + r4 + ", msg:" + r5, new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.service.i0
            public void c(@NotNull a0 r5) {
                Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
                if (this.a.m() == false) goto L12;
                com.yy.hiyo.channel.component.topbar.g r6 = GeneralTopPresenter.Dg(this.b);
                if (r6 == null) goto L17;
                View r7 = r6.getTopContentView();
                if (r7 == null) goto L18;
                FamilyBadgeView r8 = (FamilyBadgeView) r7.findViewById(R.id.ivFamilyBadge);
                if (r8 == null) goto L19;
                com.yy.hiyo.channel.plugins.family.base.c r0 = this.a;
                r8.setSource("4");
                FamilyBadgeView.k(r8, r0, false, 2, null);
                return;
            L19:
                return;
            L18:
                return;
            L17:
                return;
            L12:
                if (this.b.getChannel().E3().k0().getFuncScore() == false) goto L21;
                g0 r1 = ((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getChannel().E3();
                Integer r9 = r5.a().lv;
                Intrinsics.checkNotNullExpressionValue(r9, "data.familyInfo.lv");
                androidx.lifecycle.t<FamilyLvConf> r10 = r1.wf(r9.intValue());
                com.yy.hiyo.channel.component.topbar.g r2 = GeneralTopPresenter.Dg(this.b);
                if (r2 == null) goto L22;
                r2.y7(r10);
                return;
            L22:
                return;
            }
        }

        b(GeneralTopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((com.yy.hiyo.channel.plugins.family.base.c) r1, r2);
        }

        public void a(@NotNull com.yy.hiyo.channel.plugins.family.base.c r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r4, "familyInfo");
            Intrinsics.checkNotNullParameter(r5, "ext");
            ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getChannel().E3().gd(this.a.e(), new a(r4, this.a));
        }
    }

    public static final class c implements com.yy.appbase.common.f<com.yy.hiyo.channel.service.post.bean.a> {
        final /* synthetic */ GeneralTopPresenter a;

        c(GeneralTopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        }

        public void b(@Nullable com.yy.hiyo.channel.service.post.bean.a r2) {
            if (r2 == null) goto L5;
            this.a.Ze().dynamicInfo.newPostCount.q(Integer.valueOf(r2.a()));
            return;
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.channel.service.post.bean.a r1) {
            b(r1);
        }
    }

    public static final class d extends com.yy.appbase.callback.a<CertificationItem> {
        final /* synthetic */ GeneralTopPresenter a;

        d(GeneralTopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((CertificationItem) r1, r2);
        }

        public void a(@NotNull CertificationItem r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.hiyo.channel.component.topbar.g r4 = GeneralTopPresenter.Dg(this.a);
            if ((r4 instanceof com.yy.hiyo.channel.plugins.general.topbar.f) == false) goto L5;
            com.yy.hiyo.channel.plugins.general.topbar.f r5 = (com.yy.hiyo.channel.plugins.general.topbar.f) r4;
        L6:
            if (r5 == null) goto L9;
            r5.setTagIcon(r2.getTagIcon());
            return;
        L9:
            return;
        L5:
            r5 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ Function1 a;

        public e(Function1 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L6;
            r0.d(o.class, new f(this.a));
            return;
        }
    }

    static final class f<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1<Integer, Unit> a;

        @SourceDebugExtension
        static final class a<T> implements com.yy.appbase.data.j.l {
            final /* synthetic */ Function1<Integer, Unit> a;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.general.topbar.GeneralTopPresenter$f$a$a, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class RunnableC1587a implements Runnable {
                final /* synthetic */ Function1 a;
                final /* synthetic */ int b;

                public RunnableC1587a(Function1 r1, int r2) {
                    this.a = r1;
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Function1 r0 = this.a;
                    int r1 = this.b;
                    if (r1 > 0) goto L6;
                    r1 = -1;
                L6:
                    r0.invoke(Integer.valueOf(r1));
                }
            }

            @SourceDebugExtension
            public static final class b<T> implements Comparator {
                public b() {
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T r3, T r4) {
                    return kotlin.comparisons.a.d(Long.valueOf(((BbsNoticeDBBean) r3).H()), Long.valueOf(((BbsNoticeDBBean) r4).H()));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(Function1<? super Integer, Unit> r1) {
                this.a = r1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.yy.appbase.data.j.l
            public final void a(ArrayList<Object> r8) {
                long r0 = d1.n("main__DISCOVER_TOP_RIGHT_NOTICE_AT", -1);
                List r9 = r8;
                if (r8 != null) goto L5;
                r9 = r.m();
            L5:
                ArrayList r2 = new ArrayList();
                Iterator<T> r10 = r9.iterator();
            L7:
                if (r10.hasNext() == false) goto L14;
                T r3 = r10.next();
                if ((r3 instanceof BbsNoticeDBBean) == false) goto L11;
                BbsNoticeDBBean r4 = (BbsNoticeDBBean) r3;
            L12:
                if (r4 == null) goto L7;
                r2.add(r4);
                goto L7
            L11:
                r4 = null;
                goto L12
            L14:
                ArrayList r11 = new ArrayList();
                Iterator<T> r5 = r2.iterator();
            L16:
                if (r5.hasNext() == false) goto L25;
                T r6 = r5.next();
                BbsNoticeDBBean r7 = (BbsNoticeDBBean) r6;
                if (r7.R() == false) goto L20;
            L22:
                boolean r12 = false;
            L23:
                if (r12 == false) goto L16;
                r11.add(r6);
                goto L16
            L20:
                if (r7.H() <= r0) goto L22;
                r12 = true;
                goto L23
            L25:
                int r13 = r.J0(r11, new b()).size();
                u.X(new RunnableC1587a(this.a, r13), 0);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        f(Function1<? super Integer, Unit> r1) {
            this.a = r1;
        }

        public final void a(o r3) {
            com.yy.appbase.data.j r4 = r3.Pk(BbsNoticeDBBean.class);
            if (r4 == null) goto L6;
            r4.F(new a(this.a));
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((o) r1);
        }
    }

    public static final class g implements com.yy.hiyo.channel.component.topbar.a {
        final /* synthetic */ GeneralTopPresenter a;

        g(GeneralTopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void a() {
            this.a.rg();
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void b() {
            this.a.Jf();
            com.yy.hiyo.channel.cbase.channelhiido.a.a.l4("1");
            Integer r0 = this.a.Ze().dynamicInfo.newPostCount.f();
            if (r0 == null) goto L8;
            GeneralTopPresenter r1 = this.a;
            if (r0.intValue() <= 0) goto L9;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "channel_post_update_click").p("room_id", r1.e()));
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void c() {
            GeneralTopPresenter.Gg(this.a);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void clickBack() {
            this.a.Ef();
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void d() {
            GeneralTopPresenter.Eg(this.a);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void e() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.i(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void f() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.a(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void g(@NotNull String r1) {
            com.yy.hiyo.channel.component.topbar.a.C1373a.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void h() {
            this.a.eg();
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void i() {
            GeneralTopPresenter r0 = this.a;
            boolean r1 = GeneralTopPresenter.Hg(r0, r0.getChannel().t3().d4());
            Bundle r2 = new Bundle();
            r2.putBoolean("is_show_join", r1);
            Message r3 = Message.obtain();
            r3.what = com.yy.appbase.a.C0726a.c;
            r3.arg1 = this.a.getChannel().t3().d4();
            r3.arg2 = 0;
            r3.obj = this.a.Ze();
            r3.setData(r2);
            v.r().v(r3);
            this.a.Ze().dynamicInfo.newPostCount.q(0);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void j() {
            Message r0 = Message.obtain();
            r0.what = com.yy.hiyo.channel.b.g;
            r0.obj = new DiscoveryChannelParams(DiscoveryChannelParams.From.CRAWLER_GROUP_TOP_BAR);
            v.r().v(r0);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "more_groups_in_click"));
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void k() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.f(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void l() {
            this.a.Jf();
            com.yy.hiyo.channel.cbase.channelhiido.a.a.l4("1");
            Integer r0 = this.a.Ze().dynamicInfo.newPostCount.f();
            if (r0 == null) goto L8;
            GeneralTopPresenter r1 = this.a;
            if (r0.intValue() <= 0) goto L9;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "channel_post_update_click").p("room_id", r1.e()));
            return;
        L9:
            return;
        }
    }

    @SourceDebugExtension
    public static final class h implements y.c {
        final /* synthetic */ GeneralTopPresenter a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ ChannelDetailInfo a;
            final /* synthetic */ GeneralTopPresenter b;

            public a(ChannelDetailInfo r1, GeneralTopPresenter r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a == null) goto L15;
                ChannelDetailInfo r0 = this.b.Ze();
                Integer r1 = null;
                if (r0 == null) goto L7;
                ChannelInfo r2 = r0.baseInfo;
            L8:
                if (r2 == null) goto L16;
                ChannelInfo r3 = this.a.baseInfo;
                if (r3 == null) goto L13;
                r1 = Integer.valueOf(r3.postOperRole);
            L13:
                r2.postOperRole = r1.intValue();
                return;
            L16:
                return;
            L7:
                r2 = null;
                goto L8
            }
        }

        h(GeneralTopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            m.l(com.yy.appbase.extensions.b.a(this), "updateChannelInfoFromServer error:%s", new Object[]{Integer.valueOf(r2)});
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r3, @Nullable ChannelDetailInfo r4) {
            m.l(com.yy.appbase.extensions.b.a(this), "updateChannelInfoFromServer success", new Object[0]);
            u.X(new a(r4, this.a), 0);
        }
    }

    public static final class i implements com.yy.hiyo.channel.base.service.d1.i {
        final /* synthetic */ GeneralTopPresenter a;

        i(GeneralTopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void a(@Nullable com.yy.hiyo.channel.base.service.j r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r4, long r5, @Nullable List<ChannelUser> r7) {
            String r6 = com.yy.appbase.extensions.b.a(this);
            StringBuilder r0 = new StringBuilder();
            r0.append("updateRoomName:");
            if (r7 == null) goto L5;
            Long r8 = Long.valueOf(r7.size());
        L6:
            r0.append(r8);
            r0.append(" total:");
            r0.append(r5);
            m.l(r6, r0.toString(), new Object[0]);
            GeneralTopPresenter.Ig(this.a, r5);
            return;
        L5:
            r8 = null;
            goto L6
        }
    }

    public static final class j implements com.yy.hiyo.channel.base.service.d1.m {
        final /* synthetic */ GeneralTopPresenter a;

        j(GeneralTopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public void onMemberListChanged(@Nullable String r4, @Nullable ArrayList<ChannelUser> r5) {
            String r6 = com.yy.appbase.extensions.b.a(this);
            StringBuilder r0 = new StringBuilder();
            r0.append("onMemberListChanged count:");
            if (r5 == null) goto L5;
            Long r1 = Long.valueOf(r5.size());
        L6:
            r0.append(r1);
            r0.append(' ');
            m.l(r6, r0.toString(), new Object[0]);
            GeneralTopPresenter r7 = this.a;
            if (r5 == null) goto L9;
            long r2 = r5.size();
        L10:
            GeneralTopPresenter.Ig(r7, r2);
            return;
        L9:
            r2 = 0;
            goto L10
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public /* synthetic */ void onMyRoleChanged(String r1, int r2) {
            f1.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public /* synthetic */ void onRoleChanged(String r1, long r2, int r4) {
            f1.c(this, r1, r2, r4);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public /* synthetic */ void onSpeakBanned(long r1, boolean r3) {
            f1.d(this, r1, r3);
        }
    }

    public GeneralTopPresenter() {
        this.A = new g(this);
        this.B = new com.yy.hiyo.channel.plugins.general.topbar.a(this);
        this.C = new com.yy.hiyo.channel.plugins.general.topbar.b(this);
        this.D = new j(this);
        this.F = new com.yy.hiyo.channel.plugins.general.topbar.c(this);
    }

    public static /* synthetic */ void Ag(GeneralTopPresenter r0, com.yy.framework.core.y r1) {
        Ug(r0, r1);
    }

    public static /* synthetic */ void Bg(GeneralTopPresenter r0) {
        Ng(r0);
    }

    public static /* synthetic */ void Cg(GeneralTopPresenter r0, String r1, q r2) {
        Sg(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.topbar.g Dg(GeneralTopPresenter r0) {
        return r0.yf();
    }

    public static final /* synthetic */ void Eg(GeneralTopPresenter r0) {
        r0.Gf();
    }

    public static final /* synthetic */ void Fg(GeneralTopPresenter r0) {
        super.Jf();
    }

    public static final /* synthetic */ void Gg(GeneralTopPresenter r0) {
        r0.Lf();
    }

    public static final /* synthetic */ boolean Hg(GeneralTopPresenter r0, int r1) {
        return r0.Uf(r1);
    }

    public static final /* synthetic */ void Ig(GeneralTopPresenter r0, long r1) {
        r0.Zg(r1);
    }

    private final void Jg() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        List<? extends com.yy.hiyo.channel.component.setting.manager.redpoint.f> r0 = this.E;
        if (r0 != null) goto L8;
        Intrinsics.x("mSettingPageRedPointHandlerChain");
        r0 = null;
    L8:
        Iterator<? extends com.yy.hiyo.channel.component.setting.manager.redpoint.f> r1 = r0.iterator();
    L9:
        boolean r2 = true;
        if (r1.hasNext() == false) goto L14;
        if (r1.next().a() == false) goto L9;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L17;
        z.i().p(com.yy.appbase.notify.a.R, this.C);
    L17:
        com.yy.hiyo.channel.component.topbar.g r4 = yf();
        if (r4 == null) goto L29;
        if (r3 == false) goto L21;
    L24:
        r4.setSettingPageRedPoint(r2);
        return;
    L21:
        if (this.z == true) goto L24;
        r2 = false;
        goto L24
    L29:
        return;
    L14:
        r3 = false;
        goto L15
    }

    private final void L() {
        if (((GameOpenChannelPresenter) getPresenter(GameOpenChannelPresenter.class)).jf() == false) goto L5;
        return;
    L5:
        Rg(new GeneralTopPresenter$checkUnReadNotice$1(this));
    }

    private static final void Ng(GeneralTopPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l(com.yy.appbase.extensions.b.a(r3), "hidePostNotice task run!", new Object[0]);
        r3.Of();
    }

    private final void Og() {
        if (Ze().baseInfo.isFamily() == false) goto L6;
        ((n) ServiceManagerProxy.getService(n.class)).H0(e(), new b(this));
        return;
    }

    private final void Pg() {
        this.E = r.p(new com.yy.hiyo.channel.component.setting.manager.redpoint.a[]{new com.yy.hiyo.channel.component.setting.manager.redpoint.b(getChannel()), new com.yy.hiyo.channel.component.setting.manager.redpoint.d(getChannel()), new com.yy.hiyo.channel.component.setting.manager.redpoint.c(getChannel())});
    }

    private final void Rg(Function1<? super Integer, Unit> r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new e(r5), 0, r0.a());
    }

    private static final void Sg(final GeneralTopPresenter r4, String r5, q r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        int r7 = r6.b;
        if (r7 != q.b.F) goto L12;
        if (r6.c.I.applyerUid == com.yy.appbase.account.b.n()) goto L7;
        return;
    L7:
        if (r6.c.I.accept == true) goto L20;
        com.yy.hiyo.channel.component.topbar.g r8 = r4.yf();
        if (r8 == null) goto L21;
        r8.T7();
        return;
    L21:
        return;
    L20:
        return;
    L12:
        if (r7 != q.b.P) goto L23;
        NotifyDataDefine.ChannelNewMember r9 = r6.c.S;
        if (r9 != null) goto L16;
        return;
    L16:
        if (r9.memberID != com.yy.appbase.account.b.n()) goto L25;
        u.X(com.yy.hiyo.mvp.base.callback.n.f(r4, new com.yy.hiyo.channel.plugins.general.topbar.d(r4)), 1000);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_user_pop_msg_send"));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "greet_guide_show"));
        return;
    L25:
        return;
    }

    private static final void Tg(GeneralTopPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((IPublicScreenModulePresenter) r1.getPresenter(IPublicScreenModulePresenter.class)).xf();
    }

    private static final void Ug(GeneralTopPresenter r5, com.yy.framework.core.y r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        int r7 = r6.a;
        if (r7 != com.yy.appbase.notify.a.R) goto L6;
        r5.Jg();
        return;
    L6:
        if (r7 != com.yy.appbase.notify.a.r0) goto L11;
        com.yy.hiyo.channel.component.topbar.g r8 = r5.yf();
        if (r8 == null) goto L24;
        r8.b2();
        return;
    L24:
        return;
    L11:
        if (r7 != com.yy.appbase.notify.a.n0) goto L14;
        r5.L();
        return;
    L14:
        if (r7 != a1.a.d()) goto L27;
        r5.Ze();
        ChannelInfo r9 = r5.Ze().baseInfo;
        boolean r0 = false;
        if (r9 != null) goto L18;
    L20:
        if (r0 == true) goto L28;
        r5.Xg();
        return;
    L28:
        return;
    L18:
        if (r9.ownerUid != com.yy.appbase.account.b.n()) goto L20;
        r0 = true;
        goto L20
    }

    private final void Wg() {
        z.i().p(com.yy.appbase.notify.a.n0, this.C);
        z.i().p(com.yy.appbase.notify.a.r0, this.C);
        z.i().p(a1.a.d(), this.C);
        z.i().p(v2.g, this.C);
        getChannel().t3().Na(this.D);
    }

    private final void Xg() {
        ((l) ServiceManagerProxy.getService(l.class)).tm(e()).x().C0(new h(this), true);
    }

    private final void Yg() {
        ChannelDetailInfo r0 = Ze();
        Long r1 = null;
        if (r0 == null) goto L7;
        ChannelInfo r2 = r0.baseInfo;
        if (r2 == null) goto L7;
        String r3 = r2.name;
    L8:
        ChannelDetailInfo r4 = Ze();
        if (r4 == null) goto L14;
        ChannelInfo r5 = r4.baseInfo;
        if (r5 == null) goto L14;
        r1 = Long.valueOf(r5.roleCount);
    L14:
        if (r1 != null) goto L16;
        m.l(com.yy.appbase.extensions.b.a(this), "channelDetailInfo?.baseInfo?.roleCount is null", new Object[0]);
    L16:
        ChannelDetailInfo r6 = Ze();
        if (r6 == null) goto L21;
        ChannelInfo r7 = r6.baseInfo;
        if (r7 == null) goto L21;
        long r8 = r7.roleCount;
    L22:
        ah(r8, r3);
        if (r8 != 0) goto L26;
        getChannel().t3().C9(0, 0, new i(this), false);
        return;
    L26:
        return;
    L21:
        r8 = 0;
    L7:
        r3 = null;
        goto L8
    }

    private final void Zg(long r2) {
        ChannelDetailInfo r0 = Ze();
        if (r0 == null) goto L7;
        ChannelInfo r1 = r0.baseInfo;
        if (r1 == null) goto L7;
        String r3 = r1.name;
    L8:
        ah(r2, r3);
        return;
    L7:
        r3 = null;
        goto L8
    }

    private final void ah(long r2, String r4) {
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        if (r0 == null) goto L5;
        r0.setRoomName(r4);
    L5:
        com.yy.hiyo.channel.component.topbar.g r5 = yf();
        if (r5 == null) goto L9;
        r5.setChannelMemberNum(r2);
        return;
    }

    public static /* synthetic */ void zg(GeneralTopPresenter r0) {
        Tg(r0);
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    public void Jf() {
        if (Ze().baseInfo.isFamily() == true) goto L5;
        super.Jf();
        return;
    L5:
        ((n) ServiceManagerProxy.getService(n.class)).H0(e(), new a(this));
    }

    @Nullable
    public final YYPlaceHolderView Kg() {
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getFamilyOfficialHolder();
    }

    @Nullable
    public final View Lg() {
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getJoinView();
    }

    @Nullable
    public final YYPlaceHolderView Mg() {
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getPartyHolder();
    }

    public final boolean Qg() {
        return Ze().baseInfo.isCrawler();
    }

    public final void Vg() {
        new com.yy.hiyo.channel.plugins.general.party.panel.c((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).c0();
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    public void Yf() {
        super.Yf();
        EnterParam r0 = getChannel().v();
        String r1 = null;
        if (r0 == null) goto L7;
        EntryInfo r2 = r0.entryInfo;
        if (r2 == null) goto L7;
        FirstEntType r3 = r2.getFirstEntType();
    L9:
        if (r3 != FirstEntType.INSIDE_CHANNEL) goto L39;
        EnterParam r4 = getChannel().v();
        if (r4 == null) goto L15;
        EntryInfo r5 = r4.entryInfo;
        if (r5 == null) goto L15;
        String r6 = r5.getSecondEntType();
    L17:
        if (Intrinsics.c(r6, "2") == false) goto L40;
        EntryInfo r7 = getChannel().v().entryInfo;
        if (r7 == null) goto L21;
        String r8 = r7.getThirdEntType();
    L23:
        if (Intrinsics.c(r8, "1") == false) goto L41;
        ChannelDetailInfo r9 = Ze();
        if (r9 == null) goto L29;
        ChannelInfo r10 = r9.baseInfo;
        if (r10 == null) goto L29;
        String r11 = r10.getChannelId();
    L30:
        l r12 = (l) ServiceManagerProxy.getService(l.class);
        if (r12 == null) goto L37;
        com.yy.hiyo.channel.base.service.j r13 = r12.tm(r11);
        if (r13 == null) goto L37;
        com.yy.hiyo.channel.base.service.d1 r14 = r13.t3();
        if (r14 == null) goto L37;
        r1 = Integer.valueOf(r14.d4()).toString();
    L37:
        com.yy.yylite.commonbase.hiido.a r15 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "Party_sidebar_join_channel_click").p("gid", "").p("room_id", r11).p("user_role", r1);
        Intrinsics.checkNotNullExpressionValue(r15, "buildHiidoEvent(\"2002882…ut(\"user_role\", userRole)");
        com.yy.appbase.extensions.e.b(r15);
        return;
    L29:
        r11 = null;
        goto L30
    L41:
        return;
    L21:
        r8 = null;
        goto L23
    L40:
        return;
    L15:
        r6 = null;
        goto L17
    L39:
        return;
    L7:
        r3 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void g5(@NotNull String r5, @Nullable ChannelDetailInfo r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        super.g5(r5, r6);
        com.yy.hiyo.channel.component.topbar.g r7 = yf();
        if (r7 == null) goto L21;
        if (r6 == null) goto L8;
        ChannelInfo r0 = r6.baseInfo;
        if (r0 == null) goto L8;
        String r1 = r0.avatar;
    L9:
        if (r6 == null) goto L13;
        ChannelInfo r2 = r6.baseInfo;
        if (r2 == null) goto L13;
        int r3 = r2.version;
    L14:
        if (r6 == null) goto L18;
        ChannelInfo r8 = r6.baseInfo;
        if (r8 == null) goto L18;
        long r4 = r8.ownerUid;
    L19:
        r7.E2(r1, r3, r4);
        return;
    L18:
        r4 = -1;
    L13:
        r3 = 1;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    protected void initView() {
        Object r0 = yf();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup r1 = (ViewGroup) r0;
        StatusBarManager r2 = StatusBarManager.INSTANCE;
        Context r3 = r1.getContext();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.app.Activity");
        r2.addTopPadding((Activity) r3, r1);
        ChannelDetailInfo r4 = Ze();
        int r5 = 1;
        if (r4 == null) goto L9;
        ChannelInfo r6 = r4.baseInfo;
        if (r6 == null) goto L9;
        if (r6.isCrawler() != true) goto L9;
        boolean r7 = true;
    L10:
        if (r7 == false) goto L14;
        com.yy.hiyo.channel.component.topbar.g r8 = yf();
        if (r8 == null) goto L14;
        r8.r4();
    L14:
        Yg();
        com.yy.hiyo.channel.component.topbar.g r9 = yf();
        String r10 = null;
        if (r9 == null) goto L34;
        ChannelDetailInfo r11 = Ze();
        if (r11 == null) goto L21;
        ChannelInfo r12 = r11.baseInfo;
        if (r12 == null) goto L21;
        String r13 = r12.avatar;
    L22:
        ChannelDetailInfo r14 = Ze();
        if (r14 == null) goto L27;
        ChannelInfo r15 = r14.baseInfo;
        if (r15 == null) goto L27;
        r5 = r15.version;
    L27:
        ChannelDetailInfo r16 = Ze();
        if (r16 == null) goto L32;
        ChannelInfo r17 = r16.baseInfo;
        if (r17 == null) goto L32;
        long r18 = r17.ownerUid;
    L33:
        r9.E2(r13, r5, r18);
    L32:
        r18 = -1;
    L21:
        r13 = null;
    L34:
        ug(getChannel().t3().d4());
        if (ServiceManagerProxy.d() == null) goto L37;
        c0 r19 = ServiceManagerProxy.d();
        Intrinsics.e(r19);
        ((l) r19.U(l.class)).Cb(this.B);
    L37:
        Og();
        com.yy.hiyo.channel.service.post.a.a.a(e(), new c(this));
        Wg();
        Pg();
        Jg();
        if (((GameOpenChannelPresenter) getPresenter(GameOpenChannelPresenter.class)).jf() == false) goto L42;
        com.yy.hiyo.channel.component.topbar.g r20 = yf();
        if (r20 == null) goto L42;
        r20.A6();
    L42:
        ChannelDetailInfo r21 = Ze();
        if (r21 == null) goto L48;
        ChannelInfo r22 = r21.baseInfo;
        if (r22 == null) goto L48;
        r10 = r22.source;
    L48:
        if (Intrinsics.c(r10, "hago.game") == false) goto L52;
        com.yy.hiyo.channel.component.topbar.g r23 = yf();
        if (r23 == null) goto L52;
        r23.n9(false);
    L52:
        getChannel().m3().R2(new d(this));
        return;
    L9:
        r7 = false;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (ServiceManagerProxy.d() == null) goto L5;
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((l) r0.U(l.class)).Fl(this.B);
    L5:
        z.i().t(com.yy.appbase.notify.a.R, this.C);
        z.i().t(com.yy.appbase.notify.a.n0, this.C);
        z.i().t(com.yy.appbase.notify.a.r0, this.C);
        z.i().t(a1.a.d(), this.C);
        getChannel().t3().n2(this.D);
        u.Y(this.F);
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        kg(new com.yy.hiyo.channel.plugins.general.topbar.f(r1));
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        Intrinsics.e(r0);
        r0.setPresenter(this);
        com.yy.hiyo.channel.component.topbar.g r2 = yf();
        Intrinsics.e(r2);
        r2.setOnViewClickListener(this.A);
        com.yy.hiyo.channel.component.topbar.g r3 = yf();
        Intrinsics.e(r3);
        r3.setPresenter(this);
        com.yy.hiyo.channel.component.topbar.g r5 = yf();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.general.topbar.GeneralTopView");
        ((YYPlaceHolderView) r4).c((com.yy.hiyo.channel.plugins.general.topbar.f) r5);
        initView();
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).F7().joinChannel == false) goto L8;
        super.Zf("");
    L8:
        YYPlaceHolderView r6 = Mg();
        if (r6 == null) goto L11;
        ((PartyEntrancePresenterV2) getPresenter(PartyEntrancePresenterV2.class)).ta(r6);
    L11:
        YYPlaceHolderView r7 = Kg();
        if (r7 == null) goto L15;
        ((FamilyOfficialPresenter) getPresenter(FamilyOfficialPresenter.class)).ta(r7);
        return;
    }
}
