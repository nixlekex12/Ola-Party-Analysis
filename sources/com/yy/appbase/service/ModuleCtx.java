package com.yy.appbase.service;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ModuleCtx {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final kotlin.j e;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    public ModuleCtx(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "cacheDirName");
        Intrinsics.checkNotNullParameter(r4, "fileDirName");
        Intrinsics.checkNotNullParameter(r5, "settingName");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = kotlin.k.b(ModuleCtx$env$2.INSTANCE);
        this.f = kotlin.k.b(new ModuleCtx$cacheDir$2(this));
        this.g = kotlin.k.b(new ModuleCtx$fileDir$2(this));
        this.h = kotlin.k.b(new ModuleCtx$setting$2(this));
    }

    public /* synthetic */ ModuleCtx(String r1, String r2, String r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = r1;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r3 = r1;
    L9:
        if ((r5 & 8) == 0) goto L11;
        r4 = r1;
    L11:
        this(r1, r2, r3, r4);
    }

    public static final /* synthetic */ String a(ModuleCtx r0) {
        return r0.b;
    }

    public static final /* synthetic */ String b(ModuleCtx r0) {
        return r0.c;
    }

    public static final /* synthetic */ String c(ModuleCtx r0) {
        return r0.d;
    }

    @NotNull
    public final com.yy.framework.core.m d() {
        return (com.yy.framework.core.m) this.e.getValue();
    }

    @NotNull
    public final com.yy.base.utils.w e() {
        return (com.yy.base.utils.w) this.h.getValue();
    }
}
