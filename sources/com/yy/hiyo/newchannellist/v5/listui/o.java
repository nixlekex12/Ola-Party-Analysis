package com.yy.hiyo.newchannellist.v5.listui;

import android.view.View;
import com.yy.hiyo.newchannellist.ListTab;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface o {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(o r0, boolean r1, Function1 r2, int r3, Object r4) {
            if (r4 != null) goto L12;
            if ((r3 & 1) == 0) goto L7;
            r1 = true;
        L7:
            if ((r3 & 2) == 0) goto L9;
            r2 = null;
        L9:
            r0.B4(r1, r2);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: autoRefresh");
        }
    }

    void B4(boolean r1, @Nullable Function1<? super Boolean, Unit> r2);

    void V7();

    void Yb(@NotNull Function0<Unit> r1);

    void Z3();

    @NotNull
    View getView();

    void setData(@NotNull ListTab r1);

    void x3();

    void z();
}
