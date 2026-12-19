package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.component.publicscreen.msg.ReplyGuideMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class i5 extends d<ReplyGuideMsg> {

    @NotNull
    private final YYTextView r;

    public i5(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, false);
        View r3 = r2.findViewById(R.id.tv_text);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.tv_text)");
        this.r = (YYTextView) r3;
    }
}
