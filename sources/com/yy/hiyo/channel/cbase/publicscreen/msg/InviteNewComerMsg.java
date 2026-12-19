package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class InviteNewComerMsg extends BaseImMsg implements d {

    @NotNull
    private String giftIcon;
    private boolean hasGift;

    @Nullable
    private CharSequence msgText;
    private long uid;

    public InviteNewComerMsg(long r2, @NotNull String r4, @NotNull String r5, boolean r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "avatar");
        Intrinsics.checkNotNullParameter(r5, "nick");
        Intrinsics.checkNotNullParameter(r7, "giftIcon");
        this.hasGift = r6;
        this.giftIcon = r7;
        this.uid = r2;
        setNick(r5);
        setAvatarUrl(r4);
    }

    @NotNull
    public final String getGiftIcon() {
        return this.giftIcon;
    }

    public final boolean getHasGift() {
        return this.hasGift;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return c.a(this);
    }

    @Nullable
    public final CharSequence getMsgText() {
        return this.msgText;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setGiftIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.giftIcon = r2;
    }

    public final void setHasGift(boolean r1) {
        this.hasGift = r1;
    }

    public final void setMsgText(@Nullable CharSequence r1) {
        this.msgText = r1;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
