package com.yy.hiyo.component.publicscreen.holder;

import android.text.TextUtils;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.Party3dSceneExpireMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class o4 extends d<Party3dSceneExpireMsg> {

    @NotNull
    private final YYTextView r;

    public o4(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, false);
        View r3 = r2.findViewById(R.id.tvMsgTip);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.tvMsgTip)");
        this.r = (YYTextView) r3;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        e0((Party3dSceneExpireMsg) r1);
    }

    public void e0(@Nullable Party3dSceneExpireMsg r6) {
        super.P(r6);
        int r7 = E().getLeftMin();
        if (1 <= r7) goto L5;
    L7:
        boolean r8 = false;
    L9:
        if (r8 == false) goto L13;
        YYTextView r9 = this.r;
        String r0 = com.yy.base.utils.x0.l(R.string.tips_left_time_switch_min_scene, new Object[]{E().getGameName(), String.valueOf(E().getLeftMin())});
    L11:
        r9.setText(r0);
        return;
    L13:
        if (E().getLeftMin() == 0) goto L15;
        return;
    L15:
        if (E().getLeftSecond() <= 0) goto L19;
        r9 = this.r;
        r0 = com.yy.base.utils.x0.l(R.string.tips_left_time_switch_second_scene, new Object[]{E().getGameName(), String.valueOf(E().getLeftSecond())});
        goto L11
    L19:
        return;
    L5:
        if (r7 >= 31) goto L7;
        r8 = true;
        goto L9
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected void z() {
        this.r.setMovementMethod(null);
        this.r.setSingleLine();
        this.r.setEllipsize(TextUtils.TruncateAt.END);
    }
}
