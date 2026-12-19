package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.FamilyLuckBagMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class i1 extends d<FamilyLuckBagMsg> {

    @Nullable
    private YYTextView r;
    private final int s;
    private final int t;

    public i1(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, true);
        this.s = com.yy.base.utils.w0.d(2.0f);
        this.t = com.yy.base.utils.w0.d(5.0f);
        YYTextView r3 = (YYTextView) r2.findViewById(R.id.tv_text);
        this.r = r3;
        if (r3 == null) goto L7;
        r3.setMovementMethod(com.yy.appbase.ui.utils.c.a());
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        e0((FamilyLuckBagMsg) r1);
    }

    public void e0(@Nullable FamilyLuckBagMsg r2) {
        super.P(r2);
        if (r2 == null) goto L8;
        int r3 = r2.getBackgroundRes();
        YYTextView r0 = this.r;
        if (r0 == null) goto L9;
        r0.setBackgroundResource(r3);
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "sysMsg", sourceClass = SysTextMsg.class, thread = 1)
    public final void onSysMsgChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        YYTextView r3 = this.r;
        if (r3 == null) goto L8;
        if (r3 == null) goto L9;
        r3.setText(E().getSysMsg());
        return;
    L9:
        return;
    }
}
