package com.yy.hiyo.channel.cbase.module.radio;

import android.graphics.drawable.Drawable;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.cbase.module.radio.a$a, reason: collision with other inner class name */
    public static final class C1232a {
        public static /* synthetic */ void a(a r1, Drawable r2, boolean r3, boolean r4, int r5, Object r6) {
            if (r6 != null) goto L12;
            if ((r5 & 2) == 0) goto L7;
            r3 = false;
        L7:
            if ((r5 & 4) == 0) goto L9;
            r4 = false;
        L9:
            r1.d(r2, r3, r4);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showFuzzyBgAndLoading");
        }
    }

    boolean a();

    void c(@Nullable AbsChannelWindow r1, @Nullable i r2);

    void d(@Nullable Drawable r1, boolean r2, boolean r3);

    void release();
}
