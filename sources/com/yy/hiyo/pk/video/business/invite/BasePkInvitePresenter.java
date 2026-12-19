package com.yy.hiyo.pk.video.business.invite;

import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.presenter.PkBasePresenter;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.hiyo.pk.video.report.PkReportTrack;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.show.api.pk.RetCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class BasePkInvitePresenter extends PkBasePresenter {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final Runnable countdownTask;

    @Nullable
    private com.yy.appbase.floatnotice.a floatNotice;

    @NotNull
    private final j floatNoticeListener$delegate;
    private long toUid;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.pk.video.data.model.e {
        final /* synthetic */ BasePkInvitePresenter a;
        final /* synthetic */ PkUserData b;

        b(BasePkInvitePresenter r1, PkUserData r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.pk.video.data.model.e
        public void a(long r2, @Nullable String r4, long r5, long r7, @Nullable String r9) {
            m.l("FTPKInvitePresenter", "invite onResponse code: %d, msg: %s, pkId: %s", new Object[]{Long.valueOf(r2), r4, r9});
            int r3 = (int) r2;
            if (r3 != RetCode.ERR_Ok.getValue()) goto L5;
            Intrinsics.e(r9);
            BasePkInvitePresenter.access$showFloatNotice(this.a, this.b, r5 * ((long) 1000), r9);
            this.a.onInvitedSuccess();
            PkReportTrack.a.A(this.b.getUid());
            return;
        L5:
            com.yy.hiyo.pk.video.business.e.a.f(r3);
        }
    }

    static {
        Companion = new a(null);
    }

    public BasePkInvitePresenter(@NotNull PkDataManager r2, @NotNull VideoPkCreateParam r3, @NotNull IHandlerCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        this.countdownTask = new com.yy.hiyo.pk.video.business.invite.a(this);
        this.floatNoticeListener$delegate = k.b(new BasePkInvitePresenter$floatNoticeListener$2(this));
    }

    public static /* synthetic */ void Xe(BasePkInvitePresenter r0) {
        countdownTask$lambda$0(r0);
    }

    public static /* synthetic */ void Ye(BasePkInvitePresenter r0, com.yy.appbase.floatnotice.a r1) {
        updateNotice$lambda$3$lambda$2(r0, r1);
    }

    public static final /* synthetic */ void access$cancelInvite(BasePkInvitePresenter r0, String r1) {
        r0.cancelInvite(r1);
    }

    public static final /* synthetic */ void access$resetNotice(BasePkInvitePresenter r0) {
        r0.resetNotice();
    }

    public static final /* synthetic */ void access$showFloatNotice(BasePkInvitePresenter r0, PkUserData r1, long r2, String r4) {
        r0.showFloatNotice(r1, r2, r4);
    }

    private final void cancelInvite(String r4) {
        m.l("FTPKInvitePresenter", "cancelInvite pkId: %s", new Object[]{r4});
        getDataManager().q().A(r4);
    }

    private static final void countdownTask$lambda$0(BasePkInvitePresenter r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.appbase.floatnotice.a r0 = r5.floatNotice;
        if (r0 == null) goto L5;
        long r1 = r0.l();
    L7:
        if (r1 <= 1000) goto L10;
        r5.updateNotice(r1 - ((long) 1000));
        return;
    L10:
        return;
    L5:
        r1 = 0;
        goto L7
    }

    private final BasePkInvitePresenter$floatNoticeListener$2.a getFloatNoticeListener() {
        return (BasePkInvitePresenter$floatNoticeListener$2.a) this.floatNoticeListener$delegate.getValue();
    }

    private final void resetNotice() {
        this.floatNotice = null;
        u.Y(this.countdownTask);
    }

    private final void showFloatNotice(PkUserData r11, long r12, String r14) {
        this.toUid = r11.getUid();
        int r0 = 1;
        int r3 = 0;
        String r1 = x0.l(R.string.botton_float_notice_cancel, new Object[]{Long.valueOf(r12 / ((long) 1000))});
        Intrinsics.checkNotNullExpressionValue(r1, "getString(string.botton_…_cancel, duration / 1000)");
        com.yy.appbase.floatnotice.d r7 = new com.yy.appbase.floatnotice.d(r1);
        r7.b(x0.e(R.drawable.shape_bg_4a4a4a_3dp));
        r7.c(-16777216);
        if (r11.isCarousel() == true) goto L5;
    L7:
        String r2 = r11.getAvatar();
    L8:
        com.yy.appbase.floatnotice.c r4 = new com.yy.appbase.floatnotice.c(r3, r2, r0, null);
        if (r11.isCarousel() == false) goto L11;
        String r13 = r11.getName();
    L12:
        com.yy.appbase.floatnotice.d r5 = new com.yy.appbase.floatnotice.d(r13);
        String r15 = x0.k(R.string.short_float_notice_wait);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(string.short_float_notice_wait)");
        com.yy.appbase.floatnotice.a r6 = new com.yy.appbase.floatnotice.a(r4, null, r5, new com.yy.appbase.floatnotice.d(r15), r7, r12);
        this.floatNotice = r6;
        Intrinsics.e(r6);
        r6.u("clickType", 2);
        com.yy.appbase.floatnotice.a r16 = this.floatNotice;
        Intrinsics.e(r16);
        r16.u("pkId", r14);
        com.yy.appbase.floatnotice.a r17 = this.floatNotice;
        Intrinsics.e(r17);
        r17.y(getFloatNoticeListener());
        com.yy.appbase.floatnotice.a r18 = this.floatNotice;
        Intrinsics.e(r18);
        r18.h(new String[]{"ChannelWindow"});
        v.r().e(com.yy.hiyo.im.m.s, this.floatNotice);
        u.Y(this.countdownTask);
        u.X(this.countdownTask, 1000);
        return;
    L11:
        r13 = r11.getNick();
        goto L12
    L5:
        if (CommonExtensionsKt.k(r11.getRoomAvatar()) == false) goto L7;
        r2 = r11.getRoomAvatar();
        goto L8
    }

    private final void showNoAnswerNoticeContent(com.yy.appbase.floatnotice.a r5) {
        String r1 = x0.k(R.string.tips_tittle_invite_other);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(string.tips_tittle_invite_other)");
        com.yy.appbase.floatnotice.d r0 = new com.yy.appbase.floatnotice.d(r1);
        r0.b(x0.e(R.drawable.shape_bg_ffb717_3dp));
        r0.c(-1);
        com.yy.appbase.floatnotice.a r6 = com.yy.appbase.floatnotice.a.l.a(r5);
        r6.x(5000);
        String r2 = x0.k(R.string.tips_tittle_other_no_answer);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(string.tips_tittle_other_no_answer)");
        r6.w(new com.yy.appbase.floatnotice.d(r2));
        r6.v(r0);
        r6.u("clickType", 1);
        v.r().e(com.yy.hiyo.im.m.s, r6);
        this.floatNotice = r6;
        long r3 = this.toUid;
        if (r3 <= 0) goto L6;
        PkReportTrack.a.C(r3);
        this.toUid = 0;
        return;
    }

    private final void updateNotice(long r6) {
        String r1 = x0.l(R.string.botton_float_notice_cancel, new Object[]{Long.valueOf(r6 / ((long) 1000))});
        Intrinsics.checkNotNullExpressionValue(r1, "getString(string.botton_…_cancel, duration / 1000)");
        com.yy.appbase.floatnotice.d r0 = new com.yy.appbase.floatnotice.d(r1);
        r0.b(x0.e(R.drawable.shape_bg_4a4a4a_3dp));
        r0.c(-16777216);
        final com.yy.appbase.floatnotice.a r2 = this.floatNotice;
        if (r2 == null) goto L9;
        com.yy.appbase.floatnotice.a r3 = com.yy.appbase.floatnotice.a.l.a(r2);
        r3.x(r6);
        r3.v(r0);
        v.r().e(com.yy.hiyo.im.m.u, r3);
        if (r6 <= 1000) goto L7;
        u.Y(this.countdownTask);
        u.X(this.countdownTask, 1000);
    L8:
        this.floatNotice = r3;
        Unit r7 = Unit.a;
    L10:
        if (r7 != null) goto L13;
        resetNotice();
        return;
    L13:
        return;
    L7:
        u.X(new com.yy.hiyo.pk.video.business.invite.b(this, r2), 1500);
        goto L8
    L9:
        r7 = null;
        goto L10
    }

    private static final void updateNotice$lambda$3$lambda$2(BasePkInvitePresenter r1, com.yy.appbase.floatnotice.a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$it");
        r1.showNoAnswerNoticeContent(r2);
    }

    public final void hideFloatNotice() {
        com.yy.appbase.floatnotice.a r0 = this.floatNotice;
        if (r0 == null) goto L5;
        v.r().e(com.yy.hiyo.im.m.t, r0.q());
    L5:
        u.Y(this.countdownTask);
        this.floatNotice = null;
    }

    public final void invitePk(@NotNull PkUserData r11, @NotNull String r12, long r13) {
        Intrinsics.checkNotNullParameter(r11, "user");
        Intrinsics.checkNotNullParameter(r12, "text");
        if (TextUtils.isEmpty(r12) == false) goto L6;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tip_invite_punish_empty), 0);
        return;
    L6:
        getDataManager().q().M(r11.getUid(), getCreateParam().getRoomId(), r12, r13, r11.getCid(), new b(this, r11));
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.appbase.floatnotice.a r0 = this.floatNotice;
        if (r0 == null) goto L5;
        v.r().e(com.yy.hiyo.im.m.t, r0.q());
    L5:
        resetNotice();
    }

    public void onInvitedSuccess() {
    }

    public final void removeCountdownTask() {
        u.Y(this.countdownTask);
    }
}
