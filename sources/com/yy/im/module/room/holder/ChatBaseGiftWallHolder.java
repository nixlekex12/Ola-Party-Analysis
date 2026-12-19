package com.yy.im.module.room.holder;

import android.view.View;
import android.view.animation.Animation;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class ChatBaseGiftWallHolder extends ChatBaseHolder {

    @Nullable
    private com.yy.im.model.a chatMessageData;

    @NotNull
    private final kotlin.j imgLeft$delegate;

    @NotNull
    private final kotlin.j llBtn$delegate;

    @NotNull
    private final kotlin.j tvJump$delegate;

    @NotNull
    private final kotlin.j tvThinks$delegate;

    @NotNull
    private final kotlin.j tvTime$delegate;

    @NotNull
    private final kotlin.j tvTittle$delegate;

    public ChatBaseGiftWallHolder(@NotNull final View r2, @Nullable com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3);
        this.tvTittle$delegate = kotlin.k.b(new ChatBaseGiftWallHolder$tvTittle$2(r2));
        this.imgLeft$delegate = kotlin.k.b(new ChatBaseGiftWallHolder$imgLeft$2(r2));
        this.llBtn$delegate = kotlin.k.b(new ChatBaseGiftWallHolder$llBtn$2(r2));
        this.tvTime$delegate = kotlin.k.b(new ChatBaseGiftWallHolder$tvTime$2(r2));
        this.tvJump$delegate = kotlin.k.b(new ChatBaseGiftWallHolder$tvJump$2(r2));
        this.tvThinks$delegate = kotlin.k.b(new ChatBaseGiftWallHolder$tvThinks$2(r2));
        getTvJump().setOnClickListener(new p(this));
        getTvThinks().setOnClickListener(new q(this));
    }

    private static final void _init_$lambda$1(ChatBaseGiftWallHolder r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.im.model.a r3 = r1.chatMessageData;
        if (r3 == null) goto L12;
        ImMessageDBBean r4 = r3.a;
        if (r4 == null) goto L13;
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L14;
        com.yy.appbase.service.i0 r6 = (com.yy.appbase.service.i0) r5.U(com.yy.appbase.service.i0.class);
        if (r6 == null) goto L15;
        r6.nO(r4.getJumpUrl());
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private static final void _init_$lambda$2(ChatBaseGiftWallHolder r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.im.module.room.refactor.a r2 = r0.getEventCallback();
        if (r2 == null) goto L6;
        r2.O(r0.chatMessageData);
        return;
    }

    private final RoundConerImageView getImgLeft() {
        return (RoundConerImageView) this.imgLeft$delegate.getValue();
    }

    private final View getLlBtn() {
        return (View) this.llBtn$delegate.getValue();
    }

    private final YYTextView getTvJump() {
        return (YYTextView) this.tvJump$delegate.getValue();
    }

    private final YYTextView getTvThinks() {
        return (YYTextView) this.tvThinks$delegate.getValue();
    }

    private final YYTextView getTvTime() {
        return (YYTextView) this.tvTime$delegate.getValue();
    }

    private final YYTextView getTvTittle() {
        return (YYTextView) this.tvTittle$delegate.getValue();
    }

    public static /* synthetic */ void s(ChatBaseGiftWallHolder r0, View r1) {
        _init_$lambda$2(r0, r1);
    }

    private static final boolean setData$lambda$3(ChatBaseGiftWallHolder r2, View r3) {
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

    public static /* synthetic */ void t(ChatBaseGiftWallHolder r0, View r1) {
        _init_$lambda$1(r0, r1);
    }

    public static /* synthetic */ boolean u(ChatBaseGiftWallHolder r0, View r1) {
        return setData$lambda$3(r0, r1);
    }

    private final void updateBtn(ImMessageDBBean r5) {
        String r0 = r5.getReserve1();
        boolean r1 = false;
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L10:
        if (r2 == false) goto L18;
        String r3 = r5.getReserve2();
        if (r3 != null) goto L14;
    L15:
        r1 = true;
    L16:
        if (r1 == false) goto L18;
        View r6 = getLlBtn();
        Intrinsics.checkNotNullExpressionValue(r6, "llBtn");
    L26:
        com.yy.weight.extensions.k.E(r6);
        return;
    L14:
        if (r3.length() != 0) goto L16;
    L18:
        View r4 = getLlBtn();
        Intrinsics.checkNotNullExpressionValue(r4, "llBtn");
        com.yy.weight.extensions.k.Y(r4);
        if (CommonExtensionsKt.k(r5.getReserve1()) == false) goto L21;
        getTvJump().setText(r5.getReserve1());
        YYTextView r7 = getTvJump();
        Intrinsics.checkNotNullExpressionValue(r7, "tvJump");
        com.yy.weight.extensions.k.Y(r7);
    L23:
        if (CommonExtensionsKt.k(r5.getReserve2()) == false) goto L25;
        getTvThinks().setText(r5.getReserve2());
        YYTextView r8 = getTvThinks();
        Intrinsics.checkNotNullExpressionValue(r8, "tvThinks");
        com.yy.weight.extensions.k.Y(r8);
        return;
    L25:
        r6 = getTvThinks();
        Intrinsics.checkNotNullExpressionValue(r6, "tvThinks");
        goto L26
    L21:
        YYTextView r9 = getTvJump();
        Intrinsics.checkNotNullExpressionValue(r9, "tvJump");
        com.yy.weight.extensions.k.E(r9);
        goto L23
    L5:
        if (r0.length() == 0) goto L8;
        r2 = false;
        goto L10
    }

    @Nullable
    protected final com.yy.im.model.a getChatMessageData() {
        return this.chatMessageData;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    protected final void setChatMessageData(@Nullable com.yy.im.model.a r1) {
        this.chatMessageData = r1;
    }

    public void setData(@NotNull com.yy.im.model.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.chatMessageData = r4;
        this.itemView.setTag(R.id.chat_message_data, r4);
        this.itemView.setOnLongClickListener(new o(this));
        setFormatTimeInfo(getTvTime(), r4);
        ImMessageDBBean r5 = r4.a;
        if (r5 == null) goto L6;
        com.yy.base.imageloader.g.R(getImgLeft(), r5.getImageUrl(), R.drawable.icon_default_photo);
        updateBtn(r5);
        getTvTittle().setText(com.yy.hiyo.im.g.a.a(r5));
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
