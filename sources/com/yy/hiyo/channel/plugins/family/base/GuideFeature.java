package com.yy.hiyo.channel.plugins.family.base;

import com.yy.base.utils.w0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class GuideFeature {

    @NotNull
    private final j a;

    @NotNull
    private final p b;

    @NotNull
    private final Function0<Unit> c;

    @NotNull
    private final Function0<Unit> d;

    public GuideFeature(@NotNull j r2, @NotNull p r3, @NotNull Function0<Unit> r4, @NotNull Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r2, "info");
        Intrinsics.checkNotNullParameter(r3, "layoutInfo");
        Intrinsics.checkNotNullParameter(r4, "onSkip");
        Intrinsics.checkNotNullParameter(r5, "onNext");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ GuideFeature(j r9, p r10, Function0 r11, Function0 r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 2) == 0) goto L6;
        r10 = new p(w0.d(12), w0.d(10), w0.d(5), 0.0f, null, 24, null);
    L6:
        if ((r13 & 4) == 0) goto L9;
        r11 = AnonymousClass1.INSTANCE;
    L9:
        if ((r13 & 8) == 0) goto L11;
        r12 = AnonymousClass2.INSTANCE;
    L11:
        this(r9, r10, r11, r12);
    }

    @NotNull
    public final j a() {
        return this.a;
    }

    @NotNull
    public final p b() {
        return this.b;
    }

    @NotNull
    public final Function0<Unit> c() {
        return this.d;
    }

    @NotNull
    public final Function0<Unit> d() {
        return this.c;
    }
}
