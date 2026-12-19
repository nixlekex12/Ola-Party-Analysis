package com.yy.hiyo.channel.base.bean.create;

import android.os.Message;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.y0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.l;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelCreatorControllerEnter {

    @NotNull
    public static final ChannelCreatorControllerEnter a = null;

    @Nullable
    private static LiveData<y0<Boolean>> b;

    public static final class a implements u<y0<Boolean>> {
        final /* synthetic */ Function1<y0<Boolean>, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super y0<Boolean>, Unit> r1) {
            this.a = r1;
        }

        public void a(@Nullable y0<Boolean> r3) {
            if (r3 == null) goto L8;
            Function1<y0<Boolean>, Unit> r0 = this.a;
            LiveData r1 = ChannelCreatorControllerEnter.a();
            if (r1 == null) goto L6;
            r1.o(this);
        L6:
            r0.invoke(r3);
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(y0<Boolean> r1) {
            a(r1);
        }
    }

    static {
        a = new ChannelCreatorControllerEnter();
        l r0 = (l) ServiceManagerProxy.c().U(l.class);
        if (r0 == null) goto L5;
        LiveData<y0<Boolean>> r1 = r0.sp(false);
    L6:
        b = r1;
        return;
    L5:
        r1 = null;
        goto L6
    }

    private ChannelCreatorControllerEnter() {
    }

    public static final /* synthetic */ LiveData a() {
        return b;
    }

    private final void b(Function1<? super y0<Boolean>, Unit> r3) {
        LiveData<y0<Boolean>> r0 = b;
        if (r0 == null) goto L5;
        y0<Boolean> r1 = r0.f();
    L6:
        if (r1 != null) goto L10;
        LiveData<y0<Boolean>> r2 = b;
        if (r2 == null) goto L12;
        r2.k(new a(r3));
        return;
    L12:
        return;
    L10:
        r3.invoke(r1);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @JvmStatic
    @JvmOverloads
    public static final void c(@NotNull com.yy.hiyo.channel.base.bean.create.a r3) {
        Intrinsics.checkNotNullParameter(r3, "params");
        e(r3, false, 2, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void d(@NotNull final com.yy.hiyo.channel.base.bean.create.a r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "params");
        if (r2 == false) goto L5;
        a.b(new ChannelCreatorControllerEnter$go$1(r1));
        return;
    L5:
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.d.G;
        r3.obj = r1;
        v.r().v(r3);
    }

    public static /* synthetic */ void e(com.yy.hiyo.channel.base.bean.create.a r0, boolean r1, int r2, Object r3) {
        if ((r2 & 2) == 0) goto L5;
        r1 = true;
    L5:
        d(r0, r1);
    }

    public final void f() {
    }
}
