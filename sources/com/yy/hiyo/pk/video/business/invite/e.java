package com.yy.hiyo.pk.video.business.invite;

import android.text.TextUtils;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.framework.core.ui.m;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.pk.PkBeInvitedPanel;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.hiyo.pk.video.data.model.i;
import com.yy.hiyo.pk.video.data.model.j;
import com.yy.hiyo.pk.video.report.PkReportTrack;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.show.api.pk.PkInviteNotify;
import net.ihago.show.api.pk.RetCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @NotNull
    public static final a j = null;

    @NotNull
    private final String a;

    @NotNull
    private final com.yy.hiyo.pk.base.video.create.b b;

    @NotNull
    private final com.yy.hiyo.pk.base.video.create.a c;
    private PkDataManager d;

    @Nullable
    private com.yy.appbase.floatnotice.a e;

    @Nullable
    private com.yy.hiyo.pk.video.business.invite.c f;

    @Nullable
    private b g;

    @Nullable
    private u<com.yy.hiyo.pk.video.data.entity.c> h;

    @Nullable
    private PkBeInvitedPanel i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private final class b implements com.yy.appbase.floatnotice.b {

        @Nullable
        private String a;

        @NotNull
        private final String b;
        private final int c;

        @NotNull
        private final String d;
        private final long f;
        final /* synthetic */ e g;

        public static final class a implements com.yy.hiyo.pk.video.data.model.f {
            a() {
            }

            @Override // com.yy.hiyo.pk.video.data.model.f
            public void a(long r1, @Nullable String r3) {
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.pk.video.business.invite.e$b$b, reason: collision with other inner class name */
        public static final class C2214b implements com.yy.hiyo.pk.video.data.model.f {
            C2214b() {
            }

            @Override // com.yy.hiyo.pk.video.data.model.f
            public void a(long r1, @Nullable String r3) {
                int r2 = (int) r1;
                if (r2 == RetCode.ERR_Ok.getValue()) goto L6;
                com.yy.hiyo.pk.video.business.e.a.f(r2);
                return;
            }
        }

        public b(@Nullable e r2, @NotNull String r3, String r4, @NotNull int r5, String r6, long r7) {
            Intrinsics.checkNotNullParameter(r4, "pkId");
            Intrinsics.checkNotNullParameter(r6, "punishText");
            this.g = r2;
            this.a = r3;
            this.b = r4;
            this.c = r5;
            this.d = r6;
            this.f = r7;
        }

        @Override // com.yy.appbase.floatnotice.b
        public void BE(@NotNull com.yy.appbase.floatnotice.a r1) {
            com.yy.appbase.floatnotice.b.a.c(this, r1);
        }

        @Override // com.yy.appbase.floatnotice.b
        public void Lx(@NotNull com.yy.appbase.floatnotice.a r1) {
            com.yy.appbase.floatnotice.b.a.b(this, r1);
        }

        @Override // com.yy.appbase.floatnotice.b
        public void NC(@NotNull com.yy.appbase.floatnotice.a r5) {
            Intrinsics.checkNotNullParameter(r5, "info");
            int r6 = this.c;
            if (r6 == 1) goto L12;
            if (r6 != 3) goto L24;
            com.yy.hiyo.pk.video.business.invite.c r7 = e.e(this.g);
            if (r7 == null) goto L10;
            r7.showInvitePanel();
        L10:
            PkReportTrack.a.k(e.d(this.g), com.yy.appbase.account.b.n());
            return;
        L24:
            return;
        L12:
            if (TextUtils.isEmpty(this.a) == true) goto L14;
            PkDataManager r8 = e.c(this.g);
            if (r8 != null) goto L21;
            Intrinsics.x("mPkDataManager");
            r8 = null;
        L21:
            j r9 = r8.p(this.b).c();
            String r0 = this.a;
            Intrinsics.e(r0);
            r9.V(r0, this.b, new C2214b());
            PkReportTrack r10 = PkReportTrack.a;
            long r1 = this.f;
            String r2 = this.a;
            Intrinsics.e(r2);
            r10.a(r1, r2, this.d);
            r10.i(e.d(this.g), com.yy.appbase.account.b.n());
            return;
        L14:
            if (com.yy.base.g.f == true) goto L17;
            return;
        L17:
            throw new RuntimeException("current room id is Null, can't acceptPkRequest");
        }

        @Override // com.yy.appbase.floatnotice.b
        public void Zr(@NotNull com.yy.appbase.floatnotice.a r3) {
            Intrinsics.checkNotNullParameter(r3, "info");
            if (this.c != 1) goto L9;
            PkDataManager r4 = e.c(this.g);
            if (r4 != null) goto L7;
            Intrinsics.x("mPkDataManager");
            r4 = null;
        L7:
            r4.p(this.b).c().Y(this.b, new a());
            PkReportTrack.a.m(this.f);
            return;
        }

        @Override // com.yy.appbase.floatnotice.b
        public void j6(@NotNull com.yy.appbase.floatnotice.a r4) {
            Intrinsics.checkNotNullParameter(r4, "info");
            if (this.c != 1) goto L6;
            PkReportTrack.a.j(e.d(this.g), com.yy.appbase.account.b.n());
            return;
        }
    }

    public static final class c implements l.e {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.e
        public void N8(@Nullable l r1, boolean r2) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void Yd(@Nullable l r1, boolean r2) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r1) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void t3(@Nullable l r4) {
            PkReportTrack.a.b0(e.d(this.a), com.yy.appbase.account.b.n());
        }

        @Override // com.yy.framework.core.ui.l.e
        public /* synthetic */ void w5() {
            m.a(this);
        }
    }

    public static final class d implements a0 {
        final /* synthetic */ e a;

        d(e r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
            com.yy.base.logger.m.d("FTPK_InviteNotifyHandler", "showAcceptFloatNotice get usr info error uid: %d", new Object[]{Long.valueOf(com.yy.appbase.account.b.n())});
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r4, @Nullable List<UserInfoKS> r5) {
            if (r5 != null) goto L5;
        L8:
            boolean r1 = true;
        L9:
            if (r1 == true) goto L13;
            PkBeInvitedPanel r6 = e.b(this.a);
            if (r6 == null) goto L15;
            com.yy.hiyo.pk.video.business.e r2 = com.yy.hiyo.pk.video.business.e.a;
            String r7 = r5.get(0).avatar;
            Intrinsics.checkNotNullExpressionValue(r7, "userInfoKSList[0].avatar");
            r6.setOwnerAvatar(r2.e(r7));
            return;
        L15:
            return;
        L13:
            com.yy.base.logger.m.d("FTPK_InviteNotifyHandler", "showAcceptFloatNotice usr info is empty uid: %d", new Object[]{Long.valueOf(com.yy.appbase.account.b.n())});
            return;
        L5:
            if (r5.isEmpty() == true) goto L8;
            r1 = false;
            goto L9
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    static {
        j = new a(null);
    }

    public e(@NotNull String r2, @NotNull com.yy.hiyo.pk.base.video.create.b r3, @NotNull com.yy.hiyo.pk.base.video.create.a r4) {
        Intrinsics.checkNotNullParameter(r2, "mRoomId");
        Intrinsics.checkNotNullParameter(r3, "mBehavior");
        Intrinsics.checkNotNullParameter(r4, "mMedia");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static /* synthetic */ void a(e r0, com.yy.hiyo.pk.video.data.entity.c r1) {
        i(r0, r1);
    }

    public static final /* synthetic */ PkBeInvitedPanel b(e r0) {
        return r0.i;
    }

    public static final /* synthetic */ PkDataManager c(e r0) {
        return r0.d;
    }

    public static final /* synthetic */ String d(e r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.pk.video.business.invite.c e(e r0) {
        return r0.f;
    }

    private final void g() {
        com.yy.appbase.floatnotice.a r0 = this.e;
        if (r0 == null) goto L5;
        v.r().e(com.yy.hiyo.im.m.t, r0.q());
    L5:
        PkBeInvitedPanel r1 = this.i;
        if (r1 == null) goto L9;
        r1.Y();
        return;
    }

    private static final void i(e r12, com.yy.hiyo.pk.video.data.entity.c r13) {
        Intrinsics.checkNotNullParameter(r12, "this$0");
        if (r13 != null) goto L6;
        com.yy.base.logger.m.d("FTPK_InviteNotifyHandler", "data is null", new Object[0]);
        return;
    L6:
        com.yy.hiyo.pk.video.business.invite.c r3 = r12.f;
        if (r3 != null) goto L9;
    L12:
        Integer r4 = r13.b().operation;
        if (r4 == null) goto L35;
        if (r4.intValue() != 1) goto L35;
        Long r5 = r13.b().ttl;
        Intrinsics.checkNotNullExpressionValue(r5, "it.inviteInfo.ttl");
        if (r5.longValue() >= 5) goto L20;
        long r6 = 5000;
    L21:
        long r7 = r6;
        PkDataManager r8 = r12.d;
        PkDataManager r9 = null;
        if (r8 != null) goto L25;
        Intrinsics.x("mPkDataManager");
        r8 = null;
    L25:
        if (r8.r() == false) goto L27;
    L29:
        StringBuilder r10 = new StringBuilder();
        r10.append("isPkPlaying:");
        PkDataManager r11 = r12.d;
        if (r11 != null) goto L32;
        Intrinsics.x("mPkDataManager");
    L33:
        r10.append(r9.r());
        r10.append(", isUserLinkMic: ");
        r10.append(r12.c.i());
        com.yy.base.logger.m.l("FTPK_InviteNotifyHandler", r10.toString(), new Object[0]);
        return;
    L32:
        r9 = r11;
        goto L33
    L27:
        if (r12.c.i() == true) goto L29;
        PkUserData r1 = r13.a();
        PkInviteNotify r2 = r13.b();
        String r14 = r13.a().getNick();
        String r15 = r13.b().punish_text;
        Intrinsics.checkNotNullExpressionValue(r15, "it.inviteInfo.punish_text");
        String r16 = x0.k(R.string.button_pk_invite_accept);
        Intrinsics.checkNotNullExpressionValue(r16, "getString(R.string.button_pk_invite_accept)");
        r12.k(r1, r2, r14, r15, r16, r7, true);
        PkReportTrack r0 = PkReportTrack.a;
        Long r17 = r13.b().from_uid;
        Intrinsics.checkNotNullExpressionValue(r17, "it.inviteInfo.from_uid");
        r0.Q(r17.longValue());
        return;
    L20:
        r6 = r13.b().ttl.longValue() * ((long) 1000);
    L35:
        if (r4 == null) goto L44;
        if (r4.intValue() != 2) goto L44;
        com.yy.hiyo.pk.video.business.invite.c r18 = r12.f;
        if (r18 == null) goto L42;
        r18.otherResponse(r13.b(), true);
    L42:
        PkReportTrack r19 = PkReportTrack.a;
        Long r20 = r13.b().from_uid;
        Intrinsics.checkNotNullExpressionValue(r20, "it.inviteInfo.from_uid");
        r19.B(r20.longValue());
        return;
    L44:
        if (r4 == null) goto L53;
        if (r4.intValue() != 3) goto L53;
        com.yy.hiyo.pk.video.business.invite.c r21 = r12.f;
        if (r21 == null) goto L51;
        r21.otherResponse(r13.b(), false);
    L51:
        PkUserData r22 = r13.a();
        PkInviteNotify r23 = r13.b();
        String r24 = r13.a().getNick();
        String r25 = x0.k(R.string.tips_tittle_other_refuse);
        Intrinsics.checkNotNullExpressionValue(r25, "getString(R.string.tips_tittle_other_refuse)");
        String r26 = x0.k(R.string.tips_tittle_invite_other);
        Intrinsics.checkNotNullExpressionValue(r26, "getString(R.string.tips_tittle_invite_other)");
        l(r12, r22, r23, r24, r25, r26, 5000, false, 64, null);
        PkReportTrack r27 = PkReportTrack.a;
        Long r28 = r13.b().from_uid;
        Intrinsics.checkNotNullExpressionValue(r28, "it.inviteInfo.from_uid");
        r27.S(r28.longValue());
        return;
    L53:
        if (r4 != null) goto L56;
        return;
    L56:
        if (r4.intValue() != 4) goto L63;
        r12.g();
        return;
    L63:
        return;
    L9:
        if (r3.isPkPageVisible() == false) goto L12;
        com.yy.base.logger.m.l("FTPK_InviteNotifyHandler", "isPkPageVisible", new Object[0]);
    }

    private final void k(PkUserData r12, PkInviteNotify r13, String r14, String r15, String r16, long r17, boolean r19) {
        com.yy.appbase.floatnotice.d r5 = new com.yy.appbase.floatnotice.d(r16);
        r5.b(x0.e(R.drawable.shape_bg_ffb717_3dp));
        if (r19 == false) goto L5;
        long r6 = r17 / ((long) 1000);
    L6:
        this.e = new com.yy.appbase.floatnotice.a(new com.yy.appbase.floatnotice.c(0, r12.getAvatar(), 1, null), null, new com.yy.appbase.floatnotice.d(r14), new com.yy.appbase.floatnotice.d(r15), r5, r6);
        String r2 = this.a;
        String r3 = r13.pk_id;
        Intrinsics.checkNotNullExpressionValue(r3, "inviteInfo.pk_id");
        Integer r0 = r13.operation;
        Intrinsics.checkNotNullExpressionValue(r0, "inviteInfo.operation");
        int r4 = r0.intValue();
        String r7 = r13.punish_text;
        Intrinsics.checkNotNullExpressionValue(r7, "inviteInfo.punish_text");
        Long r1 = r13.from_uid;
        Intrinsics.checkNotNullExpressionValue(r1, "inviteInfo.from_uid");
        this.g = new b(this, r2, r3, r4, r7, r1.longValue());
        com.yy.appbase.floatnotice.a r8 = this.e;
        Intrinsics.e(r8);
        r8.y(this.g);
        com.yy.appbase.floatnotice.a r9 = this.e;
        Intrinsics.e(r9);
        r9.h(new String[]{"ChannelWindow"});
        if (r19 == true) goto L9;
        v.r().e(com.yy.hiyo.im.m.s, this.e);
        return;
    L9:
        if (this.i != null) goto L11;
        PkBeInvitedPanel r10 = new PkBeInvitedPanel(this.b.getContext());
        this.i = r10;
        Intrinsics.e(r10);
        r10.setListener(new c(this));
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(com.yy.appbase.account.b.n(), new d(this));
    L11:
        PkBeInvitedPanel r11 = this.i;
        Intrinsics.e(r11);
        r11.setInviterAvatar(com.yy.hiyo.pk.video.business.e.a.e(r12.getAvatar()));
        PkBeInvitedPanel r18 = this.i;
        Intrinsics.e(r18);
        com.yy.appbase.floatnotice.a r20 = this.e;
        Intrinsics.e(r20);
        r18.b0(r20);
        PkBeInvitedPanel r21 = this.i;
        Intrinsics.e(r21);
        r21.Z(this.b.a());
        RelationInfo r22 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).zE(r12.getUid());
        PkBeInvitedPanel r23 = this.i;
        Intrinsics.e(r23);
        r23.setFriendFlagVisible(r22.isFriend());
        PkBeInvitedPanel r24 = this.i;
        Intrinsics.e(r24);
        Integer r25 = r13.from_carousel_type;
        Intrinsics.checkNotNullExpressionValue(r25, "inviteInfo.from_carousel_type");
        r24.setCarouselFlag(r25.intValue());
        return;
    L5:
        r6 = r17;
        goto L6
    }

    static /* synthetic */ void l(e r10, PkUserData r11, PkInviteNotify r12, String r13, String r14, String r15, long r16, boolean r18, int r19, Object r20) {
        if ((r19 & 64) == 0) goto L5;
        boolean r9 = false;
    L6:
        r10.k(r11, r12, r13, r14, r15, r16, r9);
        return;
    L5:
        r9 = r18;
        goto L6
    }

    public final void f() {
        u<com.yy.hiyo.pk.video.data.entity.c> r0 = this.h;
        if (r0 == null) goto L8;
        PkDataManager r1 = this.d;
        if (r1 != null) goto L7;
        Intrinsics.x("mPkDataManager");
        r1 = null;
    L7:
        r1.q().z(r0);
    L8:
        PkBeInvitedPanel r2 = this.i;
        if (r2 == null) goto L12;
        r2.destroy();
        return;
    }

    public final void h(@NotNull PkDataManager r3) {
        Intrinsics.checkNotNullParameter(r3, "pkDataManager");
        PkDataManager r1 = null;
        r3.q().S().q(null);
        this.d = r3;
        this.h = new com.yy.hiyo.pk.video.business.invite.d(this);
        PkDataManager r4 = this.d;
        if (r4 != null) goto L5;
        Intrinsics.x("mPkDataManager");
    L6:
        i r5 = r1.q();
        u<com.yy.hiyo.pk.video.data.entity.c> r0 = this.h;
        Intrinsics.e(r0);
        r5.R(r0);
        return;
    L5:
        r1 = r4;
        goto L6
    }

    public final void j(@NotNull com.yy.hiyo.pk.video.business.invite.c r2) {
        Intrinsics.checkNotNullParameter(r2, "videoPkCreateHandler");
        this.f = r2;
    }
}
