package com.yy.hiyo.bbs.home.header;

import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
final class FollowHeaderView$dividerView$2 extends Lambda implements Function0<YYView> {
    final /* synthetic */ d this$0;

    FollowHeaderView$dividerView$2(d r1) {
        this.this$0 = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final YYView invoke() {
        YYView r0 = new YYView(this.this$0.getMContext());
        r0.setLayoutParams(new LinearLayout.LayoutParams(-1, w0.d((float) 0.5d)));
        r0.setBackgroundResource(R.color.color_eeeeee);
        return r0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ YYView invoke() {
        return invoke();
    }
}
