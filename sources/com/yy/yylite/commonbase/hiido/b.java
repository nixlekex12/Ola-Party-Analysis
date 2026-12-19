package com.yy.yylite.commonbase.hiido;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    @NotNull
    private final String a;

    @NotNull
    private final Map<String, com.yy.hiidostatis.message.module.sessionreport.e> b;

    @NotNull
    private final Map<String, String> c;

    @NotNull
    private final Map<String, String> d;

    public b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "eventId");
        this.a = r2;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
    }

    @NotNull
    public final Map<String, String> a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final Map<String, String> c() {
        return this.d;
    }

    @NotNull
    public final Map<String, com.yy.hiidostatis.message.module.sessionreport.e> d() {
        return this.b;
    }
}
