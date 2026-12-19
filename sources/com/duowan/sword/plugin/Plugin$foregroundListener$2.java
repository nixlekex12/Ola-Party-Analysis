package com.duowan.sword.plugin;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
final class Plugin$foregroundListener$2 extends Lambda implements Function0<h> {
    final /* synthetic */ Plugin<C> this$0;

    Plugin$foregroundListener$2(Plugin<C> r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(Plugin r0, Context r1, boolean r2) {
        m7invoke$lambda0(r0, r1, r2);
    }

    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    private static final void m7invoke$lambda0(Plugin r0, Context r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.onForeground(r2);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final h invoke() {
        final Plugin<C> r0 = this.this$0;
        return new k(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ h invoke() {
        return invoke();
    }
}
