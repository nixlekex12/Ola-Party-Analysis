package com.yy.hiyo.channel.service.role;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.MainThread;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.k0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelJoinStatus;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.a1;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.n0;
import com.yy.hiyo.channel.base.bean.w0;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.bean.y0;
import com.yy.hiyo.channel.base.service.c1;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.g1;
import com.yy.hiyo.channel.base.service.l0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.base.service.z;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.channel.paidlive.AuthorizationData;
import com.yy.hiyo.channel.service.g0;
import com.yy.hiyo.channel.v2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.ihago.channel.srv.mgr.JoinApplyRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class d extends com.yy.hiyo.channel.service.a implements d1, com.yy.hiyo.channel.service.role.b.k {
    private final com.yy.hiyo.channel.service.role.b d;
    private final HashMap<Long, Long> f;
    private final com.yy.hiyo.channel.service.request.a g;
    private y.b h;
    private com.yy.hiyo.linkmic.base.bean.b i;
    private final AuthorizationData j;

    class a implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j a;
        final /* synthetic */ d b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.role.d$a$a, reason: collision with other inner class name */
        class C1765a implements y.b {
            final /* synthetic */ a a;

            C1765a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.y.b
            public /* synthetic */ void Hc(String r1, long r2) {
                z.b(this, r1, r2);
            }

            @Override // com.yy.hiyo.channel.base.service.y.b
            public /* synthetic */ void aa(String r1, String r2) {
                z.d(this, r1, r2);
            }

            @Override // com.yy.hiyo.channel.base.service.y.b
            public /* synthetic */ void e4(String r1, List r2) {
                z.c(this, r1, r2);
            }

            @Override // com.yy.hiyo.channel.base.service.y.b
            public /* synthetic */ void g5(String r1, ChannelDetailInfo r2) {
                z.a(this, r1, r2);
            }

            @Override // com.yy.hiyo.channel.base.service.y.b
            public void g9(String r1, com.yy.hiyo.channel.base.bean.p r2, List<Integer> r3, List<Integer> r4, ThemeItemBean r5) {
                if (d.Zh(this.a.b) == null) goto L6;
                d.Zh(this.a.b).F(r1, r2);
                return;
            }
        }

        a(d r1, com.yy.hiyo.channel.base.service.j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.Th(this.b) != null) goto L5;
            d.Wh(this.b, new C1765a(this));
        L5:
            this.a.x().c5(d.Th(this.b));
        }
    }

    class b implements Runnable {
        final /* synthetic */ d1.g a;
        final /* synthetic */ d b;

        b(d r1, d1.g r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            d1.g r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(this.b.Eg(), -1, "", null);
            return;
        }
    }

    class c implements d1.q {
        final /* synthetic */ HashMap a;
        final /* synthetic */ d1.q b;
        final /* synthetic */ d c;

        c(d r1, HashMap r2, d1.q r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void a(String r2, int r3, String r4, Exception r5) {
            d1.q r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(r2, r3, r4, r5);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void b(String r10, HashMap<Long, d1.r> r11) {
            if (r11 != null) goto L4;
        L15:
            d1.q r0 = this.b;
            if (r0 == null) goto L28;
            r0.b(r10, r11);
            return;
        L28:
            return;
        L4:
            if (r11.size() <= 0) goto L15;
            Iterator<Long> r1 = r11.keySet().iterator();
        L7:
            if (r1.hasNext() == false) goto L15;
            Long r2 = r1.next();
            d1.r r3 = r11.get(r2);
            if (r3 == null) goto L7;
            if (r3.b == false) goto L7;
            if (r3.c == true) goto L7;
            d.Zh(this.c).E(r2.longValue(), System.currentTimeMillis(), ((Integer) this.a.get(r2)).intValue());
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void c(String r3) {
            ToastUtils.l(com.yy.base.g.b, R.string.tips_already_in_other_famill_short);
            d1.q r0 = this.b;
            if (r0 == null) goto L6;
            r0.c(r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void e(String r3) {
            ToastUtils.l(com.yy.base.g.b, R.string.family_lv_not_enough_short);
            d1.q r0 = this.b;
            if (r0 == null) goto L6;
            r0.e(r3);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.role.d$d, reason: collision with other inner class name */
    class C1766d implements d1.k {
        final /* synthetic */ d1.k a;
        final /* synthetic */ d b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.role.d$d$a */
        class a implements l0 {
            final /* synthetic */ C1766d a;

            a(C1766d r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.l0
            public void a(@NotNull List<String> r1) {
            }

            @Override // com.yy.hiyo.channel.base.service.l0
            public void b(long r1, @NotNull String r3) {
                ToastUtils.l(com.yy.base.g.b, R.string.tips_join_channel_failed);
            }

            @Override // com.yy.hiyo.channel.base.service.l0
            public void c(@NotNull ChannelInfo r2) {
                d.Qi(this.a.b, r2);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.role.d$d$b */
        class b implements y.d {
            final /* synthetic */ JoinApplyRes a;
            final /* synthetic */ C1766d b;

            b(C1766d r1, JoinApplyRes r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.y.d
            public void a(String r1, int r2, String r3, Exception r4) {
                ToastUtils.l(com.yy.base.g.b, R.string.tips_join_channel_failed);
            }

            @Override // com.yy.hiyo.channel.base.service.y.d
            public void b(String r2, ChannelInfo r3) {
                new com.yy.hiyo.channel.service.role.ui.e(com.yy.hiyo.channel.service.role.e.a(this.a, r3), d.ci(this.b.b).getContext()).show();
            }
        }

        C1766d(d r1, d1.k r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void a(String r5, int r6, String r7, Exception r8) {
            com.yy.base.logger.m.l("RoleService", "applyJoin onError cid:%s, errorCode:%d, tips:%s, e:%s", new Object[]{r5, Integer.valueOf(r6), r7, r8});
            if (r.e(r7) == true) goto L5;
            ToastUtils.q(com.yy.base.g.b, r7, 0);
        L6:
            d1.k r0 = this.a;
            if (r0 == null) goto L10;
            r0.a(r5, r6, r7, r8);
            return;
        L10:
            return;
        L5:
            ToastUtils.l(com.yy.base.g.b, R.string.tips_join_channel_failed);
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void b(String r7, int r8) {
            com.yy.base.logger.m.l("RoleService", "onFailByJoinedFrozeLimit applycid:%s, leftFrozeTime=%d", new Object[]{r7, Integer.valueOf(r8)});
            int r0 = (int) s1.d.a(r8);
            if (r0 > 0) goto L5;
            r0 = 1;
        L5:
            ToastUtils.q(com.yy.base.g.b, x0.l(R.string.tips_join_family_froze, new Object[]{Integer.valueOf(r0)}), 0);
            d1.k r1 = this.a;
            if (r1 == null) goto L9;
            r1.b(r7, r8);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void c(String r4) {
            com.yy.base.logger.m.l("RoleService", "onHaveJoinedFamily applycid:%s", new Object[]{r4});
            d.bi(this.b).E3().s8(new a(this));
            d1.k r0 = this.a;
            if (r0 == null) goto L6;
            r0.c(r4);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void k(String r10, String r11, ChannelUser r12) {
            boolean r1 = false;
            com.yy.base.logger.m.l("RoleService", "applyJoin onSuccess cid:%s, applyId:%s, user:%s", new Object[]{r10, r11, r12});
            if (p1.E(r11) == false) goto L7;
            if (r12 == null) goto L7;
            d.Zh(this.b).E(r12.uid, r12.time, r12.roleType);
        L7:
            if (TextUtils.isEmpty(r11) == false) goto L10;
            if (r12 == null) goto L10;
            ToastUtils.l(com.yy.base.g.b, R.string.tips_channel_has_join);
        L11:
            d1.k r0 = this.a;
            if (r0 == null) goto L14;
            r0.k(r10, r11, r12);
        L14:
            d.Ni(this.b, r10);
            d r2 = this.b;
            if (TextUtils.isEmpty(r11) == false) goto L17;
            if (r12 == null) goto L17;
        L18:
            d.Pi(r2, r10, r1);
            return;
        L17:
            r1 = true;
        L10:
            com.yy.framework.core.ui.dialog.frame.h r3 = new com.yy.framework.core.ui.dialog.frame.h(d.Mi(this.b).getContext());
            k0 r4 = new k0(x0.k(R.string.tips_channel_send_apply_join), true, null);
            r4.f(false);
            r3.x(r4);
            goto L11
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void l(String r4) {
            com.yy.base.logger.m.l("RoleService", "applyJoin onFailByJoinedChannelLimit cid:%s, errorCode:%d, tips:%s, e:%s", new Object[]{r4});
            ToastUtils.l(com.yy.base.g.b, R.string.tips_join_failed_channel_counts_limit);
            d1.k r0 = this.a;
            if (r0 == null) goto L6;
            r0.l(r4);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void m(String r4) {
            com.yy.base.logger.m.l("RoleService", "applyJoin onAlreadyJoined cid:%s", new Object[]{r4});
            ToastUtils.l(com.yy.base.g.b, R.string.tips_channel_has_join);
            d1.k r0 = this.a;
            if (r0 == null) goto L6;
            r0.m(r4);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void n(String r6, String r7) {
            com.yy.base.logger.m.l("RoleService", "onFailByInOwnerBlackList applycid:%s", new Object[]{r6});
            if (TextUtils.isEmpty(r7) == false) goto L5;
            String r1 = x0.l(R.string.tips_enter_channel_fail_by_black, new Object[]{""});
        L6:
            new com.yy.framework.core.ui.dialog.frame.h(d.gi(this.b).getContext()).x(com.yy.appbase.ui.dialog.l.c().l(true).r(true).m(x0.k(R.string.tips_black_enter_ok)).p(r1).j());
            d1.k r0 = this.a;
            if (r0 == null) goto L10;
            r0.n(r6, r7);
            return;
        L10:
            return;
        L5:
            r1 = r7;
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void o(String r4) {
            com.yy.base.logger.m.l("RoleService", "applyJoin onJoinBanForever cid:%s", new Object[]{r4});
            ToastUtils.l(com.yy.base.g.b, R.string.tips_ban_join_channel);
            d1.k r0 = this.a;
            if (r0 == null) goto L6;
            r0.o(r4);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void p(String r4, JoinApplyRes r5) {
            com.yy.base.logger.m.l("RoleService", "applyJoin onFailByJoinedLvLimit cid:%s", new Object[]{r4});
            d.fi(this.b).x().qa(new b(this, r5));
            d1.k r0 = this.a;
            if (r0 == null) goto L6;
            r0.p(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void q(String r4) {
            com.yy.base.logger.m.l("RoleService", "applyJoin onFailByMemberReachLimit cid:%s", new Object[]{r4});
            ToastUtils.l(com.yy.base.g.b, R.string.tips_channel_join_failed_by_counts_limit);
            d1.k r0 = this.a;
            if (r0 == null) goto L6;
            r0.q(r4);
            return;
        }
    }

    class e implements d1.l {
        final /* synthetic */ d1.l a;
        final /* synthetic */ d b;

        e(d r1, d1.l r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void a(String r4, int r5, String r6, Exception r7) {
            com.yy.base.logger.m.d("RoleService", "joinApprove onError cid:%s, code:%d, tips:%s, e:%s", new Object[]{r4, Integer.valueOf(r5), r6, r7});
            d1.l r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r4, r5, r6, r7);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void b(String r4, String r5) {
            com.yy.base.logger.m.d("RoleService", "joinApprove onApplyAlreadyInvalidError, cid:%s, id:%s", new Object[]{r4, r5});
            d1.l r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void c(String r4, String r5) {
            com.yy.base.logger.m.l("RoleService", "joinApprove onAlreadyJoined cid:%s, applyId:%s", new Object[]{r4, r5});
            d1.l r0 = this.a;
            if (r0 == null) goto L6;
            r0.c(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void d(String r2, long r3) {
            d1.l r0 = this.a;
            if (r0 == null) goto L6;
            r0.d(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void e(String r4, String r5) {
            com.yy.base.logger.m.l("RoleService", "joinApprove onFailByJoinedChannelLimit cid:%s, applyId:%s", new Object[]{r4, r5});
            d1.l r0 = this.a;
            if (r0 == null) goto L6;
            r0.e(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void f(String r2, long r3) {
            d1.l r0 = this.a;
            if (r0 == null) goto L6;
            r0.f(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void g(String r2, long r3) {
            d1.l r0 = this.a;
            if (r0 == null) goto L6;
            r0.g(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void h(String r2, long r3) {
            d1.l r0 = this.a;
            if (r0 == null) goto L6;
            r0.h(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void i(String r4, String r5) {
            com.yy.base.logger.m.l("RoleService", "joinApprove onFailByMemberReachLimit cid:%s", new Object[]{r4});
            d1.l r0 = this.a;
            if (r0 == null) goto L6;
            r0.i(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void j(String r2, long r3) {
            d1.l r0 = this.a;
            if (r0 == null) goto L6;
            r0.j(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void k(String r8, String r9, ChannelUser r10) {
            com.yy.base.logger.m.l("RoleService", "joinApprove onSuccess, cid:%s, applyId:%s, user:%s", new Object[]{r8, r9, r10});
            if (r10 == null) goto L5;
            d.Zh(this.b).E(r10.uid, r10.time, r10.roleType);
        L5:
            d1.l r0 = this.a;
            if (r0 == null) goto L9;
            r0.k(r8, r9, r10);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void l(String r2, long r3) {
            d1.l r0 = this.a;
            if (r0 == null) goto L6;
            r0.l(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void m(String r2, long r3) {
            d1.l r0 = this.a;
            if (r0 == null) goto L6;
            r0.m(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void n(String r4, String r5) {
            com.yy.base.logger.m.d("RoleService", "joinApprove onNoPermissionError cid:%s, id:%s", new Object[]{r4, r5});
            d1.l r0 = this.a;
            if (r0 == null) goto L6;
            r0.n(r4, r5);
            return;
        }
    }

    class f implements d1.p {
        final /* synthetic */ int a;
        final /* synthetic */ d1.p b;
        final /* synthetic */ d c;

        f(d r1, int r2, d1.p r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void a(String r2, int r3, String r4, Exception r5) {
            d1.p r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(r2, r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupRoleService", this.c.Eg() + ",setRole errorCode:%d, errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void c(String r3) {
            ToastUtils.l(com.yy.base.g.b, R.string.tips_already_in_other_famill_short);
            d1.p r0 = this.b;
            if (r0 == null) goto L6;
            r0.c(r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void d(String r7, long r8, boolean r10) {
            if (r10 == true) goto L6;
            d.Zh(this.c).E(r8, System.currentTimeMillis(), this.a);
            if (ChannelDefine.a == true) goto L6;
            com.yy.base.logger.m.l("FTRoomGroupRoleService", this.c.Eg() + ",setRole roleType:%d, uid:%s, role:%s", new Object[]{Integer.valueOf(this.a), String.valueOf(r8), String.valueOf(this.a)});
        L6:
            d1.p r9 = this.b;
            if (r9 == null) goto L10;
            r9.d(this.c.Eg(), r8, r10);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void e(String r3) {
            ToastUtils.l(com.yy.base.g.b, R.string.family_lv_not_enough_short);
            d1.p r0 = this.b;
            if (r0 == null) goto L6;
            r0.e(r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void f() {
            d1.p r0 = this.b;
            if (r0 == null) goto L6;
            r0.f();
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void g(String r2) {
            d1.p r0 = this.b;
            if (r0 == null) goto L6;
            r0.g(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void h(String r2) {
            d1.p r0 = this.b;
            if (r0 == null) goto L6;
            r0.h(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void i() {
            d1.p r0 = this.b;
            if (r0 == null) goto L6;
            r0.i();
            return;
        }
    }

    class g implements d1.a {
        final /* synthetic */ d1.a a;
        final /* synthetic */ d b;

        g(d r1, d1.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void a(String r2, int r3, String r4, Exception r5) {
            d1.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3, r4, r5);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void b(String r2, int r3) {
            d1.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void c(String r2, String r3) {
            d1.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.c(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void d(String r2, long r3) {
            d1.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.d(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void e(String r2, String r3) {
            d1.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.e(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void f(String r2, long r3) {
            d1.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.f(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void g(String r2, long r3) {
            d1.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.g(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void h(String r2, long r3) {
            d1.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.h(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void i(String r2, String r3) {
            d1.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.i(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void j(String r2, long r3) {
            d1.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.j(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void l(String r2, long r3) {
            d1.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.l(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void m(String r8, ChannelUser r9) {
            d.Zh(this.b).E(r9.uid, r9.time, r9.roleType);
            d1.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.m(r8, r9);
        L6:
            if (d.hi(this.b) == null) goto L9;
            d.ki(this.b).df().j0(this.b.Eg(), r9.roleType);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void n(String r2, String r3) {
            d1.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.n(r2, r3);
            return;
        }
    }

    class h implements com.yy.hiyo.channel.base.a.f {
        final /* synthetic */ d1.j a;
        final /* synthetic */ long b;
        final /* synthetic */ d c;

        h(d r1, d1.j r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.f
        public void a(String r18, int r19, String r20, Exception r21) {
            if (d.oi(this.c).containsKey(Long.valueOf(this.b)) == true) goto L5;
            d1.j r11 = this.a;
            if (r11 == null) goto L11;
            r11.a(r18, this.b, -1);
        L11:
            if (ChannelDefine.a == true) goto L14;
            com.yy.base.logger.m.l("FTRoomGroupRoleService", this.c.Eg() + ",banned errorCode:%d, errorTips:%s", new Object[]{Integer.valueOf(r19), r20});
            return;
        L14:
            return;
        L5:
            if (this.a == null) goto L11;
            this.a.a(r18, this.b, ((Long) d.oi(this.c).get(Long.valueOf(this.b))).longValue() - (System.currentTimeMillis() / 1000));
            goto L11
        }

        @Override // com.yy.hiyo.channel.base.a.f
        public void b(String r11, long r12, long r14, long r16) {
            if (this.a == null) goto L6;
            d.oi(this.c).put(Long.valueOf(r12), Long.valueOf(r14));
            this.a.a(r11, r12, r16);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupRoleService", this.c.Eg() + ",banned:%d, uid:%s, banTime:%d", new Object[]{String.valueOf(r12), Long.valueOf(r14)});
            return;
        }
    }

    class i implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ d1.b a;
        final /* synthetic */ long b;
        final /* synthetic */ long c;
        final /* synthetic */ d d;

        i(d r1, d1.b r2, long r3, long r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r3, String r4, Exception r5) {
            d1.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(d.ui(this.d), r3, r4, r5);
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void c() {
            d1.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void e() {
            com.yy.hiyo.channel.base.b.b(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            if (this.a == null) goto L6;
            d.oi(this.d).put(Long.valueOf(this.b), Long.valueOf(this.c));
            this.a.b(d.si(this.d), this.b, this.c);
            return;
        }
    }

    class j implements com.yy.hiyo.channel.base.a.d {
        final /* synthetic */ d1.d a;
        final /* synthetic */ d b;

        j(d r1, d1.d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.a.d
        public void a(int r3, String r4, Exception r5) {
            d1.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(this.b.Eg(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupRoleService", this.b.Eg() + ",getOnlineUserList errorCode:%d, errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.d
        public void b(y0 r2, com.yy.hiyo.proto.r.d r3, com.yy.hiyo.proto.r.d r4) {
            d1.d r5 = this.a;
            if (r5 == null) goto L6;
            r5.b(this.b.Eg(), r4, r2);
            return;
        }
    }

    class k implements com.yy.hiyo.channel.base.a.e {
        final /* synthetic */ d1.e a;
        final /* synthetic */ d b;

        k(d r1, d1.e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.a.e
        public void a(int r3, String r4, Exception r5) {
            d1.e r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(this.b.Eg(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupRoleService", this.b.Eg() + ",getChannelOnlineWithStatusUserList errorCode:%d, errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.e
        public void b(a1 r2, com.yy.hiyo.proto.r.d r3, com.yy.hiyo.proto.r.d r4) {
            d1.e r5 = this.a;
            if (r5 == null) goto L6;
            r5.b(this.b.Eg(), r4, r2);
            return;
        }
    }

    class l implements com.yy.hiyo.channel.base.a.d {
        final /* synthetic */ d1.d a;
        final /* synthetic */ d b;

        l(d r1, d1.d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.a.d
        public void a(int r3, String r4, Exception r5) {
            d1.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(this.b.Eg(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupRoleService", this.b.Eg() + ",getOnlineUserList errorCode:%d, errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.d
        public void b(y0 r2, com.yy.hiyo.proto.r.d r3, com.yy.hiyo.proto.r.d r4) {
            d1.d r5 = this.a;
            if (r5 == null) goto L6;
            r5.b(this.b.Eg(), r4, r2);
            return;
        }
    }

    class m implements com.yy.hiyo.channel.base.a.d {
        final /* synthetic */ d1.d a;
        final /* synthetic */ d b;

        m(d r1, d1.d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.a.d
        public void a(int r3, String r4, Exception r5) {
            d1.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(this.b.Eg(), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupRoleService", this.b.Eg() + ",getPotentialOnlineUserList errorCode:%d, errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.d
        public void b(y0 r2, com.yy.hiyo.proto.r.d r3, com.yy.hiyo.proto.r.d r4) {
            d1.d r5 = this.a;
            if (r5 == null) goto L6;
            r5.b(this.b.Eg(), r4, r2);
            return;
        }
    }

    class n implements d1.c {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ d1.i c;
        final /* synthetic */ d d;

        n(d r1, int r2, int r3, d1.i r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.c
        public void a(String r2, int r3, String r4, Exception r5) {
            d1.i r6 = this.c;
            if (r6 == null) goto L6;
            r6.a(d.Hi(this.d), r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupRoleService", this.d.Eg() + ",getMemberAndMasterList errorCode:%d, errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.c
        public void b(String r7, ArrayList<ChannelUser> r8) {
            if (r8 != null) goto L6;
            r8 = new ArrayList(0);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupRoleService", this.d.Eg() + ",getMemberAndMaster success num:%d, offset:%d, list:%s, total:%d", new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), r8.toString(), Integer.valueOf(r8.size())});
        L9:
            if (this.b < r8.size()) goto L15;
            d1.i r9 = this.c;
            if (r9 == null) goto L28;
            com.yy.hiyo.channel.base.service.j r0 = d.vi(this.d);
            long r1 = r8.size();
            ArrayList r10 = new ArrayList();
        L13:
            r9.b(r0, r1, r10);
            return;
        L28:
            return;
        L15:
            if (this.a >= 0) goto L17;
        L25:
            r9 = this.c;
            if (r9 == null) goto L32;
            r0 = d.Fi(this.d);
            r1 = r8.size();
            r10 = new ArrayList();
            goto L13
        L32:
            return;
        L17:
            if (r8.size() <= 0) goto L25;
            if ((this.a + this.b) < r8.size()) goto L21;
            int r11 = r8.size();
        L22:
            d1.i r2 = this.c;
            if (r2 == null) goto L30;
            r2.b(d.Bi(this.d), r8.size(), new ArrayList(r8.subList(this.b, r11)));
            return;
        L30:
            return;
        L21:
            r11 = this.a + this.b;
            goto L22
        }
    }

    class o implements d1.i {
        final /* synthetic */ d1.i a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ d e;

        o(d r1, d1.i r2, int r3, int r4, int r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void a(com.yy.hiyo.channel.base.service.j r2, int r3, String r4, Exception r5) {
            d1.i r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroupRoleService", this.e.Eg() + ",getRoleList errorCode:%d, errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void b(com.yy.hiyo.channel.base.service.j r4, long r5, List<ChannelUser> r7) {
            d1.i r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r4, r5, r7);
        L6:
            if (ChannelDefine.a == true) goto L13;
            String r6 = this.e.Eg() + ",getRoleList roleType:%d, num:%d, offset:%d, list:%s, total:%d";
            Object[] r1 = new Object[5];
            r1[0] = Integer.valueOf(this.b);
            r1[1] = Integer.valueOf(this.c);
            r1[2] = Integer.valueOf(this.d);
            if (r7 == null) goto L10;
            String r8 = r7.toString();
        L11:
            r1[3] = r8;
            r1[4] = Long.valueOf(r5);
            com.yy.base.logger.m.l("FTRoomGroupRoleService", r6, r1);
            return;
        L10:
            r8 = "";
            goto L11
        }
    }

    class p implements d1.n {
        final /* synthetic */ List a;
        final /* synthetic */ d1.o b;
        final /* synthetic */ d c;

        p(d r1, List r2, d1.o r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.n
        public void a(int r3, String r4, Exception r5) {
            d1.o r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(this.c.Eg(), r3, r4, r5);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.n
        public void b(HashMap<Long, String> r6) {
            HashMap<Long, Boolean> r0 = new HashMap(this.a.size());
            Iterator r1 = this.a.iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            Long r2 = (Long) r1.next();
            r0.put(r2, Boolean.valueOf(p1.k(r6.get(r2), this.c.Eg())));
            goto L4
        L6:
            d1.o r7 = this.b;
            if (r7 == null) goto L11;
            r7.b(this.c.Eg(), r0);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.n
        public /* synthetic */ void c(HashMap r1, List r2) {
            g1.a(this, r1, r2);
        }
    }

    class q implements Runnable {
        final /* synthetic */ d1.h a;
        final /* synthetic */ d b;

        q(d r1, d1.h r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            d1.h r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(this.b.Eg(), -1, "", null);
            return;
        }
    }

    public d(com.yy.hiyo.channel.base.service.j r3, com.yy.hiyo.channel.service.data.l r4) {
        super(r3, r4);
        this.f = new HashMap();
        this.j = new AuthorizationData();
        this.d = new com.yy.hiyo.channel.service.role.b(Eg(), r4, this);
        this.g = new com.yy.hiyo.channel.service.request.a();
        u.W(new a(this, r3));
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Bi(d r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Fi(d r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Hi(d r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Mi(d r0) {
        return r0.a;
    }

    public static /* synthetic */ void Nh(ChannelInfo r0) {
        Vi(r0);
    }

    static /* synthetic */ void Ni(d r0, String r1) {
        r0.Yi(r1);
    }

    static /* synthetic */ void Pi(d r0, String r1, boolean r2) {
        r0.cj(r1, r2);
    }

    static /* synthetic */ void Qi(d r0, ChannelInfo r1) {
        r0.ij(r1);
    }

    private long Ri() {
        m1 r0 = this.a.T2().g6().getSeatByIndex(1);
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.b;
    }

    static /* synthetic */ y.b Th(d r0) {
        return r0.h;
    }

    private static /* synthetic */ void Vi(ChannelInfo r4) {
        ((t) ServiceManagerProxy.d().U(t.class)).zd(EnterParam.of(r4.getChannelId()).Z(0).a0(new EntryInfo(FirstEntType.FAMILY, "-1", "-1")).V());
    }

    static /* synthetic */ y.b Wh(d r0, y.b r1) {
        r0.h = r1;
        return r1;
    }

    private void Yi(String r2) {
        com.yy.framework.core.y r0 = com.yy.framework.core.y.a(v2.g);
        r0.b = r2;
        com.yy.framework.core.z.i().l(r0);
    }

    static /* synthetic */ com.yy.hiyo.channel.service.role.b Zh(d r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j bi(d r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j ci(d r0) {
        return r0.a;
    }

    private void cj(String r3, boolean r4) {
        com.yy.framework.core.y r0 = com.yy.framework.core.y.a(com.yy.appbase.notify.a.S0);
        r0.b = new Pair(r3, Boolean.valueOf(r4));
        com.yy.framework.core.z.i().l(r0);
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j fi(d r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j gi(d r0) {
        return r0.a;
    }

    static /* synthetic */ g0 hi(d r0) {
        return r0.b;
    }

    private void ij(final ChannelInfo r4) {
        new com.yy.framework.core.ui.dialog.frame.h(this.a.getContext()).x(new com.yy.hiyo.channel.service.role.ui.c(r4, new com.yy.hiyo.channel.service.role.c(r4)));
    }

    static /* synthetic */ g0 ki(d r0) {
        return r0.b;
    }

    static /* synthetic */ HashMap oi(d r0) {
        return r0.f;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j si(d r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j ui(d r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j vi(d r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void C2(long r8, int r10, String r11, d1.p r12) {
        this.g.h0(Eg(), r8, r10, r11, new f(this, r10, r12));
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void C9(int r2, int r3, d1.i r4, boolean r5) {
        n r0 = new n(this, r2, r3, r4);
        com.yy.hiyo.channel.service.role.b r6 = this.d;
        if (r5 == false) goto L5;
        r6.l(r0);
        return;
    L5:
        r6.n(r0);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    @MainThread
    public List<ChannelUser> D3(int r3, int r4) {
        if (r3 <= 0) goto L16;
        if (r4 < 0) goto L16;
        List<ChannelUser> r0 = this.d.m();
        if (r0 != null) goto L10;
        return Collections.emptyList();
    L10:
        if (r4 < r0.size()) goto L14;
        return Collections.emptyList();
    L14:
        return r0.subList(r4, Math.min(r3 + r4, r0.size()));
    L16:
        return Collections.emptyList();
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void E4(com.yy.hiyo.proto.r.d r4, d1.d r5) {
        this.g.Q(Eg(), r4, new m(this, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public boolean E5(long r4, d1.j r6) {
        this.g.z(Eg(), r4, new h(this, r6, r4));
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public boolean G8(long r4) {
        com.yy.hiyo.channel.base.service.j r0 = this.a;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.R2().yf().mode == 1) goto L8;
        ChannelDetailInfo r1 = this.a.x().a1();
        if (r1 == null) goto L12;
        String r2 = r1.baseInfo.pid;
    L14:
        if (TextUtils.isEmpty(r2) == false) goto L16;
    L25:
        return false;
    L16:
        if (this.a.y3() == null) goto L25;
        com.yy.hiyo.channel.base.service.j r3 = this.a.y3().tm(r2);
        if (r3 == null) goto L25;
        if (r3.t3() == null) goto L25;
        return r3.t3().O(r4);
    L12:
        r2 = "";
        goto L14
    L8:
        return O(r4);
    }

    @Override // com.yy.hiyo.channel.service.a
    public void Gg(long r8, boolean r10, long r11) {
        this.f.put(Long.valueOf(com.yy.appbase.account.b.n()), Long.valueOf(r11));
        this.d.A(com.yy.appbase.account.b.n(), r10, r11);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public int H1(long r2) {
        return this.d.q(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void Ha(int r2, int r3, d1.i r4) {
        C9(r2, r3, r4, true);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void Hd(String r4, boolean r5, d1.a r6) {
        this.g.p(Eg(), r4, r5, new g(this, r6));
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public /* synthetic */ boolean I8(long r1) {
        return c1.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public /* synthetic */ boolean J() {
        return c1.c(this);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public long K() {
        if (this.a.x() != null) goto L5;
    L19:
        return 0;
    L5:
        if (this.a.x().a1() == null) goto L19;
        if (this.a.x().a1().baseInfo.isLoopMicRoom() == true) goto L9;
        ChannelDetailInfo r0 = this.a.x().a1();
        if (ChannelDefine.n(this.a.R2().yf().mode) == false) goto L15;
        return r0.baseInfo.ownerUid;
    L15:
        if (this.a.R2().yf().mode != 11) goto L18;
        return 0;
    L18:
        return Ri();
    L9:
        return Ri();
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public List<ChannelUser> L2(int r5) {
        List<ChannelUser> r0 = this.d.m();
        if (r0 == null) goto L5;
        ArrayList r1 = new ArrayList();
        Iterator<ChannelUser> r2 = r0.iterator();
    L8:
        if (r2.hasNext() == false) goto L12;
        ChannelUser r3 = r2.next();
        if (r3.roleType != r5) goto L8;
        r1.add(r3);
        goto L8
    L12:
        return r1;
    L5:
        return Collections.emptyList();
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public boolean Le(long r5) {
        com.yy.hiyo.linkmic.base.bean.b r0 = this.i;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.h() != null) goto L8;
        return false;
    L8:
        if (r5 != this.i.h().longValue()) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void Lh(boolean r2) {
        this.d.G(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void M2(com.yy.hiyo.proto.r.d r4, d1.d r5) {
        this.g.P(Eg(), r4, new l(this, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public /* synthetic */ boolean N() {
        return c1.a(this);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public long N5() {
        return this.d.o();
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void Na(d1.m r3) {
        this.d.j(this.a.e(), r3);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public /* synthetic */ boolean O(long r1) {
        return c1.e(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void R(com.yy.hiyo.linkmic.base.bean.b r1) {
        this.i = r1;
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public /* synthetic */ boolean S1() {
        return c1.b(this);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void S2(long r11, long r13, d1.b r15) {
        this.g.a0(Eg(), r11, r13, new i(this, r15, r11, r13));
    }

    public com.yy.hiyo.channel.service.role.b Ui() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void a2(com.yy.hiyo.proto.r.d r4, d1.d r5) {
        this.g.D(Eg(), r4, new j(this, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public AuthorizationData a8() {
        return this.j;
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public int d4() {
        return this.d.q(com.yy.appbase.account.b.n());
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void f7() {
        com.yy.base.logger.m.l("RoleService", "updateMemberCacheFromServer cid:%s", new Object[]{Eg()});
        this.d.n(null);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public HashMap<Long, ChannelUser> f9(List<Long> r4, d1.g r5) {
        if (r4 == null) goto L9;
        if (r4.size() <= 0) goto L9;
        return this.d.u(r4, r5);
    L9:
        if (u.O() == false) goto L12;
        if (r5 == null) goto L14;
        r5.a(Eg(), -1, "", null);
    L14:
        return new HashMap();
    L12:
        u.W(new b(this, r5));
        goto L14
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void g0(w0 r2, d1.c r3) {
        this.d.I(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void i2(String r8, String r9, String r10, d1.k r11) {
        if (com.yy.hiyo.login.base.utils.a.a(3) == false) goto L7;
        if (r11 == null) goto L9;
        r11.a(Eg(), -1, "guest login", null);
        return;
    L9:
        return;
    L7:
        this.g.q(Eg(), r8, r9, r10, new C1766d(this, r11));
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public boolean ig(long r4) {
        if (K() != r4) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public boolean j1(long r2) {
        if (O(r2) == false) goto L5;
    L10:
        return true;
    L5:
        if (N() == true) goto L10;
        if (G8(r2) == true) goto L10;
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public int jd() {
        com.yy.hiyo.linkmic.base.bean.b r0 = this.i;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.i();
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void kg(String r2, d1.k r3) {
        i2(r2, "", "", r3);
    }

    @Override // com.yy.hiyo.channel.service.a
    public void kh(long r2, int r4) {
        this.d.B(r2, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void l7(com.yy.hiyo.proto.r.d r4, d1.e r5) {
        this.g.E(Eg(), r4, new k(this, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public long lc() {
        m1 r0 = this.a.T2().g6().getSeatByIndex(1);
        if (r0 == null) goto L7;
        return r0.b;
    L7:
        return K();
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void n2(d1.m r3) {
        this.d.H(this.a.e(), r3);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public int pa(long r2, d1.f r4) {
        return this.d.p(r2, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public HashMap<Long, Integer> sa(List<Long> r4, d1.h r5) {
        if (r4 == null) goto L9;
        if (r4.size() <= 0) goto L9;
        return this.d.s(r4, r5);
    L9:
        if (u.O() == false) goto L12;
        if (r5 == null) goto L14;
        r5.a(Eg(), -1, "", null);
    L14:
        return new HashMap();
    L12:
        u.W(new q(this, r5));
        goto L14
    }

    @Override // com.yy.hiyo.channel.service.a
    public void sh(boolean r2, ChannelDetailInfo r3, x r4) {
        super.sh(r2, r3, r4);
        this.d.C(r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void t5(n0 r4, d1.l r5) {
        this.g.U(Eg(), r4, new e(this, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void vb(int r10, int r11, int r12, d1.i r13) {
        this.d.r(this.a, r10, r11, r12, new o(this, r13, r10, r11, r12));
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void vg(List<Long> r3, d1.o r4) {
        com.yy.hiyo.channel.service.request.role.a.F(true, false, r3, new p(this, r3, r4));
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void w2(HashMap<Long, Integer> r4, String r5, d1.q r6) {
        this.g.i0(Eg(), r4, r5, new c(this, r4, r6));
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public void wd(d1.f r4) {
        this.d.p(com.yy.appbase.account.b.n(), r4);
    }

    @Override // com.yy.hiyo.channel.service.role.b.k
    public y x() {
        return this.a.x();
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public boolean x4(long r3) {
        int r4 = H1(r3);
        if (r4 != 10) goto L5;
    L10:
        boolean r5 = true;
    L11:
        if (r5 == false) goto L15;
        com.yy.hiyo.channel.base.service.m r6 = (com.yy.hiyo.channel.base.service.m) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.m.class);
        if (r6 == null) goto L15;
        r6.vh(Eg(), ChannelJoinStatus.JOINED);
    L15:
        return r5;
    L5:
        if (r4 == 15) goto L10;
        if (r4 == 5) goto L10;
        r5 = false;
        goto L11
    }

    @Override // com.yy.hiyo.channel.base.service.d1
    public com.yy.hiyo.linkmic.base.bean.b x6() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void xh() {
        this.d.D();
        super.xh();
    }

    @Override // com.yy.hiyo.channel.service.a
    public void yh(com.yy.hiyo.channel.base.bean.q r8) {
        int r0 = r8.b;
        if (r0 != com.yy.hiyo.channel.base.bean.q.b.I) goto L8;
        NotifyDataDefine.UserRoleChange r9 = r8.c.L;
        if (r9 == null) goto L18;
        this.d.E(r9.uid, 1, r9.roleType);
        return;
    L18:
        return;
    L8:
        if (r0 != com.yy.hiyo.channel.base.bean.q.b.H) goto L11;
        return;
    L11:
        if (r0 != com.yy.hiyo.channel.base.bean.q.b.G) goto L20;
        NotifyDataDefine.AcceptRole r10 = r8.c.K;
        if (r10 != null) goto L15;
        return;
    L15:
        if (r10.accept == false) goto L22;
        this.d.E(r10.uid, r10.getTime(), r10.roleType);
        return;
    L22:
        return;
    }
}
