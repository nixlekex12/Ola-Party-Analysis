package com.yy.hiyo.channel.plugins.radio;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface c {

    public static final class a {
        public static /* synthetic */ void a(c r0, b r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = false;
        L6:
            r0.l5(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addOnChangeRadioModeListener");
        }
    }

    void l5(@NotNull b r1, boolean r2);
}
