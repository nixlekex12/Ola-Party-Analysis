package com.yy.hiyo.channel.plugins.general.playpannel;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import biz.IMSecType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.cbase.publicscreen.msg.BigFaceMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameChallengeMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.IndieGameMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.OutsideGameInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.general.databinding.k d;

    public b(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.general.databinding.k r6 = com.yy.hiyo.channel.plugins.general.databinding.k.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…nnelViewBinding::inflate)");
        this.d = r6;
        r3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.channel.plugins.general.databinding.k.b(r7, this);
        goto L7
    }

    private final void r3() {
        setBackgroundResource(R.drawable.bg_faffffff_6dp);
        setPaddingRelative(0, 0, CommonExtensionsKt.d(5).intValue(), 0);
    }

    private final void s3() {
        measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
        ObjectAnimator r2 = com.yy.base.ani.g.b(this, "scaleX", new float[]{0.0f, 1.0f});
        ObjectAnimator r3 = com.yy.base.ani.g.b(this, "scaleY", new float[]{0.0f, 1.0f});
        ObjectAnimator r4 = com.yy.base.ani.g.b(this, "alpha", new float[]{0.0f, 1.0f});
        AnimatorSet r5 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r5, this, "");
        r5.setDuration(300);
        r5.setInterpolator(new LinearInterpolator());
        r5.playTogether(new Animator[]{r2, r3, r4});
        r5.start();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hide() {
        com.yy.appbase.ui.utils.a.a(this).start();
    }

    public final void t3(@NotNull BaseImMsg r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
        com.yy.base.imageloader.g.Q(this.d.b, r9.getAvatarUrl() + x1.r());
        int r1 = r9.getMsgType();
        if ((r9 instanceof PureTextMsg) == false) goto L7;
        this.d.d.setText(((PureTextMsg) r9).getMsgText());
    L5:
        RoundImageView r10 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.ivGameIcon");
        com.yy.weight.extensions.k.E(r10);
    L68:
        com.yy.weight.extensions.k.Y(this);
        s3();
        return;
    L7:
        if (r1 != IMSecType.IST_IMAGE.getValue()) goto L15;
        if ((r9 instanceof ImageMsg) == false) goto L15;
        if (p1.E(((ImageMsg) r9).getNanoUrl()) == true) goto L13;
        YYTextView r11 = this.d.d;
        String r0 = x0.k(R.string.bubble_send_dynamic_image);
    L18:
        r11.setText(r0);
        goto L5
    L13:
        r11 = this.d.d;
        r0 = x0.k(R.string.bubble_send_image);
    L15:
        if (r1 != IMSecType.IST_VIDEO.getValue()) goto L20;
        r11 = this.d.d;
        int r2 = R.string.bubble_send_video;
    L17:
        r0 = x0.k(r2);
        goto L18
    L20:
        if (r1 != IMSecType.IST_AUDIO.getValue()) goto L22;
        r11 = this.d.d;
        r2 = R.string.bubble_send_audio;
        goto L17
    L22:
        String r7 = null;
        if ((r9 instanceof OutsideGameInviteMsg) == false) goto L30;
        this.d.d.setText(x0.k(R.string.bubble_send_game_invite));
        RoundImageView r3 = this.d.c;
        StringBuilder r4 = new StringBuilder();
        GameInfo r12 = ((OutsideGameInviteMsg) r9).getGameInfo();
        if (r12 == null) goto L27;
        r7 = r12.getIconUrl();
    L27:
        r4.append(r7);
        r4.append(x1.r());
        com.yy.base.imageloader.g.R(r3, r4.toString(), R.drawable.icon_challenge_game);
    L28:
        RoundImageView r13 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.ivGameIcon");
        com.yy.weight.extensions.k.Y(r13);
        goto L68
    L30:
        if ((r9 instanceof GameLobbyMatchMsg) == false) goto L42;
        this.d.d.setText(x0.k(R.string.bubble_send_game_invite));
        c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L36;
        com.yy.hiyo.game.service.i r6 = (com.yy.hiyo.game.service.i) r5.U(com.yy.hiyo.game.service.i.class);
        if (r6 == null) goto L36;
        GameInfo r14 = r6.getGameInfoByGid(((GameLobbyMatchMsg) r9).getGid());
    L37:
        RoundImageView r8 = this.d.c;
        if (r14 == null) goto L40;
    L39:
        r7 = r14.getIconUrl();
    L40:
        com.yy.base.imageloader.g.Q(r8, r7);
    L36:
        r14 = null;
        goto L37
    L42:
        if ((r9 instanceof IndieGameMsg) == false) goto L58;
        this.d.d.setText(x0.k(R.string.bubble_send_game_invite));
        c0 r15 = ServiceManagerProxy.d();
        if (r15 == null) goto L53;
        com.yy.hiyo.game.service.i r16 = (com.yy.hiyo.game.service.i) r15.U(com.yy.hiyo.game.service.i.class);
        if (r16 == null) goto L53;
        com.yy.hiyo.channel.cbase.publicscreen.msg.e r17 = ((IndieGameMsg) r9).getInviteData();
        if (r17 == null) goto L51;
        String r18 = r17.a();
        if (r18 == null) goto L51;
    L52:
        r14 = r16.getGameInfoByGid(r18);
    L54:
        r8 = this.d.c;
        if (r14 == null) goto L40;
    L51:
        r18 = "";
    L53:
        r14 = null;
        goto L54
    L58:
        if ((r9 instanceof GameChallengeMsg) == false) goto L61;
        this.d.d.setText(x0.k(R.string.bubble_send_game_challenge));
        com.yy.base.imageloader.g.P(this.d.c, R.drawable.icon_challenge_game);
        goto L28
    L61:
        if ((r9 instanceof BigFaceMsg) == false) goto L64;
        r11 = this.d.d;
        r0 = x0.k(R.string.bubble_send_dynamic_image);
        goto L18
    L64:
        if (r1 != IMSecType.IST_SHARE_TO_TOP_CHANNEL.getValue()) goto L66;
    L67:
        r11 = this.d.d;
        r2 = R.string.bubble_send_link;
        goto L17
    L66:
        if (r1 != IMSecType.IST_CHANNEL_YOUTU_SHARE.getValue()) goto L68;
        goto L67
    }
}
