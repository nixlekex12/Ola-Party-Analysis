package com.yy.im.module.room.holder;

import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public abstract class AbstractChannelInviteViewHolder extends ChatBaseHolder {
    private final RoundImageView bigIconIv;
    private final YYTextView channelNameTv;
    private final View container;
    private final YYTextView descTv;
    private final YYTextView enterBtn;
    private final RoundImageView smallIconIv;
    private final YYTextView timeTv;

    public AbstractChannelInviteViewHolder(@NotNull View r3, @NotNull com.yy.hiyo.mvp.base.h r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super(r3, r4);
        this.timeTv = (YYTextView) r3.findViewById(R.id.tv_time);
        View r5 = r3.findViewById(R.id.view_container);
        this.container = r5;
        this.smallIconIv = (RoundImageView) r3.findViewById(R.id.iv_small_icon);
        YYTextView r0 = (YYTextView) r3.findViewById(R.id.tv_channel_name);
        this.channelNameTv = r0;
        this.descTv = (YYTextView) r3.findViewById(R.id.tv_desc);
        this.bigIconIv = (RoundImageView) r3.findViewById(R.id.iv_big_icon);
        YYTextView r6 = (YYTextView) r3.findViewById(R.id.tv_enter);
        this.enterBtn = r6;
        r5.setOnClickListener(new a(this));
        r5.setOnLongClickListener(new b(this));
        r6.setOnClickListener(new c(this));
        r6.setOnLongClickListener(new d(this));
        FontUtils.d(r0, FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
    }

    private static final void _init_$lambda$0(AbstractChannelInviteViewHolder r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.viewOnClick();
        r0.cardClickReport();
    }

    private static final boolean _init_$lambda$1(AbstractChannelInviteViewHolder r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.im.module.room.refactor.a r0 = r1.getEventCallback();
        if (r0 == null) goto L7;
        r0.G(r2, r1.getData());
        return false;
    L7:
        return false;
    }

    private static final void _init_$lambda$2(AbstractChannelInviteViewHolder r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.viewOnClick();
        r0.btnClickReport();
    }

    private static final boolean _init_$lambda$3(AbstractChannelInviteViewHolder r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.im.module.room.refactor.a r0 = r1.getEventCallback();
        if (r0 == null) goto L7;
        r0.G(r2, r1.getData());
        return false;
    L7:
        return false;
    }

    private final void btnClickReport() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "enter_button_click").p("gid", getData().a.getReserve3());
        if (getData().a.isSendByMe() == false) goto L5;
        String r1 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("expose_source_type", r1));
        return;
    L5:
        r1 = "1";
        goto L6
    }

    private final void cardClickReport() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_invitation_click").p("gid", getData().a.getReserve3());
        if (getData().a.isSendByMe() == false) goto L5;
        String r1 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("expose_source_type", r1));
        if (isPaidLive() == false) goto L10;
        com.yy.hiyo.channel.cbase.channelhiido.d.a.c(getData().a.getRoomeId(), 1, getData().a.getToUserId());
        return;
    L10:
        return;
    L5:
        r1 = "1";
        goto L6
    }

    private final void cardShowReport() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_invitation_show").p("gid", getData().a.getReserve3());
        if (getData().a.isSendByMe() == false) goto L5;
        String r1 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("expose_source_type", r1));
        return;
    L5:
        r1 = "1";
        goto L6
    }

    private final boolean isFamily() {
        return Intrinsics.c(getData().a.getRoomSource(), "hago.family");
    }

    private final boolean isPaidLive() {
        return Intrinsics.c(getData().a.getReserve4(), "isPaidLive=true");
    }

    public static /* synthetic */ void s(AbstractChannelInviteViewHolder r0, View r1) {
        _init_$lambda$0(r0, r1);
    }

    public static /* synthetic */ boolean t(AbstractChannelInviteViewHolder r0, View r1) {
        return _init_$lambda$1(r0, r1);
    }

    public static /* synthetic */ boolean u(AbstractChannelInviteViewHolder r0, View r1) {
        return _init_$lambda$3(r0, r1);
    }

    private final void updateItemUI(GameInfo r11) {
        int r0 = r11.getVoiceGameMode();
        String r1 = "";
        int r3 = R.drawable.shape_im_channel_invite_game;
        int r5 = 0;
        if (r0 != 1) goto L9;
        Object[] r6 = new Object[1];
        String r12 = r11.getGname();
        if (r12 == null) goto L8;
        r1 = r12;
    L8:
        r6[0] = r1;
        String r13 = com.yy.base.utils.x0.l(R.string.tips_channel_invite, r6);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.tips_…gameInfo.gname.orEmpty())");
        r5 = R.drawable.icon_channel_invite_menglang;
    L104:
        this.container.setBackgroundResource(r3);
        this.bigIconIv.setImageResource(r5);
        this.descTv.setText(r13);
        cardShowReport();
        return;
    L9:
        String r2 = r11.gid;
        if (r2 != null) goto L12;
    L99:
        r3 = R.drawable.shape_im_channel_invite_chat;
        r5 = R.drawable.icon_channel_invite_chat;
        if (isFamily() == false) goto L103;
        r13 = com.yy.base.utils.x0.k(R.string.tips_family_invite_im_content);
        String r4 = "getString(R.string.tips_family_invite_im_content)";
    L102:
        Intrinsics.checkNotNullExpressionValue(r13, r4);
    L103:
        r13 = com.yy.base.utils.x0.k(R.string.tips_channel_invite_im_content);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.tips_channel_invite_im_content)");
        goto L104
    L12:
        switch(r2.hashCode()) {
            case -2128349150: goto L92;
            case -1743418833: goto L84;
            case -1527749626: goto L81;
            case -1060892701: goto L73;
            case -879988134: goto L65;
            case -595039942: goto L57;
            case -534625684: goto L49;
            case 106541: goto L45;
            case 21675644: goto L37;
            case 103890722: goto L29;
            case 108270587: goto L18;
            case 753969506: goto L15;
            default: goto L99;
        };
    L15:
        if (r2.equals("amongus_kh") == false) goto L99;
    L67:
        Object[] r7 = new Object[1];
        String r14 = r11.getGname();
        if (r14 == null) goto L71;
        r1 = r14;
    L71:
        r7[0] = r1;
        r13 = com.yy.base.utils.x0.l(R.string.tips_channel_invite, r7);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.tips_…gameInfo.gname.orEmpty())");
        r5 = R.drawable.icon_channel_invite_among_us;
        goto L104
    L18:
        if (r2.equals("radio") == false) goto L99;
        if (isPaidLive() == true) goto L27;
        Object[] r8 = new Object[1];
        String r15 = r11.getGname();
        if (r15 == null) goto L26;
        r1 = r15;
    L26:
        r8[0] = r1;
        r13 = com.yy.base.utils.x0.l(R.string.tips_channel_invite, r8);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.tips_…gameInfo.gname.orEmpty())");
        r5 = R.drawable.icon_channel_invite_radio;
        goto L104
    L27:
        r3 = R.drawable.shape_im_channel_invite_paid_live;
        r13 = com.yy.base.utils.x0.l(R.string.tips_channel_invite, new Object[]{com.yy.base.utils.x0.k(R.string.title_paid_live)});
        r4 = "getString(R.string.tips_….string.title_paid_live))";
        goto L102
    L29:
        if (r2.equals("micup") == false) goto L99;
        Object[] r9 = new Object[1];
        String r16 = r11.getGname();
        if (r16 == null) goto L35;
        r1 = r16;
    L35:
        r9[0] = r1;
        r13 = com.yy.base.utils.x0.l(R.string.tips_channel_invite, r9);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.tips_…gameInfo.gname.orEmpty())");
        r5 = R.drawable.icon_channel_invite_micup;
        goto L104
    L37:
        if (r2.equals("dayingjia") == false) goto L99;
        Object[] r10 = new Object[1];
        String r17 = r11.getGname();
        if (r17 == null) goto L43;
        r1 = r17;
    L43:
        r10[0] = r1;
        r13 = com.yy.base.utils.x0.l(R.string.tips_channel_invite, r10);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.tips_…gameInfo.gname.orEmpty())");
        r5 = R.drawable.icon_channel_invite_big_winner;
        goto L104
    L45:
        if (r2.equals("ktv") == false) goto L99;
        r3 = R.drawable.shape_im_channel_invite_ktv;
        r5 = R.drawable.icon_channel_invite_ktv;
        goto L103
    L49:
        if (r2.equals("shuishiwodi_yn") == false) goto L99;
        Object[] r18 = new Object[1];
        String r19 = r11.getGname();
        if (r19 == null) goto L55;
        r1 = r19;
    L55:
        r18[0] = r1;
        r13 = com.yy.base.utils.x0.l(R.string.tips_channel_invite, r18);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.tips_…gameInfo.gname.orEmpty())");
        r5 = R.drawable.icon_channel_invite_spy;
        goto L104
    L57:
        if (r2.equals("nihuawocai_yn") == false) goto L99;
        Object[] r20 = new Object[1];
        String r110 = r11.getGname();
        if (r110 == null) goto L63;
        r1 = r110;
    L63:
        r20[0] = r1;
        r13 = com.yy.base.utils.x0.l(R.string.tips_channel_invite, r20);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.tips_…gameInfo.gname.orEmpty())");
        r5 = R.drawable.icon_channel_invite_draw_guess;
        goto L104
    L65:
        if (r2.equals("amongus") == true) goto L67;
    L73:
        if (r2.equals("baijiale_yn") == false) goto L99;
        Object[] r21 = new Object[1];
        String r111 = r11.getGname();
        if (r111 == null) goto L79;
        r1 = r111;
    L79:
        r21[0] = r1;
        r13 = com.yy.base.utils.x0.l(R.string.tips_channel_invite, r21);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.tips_…gameInfo.gname.orEmpty())");
        r5 = R.drawable.icon_channel_invite_wealth;
        goto L104
    L81:
        if (r2.equals("ludoduliyouxi_yn") == false) goto L99;
    L94:
        Object[] r22 = new Object[1];
        String r112 = r11.getGname();
        if (r112 == null) goto L98;
        r1 = r112;
    L98:
        r22[0] = r1;
        r13 = com.yy.base.utils.x0.l(R.string.tips_channel_invite, r22);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.tips_…gameInfo.gname.orEmpty())");
        r5 = R.drawable.icon_channel_invite_ludo;
        goto L104
    L84:
        if (r2.equals("yangyangxiaochu") == false) goto L99;
        Object[] r23 = new Object[1];
        String r113 = r11.getGname();
        if (r113 == null) goto L90;
        r1 = r113;
    L90:
        r23[0] = r1;
        r13 = com.yy.base.utils.x0.l(R.string.tips_channel_invite, r23);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.tips_…gameInfo.gname.orEmpty())");
        r5 = R.drawable.icon_channel_invite_sleep;
        goto L104
    L92:
        if (r2.equals("ludoyuyinfang") == true) goto L94;
        goto L94
    }

    public static /* synthetic */ void v(AbstractChannelInviteViewHolder r0, View r1) {
        _init_$lambda$2(r0, r1);
    }

    private final void viewOnClick() {
        if (TextUtils.isEmpty(getData().a.getInvitedId()) == false) goto L7;
        com.yy.im.module.room.refactor.a r1 = getEventCallback();
        if (r1 == null) goto L11;
        r1.F(getData().a.getRoomeId(), getData().a.getRoomPwdToken(), false, getData().a.getReserve2(), getData().a.getUid(), getData().a.getRoomSource());
        return;
    L11:
        return;
    L7:
        com.yy.im.module.room.refactor.a r0 = getEventCallback();
        if (r0 == null) goto L13;
        String r2 = getData().a.getRoomeId();
        String r3 = getData().a.getInvitedId();
        Intrinsics.checkNotNullExpressionValue(r3, "data.message.invitedId");
        r0.s(r2, r3, getData().a.getRoomPwdToken());
        return;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.setData(r12);
        setFormatTimeInfo(this.timeTv, r12);
        YYTextView r0 = this.channelNameTv;
        String r1 = r12.a.getRoomName();
        if (r1 != null) goto L6;
        r1 = "";
    L6:
        r0.setText(r1);
        String r2 = r12.a.getContent();
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        String r3 = r12.a.getReserve3();
        if (r3 != null) goto L12;
        r3 = "";
    L12:
        com.yy.hiyo.game.service.i r4 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r4 == null) goto L15;
        GameInfo r5 = r4.getGameInfoByGid(r3);
    L17:
        if (r5 != null) goto L19;
        this.container.setBackgroundResource(R.drawable.shape_im_channel_invite_default);
        this.smallIconIv.setImageResource(R.drawable.icon_channel_invite_default);
        YYTextView r13 = this.descTv;
        if (kotlin.text.h.C(r2) == false) goto L33;
        r2 = com.yy.base.utils.x0.k(R.string.tips_channel_invite_im_content);
    L33:
        r13.setText(r2);
        RoundImageView r14 = this.bigIconIv;
        Intrinsics.checkNotNullExpressionValue(r14, "bigIconIv");
        com.yy.weight.extensions.k.E(r14);
        return;
    L19:
        if (isPaidLive() == false) goto L22;
        com.yy.base.imageloader.g.P(this.smallIconIv, R.drawable.icon_channel_invite_paid_live);
        com.yy.hiyo.channel.cbase.channelhiido.d.a.d(r12.a.getRoomeId(), 1, r12.a.getToUserId());
    L29:
        RoundImageView r15 = this.bigIconIv;
        Intrinsics.checkNotNullExpressionValue(r15, "bigIconIv");
        com.yy.weight.extensions.k.Y(r15);
        updateItemUI(r5);
        return;
    L22:
        if (Intrinsics.c("base", r3) == false) goto L24;
        com.yy.base.imageloader.g.D(this.smallIconIv, r12.a.getImageUrl(), 40, 40, R.drawable.ic_default_channel_avatar);
        goto L29
    L24:
        RoundImageView r16 = this.smallIconIv;
        String r6 = r5.getImIconUrl();
        if (r6 != null) goto L27;
        String r7 = "";
    L28:
        com.yy.base.imageloader.g.R(r16, CommonExtensionsKt.C(r7, 40, 0, false, 6, null), R.drawable.icon_default_photo);
        goto L29
    L27:
        r7 = r6;
        goto L28
    L15:
        r5 = null;
        goto L17
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
