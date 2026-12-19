package com.yy.im.module.room.holder.gift;

import android.view.View;
import android.view.animation.Animation;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.f;
import com.yy.base.memoryrecycle.views.g;
import com.yy.base.utils.x0;
import com.yy.hiyo.mvp.base.h;
import com.yy.im.model.a;
import com.yy.im.module.room.holder.ChatBaseHolder;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class ChatGiftBaseHolder extends ChatBaseHolder {

    @Nullable
    private a chatMessageData;

    @NotNull
    private final j imgLeft$delegate;

    @NotNull
    private final j tvAmount$delegate;

    @NotNull
    private final j tvTime$delegate;

    @NotNull
    private final j tvTittle$delegate;

    public ChatGiftBaseHolder(@NotNull final View r7, @Nullable h r8) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        super(r7, r8);
        this.tvTittle$delegate = k.b(new ChatGiftBaseHolder$tvTittle$2(r7));
        this.imgLeft$delegate = k.b(new ChatGiftBaseHolder$imgLeft$2(r7));
        this.tvTime$delegate = k.b(new ChatGiftBaseHolder$tvTime$2(r7));
        this.tvAmount$delegate = k.b(new ChatGiftBaseHolder$tvAmount$2(r7));
        com.yy.weight.extensions.k.k(r7, 0, new AnonymousClass1(this), 1, null);
    }

    private final RecycleImageView getImgLeft() {
        return (RecycleImageView) this.imgLeft$delegate.getValue();
    }

    private final YYTextView getTvAmount() {
        return (YYTextView) this.tvAmount$delegate.getValue();
    }

    private final YYTextView getTvTime() {
        return (YYTextView) this.tvTime$delegate.getValue();
    }

    private final YYTextView getTvTittle() {
        return (YYTextView) this.tvTittle$delegate.getValue();
    }

    @Nullable
    protected final a getChatMessageData() {
        return this.chatMessageData;
    }

    public abstract int getGiftMsg();

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(g r1, Animation r2) {
        f.a(this, r1, r2);
    }

    protected final void setChatMessageData(@Nullable a r1) {
        this.chatMessageData = r1;
    }

    public void setData(@NotNull a r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        this.chatMessageData = r9;
        setFormatTimeInfo(getTvTime(), r9);
        RecycleImageView r0 = getImgLeft();
        ImMessageDBBean r1 = r9.a;
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.getReserve1();
    L6:
        com.yy.base.imageloader.g.R(r0, r3, R.drawable.icon_default_photo);
        YYTextView r4 = getTvAmount();
        Object[] r5 = new Object[1];
        ImMessageDBBean r6 = r9.a;
        String r7 = "";
        if (r6 == null) goto L10;
        String r8 = Integer.valueOf(r6.getReserveInt2()).toString();
        if (r8 == null) goto L10;
    L11:
        r5[0] = r8;
        r4.setText(x0.l(R.string.short_tips_gift_combo, r5));
        YYTextView r10 = getTvTittle();
        int r11 = getGiftMsg();
        Object[] r12 = new Object[1];
        ImMessageDBBean r13 = r9.a;
        if (r13 == null) goto L14;
        r2 = r13.getReserve4();
    L14:
        if (r2 == null) goto L17;
        r7 = r2;
    L17:
        r12[0] = r7;
        r10.setText(x0.l(r11, r12));
        return;
    L10:
        r8 = "";
        goto L11
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((a) r1);
    }
}
