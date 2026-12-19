package com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more;

import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends YYLinearLayout implements View.OnClickListener {

    @Nullable
    private l a;

    @Nullable
    private b b;

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void n7(@Nullable AbsChannelWindow r3) {
        if (this.a == null) goto L10;
        if (r3 == null) goto L8;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L8;
        r4.jc(this.a, true);
    L8:
        this.a = null;
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r4) {
        if (r4 == null) goto L5;
        Integer r5 = Integer.valueOf(r4.getId());
    L7:
        if (r5 == null) goto L16;
        if (r5.intValue() != R.id.tv_calculator) goto L16;
        b r6 = this.b;
        if (r6 == null) goto L32;
        r6.Vb();
        throw null;
    L32:
        throw null;
    L16:
        if (r5 == null) goto L24;
        if (r5.intValue() != R.id.radioVideoTv) goto L24;
        b r7 = this.b;
        if (r7 == null) goto L33;
        r7.x6();
        return;
    L33:
        return;
    L24:
        if (r5 != null) goto L27;
        return;
    L27:
        if (r5.intValue() != R.id.videoPk) goto L35;
        b r8 = this.b;
        if (r8 == null) goto L36;
        r8.I7();
        return;
    L36:
        return;
    L35:
        return;
    L5:
        r5 = null;
        goto L7
    }

    public final void setCalculatorView(int r1) {
        throw null;
    }

    public final void setOnPanelListener(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "l");
        this.b = r2;
    }

    public final void setRadioVideoTxt(int r1) {
        throw null;
    }

    public final void setRadioVideoView(int r1) {
        throw null;
    }

    public final void setVideoPkTxt(int r1) {
        throw null;
    }

    public final void setVideoPkView(int r1) {
        throw null;
    }
}
