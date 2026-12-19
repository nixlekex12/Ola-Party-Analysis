package com.yy.hiyo.component.publicscreen.msg;

import android.text.Spannable;
import android.text.style.TextAppearanceSpan;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.component.publicscreen.j;
import com.yy.weight.span.ChainSpan;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class BubbleMessage extends PureTextMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d, com.yy.hiyo.component.publicscreen.msg.protocol.contentparse.b {

    @Nullable
    private String bubbleIcon;

    @Nullable
    private String channelId;

    @Nullable
    private String content;
    private int senderRole;
    private long senderUid;

    public BubbleMessage() {
    }

    @NotNull
    public final BubbleMessage build() {
        setMsgState(1);
        j.b(this.channelId, this.senderRole, this, this.senderUid);
        ChainSpan r1 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        String r2 = this.content;
        TextAppearanceSpan r3 = com.yy.weight.span.f.d().c(x0.b(R.color.color_white)).b();
        Intrinsics.checkNotNullExpressionValue(r3, "of().color(ResourceUtils…lor.color_white)).build()");
        r1.w(r2, new Object[]{r3}).d().x(this.bubbleIcon + x1.s(75), w0.d(18.0f), w0.d(18.0f), R.drawable.public_screen_gift).n(new AnonymousClass1(this)).build();
        return this;
    }

    @Nullable
    public final String getBubbleIcon() {
        return this.bubbleIcon;
    }

    @Nullable
    public final String getChannelId() {
        return this.channelId;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    public final int getSenderRole() {
        return this.senderRole;
    }

    public final long getSenderUid() {
        return this.senderUid;
    }

    public final void setBubbleIcon(@Nullable String r1) {
        this.bubbleIcon = r1;
    }

    public final void setChannelId(@Nullable String r1) {
        this.channelId = r1;
    }

    @Override // com.yy.hiyo.component.publicscreen.msg.protocol.contentparse.b
    public void setContent(@NotNull Spannable r2) {
        Intrinsics.checkNotNullParameter(r2, "span");
        setMsgText(r2);
    }

    public final void setContent(@Nullable String r1) {
        this.content = r1;
    }

    public final void setSenderRole(int r1) {
        this.senderRole = r1;
    }

    public final void setSenderUid(long r1) {
        this.senderUid = r1;
    }
}
