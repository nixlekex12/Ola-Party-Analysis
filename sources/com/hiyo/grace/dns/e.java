package com.hiyo.grace.dns;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public class e {
    private boolean a;
    private boolean b;
    private int c;
    private int d;
    private boolean e;

    @NotNull
    private Map<String, g> f;

    @NotNull
    private j g;
    private boolean h;

    public e() {
        this.a = true;
        this.b = true;
        this.c = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        this.d = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        this.f = j0.h();
        this.g = new j();
    }

    public final int a() {
        return this.c;
    }

    public final boolean b() {
        return this.e;
    }

    public final boolean c() {
        return this.a;
    }

    @NotNull
    public final Map<String, g> d() {
        return this.f;
    }

    @NotNull
    public final j e() {
        return this.g;
    }

    public final int f() {
        return this.d;
    }

    public final boolean g() {
        return this.b;
    }

    public final boolean h() {
        return this.h;
    }

    public final void i(int r1) {
        this.c = r1;
    }

    public final void j(boolean r1) {
        this.e = r1;
    }

    public final void k(boolean r1) {
        this.a = r1;
    }

    public final void l(@NotNull Map<String, g> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void m(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void n(int r1) {
        this.d = r1;
    }

    public final void o(boolean r1) {
        this.b = r1;
    }

    public final void p(boolean r1) {
        this.h = r1;
    }
}
