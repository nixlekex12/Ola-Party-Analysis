package com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends RecyclerView.l {

    @NotNull
    public static final C1637a a = null;
    private static final int b = 0;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.a$a, reason: collision with other inner class name */
    public static final class C1637a {
        private C1637a() {
        }

        public /* synthetic */ C1637a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C1637a(null);
        b = w0.d((float) 0.5d);
    }

    public a() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        int r6 = r4.getChildLayoutPosition(r3);
        if ((r6 % 2) != 0) goto L6;
        r2.left = b;
    L6:
        if ((r6 / 2) != 0) goto L8;
        r2.top = b;
    L8:
        int r7 = b;
        r2.right = r7;
        r2.bottom = r7;
    }
}
