package com.yy.hiyo.channel.component.seat;

import android.graphics.Point;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.unifyconfig.config.s8;
import com.yy.appbase.unifyconfig.config.sb;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.TeamUpCardItemList;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.base.rolepermission.RolePermission;
import com.yy.hiyo.channel.base.rolepermission.RoleSession;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.base.util.PrivilegeHelper;
import com.yy.hiyo.channel.component.invite.InvitePanelFrom;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.seat.b;
import com.yy.hiyo.channel.component.seat.bean.SeatDataHolder;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.im.session.base.data.WhiteBlackBean;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.weight.YYPlaceHolderView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SeatPresenter<T extends com.yy.hiyo.channel.component.seat.b> extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.component.seat.i, com.yy.hiyo.mvp.base.j.a<com.yy.hiyo.channel.base.bean.q>, j1, com.yy.hiyo.channel.cbase.context.e {
    private static final Integer K = null;
    protected boolean A;
    protected int B;
    protected long C;
    private NotifyDataDefine.x D;
    private final com.yy.base.event.kvo.helper.a E;
    private final com.yy.mediaservice.rtc.callback.b F;
    u G;
    u H;
    private ArrayList<Long> I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @Nullable
    private o f940J;
    private final t<List<SeatItem>> h;
    private p i;
    private boolean j;
    protected com.yy.framework.core.ui.dialog.frame.h k;
    private com.yy.hiyo.channel.component.seat.i.a l;
    private Map<Long, Integer> m;
    private final t<Integer> n;
    private final SeatDataHolder o;
    private final t<Map<Long, Point>> p;
    private final t<Map<Long, Point>> q;
    private final t<Map<Long, FacePoint>> r;
    private final t<Map<Long, FacePoint>> s;
    private final t<Boolean> t;
    private SeatViewContainer u;
    private final t<Boolean> v;
    protected T w;
    protected h1 x;
    private final m1 y;
    private com.yy.hiyo.wallet.base.privilege.service.f.b z;

    class a implements com.yy.base.callback.a<Integer> {
        final /* synthetic */ SeatPresenter a;

        a(SeatPresenter r1) {
            this.a = r1;
        }

        public void a(Integer r6) {
            com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "showSitDownPlzDialog acceptSitDownPlz seatL %s", new Object[]{r6});
            if (r6 == null) goto L5;
            v.r().a(com.yy.appbase.a.d.a);
            this.a.Kg();
            SeatPresenter.yf(this.a, true);
            return;
        L5:
            SeatPresenter.yf(this.a, false);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Integer r1) {
            a(r1);
        }
    }

    class b implements com.yy.hiyo.channel.component.seat.widget.e.a {
        final /* synthetic */ long a;
        final /* synthetic */ String b;
        final /* synthetic */ SeatPresenter c;

        b(SeatPresenter r1, long r2, String r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.hiyo.channel.component.seat.widget.e.a
        public void a() {
            SeatPresenter.zf(this.c, this.b);
            com.yy.hiyo.channel.base.hiido.c.a.b(this.c.e(), this.c.cf(), "1");
        }

        @Override // com.yy.hiyo.channel.component.seat.widget.e.a
        public void b() {
            SeatPresenter.Af(this.c, this.b);
            com.yy.hiyo.channel.base.hiido.c.a.a(this.c.e(), this.c.cf(), "1");
        }

        @Override // com.yy.hiyo.channel.component.seat.widget.e.a
        public long getUid() {
            return this.a;
        }
    }

    class c implements h0 {
        final /* synthetic */ String a;
        final /* synthetic */ SeatPresenter b;

        c(SeatPresenter r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            SeatPresenter.Af(this.b, this.a);
            com.yy.hiyo.channel.base.hiido.c.a.a(this.b.e(), this.b.cf(), "2");
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            SeatPresenter.zf(this.b, this.a);
            com.yy.hiyo.channel.base.hiido.c.a.b(this.b.e(), this.b.cf(), "2");
        }
    }

    class d implements com.yy.base.callback.a<Integer> {
        final /* synthetic */ SeatPresenter a;

        d(SeatPresenter r1) {
            this.a = r1;
        }

        public void a(Integer r4) {
            com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "showSitDownPlzDialog acceptSitDownPlz seatL %s", new Object[]{r4});
            v.r().a(com.yy.appbase.a.d.a);
            SeatPresenter.yf(this.a, true);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Integer r1) {
            a(r1);
        }
    }

    class e implements a0 {
        final /* synthetic */ SeatPresenter a;

        e(SeatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r3, String r4, String r5) {
            if (SeatPresenter.rf(this.a) != null) goto L5;
        L9:
            SeatPresenter.uf(this.a, null);
            return;
        L5:
            if (SeatPresenter.sf(this.a) == null) goto L9;
            if (SeatPresenter.tf(this.a).equals(SeatPresenter.sf(this.a).uidList) == false) goto L9;
            SeatPresenter.rf(this.a).a(r3, r4, r5);
            goto L9
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r5, List<UserInfoKS> r6) {
            if (SeatPresenter.rf(this.a) == null) goto L13;
            if (SeatPresenter.sf(this.a) == null) goto L13;
            if (SeatPresenter.tf(this.a).equals(SeatPresenter.sf(this.a).uidList) == false) goto L13;
            if (com.yy.base.env.l.E() == false) goto L11;
            com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "座位用户获取个人资料预加载Success 1!", new Object[0]);
        L11:
            SeatPresenter.rf(this.a).b(r5, r6);
        L15:
            SeatPresenter.uf(this.a, null);
            return;
        L13:
            if (com.yy.base.env.l.E() == false) goto L15;
            com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "座位用户获取个人资料预加载Success 2!", new Object[0]);
            goto L15
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    class f extends com.yy.mediaservice.rtc.callback.e {
        final /* synthetic */ SeatPresenter a;

        f(SeatPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(f r0, Map r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(Map r2) {
            SeatPresenter.qf(this.a, r2);
        }

        @Override // com.yy.mediaservice.rtc.callback.e, com.yy.mediaservice.rtc.callback.b
        public void onSpeakingChanged(@NotNull final Map<Long, Integer> r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            HashMap r0 = new HashMap(com.yy.base.utils.r.u(r6));
            if (com.yy.base.utils.r.g(r6) == true) goto L14;
            Iterator<Long> r1 = r6.keySet().iterator();
        L8:
            if (r1.hasNext() == false) goto L14;
            Long r2 = r1.next();
            boolean r4 = true;
            if (r6.get(r2).intValue() == 1) goto L13;
            r4 = false;
        L13:
            r0.put(r2, Boolean.valueOf(r4));
        L14:
            com.yy.base.taskexecutor.u.W(new com.yy.hiyo.channel.component.seat.q(this, r6));
        }
    }

    class g implements com.yy.base.callback.a<com.yy.hiyo.im.session.base.service.a> {
        final /* synthetic */ String a;
        final /* synthetic */ SeatPresenter b;

        g(SeatPresenter r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(com.yy.hiyo.im.session.base.service.a r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (this.b.isDestroyed() == true) goto L8;
            WhiteBlackBean r0 = r3.km(this.a);
            SeatPresenter.vf(this.b).d(r0);
            r3.VC(this.a);
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.im.session.base.service.a r1) {
            a(r1);
        }
    }

    class h implements z0 {
        final /* synthetic */ SeatItem a;
        final /* synthetic */ SeatPresenter b;

        h(SeatPresenter r1, SeatItem r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            this.a.statusFlag |= 1;
            SeatPresenter.wf(this.b).n(Integer.valueOf(this.a.index - 1));
        }
    }

    class i implements z0 {
        final /* synthetic */ SeatItem a;
        final /* synthetic */ SeatPresenter b;

        i(SeatPresenter r1, SeatItem r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            this.a.statusFlag &= -2;
            SeatPresenter.wf(this.b).n(Integer.valueOf(this.a.index - 1));
        }
    }

    class j implements com.yy.base.callback.a<Boolean> {
        final /* synthetic */ com.yy.base.callback.a a;
        final /* synthetic */ int b;
        final /* synthetic */ SeatPresenter c;

        j(SeatPresenter r1, com.yy.base.callback.a r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(Boolean r6) {
            if (r6.booleanValue() == false) goto L7;
            com.yy.base.callback.a r7 = this.a;
            if (r7 == null) goto L11;
            w1 r0 = new w1(this.b, 0, "");
        L10:
            r7.onResponse(r0);
        L11:
            SeatPresenter.xf(this.c, false);
            return;
        L7:
            r7 = this.a;
            if (r7 == null) goto L11;
            r0 = null;
            goto L10
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Boolean r1) {
            a(r1);
        }
    }

    class k implements com.yy.base.callback.a<w1> {
        final /* synthetic */ com.yy.base.callback.a a;
        final /* synthetic */ SeatPresenter b;

        k(SeatPresenter r1, com.yy.base.callback.a r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(w1 r2) {
            com.yy.base.callback.a r0 = this.a;
            if (r0 == null) goto L5;
            r0.onResponse(r2);
        L5:
            SeatPresenter.xf(this.b, false);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(w1 r1) {
            a(r1);
        }
    }

    class l implements h0 {
        final /* synthetic */ String a;
        final /* synthetic */ SeatPresenter b;

        l(SeatPresenter r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            SeatTrack.INSTANCE.reportInviteTakeSeatRejectClick(this.a, this.b.e());
            int r1 = d1.k("key_refuse_auto_invite_mic") + 1;
            d1.w("key_refuse_auto_invite_mic", r1);
            com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "autoInviteOnSitDown onCancel times = " + r1, new Object[0]);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "autoInviteOnSitDown onOK", new Object[0]);
            SeatTrack.INSTANCE.reportInviteTakeSeatOkClick(this.a, this.b.e());     // Catch: Exception -> L5
            this.b.a9(-1, null);     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            com.yy.base.logger.m.c("FTVoiceRoomSeat_SeatPresenter", "autoInviteOnSitDown error", e, new Object[0]);
        }
    }

    class m implements u<Map<Long, Point>> {
        final /* synthetic */ SeatPresenter a;

        m(SeatPresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable Map<Long, Point> r2) {
            this.a.Vf(r2);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Map<Long, Point> r1) {
            a(r1);
        }
    }

    class n implements u<Map<Long, Point>> {
        final /* synthetic */ SeatPresenter a;

        n(SeatPresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable Map<Long, Point> r4) {
            StringBuilder r0 = new StringBuilder();
            r0.append("longPointMap :");
            if (r4 == null) goto L5;
            Object r1 = Integer.valueOf(r4.size());
        L6:
            r0.append(r1);
            com.yy.base.logger.m.l("SeatPresenter", r0.toString(), new Object[0]);
            this.a.Uf(r4);
            return;
        L5:
            r1 = "longPointMap == null";
            goto L6
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Map<Long, Point> r1) {
            a(r1);
        }
    }

    public interface o {
        boolean a(SeatItem r1);

        boolean a1(SeatItem r1);
    }

    private static class p implements a0 {
        private WeakReference<SeatPresenter> a;

        p(SeatPresenter r2) {
            this.a = new WeakReference(r2);
        }

        static /* synthetic */ void c(p r0) {
            r0.d();
        }

        private void d() {
            if (com.yy.base.logger.m.o() == true) goto L5;
            com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "InnerOnProfileCallback %s, onDestroy", new Object[]{this});
        L5:
            this.a = null;
        }

        private void e(@Nonnull List<UserInfoKS> r3) {
            WeakReference<SeatPresenter> r0 = this.a;
            if (r0 == null) goto L5;
            SeatPresenter r1 = r0.get();
        L6:
            com.yy.base.logger.m.o();
            if (r1 != null) goto L9;
            return;
        L9:
            if (r1.isDestroyed() == true) goto L13;
            SeatPresenter.Bf(r1, r3);
            return;
        L13:
            return;
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
            com.yy.base.logger.m.o();
            e(Collections.emptyList());
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r1, List<UserInfoKS> r2) {
            com.yy.base.logger.m.o();
            if (com.yy.base.utils.r.f(r2) == false) goto L5;
            r2 = Collections.emptyList();
        L5:
            e(r2);
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }

        public String toString() {
            StringBuilder r0 = new StringBuilder();
            r0.append("InnerOnProfileCallback{mWeakReference=");
            r0.append(this.a);
            r0.append(",isDestroy=");
            WeakReference<SeatPresenter> r1 = this.a;
            if (r1 != null) goto L5;
        L8:
            boolean r2 = true;
        L9:
            r0.append(r2);
            r0.append('}');
            return r0.toString();
        L5:
            if (r1.get() == null) goto L8;
            r2 = false;
            goto L9
        }
    }

    private static class q implements com.yy.hiyo.wallet.base.privilege.service.f.b {
        private final WeakReference<SeatPresenter> a;

        public q(SeatPresenter r2) {
            this.a = new WeakReference(r2);
        }

        @Override // com.yy.hiyo.wallet.base.privilege.service.f.b
        public void a(long r6, @NotNull com.yy.hiyo.wallet.base.privilege.bean.b r8) {
            WeakReference<SeatPresenter> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.get() == null) goto L26;
            List r1 = (List) SeatPresenter.pf(this.a.get()).f();     // Catch: Exception -> L15
            if (com.yy.base.utils.r.f(r1) == true) goto L27;
            Iterator r2 = r1.iterator();     // Catch: Exception -> L15
        L10:
            if (r2.hasNext() == false) goto L28;
            SeatItem r3 = (SeatItem) r2.next();     // Catch: Exception -> L15
            if (r3.uid != r6) goto L10;
            r3.nobleColor.n(r8);     // Catch: Exception -> L15
            goto L10
        L28:
            return;
        L27:
            return;
        L15:
            e = move-exception;
            com.yy.base.logger.m.c("FTVoiceRoomSeat_SeatPresenter", "NobleColorChangeListener notify error", e, new Object[0]);
            return;
        }
    }

    static {
        K = 1;
    }

    public SeatPresenter() {
        this.h = new com.yy.hiyo.channel.component.seat.d();
        this.j = false;
        this.m = new HashMap(0);
        this.n = new com.yy.hiyo.channel.component.seat.d();
        this.o = new SeatDataHolder(false, null, null);
        this.p = new com.yy.hiyo.channel.component.seat.d();
        this.q = new com.yy.hiyo.channel.component.seat.d();
        this.r = new t();
        this.s = new t();
        this.t = new com.yy.hiyo.channel.component.seat.d();
        this.v = new com.yy.hiyo.channel.component.seat.d();
        this.y = (m1) ServiceManagerProxy.getService(m1.class);
        this.A = false;
        this.B = 0;
        this.C = 0;
        this.D = null;
        this.E = new com.yy.base.event.kvo.helper.a(this);
        this.F = new f(this);
        this.G = new m(this);
        this.H = new n(this);
    }

    static /* synthetic */ void Af(SeatPresenter r0, String r1) {
        r0.xg(r1);
    }

    static /* synthetic */ void Bf(SeatPresenter r0, List r1) {
        r0.rg(r1);
    }

    private void Ef(int r2, com.yy.base.callback.a<Boolean> r3) {
        Qf().B4(r2, r3);
    }

    private void Eg(List<SeatItem> r5) {
        if (r5.size() <= 0) goto L12;
        SeatItem r6 = r5.get(0);
        if (Zf() == false) goto L7;
    L9:
        long r0 = r6.statusFlag & 254;
    L10:
        r6.statusFlag = r0;
        return;
    L7:
        if (fg() == false) goto L9;
        r0 = r6.statusFlag | 1;
        goto L10
    }

    private void Ff(List<Long> r6) {
        if (com.yy.base.env.l.E() == false) goto L6;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "checkAutoStandUp my uid %s, uids %s", new Object[]{Long.valueOf(com.yy.appbase.account.b.n()), r6});
    L6:
        if (r6.contains(Long.valueOf(com.yy.appbase.account.b.n())) == true) goto L8;
        return;
    L8:
        if (hg() == true) goto L12;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "setSeatMode 不兼容游戏，下麦", new Object[0]);
        Qf().Yb(null);
        ToastUtils.l(getContext(), R.string.short_tips_game_not_compat);
        return;
    }

    private UserInfoKS Lf(UserInfoKS r7, List<UserInfoKS> r8) {
        Iterator<UserInfoKS> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L8;
        UserInfoKS r0 = r9.next();
        if (r7.uid != r0.uid) goto L4;
        return r0;
    L8:
        return null;
    }

    private boolean Lg(String r7) {
        e0 r0 = getChannel();
        if (r0 == null) goto L11;
        if (r0.s3().c4() == false) goto L11;
        if (r0.v3().v2() == false) goto L11;
        Qf().q5(r7, true, new a(this));
        return true;
    L11:
        if (getChannel().w3().g5() == true) goto L13;
    L19:
        return false;
    L13:
        if (this.B < 2) goto L19;
        if ((System.currentTimeMillis() - this.C) < 10000) goto L20;
        return false;
    L20:
        return true;
    }

    private void Mg(boolean r3) {
        e0 r0 = getChannel();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.s3().c4() == false) goto L9;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.v5(r0.e(), r3);
        return;
    }

    private synchronized void Ng() {
        monitor-enter(this);
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "updateFirstSeatItemLockFlag", new Object[0]);     // Catch: Throwable -> L10
        t<List<SeatItem>> r0 = this.h;     // Catch: Throwable -> L10
        if (r0 != null) goto L6;
    L8:
        monitor-exit(this);
        return;
    L6:
        if (r0.f() == null) goto L8;
        List<SeatItem> r1 = this.h.f();     // Catch: Throwable -> L10
        Eg(r1);     // Catch: Throwable -> L10
        this.h.q(r1);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    private void Pg() {
        if (Hg() == false) goto L6;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "updateSeat data: %s, in seat:%b, speak %s", new Object[]{this.o, Boolean.valueOf(Qf().Fa(com.yy.appbase.account.b.n())), this.m});
        Qg();
        return;
    }

    private void Qg() {
        List<Long> r1 = Qf().d6();
        ArrayList r2 = new ArrayList(com.yy.base.utils.r.t(r1));
        Iterator<Long> r3 = r1.iterator();
        ArrayList r4 = null;
    L4:
        if (r3.hasNext() == false) goto L13;
        Long r5 = r3.next();
        if (r5 == null) goto L10;
        if (r5.longValue() <= 0) goto L10;
        r2.add(r5);
    L10:
        if (r4 != null) goto L12;
        r4 = new ArrayList(8);
    L12:
        r4.add(r5);
        goto L4
    L13:
        p r6 = this.i;
        if (r6 == null) goto L16;
        p.c(r6);
    L16:
        this.i = new p(this);
        if (r4 == null) goto L20;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "updateSeat in seat: %b, invalidIdList: %s", new Object[]{Boolean.valueOf(Qf().Fa(com.yy.appbase.account.b.n())), r4});
    L20:
        if (com.yy.base.utils.r.f(this.h.f()) == false) goto L22;
        this.h.q(Of());
    L22:
        ArrayList<Long> r7 = this.I;
        if (r7 == null) goto L31;
        if (r7.equals(r1) == false) goto L31;
        if (com.yy.base.env.l.E() == false) goto L41;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "座位用户获取个人资料命中预加载", new Object[0]);
        return;
    L41:
        return;
    L31:
        if (com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class) == null) goto L43;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r2, this.i);
        return;
    }

    private void Sg(Map<Long, Integer> r7) {
        this.m = r7;
        List<SeatItem> r0 = this.h.f();
        if (com.yy.base.utils.r.f(r0) == true) goto L24;
        int r2 = 0;
    L6:
        if (r2 >= r0.size()) goto L29;
        SeatItem r3 = r0.get(r2);
        if (r7 == null) goto L10;
        Integer r4 = r7.get(Long.valueOf(r3.uid));
    L11:
        boolean r5 = true;
        if (r7 == null) goto L17;
        if (r4 == null) goto L17;
        if (1 != r4.intValue()) goto L17;
    L18:
        r3.isSpeaking = r5;
        T r6 = this.w;
        if (r6 == null) goto L23;
        if (r5 == false) goto L22;
        r6.Q4(r2);
        goto L23
    L22:
        r6.a1(r2);
    L23:
        r2 = r2 + 1;
    L17:
        r5 = false;
        goto L18
    L10:
        r4 = null;
        goto L11
    L29:
        return;
    }

    private void Tf(NotifyDataDefine.i r6) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "handleLockSeat seat: %s, uid: %s", new Object[]{Integer.valueOf(r6.a), Long.valueOf(r6.b)});
        if (r6.b == com.yy.appbase.account.b.n()) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() == 0) goto L9;
        ToastUtils.q(getContext(), x0.k(R.string.short_tips_seat_be_stand_up), 0);
        return;
    }

    private void Wf(NotifyDataDefine.x r4) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "handleSitDownPlz", new Object[0]);
        if (hg() == true) goto L5;
        return;
    L5:
        if (eg() == false) goto L7;
        return;
    L7:
        if (Lg(r4.a) == false) goto L9;
        return;
    L9:
        if (this.D != null) goto L11;
        this.D = r4;
    L11:
        Jg(r4.a, r4.b);
    }

    private void Xf(NotifyDataDefine.w r9) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "handleSitDownPlzAccept accept: %b, seat: %s, uid: %s", new Object[]{Boolean.valueOf(r9.b), Integer.valueOf(r9.c), Long.valueOf(r9.a)});
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.d().U(com.yy.appbase.service.g0.class)).u3(r9.a);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.ver > 0) goto L7;
        return;
    L7:
        if (r9.b == true) goto L9;
        FragmentActivity r10 = getContext();
        String r1 = x0.l(R.string.short_tips_sit_down_refuse, new Object[]{r0.nick});
    L12:
        ToastUtils.q(r10, r1, 0);
        return;
    L9:
        if (r9.c <= 0) goto L16;
        r10 = getContext();
        r1 = x0.l(R.string.short_tips_sit_down_accept, new Object[]{r0.nick});
        goto L12
    }

    private void Yf(NotifyDataDefine.z r3) {
        ToastUtils.q(getContext(), x0.k(R.string.short_tips_seat_be_stand_up), 0);
        e0 r4 = getChannel();
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.s3() != null) goto L7;
        return;
    L7:
        if (r4.s3().c4() == false) goto L12;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.w5(r4.e(), false);
        return;
    }

    private boolean Zf() {
        if (getChannel() != null) goto L6;
        return false;
    L6:
        if (getChannel().t3() != null) goto L8;
        return false;
    L8:
        if (getChannel().x() != null) goto L10;
        return false;
    L10:
        if (getChannel().R2() != null) goto L12;
        return false;
    L12:
        if (getChannel().R2().yf() != null) goto L15;
        return false;
    L15:
        if (getChannel().t3().J() == false) goto L18;
        return true;
    L18:
        if (getChannel().R2().yf().mode != 1) goto L20;
        return false;
    L20:
        if (getChannel().y3() != null) goto L22;
        return false;
    L22:
        String r0 = getChannel().x().a1().baseInfo.pid;
        com.yy.hiyo.im.session.base.service.a r3 = (com.yy.hiyo.im.session.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.service.a.class);
        if (r3 != null) goto L25;
    L27:
        com.yy.hiyo.channel.base.service.j r1 = getChannel().y3().tm(r0);
        if (r1 != null) goto L30;
        return false;
    L30:
        if (r1.t3() != null) goto L32;
        return false;
    L32:
        if (r1.x() != null) goto L35;
        return false;
    L35:
        if (r1.t3().d4() == 5) goto L37;
        return false;
    L37:
        if (r1.x() != null) goto L39;
        return false;
    L39:
        if (r1.x().a1() != null) goto L41;
        return false;
    L41:
        if (r1.x().a1().baseInfo.channelShowPermit != 1) goto L53;
        return true;
    L53:
        return false;
    L25:
        if (r3.km(r0).getPermission() != 2) goto L27;
        return true;
    }

    private void bg(long r1, SeatDataHolder r3) {
        this.o.update(r3);
        L2().a(this);
    }

    private boolean eg() {
        Object r0 = v.r().i(com.yy.hiyo.channel.b.t);
        if ((r0 instanceof Boolean) == true) goto L5;
        return false;
    L5:
        return ((Boolean) r0).booleanValue();
    }

    private static /* synthetic */ void ig() {
        d1.w("key_auto_invite_mic_count", d1.l("key_auto_invite_mic_count", 0) + 1);
        d1.x("key_last_day_auto_invite_mic", System.currentTimeMillis());
    }

    public static /* synthetic */ void jf(SeatPresenter r0, com.yy.base.callback.a r1, RoleSession r2) {
        r0.jg(r1, r2);
    }

    private /* synthetic */ void jg(com.yy.base.callback.a r1, RoleSession r2) {
        r1.onResponse(Boolean.valueOf(ag()));
    }

    public static /* synthetic */ void kf(long r0) {
        kg(r0);
    }

    private static /* synthetic */ void kg(long r0) {
    }

    public static /* synthetic */ void lf(SeatPresenter r0) {
        r0.lg();
    }

    private /* synthetic */ void lg() {
        if (isDestroyed() == true) goto L6;
        Qf().o2(this);
        return;
    }

    public static /* synthetic */ void mf() {
        ig();
    }

    private void nf(String r4) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "showSitDownPlzDialog onOK", new Object[0]);
        this.D = null;
        Qf().q5(r4, true, new d(this));
        SeatTrack.INSTANCE.downInviteYesClick(getRoomId());
    }

    static /* synthetic */ t pf(SeatPresenter r0) {
        return r0.h;
    }

    static /* synthetic */ void qf(SeatPresenter r0, Map r1) {
        r0.Sg(r1);
    }

    static /* synthetic */ p rf(SeatPresenter r0) {
        return r0.i;
    }

    private synchronized void rg(List<UserInfoKS> r10) {
        monitor-enter(this);
        com.yy.base.logger.m.o();     // Catch: Throwable -> L14
        List<SeatItem> r0 = Of();     // Catch: Throwable -> L14
        com.yy.appbase.service.g0 r1 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);     // Catch: Throwable -> L14
        PrivilegeHelper.a.b(r0);     // Catch: Throwable -> L14
        Iterator<SeatItem> r2 = r0.iterator();     // Catch: Throwable -> L14
    L5:
        if (r2.hasNext() == false) goto L11;
        SeatItem r3 = r2.next();     // Catch: Throwable -> L14
        if (r3.uid <= 0) goto L5;
        UserInfoKS r4 = Lf(r3.userInfo, r10);     // Catch: Throwable -> L14
        if (r4 == null) goto L5;
        r3.userInfo = r1.u3(r4.uid);     // Catch: Throwable -> L14
        goto L5
    L11:
        com.yy.base.logger.m.o();     // Catch: Throwable -> L14
        this.h.q(r0);     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ SeatDataHolder sf(SeatPresenter r0) {
        return r0.o;
    }

    static /* synthetic */ ArrayList tf(SeatPresenter r0) {
        return r0.I;
    }

    private void tg(List<com.yy.hiyo.channel.base.bean.m1> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.size() <= 0) goto L22;
        ArrayList<Long> r0 = new ArrayList(r4.size());
        Iterator<com.yy.hiyo.channel.base.bean.m1> r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L12;
        com.yy.hiyo.channel.base.bean.m1 r1 = r5.next();
        if (r1 == null) goto L7;
        r0.add(Long.valueOf(r1.b));
        goto L7
    L12:
        if (com.yy.base.env.l.E() == false) goto L14;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "座位用户获取个人资料预加载!", new Object[0]);
    L14:
        this.I = r0;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r0, com.yy.hiyo.mvp.base.callback.h.l(this, new e(this)));
        return;
    }

    static /* synthetic */ ArrayList uf(SeatPresenter r0, ArrayList r1) {
        r0.I = r1;
        return r1;
    }

    private void ug(com.yy.base.callback.a<Boolean> r4) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "processStandUp uid %s", new Object[]{Long.valueOf(com.yy.appbase.account.b.n())});
        Qf().Yb(r4);
    }

    static /* synthetic */ com.yy.base.event.kvo.helper.a vf(SeatPresenter r0) {
        return r0.E;
    }

    static /* synthetic */ t wf(SeatPresenter r0) {
        return r0.n;
    }

    static /* synthetic */ boolean xf(SeatPresenter r0, boolean r1) {
        r0.j = r1;
        return r1;
    }

    private void xg(String r6) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "showSitDownPlzDialog onCancel", new Object[0]);
        wg();
        Qf().q5(r6, false, null);
        SeatTrack.INSTANCE.downInviteNoClick(getRoomId());
        Mg(false);
        NotifyDataDefine.x r7 = this.D;
        if (r7 == null) goto L6;
        Jg(r7.a, r7.b);
        this.D = null;
        return;
    }

    static /* synthetic */ void yf(SeatPresenter r0, boolean r1) {
        r0.Mg(r1);
    }

    private void yg() {
        if (getChannel() != null) goto L5;
        return;
    L5:
        if (getChannel().R2() != null) goto L7;
        return;
    L7:
        if (getChannel().R2().yf() != null) goto L9;
        return;
    L9:
        if (getChannel().x() != null) goto L11;
        return;
    L11:
        if (getChannel().t3() != null) goto L13;
        return;
    L13:
        if (getChannel().t3().J() == false) goto L15;
        return;
    L15:
        if (getChannel().R2().yf().mode == 1) goto L24;
        String r0 = getChannel().x().a1().baseInfo.pid;
        ServiceManagerProxy.c().d(com.yy.hiyo.im.session.base.service.a.class, new g(this, r0));
        return;
    }

    static /* synthetic */ void zf(SeatPresenter r0, String r1) {
        r0.nf(r1);
    }

    public void Ag(o r1) {
        this.f940J = r1;
    }

    public void Bg(boolean r2) {
        this.v.q(Boolean.valueOf(r2));
    }

    public void Cf() {
        int r0 = ((Integer) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().x().G0("back_channel_list_while_interact", 0)).intValue() + 1;
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().x().D2("back_channel_list_while_interact", Integer.valueOf(r0));
    }

    public void Cg(boolean r2) {
        this.t.q(Boolean.valueOf(r2));
    }

    @Override // com.yy.hiyo.channel.component.seat.i
    public LiveData<Boolean> D1() {
        return this.v;
    }

    public void Df(String r9) {
        List<SeatItem> r0 = Of();
        if (com.yy.base.utils.r.f(r0) == false) goto L5;
    L72:
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "autoInviteOnSitDown seat is no body", new Object[0]);
        return;
    L5:
        if (r0.get(0).uid == 0) goto L72;
        if (this.x.Fa(com.yy.appbase.account.b.n()) == false) goto L12;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "current user is inSeat", new Object[0]);
        return;
    L12:
        if (Ze() != null) goto L14;
    L70:
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "autoInviteOnSitDown getChannelDetailInfo is null", new Object[0]);
        return;
    L14:
        if (Ze().baseInfo == null) goto L70;
        if (Rf().getVisibility() == 0) goto L20;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "autoInviteOnSitDown seatViewContainer not visible", new Object[0]);
        return;
    L20:
        int r1 = getChannel().R2().yf().getMode();
        if (ChannelDefine.f.contains(Integer.valueOf(r1)) == true) goto L25;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "mode = " + r1 + " is not support", new Object[0]);
        return;
    L25:
        if (((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).mB() == false) goto L29;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "hasUnSitPunish return", new Object[0]);
        return;
    L29:
        if (this.A == true) goto L31;
    L33:
        String r2 = r0.get(0).userInfo.nick;
        com.yy.framework.core.ui.dialog.frame.h r4 = this.k;
        if (r4 != null) goto L36;
    L37:
        this.k = new com.yy.framework.core.ui.dialog.frame.h(getContext());
        String r3 = r2 + " ";
        if ("chat".equals(r9) == false) goto L45;
        if (getChannel().w3().g5() == false) goto L42;
    L41:
        String r5 = x0.k(R.string.channel_invite_new_mic_chat);
    L61:
        f0 r6 = new f0.e().c(true).h(x0.k(R.string.btn_refuse)).f(x0.k(R.string.btn_agree)).e(r5).d(new l(this, r9)).a();
        if (this.x.I2() == false) goto L66;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "no empty seat", new Object[0]);
        return;
    L66:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getLifecycle().b() != Lifecycle.State.RESUMED) goto L68;
        SeatTrack.INSTANCE.reportInviteTakeSeatPop(r9, e());
        this.k.x(r6);
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.channel.component.seat.n());
        return;
    L68:
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "autoInviteOnSitDown cancel cause not resume", new Object[0]);
        return;
    L42:
        StringBuilder r7 = new StringBuilder();
        r7.append(r3);
        int r8 = R.string.channel_invite_mic_chat;
    L43:
        r7.append(x0.k(r8));
        r5 = r7.toString();
        goto L61
    L45:
        if ("ktv".equals(r9) == false) goto L51;
        if (getChannel().w3().g5() == true) goto L41;
        r7 = new StringBuilder();
        r7.append(r3);
        r8 = R.string.channel_invite_mic_sing;
        goto L43
    L51:
        if (GameInfo.ROOM_GAME_LIST.contains(r9) == true) goto L58;
        if (r1 == 400) goto L58;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "autoInviteOnSitDown gid not match", new Object[0]);
        return;
    L58:
        if (getChannel().w3().g5() == true) goto L41;
        r7 = new StringBuilder();
        r7.append(r3);
        r8 = R.string.channel_invite_mic_play_game;
        goto L43
    L36:
        if (r4.m() == false) goto L37;
        return;
    L31:
        if (getChannel().w3().g5() == false) goto L33;
    }

    public void Dg(com.yy.hiyo.channel.component.seat.i.a r1) {
        this.l = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r4, boolean r5) {
        super.Fc(r4, r5);
        if (B() == 19) goto L5;
    L7:
        if (r5 == true) goto L9;
        SeatDataHolder r6 = new SeatDataHolder(false, Qf().d6(), Qf().Ee());
        bg(Ze().baseInfo.ownerUid, r6);
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.channel.component.seat.l(this));
        cg();
    L9:
        if (r5 == false) goto L14;
        T r7 = this.w;
        if (r7 == null) goto L15;
        r7.la(this.h.f());
        return;
    L15:
        return;
    L14:
        return;
    L5:
        if (s8.b.c() == false) goto L7;
    }

    protected void Fg(T r2) {
        if (r2 == this.w) goto L5;
        this.w = r2;
    L5:
        SeatViewContainer r3 = this.u;
        if (r3 == null) goto L8;
        r3.setSeatView(this.w);
    L8:
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.channel.component.seat.m(this));
    }

    public void Gf(final com.yy.base.callback.a<Boolean> r5) {
        getChannel().p3().h0(com.yy.appbase.account.b.n(), new com.yy.hiyo.channel.component.seat.o(this, r5));
    }

    public void Gg(boolean r6) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "setSeatVisibility %s", new Object[]{Boolean.valueOf(r6)});
        SeatViewContainer r1 = this.u;
        if (r1 == null) goto L14;
        if (r6 == false) goto L10;
        if (r1.getVisibility() == 0) goto L8;
        zg(true);
    L8:
        this.u.setVisibility(0);
        return;
    L10:
        if (r1.getVisibility() != 0) goto L12;
        zg(false);
    L12:
        this.u.setVisibility(8);
        return;
    }

    protected List<SeatItem> Hf(List<com.yy.hiyo.channel.base.bean.m1> r4) {
        ArrayList r0 = new ArrayList(r4.size());
        Iterator<com.yy.hiyo.channel.base.bean.m1> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        com.yy.hiyo.channel.base.bean.m1 r1 = r5.next();
        SeatItem r2 = new SeatItem();
        dg(r2, r1);
        r0.add(r2);
        goto L4
    L6:
        return r0;
    }

    protected boolean Hg() {
        SeatDataHolder r0 = new SeatDataHolder(Qf().Fa(Ze().baseInfo.ownerUid), Qf().d6(), Qf().Ee());
        if (com.yy.base.utils.r.f(this.h.f()) == false) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        this.o.update(r0);
    L11:
        return r1;
    L5:
        if (SeatDataHolder.isEqual(this.o, r0) == false) goto L8;
        r1 = false;
        goto L9
    }

    protected abstract T If();

    public void Ig(long r7) {
        List<SeatItem> r0 = this.h.f();
        if (com.yy.base.utils.r.f(r0) == true) goto L11;
        int r1 = 0;
    L6:
        if (r1 >= r0.size()) goto L15;
        SeatItem r2 = r0.get(r1);
        if (r2.uid == r7) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        r2.payLoad = new com.yy.hiyo.channel.component.seat.bean.b();
        Og().q(Integer.valueOf(r1));
        return;
    L15:
        return;
    }

    public YYPlaceHolderView Jf(int r2) {
        T r0 = this.w;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.n2(r2);
    }

    protected void Jg(String r5, long r6) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "showSitDownPlzDialog plzIc %s", new Object[]{r5});
        com.yy.framework.core.ui.dialog.frame.h r1 = this.k;
        if (r1 != null) goto L5;
    L6:
        this.D = null;
        this.k = new com.yy.framework.core.ui.dialog.frame.h(getContext());
        if (com.yy.appbase.abtest.newab.d.p0.matchA() == false) goto L9;
        this.k.x(new com.yy.hiyo.channel.component.seat.widget.e(new b(this, r6, r5)));
        com.yy.hiyo.channel.base.hiido.c r7 = com.yy.hiyo.channel.base.hiido.c.a;
        String r8 = e();
        String r9 = cf();
        String r2 = "1";
    L10:
        r7.c(r8, r9, r2);
        this.A = true;
        SeatTrack.INSTANCE.downInviteShow(getRoomId());
        return;
    L9:
        this.k.x(new f0.e().c(true).h(x0.k(R.string.btn_no)).e(x0.k(R.string.summary_room_invite_to_sit)).d(new c(this, r5)).a());
        r7 = com.yy.hiyo.channel.base.hiido.c.a;
        r8 = e();
        r9 = cf();
        r2 = "2";
        goto L10
    L5:
        if (r1.m() == false) goto L6;
    }

    public View Kf(int r2) {
        return this.u.y(r2);
    }

    protected void Kg() {
        e0 r0 = getChannel();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.t3().O(com.yy.appbase.account.b.n()) == false) goto L8;
        return;
    L8:
        if (r0.s3().c4() == false) goto L23;
        TeamUpCardItemList r1 = this.y.a().getTeamUpCardMap().get(r0.e());
        if (r1 == null) goto L24;
        int r3 = 0;
    L13:
        if (r3 >= r1.getGameInfoList().size()) goto L18;
        if (r1.getGameInfoList().get(r3).e() == com.yy.appbase.account.b.n()) goto L16;
        r3 = r3 + 1;
        goto L13
    L16:
        return;
    L18:
        UserInfoKS r2 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        this.y.Bc(r0.e(), x0.l(R.string.title_up_mic_create_team_up_room, new Object[]{r2.nick}), sb.b.a());
        return;
    L24:
        return;
    }

    public t<Map<Long, FacePoint>> Mf() {
        return this.r;
    }

    public int Nf(long r1) {
        SeatViewContainer r2 = this.u;
        if (r2 != null) goto L5;
        return 0;
    L5:
        return r2.getSeatFaceSize();
    }

    @Override // com.yy.hiyo.channel.component.seat.i
    public boolean O3() {
        ChannelPluginData r0 = getChannel().R2().yf();
        if (r0.isStarted() == false) goto L14;
        int r1 = r0.mode;
        if (100 == r1) goto L14;
        if (300 == r1) goto L14;
        if (102 == r1) goto L14;
        if (103 == r1) goto L14;
        return false;
    L14:
        return true;
    }

    protected List<SeatItem> Of() {
        List<SeatItem> r0 = Hf(Qf().E());
        Eg(r0);
        return r0;
    }

    public t<Integer> Og() {
        return this.n;
    }

    public t<Map<Long, Point>> Pf(boolean r1) {
        if (r1 == false) goto L5;
        return this.p;
    L5:
        return this.q;
    }

    public h1 Qf() {
        if (this.x != null) goto L6;
        this.x = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().T2();
    L6:
        return this.x;
    }

    public SeatViewContainer Rf() {
        return this.u;
    }

    public void Rg() {
        if (com.yy.base.utils.r.f(U8().f()) == true) goto L43;
        List<SeatItem> r1 = U8().f();
        long r2 = -1;
        int r4 = -1;
        SeatItem r5 = null;
        int r6 = 0;
        long r9 = 0;
    L6:
        if (r6 >= r1.size()) goto L30;
        SeatItem r11 = r1.get(r6);
        com.yy.hiyo.channel.base.bean.g r13 = getChannel().Q2().Sc(r11.uid);
        if (r13 == null) goto L23;
        r11.mCalculatorData = r13;
        if (r9 != 0) goto L13;
        r9 = r13.f();
    L13:
        if (r13.a() <= r2) goto L17;
        r2 = r13.a();
        r9 = r13.f();
    L15:
        r4 = r6;
        r5 = r11;
    L25:
        if (r11.uid == 0) goto L29;
        if (getChannel().Q2().d0() == false) goto L29;
        r11.mCalculatorData.r(getChannel().Q2().kb());
        r11.mCalculatorData.t(true);
    L29:
        this.n.q(Integer.valueOf(r6));
        r6 = r6 + 1;
        goto L6
    L17:
        if (r13.a() != r2) goto L25;
        if (r13.f() == 0) goto L25;
        if (r13.f() >= r9) goto L25;
        r9 = r13.f();
        r2 = r13.a();
        goto L15
    L23:
        r11.mCalculatorData.m();
        goto L25
    L30:
        if (r5 != null) goto L32;
        return;
    L32:
        if (r5.uid != 0) goto L34;
        return;
    L34:
        if (getChannel().Q2().d0() == true) goto L36;
        return;
    L36:
        if (r2 <= 0) goto L47;
        r5.mCalculatorData.o(true);
        this.n.q(Integer.valueOf(r4));
        return;
    L47:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.k.a
    public /* synthetic */ void Sc(SeatItem r1, int r2, View r3) {
        com.yy.hiyo.channel.component.seat.j.a(this, r1, r2, r3);
    }

    public int[] Sf() {
        SeatViewContainer r0 = this.u;
        if (r0 == null) goto L7;
        return r0.getSeatViewPosition();
    L7:
        return new int[]{-1, -1};
    }

    @Override // com.yy.hiyo.channel.base.callback.b
    public void T9(long r1, String r3, com.yy.hiyo.channel.base.bean.g r4) {
    }

    @Override // com.yy.hiyo.channel.component.seat.i
    public LiveData<List<SeatItem>> U8() {
        return this.h;
    }

    protected void Uf(Map<Long, Point> r10) {
        HashMap r0 = new HashMap();
        if (r10 == null) goto L13;
        Iterator<Long> r1 = r10.keySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L13;
        long r2 = r1.next().longValue();
        FacePoint r4 = new FacePoint();
        Point r5 = r10.get(Long.valueOf(r2));
        if (r5 == null) goto L6;
        ((Point) r4).x = r5.x;
        ((Point) r4).y = r5.y;
        if (com.yy.base.g.f == false) goto L12;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "normalX: " + ((Point) r4).x + " normalY: " + ((Point) r4).y, new Object[0]);
    L12:
        int r6 = ((SeatPresenter) getPresenter(SeatPresenter.class)).Nf(r2);
        r4.setWidth(r6);
        r4.setHeight(r6);
        r4.setType(0);
        r0.put(Long.valueOf(r2), r4);
    L13:
        this.s.q(r0);
    }

    protected void Vf(Map<Long, Point> r10) {
        HashMap r0 = new HashMap(com.yy.base.utils.r.u(r10));
        if (r10 == null) goto L13;
        Iterator<Long> r1 = r10.keySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L13;
        long r2 = r1.next().longValue();
        FacePoint r4 = new FacePoint();
        Point r5 = r10.get(Long.valueOf(r2));
        if (r5 == null) goto L6;
        ((Point) r4).x = r5.x;
        ((Point) r4).y = r5.y;
        if (com.yy.base.g.f == false) goto L12;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "normalX: " + ((Point) r4).x + " normalY: " + ((Point) r4).y, new Object[0]);
    L12:
        int r6 = ((SeatPresenter) getPresenter(SeatPresenter.class)).Nf(r2);
        r4.setWidth(r6);
        r4.setHeight(r6);
        r4.setType(0);
        r0.put(Long.valueOf(r2), r4);
    L13:
        this.r.q(r0);
    }

    @Override // com.yy.hiyo.channel.component.seat.k.a
    public void a1(SeatItem r6) {
        o r0 = this.f940J;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "onAvatarClick %s interceptor:%s", new Object[]{r6, Boolean.valueOf(r1)});
        if (r1 == false) goto L11;
        return;
    L11:
        ((ProfileCardPresenter) getPresenter(ProfileCardPresenter.class)).Bf(r6.uid, true, OpenProfileFrom.FROM_SEAT);
        return;
    L5:
        if (r0.a1(r6) == false) goto L7;
        r1 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.seat.k.a
    public boolean a9(int r7, com.yy.base.callback.a<w1> r8) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "onSitDown index %d, callback %s", new Object[]{Integer.valueOf(r7), r8});
        Cf();
        boolean r0 = hg();
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "is Support Game %b", new Object[]{Boolean.valueOf(r0)});
        if (com.yy.base.utils.network.g.N(getContext()) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        this.j = false;
        return false;
    L6:
        if (r0 == true) goto L10;
        ToastUtils.l(getContext(), R.string.short_tips_game_not_compat);
        return false;
    L10:
        if (this.j == false) goto L13;
        ToastUtils.q(getContext(), x0.k(R.string.tips_operating_too_fast), 0);
        return false;
    L13:
        this.j = true;
        if (Qf().Fa(com.yy.appbase.account.b.n()) == false) goto L16;
        Ef(r7, new j(this, r8, r7));
    L25:
        return true;
    L16:
        Qf().zc(r7, new k(this, r8));
        if (getChannel() != null) goto L19;
    L23:
        String r9 = "";
    L24:
        SeatTrack.INSTANCE.upVoiceClick(getRoomId(), "2", r9);
        goto L25
    L19:
        if (getChannel().v() == null) goto L23;
        com.yy.hiyo.channel.base.bean.h1 r10 = (com.yy.hiyo.channel.base.bean.h1) getChannel().v().getExtra("from_recommend_info", null);
        if (r10 == null) goto L23;
        r9 = r10.a();
        goto L24
    }

    public boolean ag() {
        if (getChannel().p3().J2(com.yy.appbase.account.b.n(), new RolePermission[]{RolePermission.MANAGE_SEAT}) == false) goto L5;
        return true;
    L5:
        if (getChannel().t3().J() == true) goto L10;
        return false;
    L10:
        return true;
    }

    public void cg() {
        getChannel().A3().nH(0);
    }

    @Override // com.yy.hiyo.channel.component.seat.i
    public /* bridge */ /* synthetic */ LiveData d5() {
        return Og();
    }

    protected void dg(@NonNull SeatItem r6, @Nonnull com.yy.hiyo.channel.base.bean.m1 r7) {
        r6.uid = r7.b;
        r6.statusFlag = r7.c;
        r6.index = r7.a;
        r6.ts = r7.d;
        r6.roleType = getChannel().t3().H1(r7.b);
        if (com.yy.hiyo.channel.base.e0.f(r6.statusFlag) == true) goto L5;
    L7:
        boolean r8 = false;
    L8:
        r6.isSpeaking = r8;
        r6.userInfo = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r6.uid);
        if (r6.uid == 0) goto L15;
        com.yy.hiyo.channel.base.bean.g r9 = getChannel().Q2().Sc(r6.uid);
        if (r9 == null) goto L13;
        r6.mCalculatorData = r9;
        goto L15
    L13:
        r6.mCalculatorData.m();
    L15:
        if (r6.uid != 0) goto L17;
        return;
    L17:
        if (getChannel().Q2().d0() == false) goto L21;
        r6.mCalculatorData.r(getChannel().Q2().kb());
        r6.mCalculatorData.t(true);
        return;
    L21:
        return;
    L5:
        if (K.equals(this.m.get(Long.valueOf(r6.uid))) == false) goto L7;
        r8 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.seat.i
    public LiveData<Boolean> f8() {
        return this.t;
    }

    protected boolean fg() {
        return true;
    }

    protected FragmentActivity getContext() {
        return ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
    }

    @Override // com.yy.hiyo.channel.component.seat.i
    public String getRoomId() {
        return getChannel().e();
    }

    protected boolean gg(Long r3) {
        return K.equals(this.m.get(r3));
    }

    @Override // com.yy.hiyo.mvp.base.j.a
    public /* bridge */ /* synthetic */ void h0(com.yy.hiyo.channel.base.bean.q r1) {
        mg(r1);
    }

    protected boolean hg() {
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c r3) {
        super.mo751if(r3);
        if (B() == 19) goto L5;
    L7:
        com.yy.mediaservice.room.a r4 = r3.getChannel().D3().N8();
        if (r4 == null) goto L10;
        r4.c0(this.F);
    L10:
        this.q.j(mo770getLifeCycleOwner(), this.G);
        this.p.j(mo770getLifeCycleOwner(), this.H);
        tg(Qf().E());
        if (this.z != null) goto L13;
        this.z = new q(this);
    L13:
        PrivilegeHelper r5 = PrivilegeHelper.a;
        r5.g().A(this.z);
        r5.g().z(e());
        yg();
        return;
    L5:
        if (s8.b.c() == false) goto L7;
    }

    public void mg(com.yy.hiyo.channel.base.bean.q r5) {
        if (r5 == null) goto L19;
        com.yy.hiyo.channel.base.bean.q.a r0 = r5.c;
        if (r0 == null) goto L24;
        int r1 = r5.b;
        if (r1 != com.yy.hiyo.channel.base.bean.q.b.l) goto L10;
        Wf(r0.g);
        return;
    L10:
        if (r1 != com.yy.hiyo.channel.base.bean.q.b.n) goto L13;
        com.yy.base.featurelog.d.b("FTVoiceRoomSeat_SeatPresenter", "handleMakeStandUp", new Object[0]);
        Yf(r5.c.i);
        return;
    L13:
        if (r1 != com.yy.hiyo.channel.base.bean.q.b.m) goto L16;
        com.yy.base.featurelog.d.b("FTVoiceRoomSeat_SeatPresenter", "handleSitDownAccept", new Object[0]);
        Xf(r5.c.h);
        return;
    L16:
        if (r1 != com.yy.hiyo.channel.base.bean.q.b.o) goto L23;
        com.yy.base.featurelog.d.b("FTVoiceRoomSeat_SeatPresenter", "handleLockSeat", new Object[0]);
        Tf(r5.c.j);
        return;
    L23:
        return;
    L24:
        return;
    }

    public void ng(SeatItem r5) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "onLockClick %s", new Object[]{r5});
        Qf().F2(true, r5.index, new h(this, r5));
    }

    @KvoMethodAnnotation(name = "kvo_channel_while_black_permission", sourceClass = WhiteBlackBean.class)
    public void notifyWhiteBlackListResult(com.yy.base.event.kvo.b r4) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "notifyWhiteBlackListResult", new Object[0]);
        if (r4.i() == false) goto L5;
        return;
    L5:
        Ng();
    }

    public void og(SeatItem r7) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "onOpenInviteList %s", new Object[]{r7});
        o r2 = this.f940J;
        if (r2 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "onAvatarClick %s interceptor:%s", new Object[]{r7, Boolean.valueOf(r3)});
        if (r3 == false) goto L12;
        return;
    L12:
        if (com.yy.appbase.abtest.newab.d.f0.matchB() == false) goto L14;
        ((InvitePresenter) getPresenter(InvitePresenter.class)).Tf(InvitePanelFrom.NONE, new com.yy.hiyo.channel.component.seat.p());
        return;
    L14:
        ((InvitePresenter) getPresenter(InvitePresenter.class)).Wf(new com.yy.hiyo.channel.component.invite.voiceroom.d(getChannel(), r7.index));
        return;
    L5:
        if (r2.a(r7) == false) goto L7;
        r3 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        T r0 = this.w;
        if (r0 == null) goto L6;
        r0.destroy();
        this.w = null;
    L6:
        if (ff() == false) goto L10;
        SeatViewContainer r1 = this.u;
        if (r1 == null) goto L10;
        r1.ec();
    L10:
        p r2 = this.i;
        if (r2 == null) goto L13;
        p.c(r2);
    L13:
        com.yy.mediaservice.room.a r3 = getChannel().D3().N8();
        if (r3 == null) goto L16;
        r3.T(this.F);
    L16:
        Qf().Q6(this);
        L2().b(this);
        PrivilegeHelper.a.g().A(null);
        this.z = null;
        com.yy.base.env.l.s0(e(), 2);
        this.u = null;
        this.E.a();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onRoleChanged(String r3, long r4, int r6) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "onRoleChanged channel: %s, uid: %d, role %d", new Object[]{r3, Long.valueOf(r4), Integer.valueOf(r6)});
        vg();
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(List<com.yy.hiyo.channel.base.bean.m1> r4) {
        Pg();
        if (com.yy.base.utils.r.f(Qf().d6()) == true) goto L5;
        Ff(Qf().d6());
    L5:
        String r5 = e();
        int r0 = Qf().Eb(com.yy.appbase.account.b.n());
        com.yy.base.env.l.j0(r5, r0);
        if (r0 <= 0) goto L8;
        com.yy.base.env.l.r0(r5, 2);
        return;
    L8:
        com.yy.base.env.l.s0(r5, 2);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    void onWindowPause() {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "onWindowPause", new Object[0]);
    }

    public void pg(com.yy.base.callback.a<Boolean> r5) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "onStandUp my uid %s", new Object[]{Long.valueOf(com.yy.appbase.account.b.n())});
        if (com.yy.base.utils.network.g.N(getContext()) == true) goto L8;
        if (r5 == null) goto L6;
        r5.onResponse(Boolean.FALSE);
    L6:
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L8:
        com.yy.hiyo.channel.component.seat.i.a r0 = this.l;
        if (r0 != null) goto L12;
    L10:
        ug(r5);
        return;
    L12:
        if (r0.a() == false) goto L10;
    }

    public void qg(SeatItem r5) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatPresenter", "onUnLockClick %s", new Object[]{r5});
        Qf().F2(false, r5.index, new i(this, r5));
    }

    @Override // com.yy.hiyo.channel.component.seat.i
    public void r3(Map<Long, Point> r4, Map<Long, Point> r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("updateSeatViewLocation absoluteMapSize:");
        if (r4 == null) goto L5;
        Object r1 = Integer.valueOf(r4.size());
    L6:
        r0.append(r1);
        com.yy.base.logger.m.l("SeatPresenter", r0.toString(), new Object[0]);
        this.p.q(r4);
        this.q.q(r5);
        return;
    L5:
        r1 = "absoluteMap == null";
        goto L6
    }

    public void sg(long r7, int r9, String r10) {
        List<SeatItem> r0 = this.h.f();
        if (com.yy.base.utils.r.f(r0) == false) goto L5;
        return;
    L5:
        if (this.w == null) goto L19;
        int r1 = 0;
        int r2 = 0;
    L9:
        if (r2 >= r0.size()) goto L14;
        if (r7 == r0.get(r2).uid) goto L12;
        r2 = r2 + 1;
        goto L9
    L12:
        r1 = r2;
    L14:
        this.w.P5(r1, r9, r10);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    @NotNull
    public void ta(@NonNull View r3) {
        if ((r3 instanceof YYPlaceHolderView) == false) goto L6;
        SeatViewContainer r0 = new SeatViewContainer(getContext());
        this.u = r0;
        ((YYPlaceHolderView) r3).c(r0);
    L10:
        T r4 = this.w;
        if (r4 == true) goto L14;
        r4 = (T) If();
    L14:
        Fg(r4);
        this.u.setPresenter(this);
        return;
    L6:
        if (this.u != null) goto L10;
        if ((r3 instanceof SeatViewContainer) == false) goto L10;
        com.yy.hiyo.channel.cbase.utils.a.a(r3.getClass());
        this.u = (SeatViewContainer) r3;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.seat.k.a
    public /* synthetic */ boolean uc(SeatItem r1) {
        return com.yy.hiyo.channel.component.seat.j.b(this, r1);
    }

    public void vg() {
        Qg();
    }

    protected void wg() {
        int r0 = this.B;
        if (r0 < 2) goto L5;
        this.B = 1;
    L7:
        if (this.B < 2) goto L10;
        this.C = System.currentTimeMillis();
        return;
    L10:
        return;
    L5:
        this.B = r0 + 1;
        goto L7
    }

    protected void zg(boolean r1) {
    }
}
