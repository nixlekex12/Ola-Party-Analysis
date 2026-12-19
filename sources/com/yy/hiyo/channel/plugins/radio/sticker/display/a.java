package com.yy.hiyo.channel.plugins.radio.sticker.display;

import android.view.View;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.sticker.display.a$a, reason: collision with other inner class name */
    public static final class C1645a {
        public static /* synthetic */ void a(a r0, com.yy.hiyo.channel.plugins.radio.sticker.base.a r1, com.yy.hiyo.channel.plugins.radio.sticker.callback.a r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.jd(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleStickerInfoChanged");
        }
    }

    boolean E();

    @NotNull
    View V0();

    boolean j1();

    void jd(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r1, @Nullable com.yy.hiyo.channel.plugins.radio.sticker.callback.a r2);

    void ju(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r1);
}
