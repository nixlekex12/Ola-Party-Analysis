package com.yy.hiyo.component.publicscreen.helper;

import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.component.publicscreen.msg.JoinChannelState;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    @NotNull
    private YYTextView a;

    @NotNull
    private final String b;

    @Nullable
    private JoinChannelState c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    public d(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "tvJoin");
        this.a = r2;
        this.b = "JoinChannelStateHelper";
        this.d = new com.yy.base.event.kvo.helper.a(this);
    }

    public final void a(@Nullable JoinChannelState r2) {
        JoinChannelState r0 = this.c;
        if (r0 == null) goto L6;
        if (r0 == r2) goto L6;
        this.d.a();
        this.c = null;
    L6:
        if (r2 == null) goto L9;
        this.c = r2;
        this.d.d(r2);
        return;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = JoinChannelState.class, thread = 1)
    public final void onJoinState(@Nullable com.yy.base.event.kvo.b r6) {
        JoinChannelState r7 = this.c;
        if (r7 != null) goto L5;
        return;
    L5:
        if (this.a == null) goto L29;
        int r8 = r7.getState();
        m.l(this.b, "onJoinState : %d", new Object[]{Integer.valueOf(r8)});
        if (r8 == 0) goto L21;
        if (r8 != 1) goto L10;
        this.a.setEnabled(false);
        this.a.setSelected(true);
    L22:
        this.a.setText(x0.k(R.string.im_push_join));
    L24:
        if (r8 != 4) goto L26;
        k.E(this.a);
        return;
    L26:
        k.Y(this.a);
        return;
    L10:
        if (r8 != 2) goto L12;
        this.a.setEnabled(false);
        this.a.setSelected(true);
        YYTextView r0 = this.a;
        int r1 = R.string.btn_refused;
    L19:
        r0.setText(x0.k(r1));
        goto L24
    L12:
        if (r8 != 3) goto L14;
        this.a.setEnabled(false);
        this.a.setSelected(true);
        r0 = this.a;
        r1 = R.string.title_channel_has_joined;
        goto L19
    L14:
        if (r8 != 6) goto L24;
        this.a.setEnabled(false);
        this.a.setSelected(true);
        r0 = this.a;
        r1 = R.string.btn_sended;
        goto L19
    L21:
        this.a.setEnabled(true);
        this.a.setSelected(false);
        goto L22
    }
}
