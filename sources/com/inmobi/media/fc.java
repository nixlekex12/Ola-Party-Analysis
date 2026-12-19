package com.inmobi.media;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@s6
public final class fc {

    @NotNull
    public static final a Companion = null;
    private boolean allowOffscreen;

    @Nullable
    private String customClosePosition;
    private int height;
    private int offsetX;
    private int offsetY;
    private int width;

    public static final class a {
        public a() {
        }
    }

    static {
        Companion = new a();
    }

    public fc(@Nullable String r1, boolean r2) {
        this.customClosePosition = r1;
        this.allowOffscreen = r2;
    }

    public static final /* synthetic */ String a() {
        return "fc";
    }

    public final void a(@Nullable String r1) {
        this.customClosePosition = r1;
    }

    public final void a(boolean r1) {
        this.allowOffscreen = r1;
    }

    public final boolean b() {
        return this.allowOffscreen;
    }

    @Nullable
    public final String c() {
        return this.customClosePosition;
    }

    public final int d() {
        return this.height;
    }

    public final int e() {
        return this.offsetX;
    }

    public final int f() {
        return this.offsetY;
    }

    public final int g() {
        return this.width;
    }
}
