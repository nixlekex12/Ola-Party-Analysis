package com.yy.hiyo.channel.cbase.module.radio.live;

import android.view.ViewGroup;
import com.yy.hiyo.channel.cbase.module.ktv.live.h;
import com.yy.hiyo.voice.base.channelvoice.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface a extends h {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.cbase.module.radio.live.a$a, reason: collision with other inner class name */
    public static final class C1234a {
        public static /* synthetic */ void a(a r0, boolean r1, f r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.l3(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showOrHideAudienceLagTip");
        }
    }

    @NotNull
    ViewGroup Q();

    void l3(boolean r1, @Nullable f r2);

    @NotNull
    ViewGroup s();
}
