package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.RobotMentionAllMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class t5 extends e<RobotMentionAllMsg> {
    private final YYTextView s;
    private final YYTextView t;

    public t5(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "v");
        super(r2, r3);
        this.s = (YYTextView) this.itemView.findViewById(R.id.mRobotMsgContent);
        this.t = (YYTextView) this.itemView.findViewById(R.id.mRobotMsgMentionNickName);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        i0((RobotMentionAllMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    @NotNull
    protected View[] F() {
        View r1 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r1, "itemView");
        return new View[]{r1};
    }

    public void i0(@Nullable RobotMentionAllMsg r3, int r4) {
        super.A(r3, r4);
        if (r3 == null) goto L6;
        this.s.setText(r3.text);
        this.t.setText('@' + r3.mentionNickName);
        return;
    }
}
