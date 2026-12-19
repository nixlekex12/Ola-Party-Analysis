package com.yy.hiyo.voice.base.voiceprogressbar;

import android.view.View;
import com.yy.weight.YYPlaceHolderView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface b extends com.hgrouter.service.b {

    public static final class a {
        public static /* synthetic */ void a(b r0, int r1, YYPlaceHolderView r2, boolean r3, View.OnClickListener r4, int r5, Object r6) {
            if (r6 != null) goto L12;
            if ((r5 & 4) == 0) goto L7;
            r3 = true;
        L7:
            if ((r5 & 8) == 0) goto L9;
            r4 = null;
        L9:
            r0.qJ(r1, r2, r3, r4);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPlaceHolderView");
        }
    }

    void BC(@NotNull i r1);

    void Ip(int r1);

    @Nullable
    i Rp();

    void close();

    void pause();

    void qJ(int r1, @NotNull YYPlaceHolderView r2, boolean r3, @Nullable View.OnClickListener r4);

    void show();
}
