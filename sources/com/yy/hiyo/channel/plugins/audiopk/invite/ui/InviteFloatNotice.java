package com.yy.hiyo.channel.plugins.audiopk.invite.ui;

import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.pk.MatchingPanel;
import com.yy.hiyo.channel.pk.PkBeInvitedPanel;
import com.yy.hiyo.channel.plugins.audiopk.pk.AudioPkReportTrack;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class InviteFloatNotice implements com.yy.hiyo.channel.plugins.audiopk.invite.data.e {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.audiopk.invite.ui.b a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.audiopk.invite.ui.a b;

    @Nullable
    private com.yy.appbase.floatnotice.a c;
    private boolean d;

    @Nullable
    private MatchingPanel f;

    @Nullable
    private PkBeInvitedPanel g;
    private boolean h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements t {
        final /* synthetic */ InviteFloatNotice a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ long d;

        b(InviteFloatNotice r1, String r2, long r3, long r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.d("FTAPKIFN", "showAcceptFloatNotice get usr info error uid: %d, inviteId: %s, msg: %s", new Object[]{Long.valueOf(this.d), this.b, r3});
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfoKSList");
            if (r5.isEmpty() == true) goto L5;
            InviteFloatNotice.l(this.a, r5.get(0), this.b, this.c);
            return;
        L5:
            com.yy.base.logger.m.d("FTAPKIFN", "showAcceptFloatNotice usr info is empty uid: %d, inviteId: %s", new Object[]{Long.valueOf(this.d), this.b});
        }
    }

    public static final class c implements com.yy.framework.core.ui.l.e {
        final /* synthetic */ InviteFloatNotice a;

        c(InviteFloatNotice r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.e
        public void N8(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void Yd(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void o9(@Nullable com.yy.framework.core.ui.l r1) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void t3(@Nullable com.yy.framework.core.ui.l r4) {
            AudioPkReportTrack.a.z(InviteFloatNotice.c(this.a).e(), com.yy.appbase.account.b.n());
        }

        @Override // com.yy.framework.core.ui.l.e
        public /* synthetic */ void w5() {
            com.yy.framework.core.ui.m.a(this);
        }
    }

    public static final class d implements t {
        final /* synthetic */ InviteFloatNotice a;

        d(InviteFloatNotice r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            com.yy.base.logger.m.d("FTAPKIFN", "showAcceptFloatNotice get usr info error uid: %d", new Object[]{Long.valueOf(com.yy.appbase.account.b.n())});
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfoKSList");
            if (r5.isEmpty() == true) goto L7;
            String r6 = r5.get(0).avatar + x1.t(75, true);
            PkBeInvitedPanel r0 = InviteFloatNotice.g(this.a);
            if (r0 == null) goto L9;
            r0.setOwnerAvatar(r6);
            return;
        L9:
            return;
        L7:
            com.yy.base.logger.m.d("FTAPKIFN", "showAcceptFloatNotice usr info is empty uid: %d", new Object[]{Long.valueOf(com.yy.appbase.account.b.n())});
        }
    }

    public static final class e implements com.yy.framework.core.ui.l.e {
        final /* synthetic */ InviteFloatNotice a;

        e(InviteFloatNotice r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.e
        public void N8(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void Yd(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void o9(@Nullable com.yy.framework.core.ui.l r4) {
            AudioPkReportTrack.a.b(InviteFloatNotice.c(this.a).e(), com.yy.appbase.account.b.n());
        }

        @Override // com.yy.framework.core.ui.l.e
        public void t3(@Nullable com.yy.framework.core.ui.l r4) {
            AudioPkReportTrack.a.y(InviteFloatNotice.c(this.a).e(), com.yy.appbase.account.b.n());
        }

        @Override // com.yy.framework.core.ui.l.e
        public /* synthetic */ void w5() {
            com.yy.framework.core.ui.m.a(this);
        }
    }

    static {
        k = new a(null);
    }

    public InviteFloatNotice(@NotNull com.yy.hiyo.channel.plugins.audiopk.invite.ui.b r2, @NotNull com.yy.hiyo.channel.plugins.audiopk.invite.ui.a r3) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        Intrinsics.checkNotNullParameter(r3, "behavior");
        this.a = r2;
        this.b = r3;
        this.i = kotlin.k.b(new InviteFloatNotice$countdownTask$2(this));
        this.j = kotlin.k.b(new InviteFloatNotice$floatNoticeListener$2(this));
    }

    private final void B(com.yy.appbase.floatnotice.a r6) {
        this.d = false;
        int r0 = ((Number) r6.n("float_type", 0)).intValue();
        String r3 = x0.k(R.string.tips_tittle_invite_other);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tips_tittle_invite_other)");
        com.yy.appbase.floatnotice.d r2 = new com.yy.appbase.floatnotice.d(r3);
        r2.b(x0.e(R.drawable.shape_bg_ffb717_16dp));
        r2.c(-1);
        com.yy.appbase.floatnotice.a r7 = com.yy.appbase.floatnotice.a.l.a(r6);
        r7.x(5000);
        r7.v(r2);
        if (r0 != 3) goto L5;
        String r4 = x0.k(R.string.tips_tittle_no_match);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_tittle_no_match)");
        com.yy.appbase.floatnotice.d r5 = new com.yy.appbase.floatnotice.d(r4);
        r5.d(Float.valueOf(14.0f));
    L6:
        r7.w(r5);
        r7.u("float_type", Integer.valueOf(r0 + 1));
        v.r().e(com.yy.hiyo.im.m.s, r7);
        this.c = r7;
        return;
    L5:
        String r8 = x0.k(R.string.tips_tittle_other_no_answer);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.tips_tittle_other_no_answer)");
        r5 = new com.yy.appbase.floatnotice.d(r8);
        goto L6
    }

    private final void C(String r8) {
        final com.yy.appbase.floatnotice.a r0 = this.c;
        if (r0 == null) goto L11;
        int r4 = ((Number) r0.n("float_type", 0)).intValue();
        String r5 = (String) r0.n("inviteId", "");
        if (r4 == 1) goto L7;
    L9:
        com.yy.base.logger.m.d("FTAPKIFN", "showRejectFloatNotice is not invite inviteId: %s, floatType: %d", new Object[]{r8, Integer.valueOf(r4)});
    L10:
        Unit r1 = Unit.a;
    L12:
        if (r1 != null) goto L15;
        com.yy.base.logger.m.d("FTAPKIFN", "showRejectFloatNotice is not show inviteId: %s", new Object[]{r8});
        return;
    L15:
        return;
    L7:
        if (p1.k(r8, r5) == false) goto L9;
        u();
        v.r().e(com.yy.hiyo.im.m.t, r0.q());
        u.X(new com.yy.hiyo.channel.plugins.audiopk.invite.ui.e(r0, this), 500);
        goto L10
    L11:
        r1 = null;
        goto L12
    }

    private static final void D(com.yy.appbase.floatnotice.a r3, InviteFloatNotice r4) {
        Intrinsics.checkNotNullParameter(r3, "$it");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.appbase.floatnotice.a r5 = com.yy.appbase.floatnotice.a.l.a(r3);
        r5.x(5000);
        String r1 = x0.k(R.string.tips_pk_refused);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_pk_refused)");
        r5.w(new com.yy.appbase.floatnotice.d(r1));
        String r2 = x0.k(R.string.tips_tittle_invite_other);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.tips_tittle_invite_other)");
        com.yy.appbase.floatnotice.d r0 = new com.yy.appbase.floatnotice.d(r2);
        r0.b(x0.e(R.drawable.shape_bg_ffb717_16dp));
        r0.c(-1);
        r5.v(r0);
        r5.u("float_type", 6);
        r4.c = r5;
        v.r().e(com.yy.hiyo.im.m.s, r5);
    }

    private final void E(long r10) {
        final com.yy.appbase.floatnotice.a r0 = this.c;
        if (r0 == null) goto L13;
        int r2 = ((Number) r0.n("float_type", 0)).intValue();
        com.yy.appbase.floatnotice.a r3 = com.yy.appbase.floatnotice.a.l.a(r0);
        r3.x(r10);
        if (r2 != 3) goto L7;
        String r1 = x0.l(R.string.tips_tittle_matching, new Object[]{Long.valueOf(r10 / ((long) 1000))});
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_…atching, duration / 1000)");
        com.yy.appbase.floatnotice.d r4 = new com.yy.appbase.floatnotice.d(r1);
        r4.d(Float.valueOf(14.0f));
        r3.w(r4);
    L8:
        v.r().e(com.yy.hiyo.im.m.u, r3);
        if (r10 <= 1000) goto L11;
        u.Y(n());
        u.X(n(), 1000);
    L12:
        this.c = r3;
        Unit r11 = Unit.a;
    L14:
        if (r11 != null) goto L17;
        u();
        return;
    L17:
        return;
    L11:
        u.X(new com.yy.hiyo.channel.plugins.audiopk.invite.ui.d(this, r0), 1500);
        goto L12
    L7:
        String r5 = x0.l(R.string.botton_float_pk_cancel, new Object[]{Long.valueOf(r10 / ((long) 1000))});
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.botto…_cancel, duration / 1000)");
        com.yy.appbase.floatnotice.d r6 = new com.yy.appbase.floatnotice.d(r5);
        r6.b(x0.e(R.drawable.shape_stroke_eeeeee_16dp));
        r6.c(-16777216);
        r3.v(r6);
        goto L8
    L13:
        r11 = null;
        goto L14
    }

    private static final void F(InviteFloatNotice r1, com.yy.appbase.floatnotice.a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$it");
        if (r1.d == true) goto L6;
        r1.B(r2);
        return;
    }

    public static /* synthetic */ void a(InviteFloatNotice r0, com.yy.appbase.floatnotice.a r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void b(com.yy.appbase.floatnotice.a r0, InviteFloatNotice r1) {
        D(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.audiopk.invite.ui.a c(InviteFloatNotice r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.audiopk.invite.ui.b d(InviteFloatNotice r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.appbase.floatnotice.a e(InviteFloatNotice r0) {
        return r0.c;
    }

    public static final /* synthetic */ MatchingPanel f(InviteFloatNotice r0) {
        return r0.f;
    }

    public static final /* synthetic */ PkBeInvitedPanel g(InviteFloatNotice r0) {
        return r0.g;
    }

    public static final /* synthetic */ void h(InviteFloatNotice r0, String r1, long r2) {
        r0.t(r1, r2);
    }

    public static final /* synthetic */ void i(InviteFloatNotice r0) {
        r0.u();
    }

    public static final /* synthetic */ void j(InviteFloatNotice r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void k(InviteFloatNotice r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void l(InviteFloatNotice r0, UserInfoKS r1, String r2, long r3) {
        r0.w(r1, r2, r3);
    }

    public static final /* synthetic */ void m(InviteFloatNotice r0, long r1) {
        r0.E(r1);
    }

    private final Runnable n() {
        return (Runnable) this.i.getValue();
    }

    private final InviteFloatNotice$floatNoticeListener$2.AnonymousClass1 o() {
        return (InviteFloatNotice$floatNoticeListener$2.AnonymousClass1) this.j.getValue();
    }

    private final void r(String r8) {
        com.yy.appbase.floatnotice.a r0 = this.c;
        if (r0 == null) goto L11;
        int r4 = ((Number) r0.n("float_type", 0)).intValue();
        String r5 = (String) r0.n("inviteId", "");
        if (r4 == 1) goto L7;
    L9:
        com.yy.base.logger.m.d("FTAPKIFN", "cancelAcceptFloatNotice inviteId: %s, type: %d, lastId: %s", new Object[]{r8, Integer.valueOf(r4), r5});
    L10:
        Unit r1 = Unit.a;
    L12:
        if (r1 != null) goto L15;
        com.yy.base.logger.m.d("FTAPKIFN", "cancelAcceptFloatNotice is not show inviteId: %s", new Object[]{r8});
        return;
    L15:
        return;
    L7:
        if (p1.k(r8, r5) == false) goto L9;
        u();
        v.r().e(com.yy.hiyo.im.m.t, r0.q());
        goto L10
    L11:
        r1 = null;
        goto L12
    }

    private final void s(String r9) {
        com.yy.appbase.floatnotice.a r0 = this.c;
        Unit r2 = null;
        if (r0 == null) goto L18;
        int r5 = ((Number) r0.n("float_type", 0)).intValue();
        String r6 = (String) r0.n("inviteId", "");
        if (r5 != 1) goto L10;
        if (p1.k(r9, r6) == false) goto L10;
        u();
        v.r().e(com.yy.hiyo.im.m.t, r0.q());
    L17:
        r2 = Unit.a;
    L10:
        if (r5 == 5) goto L12;
    L16:
        com.yy.base.logger.m.d("FTAPKIFN", "cancelAcceptFloatNotice inviteId: %s, type: %d, lastId: %s", new Object[]{r9, Integer.valueOf(r5), r6});
        goto L17
    L12:
        if (p1.k(r9, r6) == false) goto L16;
        u();
        PkBeInvitedPanel r1 = this.g;
        if (r1 == null) goto L18;
        r1.Y();
    L18:
        if (r2 != null) goto L21;
        com.yy.base.logger.m.d("FTAPKIFN", "cancelAcceptFloatNotice is not show inviteId: %s", new Object[]{r9});
        return;
    }

    private final void t(String r10, long r11) {
        AudioPkReportTrack r0 = AudioPkReportTrack.a;
        if (r0.t() <= 0) goto L8;
        long r5 = (SystemClock.elapsedRealtime() - r0.t()) / ((long) 1000);
        if (r5 <= 0) goto L9;
        r0.B(this.b.e(), r5, r10, com.yy.appbase.account.b.n(), r11);
        return;
    L9:
        return;
    }

    private final void u() {
        this.c = null;
        u.Y(n());
    }

    private final void v(long r10, String r12, long r13) {
        com.yy.appbase.floatnotice.a r0 = this.c;
        if (r0 == null) goto L7;
        u();
        v.r().e(com.yy.hiyo.im.m.t, r0.q());
        int r2 = ((Number) r0.n("float_type", 0)).intValue();
        com.yy.base.logger.m.d("FTAPKIFN", "showAcceptFloatNotice type: %d", new Object[]{Integer.valueOf(r2)});
        if (r2 != 1) goto L7;
        String r1 = (String) r0.n("inviteId", "");
        ((Number) r0.n("uid", 0L)).longValue();
        this.a.K3(r1, InviteFloatNotice$showAcceptFloatNotice$1$1.INSTANCE);
    L7:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r10, new b(this, r12, r13, r10));
    }

    private final void w(UserInfoKS r17, String r18, long r19) {
        this.d = false;
        String r3 = x0.k(R.string.btn_join);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.btn_join)");
        com.yy.appbase.floatnotice.d r8 = new com.yy.appbase.floatnotice.d(r3);
        r8.b(x0.e(R.drawable.shape_bg_ffb717_16dp));
        r8.c(-1);
        String r10 = x0.k(R.string.short_pk);
        String r4 = x0.l(R.string.tips_tittle_invitee, new Object[]{r10});
        int r5 = r10.length();
        Intrinsics.checkNotNullExpressionValue(r4, "play");
        Intrinsics.checkNotNullExpressionValue(r10, "pk");
        int r6 = kotlin.text.h.h0(r4, r10, 0, false, 6, null);
        SpannableStringBuilder r7 = new SpannableStringBuilder(r4);
        r7.setSpan(new ForegroundColorSpan(x0.b(R.color.color_ffb717)), r6, r5 + r6, 34);
        String r9 = r17.avatar;
        Intrinsics.checkNotNullExpressionValue(r9, "user.avatar");
        com.yy.appbase.floatnotice.c r11 = new com.yy.appbase.floatnotice.c(0, r9, 1, null);
        String r12 = r17.nick;
        Intrinsics.checkNotNullExpressionValue(r12, "user.nick");
        com.yy.appbase.floatnotice.a r13 = new com.yy.appbase.floatnotice.a(r11, null, new com.yy.appbase.floatnotice.d(r12), new com.yy.appbase.floatnotice.d(r7), r8, r19);
        this.c = r13;
        Intrinsics.e(r13);
        r13.u("float_type", 5);
        com.yy.appbase.floatnotice.a r2 = this.c;
        Intrinsics.e(r2);
        r2.u("inviteId", r18);
        com.yy.appbase.floatnotice.a r14 = this.c;
        Intrinsics.e(r14);
        r14.u("uid", Long.valueOf(r17.uid));
        com.yy.appbase.floatnotice.a r15 = this.c;
        Intrinsics.e(r15);
        r15.y(o());
        com.yy.appbase.floatnotice.a r16 = this.c;
        Intrinsics.e(r16);
        r16.h(new String[]{"ChannelWindow"});
        if (this.g != null) goto L5;
        PkBeInvitedPanel r20 = new PkBeInvitedPanel(this.b.getContext());
        this.g = r20;
        Intrinsics.e(r20);
        r20.setListener(new c(this));
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(com.yy.appbase.account.b.n(), new d(this));
    L5:
        PkBeInvitedPanel r21 = this.g;
        Intrinsics.e(r21);
        r21.setInviterAvatar(r17.avatar + x1.t(75, true));
        com.yy.appbase.floatnotice.a r22 = this.c;
        Intrinsics.e(r22);
        r21.b0(r22);
        r21.Z(this.b.a());
        RelationInfo r1 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).zE(r17.uid);
        PkBeInvitedPanel r23 = this.g;
        if (r23 == null) goto L9;
        r23.setFriendFlagVisible(r1.isFriend());
        return;
    }

    public final void A() {
        MatchingPanel r0 = this.f;
        if (r0 == null) goto L6;
        r0.b0(this.b.a());
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.data.e
    public void Cb(@NotNull String r1, long r2, int r4) {
        com.yy.hiyo.channel.plugins.audiopk.invite.data.e.a.a(this, r1, r2, r4);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.data.e
    public void Jc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "inviteId");
        C(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.data.e
    public void W9(@NotNull String r8, long r9, int r11) {
        Intrinsics.checkNotNullParameter(r8, "inviteId");
        if (this.a.ec() == false) goto L6;
        v(r9, r8, r11);
        return;
    }

    public final boolean p() {
        if (this.h == true) goto L5;
    L7:
        return false;
    L5:
        if (this.f == null) goto L7;
        return true;
    }

    public final void q() {
        com.yy.appbase.floatnotice.a r0 = this.c;
        if (r0 == null) goto L5;
        v.r().e(com.yy.hiyo.im.m.t, r0.q());
    L5:
        MatchingPanel r1 = this.f;
        if (r1 == null) goto L8;
        r1.destroy();
    L8:
        PkBeInvitedPanel r2 = this.g;
        if (r2 == null) goto L11;
        r2.destroy();
    L11:
        u();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.data.e
    public boolean ua(int r1) {
        return !this.a.e3();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.data.e
    public void ub(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "inviteId");
        s(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.data.e
    public void v8(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "inviteId");
        r(r2);
    }

    public final void x(@NotNull com.yy.hiyo.channel.plugins.audiopk.invite.data.j r16, long r17, @NotNull String r19) {
        Intrinsics.checkNotNullParameter(r16, "room");
        Intrinsics.checkNotNullParameter(r19, "inviteId");
        this.d = false;
        String r5 = x0.l(R.string.botton_float_pk_cancel, new Object[]{Long.valueOf(r17 / ((long) 1000))});
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.botto…_cancel, duration / 1000)");
        com.yy.appbase.floatnotice.d r10 = new com.yy.appbase.floatnotice.d(r5);
        r10.b(x0.e(R.drawable.shape_stroke_eeeeee_16dp));
        r10.c(-16777216);
        com.yy.appbase.floatnotice.c r6 = new com.yy.appbase.floatnotice.c(0, r16.a(), 1, null);
        com.yy.appbase.floatnotice.d r8 = new com.yy.appbase.floatnotice.d(r16.c());
        String r3 = x0.k(R.string.botton_float_pk_wait);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.botton_float_pk_wait)");
        com.yy.appbase.floatnotice.a r14 = new com.yy.appbase.floatnotice.a(r6, null, r8, new com.yy.appbase.floatnotice.d(r3), r10, r17);
        this.c = r14;
        Intrinsics.e(r14);
        r14.u("float_type", 1);
        com.yy.appbase.floatnotice.a r4 = this.c;
        Intrinsics.e(r4);
        r4.u("inviteId", r19);
        com.yy.appbase.floatnotice.a r1 = this.c;
        Intrinsics.e(r1);
        r1.y(o());
        com.yy.appbase.floatnotice.a r2 = this.c;
        Intrinsics.e(r2);
        r2.h(new String[]{"ChannelWindow"});
        v.r().e(com.yy.hiyo.im.m.s, this.c);
        u.Y(n());
        u.X(n(), 1000);
    }

    public final void y(@NotNull com.yy.hiyo.channel.plugins.audiopk.invite.data.k r16, long r17, @NotNull String r19) {
        Intrinsics.checkNotNullParameter(r16, "user");
        Intrinsics.checkNotNullParameter(r19, "inviteId");
        this.d = false;
        String r5 = x0.l(R.string.botton_float_pk_cancel, new Object[]{Long.valueOf(r17 / ((long) 1000))});
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.botto…_cancel, duration / 1000)");
        com.yy.appbase.floatnotice.d r10 = new com.yy.appbase.floatnotice.d(r5);
        r10.b(x0.e(R.drawable.shape_stroke_eeeeee_16dp));
        r10.c(-16777216);
        com.yy.appbase.floatnotice.c r6 = new com.yy.appbase.floatnotice.c(0, r16.a(), 1, null);
        com.yy.appbase.floatnotice.d r8 = new com.yy.appbase.floatnotice.d(r16.b());
        String r4 = x0.k(R.string.botton_float_pk_wait);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.botton_float_pk_wait)");
        com.yy.appbase.floatnotice.a r14 = new com.yy.appbase.floatnotice.a(r6, null, r8, new com.yy.appbase.floatnotice.d(r4), r10, r17);
        this.c = r14;
        Intrinsics.e(r14);
        r14.u("float_type", 1);
        com.yy.appbase.floatnotice.a r7 = this.c;
        Intrinsics.e(r7);
        r7.u("inviteId", r19);
        com.yy.appbase.floatnotice.a r1 = this.c;
        Intrinsics.e(r1);
        r1.u("uid", Long.valueOf(r16.d()));
        com.yy.appbase.floatnotice.a r2 = this.c;
        Intrinsics.e(r2);
        r2.y(o());
        com.yy.appbase.floatnotice.a r3 = this.c;
        Intrinsics.e(r3);
        r3.h(new String[]{"ChannelWindow"});
        v.r().e(com.yy.hiyo.im.m.s, this.c);
        u.Y(n());
        u.X(n(), 1000);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(long r12, @NotNull String r14) {
        Intrinsics.checkNotNullParameter(r14, "matchId");
        this.d = false;
        String r2 = x0.k(R.string.cancel);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.cancel)");
        com.yy.appbase.floatnotice.d r7 = new com.yy.appbase.floatnotice.d(r2);
        r7.b(x0.e(R.drawable.shape_stroke_eeeeee_16dp));
        r7.c(-16777216);
        long r8 = r12 / ((long) 1000);
        String r13 = x0.l(R.string.tips_tittle_matching, new Object[]{Long.valueOf(r8)});
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.tips_…atching, duration / 1000)");
        com.yy.appbase.floatnotice.d r6 = new com.yy.appbase.floatnotice.d(r13);
        r6.d(Float.valueOf(14.0f));
        com.yy.appbase.floatnotice.a r15 = new com.yy.appbase.floatnotice.a(new com.yy.appbase.floatnotice.c(R.drawable.icon_push_pk, null, 2, null == true ? 1 : 0), null, null, r6, r7, r8);
        this.c = r15;
        Intrinsics.e(r15);
        r15.u("float_type", 7);
        com.yy.appbase.floatnotice.a r16 = this.c;
        Intrinsics.e(r16);
        r16.u("matchId", r14);
        com.yy.appbase.floatnotice.a r17 = this.c;
        Intrinsics.e(r17);
        r17.y(o());
        com.yy.appbase.floatnotice.a r18 = this.c;
        Intrinsics.e(r18);
        r18.h(new String[]{"ChannelWindow"});
        if (this.f != null) goto L5;
        MatchingPanel r19 = new MatchingPanel(this.b.getContext(), o());
        this.f = r19;
        Intrinsics.e(r19);
        r19.setListener(new e(this));
    L5:
        MatchingPanel r110 = this.f;
        Intrinsics.e(r110);
        com.yy.appbase.floatnotice.a r111 = this.c;
        Intrinsics.e(r111);
        r110.setNoticeData(r111);
        com.yy.hiyo.channel.plugins.audiopk.invite.ui.b r112 = this.a;
        com.yy.appbase.floatnotice.a r113 = this.c;
        Intrinsics.e(r113);
        r112.o0(r113);
        this.h = true;
        AudioPkReportTrack r114 = AudioPkReportTrack.a;
        r114.w(SystemClock.elapsedRealtime());
        r114.v(this.b.e());
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.matching), 0);
    }
}
