package com.yy.im.module.room.holder;

import android.net.Uri;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class ChatBaseBbsShareHolder extends ChatBaseHolder implements View.OnClickListener {

    @NotNull
    private final kotlin.j avatar1$delegate;

    @NotNull
    private final kotlin.j avatar2$delegate;

    @NotNull
    private final kotlin.j avatar3$delegate;

    @NotNull
    private final kotlin.j bottomView$delegate;

    @Nullable
    private com.yy.im.model.a chatMessageData;

    @NotNull
    private final kotlin.j civAvatar$delegate;

    @NotNull
    private final androidx.constraintlayout.widget.b constraintSet;

    @NotNull
    private final kotlin.j contentLayout$delegate;

    @NotNull
    private final kotlin.j gradientView$delegate;

    @NotNull
    private final kotlin.j ivEnter$delegate;

    @NotNull
    private final kotlin.j rcivAvatar$delegate;

    @NotNull
    private final kotlin.j tvContent$delegate;

    @NotNull
    private final kotlin.j tvCount$delegate;

    @NotNull
    private final kotlin.j tvDescription$delegate;

    @NotNull
    private final kotlin.j tvTime$delegate;

    @NotNull
    private final kotlin.j tvTitle$delegate;

    public ChatBaseBbsShareHolder(@NotNull final View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "baseRecyclerAdapter");
        super(r2, r3);
        this.tvTitle$delegate = kotlin.k.b(new ChatBaseBbsShareHolder$tvTitle$2(r2));
        this.ivEnter$delegate = kotlin.k.b(new ChatBaseBbsShareHolder$ivEnter$2(r2));
        this.rcivAvatar$delegate = kotlin.k.b(new ChatBaseBbsShareHolder$rcivAvatar$2(r2));
        this.civAvatar$delegate = kotlin.k.b(new ChatBaseBbsShareHolder$civAvatar$2(r2));
        this.tvTime$delegate = kotlin.k.b(new ChatBaseBbsShareHolder$tvTime$2(r2));
        this.tvDescription$delegate = kotlin.k.b(new ChatBaseBbsShareHolder$tvDescription$2(r2));
        this.tvContent$delegate = kotlin.k.b(new ChatBaseBbsShareHolder$tvContent$2(r2));
        this.contentLayout$delegate = kotlin.k.b(new ChatBaseBbsShareHolder$contentLayout$2(r2));
        this.avatar1$delegate = kotlin.k.b(new ChatBaseBbsShareHolder$avatar1$2(r2));
        this.avatar2$delegate = kotlin.k.b(new ChatBaseBbsShareHolder$avatar2$2(r2));
        this.avatar3$delegate = kotlin.k.b(new ChatBaseBbsShareHolder$avatar3$2(r2));
        this.tvCount$delegate = kotlin.k.b(new ChatBaseBbsShareHolder$tvCount$2(r2));
        this.bottomView$delegate = kotlin.k.b(new ChatBaseBbsShareHolder$bottomView$2(r2));
        this.gradientView$delegate = kotlin.k.b(new ChatBaseBbsShareHolder$gradientView$2(r2));
        this.constraintSet = new androidx.constraintlayout.widget.b();
    }

    private final CircleImageView getAvatar1() {
        return (CircleImageView) this.avatar1$delegate.getValue();
    }

    private final CircleImageView getAvatar2() {
        return (CircleImageView) this.avatar2$delegate.getValue();
    }

    private final CircleImageView getAvatar3() {
        return (CircleImageView) this.avatar3$delegate.getValue();
    }

    private final YYView getBottomView() {
        return (YYView) this.bottomView$delegate.getValue();
    }

    private final CircleImageView getCivAvatar() {
        return (CircleImageView) this.civAvatar$delegate.getValue();
    }

    private final ConstraintLayout getContentLayout() {
        return (ConstraintLayout) this.contentLayout$delegate.getValue();
    }

    private final YYView getGradientView() {
        return (YYView) this.gradientView$delegate.getValue();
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

    private final YYTextView getTvContent() {
        return (YYTextView) this.tvContent$delegate.getValue();
    }

    private final YYTextView getTvCount() {
        return (YYTextView) this.tvCount$delegate.getValue();
    }

    private final YYTextView getTvDescription() {
        return (YYTextView) this.tvDescription$delegate.getValue();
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

    static /* synthetic */ void reportBbsShare$default(ChatBaseBbsShareHolder r9, String r10, String r11, String r12, String r13, String r14, String r15, int r16, Object r17) {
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

    public static /* synthetic */ boolean s(ChatBaseBbsShareHolder r0, View r1) {
        return setData$lambda$1(r0, r1);
    }

    private static final boolean setData$lambda$1(ChatBaseBbsShareHolder r2, View r3) {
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

    protected final void enteJumpUrl(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.appbase.service.i0 r1 = (com.yy.appbase.service.i0) r0.U(com.yy.appbase.service.i0.class);
        if (r1 == null) goto L9;
        r1.nO(r3);
        return;
    L9:
        return;
    }

    @Nullable
    protected final com.yy.im.model.a getChatMessageData() {
        return this.chatMessageData;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r3) {
        com.yy.im.model.a r4 = this.chatMessageData;
        if (r4 == null) goto L13;
        ImMessageDBBean r5 = r4.a;
        if (r5 == null) goto L14;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.appbase.service.i0 r1 = (com.yy.appbase.service.i0) r0.U(com.yy.appbase.service.i0.class);
        if (r1 == null) goto L11;
        r1.nO(r5.getJumpUrl());
    L11:
        reportClickEvent(r5);
        return;
    L14:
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

    public void setData(@NotNull com.yy.im.model.a r14) {
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.DATA);
        super.setData(r14);
        this.chatMessageData = r14;
        this.itemView.setTag(R.id.chat_message_data, r14);
        this.itemView.setOnClickListener(this);
        this.itemView.setOnLongClickListener(new n(this));
        setFormatTimeInfo(getTvTime(), r14);
        ImMessageDBBean r15 = r14.a;
        if (r15 == null) goto L48;
        getTvTitle().setText(r15.getReserve1());
        YYTextView r0 = getTvDescription();
        Intrinsics.checkNotNullExpressionValue(r0, "tvDescription");
        com.yy.weight.extensions.k.E(r0);
        if (CommonExtensionsKt.k(r15.getContent()) == false) goto L8;
        YYTextView r1 = getTvDescription();
        Intrinsics.checkNotNullExpressionValue(r1, "tvDescription");
        com.yy.weight.extensions.k.Y(r1);
        getTvDescription().setText(r15.getContent());
    L8:
        if (CommonExtensionsKt.k(r15.getImageUrl()) == true) goto L10;
        RoundConerImageView r2 = getRcivAvatar();
        Intrinsics.checkNotNullExpressionValue(r2, "rcivAvatar");
        com.yy.weight.extensions.k.E(r2);
        getRcivAvatar().requestLayout();
        if (r15.getFromType() != 7) goto L17;
        getRcivAvatar().setVisibility(0);
        com.yy.base.imageloader.g.R(getRcivAvatar(), r15.getImageUrl(), R.drawable.icon_default_photo);
    L22:
        getTvCount().setVisibility(8);
        getBottomView().setVisibility(8);
        if (CommonExtensionsKt.k(r15.getReserve5()) == false) goto L25;
        getCivAvatar().setVisibility(0);
        com.yy.base.imageloader.g.R(getCivAvatar(), r15.getReserve5() + com.yy.base.utils.x1.r(), R.drawable.icon_avatar_default_male);
    L27:
        if (r15.getFromType() != 7) goto L45;
        getGradientView().setVisibility(0);
        if (CommonExtensionsKt.k(r15.getSerial()) == false) goto L31;
        getTvCount().setVisibility(0);
        getTvCount().setText(r15.getSerial());
    L33:
        if (CommonExtensionsKt.k(r15.getExtra()) == false) goto L46;
        String r7 = r15.getExtra();
        Intrinsics.checkNotNullExpressionValue(r7, "it.extra");
        List r3 = kotlin.text.h.J0(r7, new String[]{",,"}, false, 0, 6, null);
        if (r3.size() != 1) goto L40;
        CircleImageView r4 = getAvatar1();
        StringBuilder r5 = new StringBuilder();
        Object r6 = r3.get(0);
    L37:
        r5.append((String) r6);
        r5.append(com.yy.base.utils.x1.r());
        String r8 = r5.toString();
    L38:
        com.yy.base.imageloader.g.Q(r4, r8);
        goto L46
    L40:
        if (r3.size() != 2) goto L43;
        com.yy.base.imageloader.g.Q(getAvatar1(), ((String) r3.get(0)) + com.yy.base.utils.x1.r());
        r4 = getAvatar2();
        r8 = ((String) r3.get(1)) + com.yy.base.utils.x1.r();
        goto L38
    L43:
        if (r3.size() <= 2) goto L46;
        com.yy.base.imageloader.g.Q(getAvatar1(), ((String) r3.get(0)) + com.yy.base.utils.x1.r());
        com.yy.base.imageloader.g.Q(getAvatar2(), ((String) r3.get(1)) + com.yy.base.utils.x1.r());
        r4 = getAvatar3();
        r5 = new StringBuilder();
        r6 = r3.get(2);
    L46:
        reportShowEvent(r15);
        return;
    L31:
        getTvCount().setVisibility(8);
        goto L33
    L45:
        getGradientView().setVisibility(8);
        goto L46
    L25:
        getCivAvatar().setVisibility(8);
        getBottomView().setVisibility(0);
        goto L27
    L17:
        if (CommonExtensionsKt.k(r15.getReserve2()) == false) goto L20;
        getTvContent().setVisibility(0);
        getTvContent().setText(r15.getReserve2());
        this.constraintSet.l(getContentLayout());
        androidx.constraintlayout.widget.b r9 = this.constraintSet;
        int r10 = getCivAvatar().getId();
        View r11 = getTvContent();
    L19:
        r9.n(r10, 3, r11.getId(), 4);
        this.constraintSet.d(getContentLayout());
        goto L22
    L20:
        getTvContent().setVisibility(8);
        goto L22
    L10:
        if (r15.isSameCity() == false) goto L12;
        getRcivAvatar().setVisibility(4);
        ImageView r12 = getCivAvatar();
    L13:
        com.yy.base.imageloader.g.R(r12, r15.getImageUrl(), R.drawable.icon_default_photo);
        this.constraintSet.l(getContentLayout());
        r9 = this.constraintSet;
        r10 = getCivAvatar().getId();
        r11 = getRcivAvatar();
        goto L19
    L12:
        getRcivAvatar().setVisibility(0);
        r12 = getRcivAvatar();
        goto L13
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
