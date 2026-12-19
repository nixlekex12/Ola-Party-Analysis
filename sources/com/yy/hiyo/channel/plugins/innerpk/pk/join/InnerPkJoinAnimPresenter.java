package com.yy.hiyo.channel.plugins.innerpk.pk.join;

import androidx.fragment.app.FragmentActivity;
import biz.UserInfo;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.helper.a;
import com.yy.hiyo.channel.plugins.audiopk.pk.join.JoinAnimView;
import com.yy.hiyo.channel.plugins.audiopk.pk.join.JoinAnimViewModel;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.channel.plugins.innerpk.services.b;
import com.yy.hiyo.channel.plugins.innerpk.services.data.AudioInnerPkDataImpl;
import com.yy.hiyo.pk.base.audio.bean.d;
import com.yy.hiyo.pk.base.audio.bean.m;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class InnerPkJoinAnimPresenter extends JoinAnimViewModel {

    @NotNull
    private a l;
    private long m;

    public InnerPkJoinAnimPresenter() {
        this.l = new a(this);
        this.m = -1;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.join.JoinAnimViewModel, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.l.a();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.join.JoinAnimViewModel, com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkEnd(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        super.onPkEnd(r3);
        this.m = -1;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.join.JoinAnimViewModel, com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkStart(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        super.onPkStart(r3);
        this.m = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.join.JoinAnimViewModel
    protected void sf(@NotNull UserInfo r18, long r19, @Nullable d r21) {
        Intrinsics.checkNotNullParameter(r18, "user");
        if (isDestroyed() == true) goto L31;
        if (yf() == false) goto L31;
        boolean r1 = true;
        if (r21 != null) goto L10;
    L12:
        boolean r3 = false;
    L14:
        if (r3 == false) goto L16;
        FragmentActivity r6 = ((AudioPkContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "mvpContext.context");
        JoinAnimView r4 = new JoinAnimRightView(r6, null, 0, 6, null);
    L17:
        if (r21 != null) goto L19;
    L21:
        r1 = false;
    L22:
        if (r1 == false) goto L24;
        m r2 = jf().getOtherTeam();
    L25:
        if (r2 == null) goto L27;
        int r5 = r2.d();
    L28:
        String r0 = r18.avatar;
        Intrinsics.checkNotNullExpressionValue(r0, "user.avatar");
        r4.r(r5, r0, r19);
        Bf(r4);
        return;
    L27:
        r5 = TeamTheme.TEAM_THEME_NONE.getValue();
        goto L28
    L24:
        r2 = jf().getOwnTeam();
        goto L25
    L19:
        if (r21.d() == true) goto L21;
    L16:
        FragmentActivity r12 = ((AudioPkContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "mvpContext.context");
        r4 = new JoinAnimView(r12, null, 0, 6, null);
        goto L17
    L10:
        if (r21.d() == true) goto L12;
        r3 = true;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.join.JoinAnimViewModel
    protected void tf() {
        this.l.d(((b) getChannel().c3(b.class)).Nh(e()));
    }

    @KvoMethodAnnotation(name = "kvo_pkJoinScoreData", sourceClass = AudioInnerPkDataImpl.class)
    public final void updatePkStateChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        zf((d) r2.o());
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.join.JoinAnimViewModel
    protected void zf(@Nullable d r7) {
        if (jf().getPkState() != 100) goto L43;
        if (r7 != null) goto L7;
        return;
    L7:
        if (r7.e() == true) goto L27;
        if (r7.c() == true) goto L11;
    L24:
        sf(r7.b(), r7.a(), r7);
    L25:
        r7.g(true);
        return;
    L11:
        if (r7.d() == false) goto L18;
        long r2 = xf();
        Long r0 = r7.b().uid;
        if (r0 != null) goto L16;
    L17:
        Long r1 = r7.b().uid;
        Intrinsics.checkNotNullExpressionValue(r1, "pkGiftScore.user.uid");
        Af(r1.longValue());
        goto L24
    L16:
        if (r2 == r0.longValue()) goto L25;
    L18:
        long r3 = this.m;
        Long r4 = r7.b().uid;
        if (r4 != null) goto L22;
    L23:
        Long r5 = r7.b().uid;
        Intrinsics.checkNotNullExpressionValue(r5, "pkGiftScore.user.uid");
        this.m = r5.longValue();
        goto L24
    L22:
        if (r3 == r4.longValue()) goto L25;
    L27:
        if (r7.c() == true) goto L29;
        return;
    L29:
        if (r7.d() == false) goto L36;
        long r6 = xf();
        Long r8 = r7.b().uid;
        if (r8 != null) goto L34;
    L35:
        Long r9 = r7.b().uid;
        Intrinsics.checkNotNullExpressionValue(r9, "pkGiftScore.user.uid");
        Af(r9.longValue());
        return;
    L34:
        if (r6 != r8.longValue()) goto L35;
        return;
    L36:
        long r10 = this.m;
        Long r11 = r7.b().uid;
        if (r11 != null) goto L40;
    L41:
        Long r12 = r7.b().uid;
        Intrinsics.checkNotNullExpressionValue(r12, "pkGiftScore.user.uid");
        this.m = r12.longValue();
        return;
    L40:
        if (r10 != r11.longValue()) goto L41;
        return;
    }
}
