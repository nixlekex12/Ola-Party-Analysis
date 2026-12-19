package com.yy.hiyo.channel.component.channellist.ui;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class BeanTipsModule implements androidx.lifecycle.m {

    @NotNull
    private final com.yy.hiyo.channel.base.service.j a;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ BeanTipsModule a;

        public a(BeanTipsModule r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (BeanTipsModule.a(this.a).t3().S1() == false) goto L5;
        L8:
            boolean r0 = true;
        L10:
            if (Intrinsics.c(Boolean.valueOf(r0), BeanTipsModule.b(this.a).f()) == true) goto L13;
            BeanTipsModule.b(this.a).q(Boolean.valueOf(r0));
            return;
        L13:
            return;
        L5:
            if (BeanTipsModule.a(this.a).t3().N() == true) goto L8;
            r0 = false;
            goto L10
        }
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j a(BeanTipsModule r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a b(BeanTipsModule r0) {
        return r0.b;
    }

    private final void c() {
        com.yy.base.taskexecutor.u.X(new a(this), 0);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        c();
    }
}
