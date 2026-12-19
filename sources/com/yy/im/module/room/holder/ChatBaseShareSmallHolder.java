package com.yy.im.module.room.holder;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class ChatBaseShareSmallHolder extends ChatBaseHolder implements View.OnClickListener {

    @Nullable
    private com.yy.im.model.a chatMessageData;

    @NotNull
    private final kotlin.j civAvatar$delegate;

    @NotNull
    private final kotlin.j civSmallAvatar$delegate;

    @NotNull
    private final kotlin.j ivEnter$delegate;

    @NotNull
    private final kotlin.j rcivAvatar$delegate;

    @NotNull
    private final kotlin.j tvDescription$delegate;

    @NotNull
    private final kotlin.j tvSubtitle$delegate;

    @NotNull
    private final kotlin.j tvTime$delegate;

    @NotNull
    private final kotlin.j tvTitle$delegate;

    public ChatBaseShareSmallHolder(@NotNull final View r2, @Nullable com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3);
        this.tvTitle$delegate = kotlin.k.b(new ChatBaseShareSmallHolder$tvTitle$2(r2));
        this.ivEnter$delegate = kotlin.k.b(new ChatBaseShareSmallHolder$ivEnter$2(r2));
        this.rcivAvatar$delegate = kotlin.k.b(new ChatBaseShareSmallHolder$rcivAvatar$2(r2));
        this.civAvatar$delegate = kotlin.k.b(new ChatBaseShareSmallHolder$civAvatar$2(r2));
        this.tvTime$delegate = kotlin.k.b(new ChatBaseShareSmallHolder$tvTime$2(r2));
        this.tvSubtitle$delegate = kotlin.k.b(new ChatBaseShareSmallHolder$tvSubtitle$2(r2));
        this.tvDescription$delegate = kotlin.k.b(new ChatBaseShareSmallHolder$tvDescription$2(r2));
        this.civSmallAvatar$delegate = kotlin.k.b(new ChatBaseShareSmallHolder$civSmallAvatar$2(r2));
    }

    private final String appendInvitationCode(String r6, String r7) {
        if (TextUtils.isEmpty(r7) == false) goto L5;
        return r6;
    L5:
        StringBuilder r0 = new StringBuilder(r6);
        if (kotlin.text.h.U(r6, "?", false, 2, null) == false) goto L8;
        StringBuilder r8 = new StringBuilder();
        String r1 = "&invitationCode=";
    L9:
        r8.append(r1);
        r8.append(r7);
        r0.append(r8.toString());
        String r9 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r9, "stringBuilder.toString()");
        return r9;
    L8:
        r8 = new StringBuilder();
        r1 = "?invitationCode=";
        goto L9
    }

    private final CircleImageView getCivAvatar() {
        return (CircleImageView) this.civAvatar$delegate.getValue();
    }

    private final CircleImageView getCivSmallAvatar() {
        return (CircleImageView) this.civSmallAvatar$delegate.getValue();
    }

    private final YYImageView getIvEnter() {
        return (YYImageView) this.ivEnter$delegate.getValue();
    }

    private final RoundConerImageView getRcivAvatar() {
        return (RoundConerImageView) this.rcivAvatar$delegate.getValue();
    }

    private final String getShareSource() {
        com.yy.im.model.a r0 = this.chatMessageData;
        if (r0 == null) goto L7;
        ImMessageDBBean r1 = r0.a;
        if (r1 == null) goto L7;
        String r2 = r1.getGameId();
    L8:
        long r3 = com.yy.base.utils.p1.P(r2);
        if (r3 >= 10000) goto L11;
        return "5";
    L11:
        com.yy.im.model.a r4 = this.chatMessageData;
        boolean r5 = false;
        if (r4 == null) goto L18;
        ImMessageDBBean r6 = r4.a;
        if (r6 == null) goto L18;
        if (r6.getUid() != r3) goto L18;
        r5 = true;
    L18:
        if (r5 == false) goto L20;
        return "7";
    L20:
        return "6";
    L7:
        r2 = null;
        goto L8
    }

    private final YYTextView getTvDescription() {
        return (YYTextView) this.tvDescription$delegate.getValue();
    }

    private final YYTextView getTvSubtitle() {
        return (YYTextView) this.tvSubtitle$delegate.getValue();
    }

    private final YYTextView getTvTime() {
        return (YYTextView) this.tvTime$delegate.getValue();
    }

    private final YYTextView getTvTitle() {
        return (YYTextView) this.tvTitle$delegate.getValue();
    }

    private final void reportBbsShare(String r3, String r4, String r5, String r6, String r7, String r8) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", r3).p("tagid", r4).p("post_id", r5).p("share_source", r6).p("post_pg_source", r7).p("tag_detail_pg_source", r8));
    }

    static /* synthetic */ void reportBbsShare$default(ChatBaseShareSmallHolder r9, String r10, String r11, String r12, String r13, String r14, String r15, int r16, Object r17) {
        if (r17 != null) goto L18;
        if ((r16 & 2) == 0) goto L6;
        String r4 = "";
    L8:
        if ((r16 & 4) == 0) goto L10;
        String r5 = "";
    L12:
        if ((r16 & 8) == 0) goto L14;
        String r6 = "";
    L15:
        r9.reportBbsShare(r10, r4, r5, r6, r14, r15);
        return;
    L14:
        r6 = r13;
        goto L15
    L10:
        r5 = r12;
        goto L12
    L6:
        r4 = r11;
        goto L8
    L18:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportBbsShare");
    }

    private final void reportShowEvent(ImMessageDBBean r10) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_link_show").p("share_content_type", "2");
        String r2 = r10.getReserve3();
        if (r2 == null) goto L23;
        switch(r2.hashCode()) {
            case -1530663951: goto L18;
            case -386266821: goto L14;
            case 138064630: goto L11;
            case 818848229: goto L8;
            default: goto L23;
        };
    L8:
        if (r2.equals("video_list_host") == false) goto L23;
    L16:
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "video_aggregation_land_show").p("originators_uid", r10.getGameId());
        String r3 = getShareSource();
        String r4 = "share_source";
    L21:
        com.yy.yylite.commonbase.hiido.i.O(r1.p(r4, r3));
        goto L23
    L11:
        if (r2.equals("voice_channel") == false) goto L23;
    L20:
        r1 = r0.p("room_id", r10.getGameId());
        r3 = r10.getReserve4();
        r4 = "share_content_id";
        goto L21
    L14:
        if (r2.equals("video_list_guest") == true) goto L16;
    L18:
        if (r2.equals("text_channel") == true) goto L20;
    L23:
        if (r10.getFromType() != 6) goto L25;
    L57:
        Uri r11 = Uri.parse(r10.getJumpUrl());     // Catch: Exception -> L56
        String r5 = r11.getQueryParameter("tagId");     // Catch: Exception -> L56
        if (r5 != null) goto L30;
        String r6 = "";
    L31:
        String r7 = r11.getQueryParameter("postId");     // Catch: Exception -> L56
        if (r7 != null) goto L34;
        String r8 = "";
    L35:
        String r9 = r11.getQueryParameter("source");     // Catch: Exception -> L56
        if (r9 != null) goto L38;
        String r12 = "";
    L39:
        String r13 = r11.getQueryParameter("postPageSource");     // Catch: Exception -> L56
        if (r13 != null) goto L42;
        String r14 = "";
    L43:
        String r15 = r11.getQueryParameter("tagDetailPageSource");     // Catch: Exception -> L56
        if (r15 != null) goto L46;
        String r16 = "";
    L48:
        if (r6.length() <= 0) goto L50;
        boolean r17 = true;
    L51:
        if (r17 == false) goto L53;
        String r18 = "tag_land_card_show";
    L54:
        reportBbsShare(r18, r6, r8, r12, r14, r16);     // Catch: Exception -> L56
        return;
    L53:
        r18 = "post_land_card_show";
        goto L54
    L50:
        r17 = false;
        goto L51
    L46:
        r16 = r15;
        goto L48
    L42:
        r14 = r13;
        goto L43
    L38:
        r12 = r9;
        goto L39
    L34:
        r8 = r7;
        goto L35
    L30:
        r6 = r5;
    L60:
        return;
    L25:
        if (r10.getFromType() == 7) goto L57;
    }

    public static /* synthetic */ boolean s(ChatBaseShareSmallHolder r0, View r1) {
        return setData$lambda$1(r0, r1);
    }

    private static final boolean setData$lambda$1(ChatBaseShareSmallHolder r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if ((r3.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == false) goto L8;
        com.yy.im.module.room.refactor.a r4 = r2.getEventCallback();
        if (r4 == null) goto L7;
        Object r0 = r3.getTag(R.id.chat_message_data);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.im.model.ChatMessageData");
        r4.m((com.yy.im.model.a) r0, r3);
    L7:
        return true;
    L8:
        return false;
    }

    protected final void enteJumpUrl(@NotNull ImMessageDBBean r4) {
        Intrinsics.checkNotNullParameter(r4, "msgBean");
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.appbase.service.i0 r1 = (com.yy.appbase.service.i0) r0.U(com.yy.appbase.service.i0.class);
        if (r1 == null) goto L9;
        String r2 = r4.getJumpUrl();
        Intrinsics.checkNotNullExpressionValue(r2, "msgBean.jumpUrl");
        r1.nO(appendInvitationCode(r2, r4.getInvitationCode()));
        return;
    L9:
        return;
    }

    @Nullable
    protected final com.yy.im.model.a getChatMessageData() {
        return this.chatMessageData;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r1) {
        com.yy.im.model.a r2 = this.chatMessageData;
        if (r2 == null) goto L8;
        ImMessageDBBean r3 = r2.a;
        if (r3 == null) goto L9;
        enteJumpUrl(r3);
        reportClickEvent(r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    protected final void reportClickEvent(@NotNull ImMessageDBBean r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.MessageBody.MSG);
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_link_click").p("share_content_type", "2");
        String r2 = r10.getReserve3();
        if (r2 != null) goto L5;
    L21:
        String r1 = r10.getGameId();
    L22:
        com.yy.yylite.commonbase.hiido.a r3 = r0.p("share_content_id", r1);
    L23:
        com.yy.yylite.commonbase.hiido.i.O(r3);
        if (r10.getFromType() != 6) goto L26;
    L55:
        Uri r11 = Uri.parse(r10.getJumpUrl());     // Catch: Exception -> L54
        String r4 = r11.getQueryParameter("tagId");     // Catch: Exception -> L54
        if (r4 != null) goto L31;
        String r5 = "";
    L32:
        String r6 = r11.getQueryParameter("postId");     // Catch: Exception -> L54
        if (r6 != null) goto L35;
        String r7 = "";
    L36:
        String r8 = r11.getQueryParameter("source");     // Catch: Exception -> L54
        if (r8 != null) goto L39;
        String r9 = "";
    L40:
        String r12 = r11.getQueryParameter("postPageSource");     // Catch: Exception -> L54
        if (r12 != null) goto L43;
        String r13 = "";
    L44:
        String r14 = r11.getQueryParameter("tagDetailPageSource");     // Catch: Exception -> L54
        if (r14 != null) goto L47;
        String r15 = "";
    L49:
        if (r5.length() <= 0) goto L51;
        boolean r16 = true;
    L52:
        reportBbsShare((String) CommonExtensionsKt.y(r16, "tag_land_card_click", "post_land_card_click"), r5, r7, r9, r13, r15);     // Catch: Exception -> L54
        return;
    L51:
        r16 = false;
        goto L52
    L47:
        r15 = r14;
        goto L49
    L43:
        r13 = r12;
        goto L44
    L39:
        r9 = r8;
        goto L40
    L35:
        r7 = r6;
        goto L36
    L31:
        r5 = r4;
    L58:
        return;
    L26:
        if (r10.getFromType() == 7) goto L55;
        return;
    L5:
        switch(r2.hashCode()) {
            case -1530663951: goto L18;
            case -386266821: goto L14;
            case 138064630: goto L11;
            case 818848229: goto L8;
            default: goto L21;
        };
    L8:
        if (r2.equals("video_list_host") == false) goto L21;
    L16:
        r3 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "video_aggregation_ landing_click").p("originators_uid", r10.getGameId()).p("share_source", getShareSource());
        goto L23
    L11:
        if (r2.equals("voice_channel") == false) goto L21;
    L20:
        r0 = r0.p("room_id", r10.getGameId());
        r1 = r10.getReserve4();
        goto L22
    L14:
        if (r2.equals("video_list_guest") == true) goto L16;
    L18:
        if (r2.equals("text_channel") == true) goto L20;
        goto L20
    }

    protected final void setChatMessageData(@Nullable com.yy.im.model.a r1) {
        this.chatMessageData = r1;
    }

    public void setData(@NotNull com.yy.im.model.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.chatMessageData = r5;
        this.itemView.setTag(R.id.chat_message_data, r5);
        this.itemView.setOnClickListener(this);
        this.itemView.setOnLongClickListener(new t(this));
        setFormatTimeInfo(getTvTime(), r5);
        ImMessageDBBean r6 = r5.a;
        if (r6 == null) goto L18;
        getTvSubtitle().setText(r6.getReserve2());
        getTvTitle().setText(r6.getReserve1());
        getTvDescription().setText(r6.getContent());
        if (CommonExtensionsKt.k(r6.getImageUrl()) == true) goto L7;
        CircleImageView r0 = getCivAvatar();
        Intrinsics.checkNotNullExpressionValue(r0, "civAvatar");
        com.yy.weight.extensions.k.E(r0);
        RoundConerImageView r1 = getRcivAvatar();
        Intrinsics.checkNotNullExpressionValue(r1, "rcivAvatar");
        com.yy.weight.extensions.k.E(r1);
        getCivAvatar().requestLayout();
        getRcivAvatar().requestLayout();
    L13:
        if (CommonExtensionsKt.k(r6.getReserve5()) == false) goto L15;
        getCivSmallAvatar().setVisibility(0);
        com.yy.base.imageloader.g.R(getCivSmallAvatar(), r6.getReserve5(), R.drawable.icon_avatar_default_male);
        getTvSubtitle().setMaxLines(1);
    L16:
        reportShowEvent(r6);
        return;
    L15:
        getTvSubtitle().setMaxLines(2);
        getCivSmallAvatar().setVisibility(8);
        goto L16
    L7:
        if (r6.isSameCity() == false) goto L9;
        getCivAvatar().setVisibility(0);
        getRcivAvatar().setVisibility(4);
        ImageView r2 = getCivAvatar();
    L10:
        com.yy.base.imageloader.g.R(r2, r6.getImageUrl(), R.drawable.icon_default_photo);
        goto L13
    L9:
        getCivAvatar().setVisibility(4);
        getRcivAvatar().setVisibility(0);
        r2 = getRcivAvatar();
        goto L10
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
