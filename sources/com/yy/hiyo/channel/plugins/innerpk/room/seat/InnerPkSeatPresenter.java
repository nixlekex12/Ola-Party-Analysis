package com.yy.hiyo.channel.plugins.innerpk.room.seat;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.component.seat.SeatTrack;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.seat.l;
import com.yy.hiyo.channel.plugins.audiopk.room.seat.m;
import com.yy.hiyo.channel.plugins.innerpk.services.data.AudioInnerPkDataImpl;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.channel.srv.innerpk.TeamFlag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class InnerPkSeatPresenter extends AudioPkSeatPresenter {

    @NotNull
    private final j S;

    public static final class a implements m {
        final /* synthetic */ InnerPkSeatPresenter a;

        a(InnerPkSeatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.m
        public void a() {
            InnerPkSeatPresenter r0 = this.a;
            r0.ch(0, InnerPkSeatPresenter.wh(r0).getPkState());
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.m
        @Nullable
        public com.yy.hiyo.channel.base.service.j getChannel() {
            return this.a.getChannel();
        }
    }

    public InnerPkSeatPresenter() {
        this.S = k.b(new InnerPkSeatPresenter$mBinder$2(this));
    }

    public static /* synthetic */ void vh(InnerPkSeatPresenter r0, SeatItem r1, Boolean r2) {
        yh(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.pk.base.audio.a wh(InnerPkSeatPresenter r0) {
        return r0.jh();
    }

    private final com.yy.base.event.kvo.helper.a xh() {
        return (com.yy.base.event.kvo.helper.a) this.S.getValue();
    }

    private static final void yh(InnerPkSeatPresenter r3, SeatItem r4, Boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$item");
        Intrinsics.checkNotNullExpressionValue(r5, "hasPermission");
        View r0 = null;
        if (r5.booleanValue() == false) goto L10;
        View r6 = ((l) r3.w).y(r4.index - 1);
        if (r6 == null) goto L7;
        r0 = r6.findViewById(R.id.seat_index);
    L7:
        if (r0 == null) goto L18;
        r3.uh(r0, r4);
        SeatTrack.INSTANCE.hostBlankClick(r3.getRoomId());
        return;
    L18:
        return;
    L10:
        if (r4.isLocked() == true) goto L12;
        r3.a9(r4.index, null);
        return;
    L12:
        FragmentActivity r7 = ((com.yy.hiyo.channel.cbase.context.c) r3.getMvpContext()).getContext();
        if (r4.index != 1) goto L15;
        int r8 = R.string.tips_seat_locked_sub_group;
    L16:
        ToastUtils.l(r7, r8);
        return;
    L15:
        r8 = R.string.tips_room_bean_locked;
        goto L16
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatPresenter, com.yy.hiyo.channel.component.seat.SeatPresenter
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.seat.b If() {
        return dh();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatPresenter
    protected void ch(int r5, int r6) {
        com.yy.hiyo.channel.plugins.audiopk.room.seat.k r1 = null;
        AudioInnerPkDataImpl r2 = null;
        r1 = null;
        if (r5 == 301) goto L43;
        if (r6 != 301) goto L43;
        com.yy.hiyo.pk.base.audio.a r7 = jh();
        if ((r7 instanceof AudioInnerPkDataImpl) == false) goto L8;
        AudioInnerPkDataImpl r8 = (AudioInnerPkDataImpl) r7;
    L9:
        boolean r9 = true;
        if (r8 != null) goto L12;
    L14:
        boolean r10 = false;
    L15:
        if (r10 == true) goto L34;
        l r11 = (l) this.w;
        if (r11 == null) goto L19;
        View r12 = r11.k6();
    L21:
        if ((r12 instanceof com.yy.hiyo.channel.plugins.audiopk.room.seat.k) == false) goto L23;
        com.yy.hiyo.channel.plugins.audiopk.room.seat.k r13 = (com.yy.hiyo.channel.plugins.audiopk.room.seat.k) r12;
    L24:
        if (r13 == null) goto L53;
        com.yy.hiyo.pk.base.audio.a r3 = jh();
        if ((r3 instanceof AudioInnerPkDataImpl) == false) goto L28;
        r2 = (AudioInnerPkDataImpl) r3;
    L28:
        if (r2 != null) goto L30;
    L32:
        r9 = false;
    L33:
        r13.t3(r9);
        return;
    L30:
        if (r2.getPkResultTeam() != TeamFlag.TF_LEFT.getValue()) goto L32;
    L53:
        return;
    L23:
        r13 = null;
        goto L24
    L19:
        r12 = null;
        goto L21
    L34:
        l r14 = (l) this.w;
        if (r14 == null) goto L37;
        View r15 = r14.k6();
    L39:
        if ((r15 instanceof com.yy.hiyo.channel.plugins.audiopk.room.seat.k) == false) goto L41;
        r1 = (com.yy.hiyo.channel.plugins.audiopk.room.seat.k) r15;
    L41:
        if (r1 == null) goto L55;
    L51:
        r1.s3();
        return;
    L55:
        return;
    L37:
        r15 = null;
        goto L39
    L12:
        if (r8.getPkResultTeam() != TeamFlag.TF_NONE.getValue()) goto L14;
        r10 = true;
        goto L15
    L8:
        r8 = null;
    L43:
        l r16 = (l) this.w;
        if (r16 == null) goto L46;
        View r17 = r16.k6();
    L48:
        if ((r17 instanceof com.yy.hiyo.channel.plugins.audiopk.room.seat.k) == false) goto L50;
        r1 = (com.yy.hiyo.channel.plugins.audiopk.room.seat.k) r17;
    L50:
        if (r1 != null) goto L51;
        return;
    L46:
        r17 = null;
        goto L48
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatPresenter
    @NotNull
    protected l dh() {
        c r0 = new c(this);
        this.w = r0;
        r0.d(new a(this));
        ((l) this.w).f(this);
        ((l) this.w).e(jh().getPkState());
        T r1 = this.w;
        Intrinsics.checkNotNullExpressionValue(r1, "mSeatViewWrapper");
        return (l) r1;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.yy.hiyo.mvp.base.callback.a, com.yy.hiyo.mvp.base.h] */
    @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatPresenter
    protected void lh(@NotNull final SeatItem r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        Gf(com.yy.hiyo.mvp.base.callback.c.d(getMvpContext(), new com.yy.hiyo.channel.plugins.innerpk.room.seat.a(this, r3)));
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        xh().a();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatPresenter
    protected void ph(int r7) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.pk.base.audio.a r8 = jh();
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.innerpk.services.data.AudioInnerPkDataImpl");
        AudioInnerPkDataImpl r9 = (AudioInnerPkDataImpl) r8;
        if (r9.getOwnTeam() != null) goto L8;
        return;
    L8:
        if (r9.getOtherTeam() == null) goto L12;
        com.yy.hiyo.channel.plugins.audiopk.room.seat.j r0 = eh();
        com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a.C1550a r1 = com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a.i;
        List<com.yy.hiyo.pk.base.audio.bean.j> r2 = r9.getOwnSeats();
        com.yy.hiyo.pk.base.audio.bean.m r3 = r9.getOwnTeam();
        Intrinsics.e(r3);
        List<com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a> r4 = r1.b(r2, r3, false, false);
        List<com.yy.hiyo.pk.base.audio.bean.j> r5 = r9.getOtherSeats();
        com.yy.hiyo.pk.base.audio.bean.m r10 = r9.getOtherTeam();
        Intrinsics.e(r10);
        r0.d(r4, r1.b(r5, r10, true, false));
        th(eh().a());
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatPresenter
    protected void qh() {
        xh().d(((com.yy.hiyo.channel.plugins.innerpk.services.b) getChannel().c3(com.yy.hiyo.channel.plugins.innerpk.services.b.class)).Nh(e()));
    }

    @KvoMethodAnnotation(name = "kvo_pkSeatsData", sourceClass = AudioInnerPkDataImpl.class)
    public final void updateSeatData(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        Integer r3 = (Integer) r2.o();
        if (r3 == null) goto L9;
        ph(r3.intValue());
        return;
    }
}
