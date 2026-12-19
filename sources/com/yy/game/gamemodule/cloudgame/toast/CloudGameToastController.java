package com.yy.game.gamemodule.cloudgame.toast;

import android.content.Context;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class CloudGameToastController extends k {

    @NotNull
    private final CopyOnWriteArrayList<Object> a;

    @NotNull
    private final j b;

    @SourceDebugExtension
    public static final class a implements b {
        final /* synthetic */ CloudGameToastController a;

        a(CloudGameToastController r1) {
            this.a = r1;
        }
    }

    public CloudGameToastController(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.a = new CopyOnWriteArrayList();
        this.b = kotlin.k.b(new CloudGameToastController$mToastContainer$2(this));
        uO().setCallback(new a(this));
    }

    public static final /* synthetic */ Context tO(CloudGameToastController r0) {
        return r0.mContext;
    }

    private final com.yy.game.gamemodule.cloudgame.toast.a uO() {
        return (com.yy.game.gamemodule.cloudgame.toast.a) this.b.getValue();
    }
}
