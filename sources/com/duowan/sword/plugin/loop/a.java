package com.duowan.sword.plugin.loop;

import android.os.Handler;
import android.os.HandlerThread;
import com.yy.base.taskexecutor.hook.f;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a extends HandlerThread {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final Handler b = null;

    static {
        a r0 = new a();
        a = r0;
        f.h(r0, "\u200bcom.duowan.sword.plugin.loop.LoopThread").start();
        b = new Handler(r0.getLooper());
    }

    private a() {
        super(f.f("sword_loop_thread", "\u200bcom.duowan.sword.plugin.loop.LoopThread"), 10);
    }

    @NotNull
    public final Handler a() {
        return b;
    }
}
