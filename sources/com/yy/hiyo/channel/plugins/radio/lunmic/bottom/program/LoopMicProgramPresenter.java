package com.yy.hiyo.channel.plugins.radio.lunmic.bottom.program;

import android.annotation.SuppressLint;
import android.text.SpannableString;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.AnchorScheduleInfo;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.LoopMicModuleData;
import com.yy.hiyo.channel.plugins.radio.lunmic.utils.LoopMicReportTrack;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class LoopMicProgramPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private LoopMicProgramPanel h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    public static final class a implements e {
        final /* synthetic */ LoopMicProgramPresenter a;

        a(LoopMicProgramPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.program.e
        public void a(int r2) {
            if (r2 != 1) goto L5;
            LoopMicReportTrack.a.e(this.a.getChannel());
            return;
        L5:
            if (r2 != 2) goto L11;
            LoopMicReportTrack.a.d(this.a.getChannel());
            this.a.pf();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.program.e
        public void b(@NotNull AnchorScheduleInfo r3, @NotNull RelationInfo r4) {
            Intrinsics.checkNotNullParameter(r3, "item");
            Intrinsics.checkNotNullParameter(r4, "followStatus");
            LoopMicReportTrack.a.c(r3.getUid(), this.a.e());
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.program.e
        public void c() {
            ((NoticePresenter) this.a.getPresenter(NoticePresenter.class)).Cf();
            LoopMicReportTrack.a.a(this.a.getChannel());
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.program.e
        public void d(long r3) {
            ((VoiceRoomProfileCardPresenter) this.a.getPresenter(VoiceRoomProfileCardPresenter.class)).Af(r3, OpenProfileFrom.FROM_LUNMIC_ANCHOR);
            LoopMicReportTrack.a.h(this.a.getChannel(), r3);
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.program.e
        public void e() {
            LoopMicReportTrack.a.b(this.a.getChannel());
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.program.e
        public void f() {
            v.r().e(com.yy.appbase.a.d.B0, this.a.e());
            LoopMicReportTrack.a.f(this.a.getChannel());
        }
    }

    public static final class b extends l.f {
        final /* synthetic */ LoopMicProgramPresenter a;

        b(LoopMicProgramPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable l r1, boolean r2) {
            super.N8(r1, r2);
            LoopMicProgramPresenter.lf(this.a, null);
            ((NoticePresenter) this.a.getPresenter(NoticePresenter.class)).zf(LoopMicProgramPresenter.kf(this.a));
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void Yd(@Nullable l r1, boolean r2) {
            super.Yd(r1, r2);
        }
    }

    public LoopMicProgramPresenter() {
        this.i = k.b(new LoopMicProgramPresenter$mBinder$2(this));
        this.j = k.b(new LoopMicProgramPresenter$noticeListener$2(this));
    }

    public static final /* synthetic */ LoopMicProgramPanel jf(LoopMicProgramPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ LoopMicProgramPresenter$noticeListener$2.a kf(LoopMicProgramPresenter r0) {
        return r0.nf();
    }

    public static final /* synthetic */ void lf(LoopMicProgramPresenter r0, LoopMicProgramPanel r1) {
        r0.h = r1;
    }

    private final com.yy.base.event.kvo.helper.a mf() {
        return (com.yy.base.event.kvo.helper.a) this.i.getValue();
    }

    private final LoopMicProgramPresenter$noticeListener$2.a nf() {
        return (LoopMicProgramPresenter$noticeListener$2.a) this.j.getValue();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        mf().d(((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).W2(e()));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public final void pf() {
        SpannableString r0 = new SpannableString(x0.k(R.string.short_follow_room_screen));
        PureTextMsg r1 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().Q(e(), r0, getChannel().t3().d4());
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r2 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r2 == null) goto L6;
        r2.w6(r1);
        return;
    }

    public final void qf(@Nullable com.yy.hiyo.channel.plugins.radio.lunmic.topcard.c r9) {
        if (this.h != null) goto L5;
        FragmentActivity r3 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        String r4 = e();
        boolean r5 = getChannel().t3().O(com.yy.appbase.account.b.n());
        String r6 = ((NoticePresenter) getPresenter(NoticePresenter.class)).sf();
        Intrinsics.checkNotNullExpressionValue(r6, "getPresenter(NoticePresenter::class.java).notice");
        LoopMicProgramPanel r1 = new LoopMicProgramPanel(r3, r4, r5, r6, new a(this));
        this.h = r1;
        r1.setListener(new b(this));
    L5:
        if (r9 == null) goto L9;
        LoopMicProgramPanel r2 = this.h;
        if (r2 == null) goto L9;
        r2.p0(r9.b(), r9.c());
    L9:
        ef().getPanelLayer().xc(this.h, true);
        ((NoticePresenter) getPresenter(NoticePresenter.class)).pf(nf());
        ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).LI().b(e());
        LoopMicReportTrack.a.g(getChannel());
    }

    @KvoMethodAnnotation(name = "kvo_anchorProgramList", sourceClass = LoopMicModuleData.class)
    public final void updateProgramList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.list.a r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 == null) goto L8;
        LoopMicProgramPanel r0 = this.h;
        if (r0 == null) goto L9;
        r0.setDataList(r3);
        return;
    L9:
        return;
    }
}
