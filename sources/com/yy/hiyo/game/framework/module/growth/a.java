package com.yy.hiyo.game.framework.module.growth;

import android.os.Bundle;
import android.os.Message;
import com.yy.appbase.growth.l;
import com.yy.framework.core.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.growth.a$a, reason: collision with other inner class name */
    public static final class C1847a implements b {
        final /* synthetic */ Function1<Boolean, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        C1847a(Function1<? super Boolean, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.framework.module.growth.b
        public void K() {
            this.a.invoke(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.game.framework.module.growth.b
        public void a() {
            this.a.invoke(Boolean.TRUE);
        }

        @Override // com.yy.hiyo.game.framework.module.growth.b
        public void b() {
            this.a.invoke(Boolean.FALSE);
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@Nullable String r3, @NotNull Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        c(r3, true, r4, false);
    }

    public final void b(@Nullable String r2, @NotNull Function1<? super Boolean, Unit> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        c(r2, true, r3, r4);
    }

    public final void c(@Nullable String r2, boolean r3, @NotNull Function1<? super Boolean, Unit> r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if (r2 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == true) goto L14;
        if (r5 == true) goto L14;
        Bundle r6 = new Bundle();
        r6.putString("gameId", r2);
        r6.putString("trigger_type", "3");
        r6.putBoolean("dialog_close_icon", r3);
        Message r7 = new Message();
        r7.what = l.w;
        r7.setData(r6);
        r7.obj = new C1847a(r4);
        v.r().v(r7);
        return;
    L14:
        r4.invoke(Boolean.TRUE);
        return;
    L5:
        if (r2.length() == 0) goto L8;
        r0 = false;
        goto L9
    }
}
