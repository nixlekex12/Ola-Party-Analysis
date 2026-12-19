package com.yy.hiyo.newchannellist.v5.listui;

import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.newchannellist.g0;
import com.yy.hiyo.newchannellist.v5.listui.holder.r;
import com.yy.hiyo.newchannellist.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ViewHolderHelper {

    @NotNull
    public static final ViewHolderHelper a = null;
    private static final int b = 0;
    private static final int c = 0;
    private static final double d = 0.0d;

    @NotNull
    private static final RecyclerView.r e = null;

    static {
        a = new ViewHolderHelper();
        int r0 = w0.d(7);
        b = r0;
        int r2 = w0.d(3);
        c = r2;
        d = ((double) ((a1.f().m() - (r0 * 2)) - (r2 * 3))) * 0.5d;
        e = new RecyclerView.r();
    }

    private ViewHolderHelper() {
    }

    public final int a() {
        return c;
    }

    @NotNull
    public final RecyclerView.r b() {
        return e;
    }

    public final void c(@NotNull final me.drakeet.multitype.f r3, @NotNull final n r4) {
        Intrinsics.checkNotNullParameter(r3, "adapter");
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(com.yy.hiyo.newchannellist.m.class), new ViewHolderHelper$registerHolder$1$1(r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(com.yy.hiyo.newchannellist.a.class), new ViewHolderHelper$registerHolder$1$2(r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(com.yy.hiyo.newchannellist.f.class), new ViewHolderHelper$registerHolder$1$3(r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(com.yy.hiyo.newchannellist.n.class), new ViewHolderHelper$registerHolder$1$4(r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(com.yy.hiyo.newchannellist.z.class), new ViewHolderHelper$registerHolder$1$5(r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(x.class), new ViewHolderHelper$registerHolder$1$6(r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(r.class), new ViewHolderHelper$registerHolder$1$7(r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(com.yy.hiyo.newchannellist.v5.listui.holder.b.class), new ViewHolderHelper$registerHolder$1$8(r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(com.yy.hiyo.newchannellist.b.class), new ViewHolderHelper$registerHolder$1$9(r3, r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(g0.class), new ViewHolderHelper$registerHolder$1$10(r4));
    }
}
