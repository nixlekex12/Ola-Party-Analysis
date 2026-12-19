package com.hago.android.discover.modules.match.matchtool.mask;

import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
final class MaskMatchView$matchService$2 extends Lambda implements Function0<com.yy.hiyo.matchlistbase.b> {
    public static final MaskMatchView$matchService$2 INSTANCE = null;

    static {
        INSTANCE = new MaskMatchView$matchService$2();
    }

    MaskMatchView$matchService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.hiyo.matchlistbase.b invoke() {
        return (com.yy.hiyo.matchlistbase.b) ServiceManagerProxy.getService(com.yy.hiyo.matchlistbase.b.class);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.hiyo.matchlistbase.b invoke() {
        return invoke();
    }
}
