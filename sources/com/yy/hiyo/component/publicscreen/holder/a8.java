package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import com.live.party.R;
import com.yy.hiyo.component.publicscreen.msg.TopicJoinMsg;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a8 extends d<TopicJoinMsg> {

    @NotNull
    private final YYThemeTextView r;

    @NotNull
    private final YYThemeTextView s;

    public a8(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, false);
        View r0 = r3.findViewById(R.id.tv_c_join);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.tv_c_join)");
        this.r = (YYThemeTextView) r0;
        View r4 = r3.findViewById(R.id.tv_c_text);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_c_text)");
        this.s = (YYThemeTextView) r4;
    }
}
