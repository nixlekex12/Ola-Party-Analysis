package com.hago.android.discover.modules.match.matchtool.soulmatch;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.matchlistbase.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
final class SoulMatchView$matchService$2 extends Lambda implements Function0<b> {
    public static final SoulMatchView$matchService$2 INSTANCE = null;

    static {
        INSTANCE = new SoulMatchView$matchService$2();
    }

    SoulMatchView$matchService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final b invoke() {
        return (b) ServiceManagerProxy.getService(b.class);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ b invoke() {
        return invoke();
    }
}
