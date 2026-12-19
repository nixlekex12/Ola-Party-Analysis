package com.yy.hiyo.component.publicscreen.msg;

import android.text.Spannable;
import android.text.style.TextAppearanceSpan;
import com.live.party.R;
import com.yy.appbase.util.z;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class FamilyLuckBagMsg extends SysTextMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d, com.yy.hiyo.component.publicscreen.msg.protocol.contentparse.b {
    private int backgroundRes;

    @Nullable
    private CharSequence content;
    private long count;

    @NotNull
    private String prizeName;

    public FamilyLuckBagMsg() {
        this.prizeName = "";
    }

    public final void buildContent(boolean r9) {
        if (r9 == false) goto L4;
        this.backgroundRes = R.drawable.bg_f2000000_11;
        int r10 = R.color.color_ea7f07;
        int r0 = R.color.color_666666;
    L5:
        String r1 = x0.l(R.string.tips_family_luck, new Object[]{this.prizeName, Long.valueOf(this.count)});
        ChainSpan r2 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        String r3 = z.a(getNick());
        TextAppearanceSpan r11 = com.yy.weight.span.f.d().c(x0.b(r10)).b();
        Intrinsics.checkNotNullExpressionValue(r11, "of().color(\n            …Color(nickColor)).build()");
        IChainSpan r12 = r2.w(r3, new Object[]{r11}).d();
        TextAppearanceSpan r4 = com.yy.weight.span.f.d().c(x0.b(r0)).b();
        Intrinsics.checkNotNullExpressionValue(r4, "of().color(ResourceUtils…or(contentColor)).build()");
        r12.w(r1, new Object[]{r4}).n(new AnonymousClass1(this)).build();
        return;
    L4:
        this.backgroundRes = R.drawable.bg_ebffffff_11;
        r10 = R.color.color_999999;
        r0 = R.color.color_ffc102;
        goto L5
    }

    public final int getBackgroundRes() {
        return this.backgroundRes;
    }

    @Nullable
    public final CharSequence getContent() {
        return this.content;
    }

    public final long getCount() {
        return this.count;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @NotNull
    public final String getPrizeName() {
        return this.prizeName;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg, com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    public final void setBackgroundRes(int r1) {
        this.backgroundRes = r1;
    }

    @Override // com.yy.hiyo.component.publicscreen.msg.protocol.contentparse.b
    public void setContent(@NotNull Spannable r2) {
        Intrinsics.checkNotNullParameter(r2, "span");
        setSysMsg(r2);
    }

    public final void setContent(@Nullable CharSequence r1) {
        this.content = r1;
    }

    public final void setCount(long r1) {
        this.count = r1;
    }

    public final void setPrizeName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.prizeName = r2;
    }
}
