package com.yy.hiyo.channel.component.setting.controller;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class ChannelViewTextController$mClipBoardListener$2 extends Lambda implements Function0<ClipboardManager.OnPrimaryClipChangedListener> {
    final /* synthetic */ ChannelViewTextController this$0;

    ChannelViewTextController$mClipBoardListener$2(ChannelViewTextController r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(ChannelViewTextController r0) {
        invoke$lambda$1(r0);
    }

    private static final void invoke$lambda$1(ChannelViewTextController r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        ClipData r0 = ChannelViewTextController.uO(r4).getPrimaryClip();
        if (r0 != null) goto L5;
        return;
    L5:
        if (ChannelViewTextController.uO(r4).hasPrimaryClip() == true) goto L7;
        return;
    L7:
        if (r0.getItemCount() <= 0) goto L23;
        boolean r1 = false;
        ClipData.Item r2 = r0.getItemAt(0);
        if (r2 == null) goto L18;
        CharSequence r3 = r2.getText();
        if (r3 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue(r3, "text");
        if (r3.length() <= 0) goto L15;
        boolean r5 = true;
    L16:
        if (r5 != true) goto L18;
        r1 = true;
        goto L18
    L15:
        r5 = false;
    L18:
        if (r1 == false) goto L24;
        ToastUtils.l(ChannelViewTextController.wO(r4), R.string.title_clip_board_copy_success);
        return;
    L24:
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final ClipboardManager.OnPrimaryClipChangedListener invoke() {
        final ChannelViewTextController r0 = this.this$0;
        return new e0(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ ClipboardManager.OnPrimaryClipChangedListener invoke() {
        return invoke();
    }
}
