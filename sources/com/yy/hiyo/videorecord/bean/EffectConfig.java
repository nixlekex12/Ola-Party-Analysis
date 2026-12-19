package com.yy.hiyo.videorecord.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class EffectConfig {

    @NotNull
    public static final a k = null;

    @NotNull
    private String a;

    @NotNull
    private String b;
    private int c;
    private int d;

    @NotNull
    private String e;

    @NotNull
    private String f;
    private int g;
    private final boolean h;

    @NotNull
    private String i;
    private float j;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface EffectType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface FilterGroup {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public EffectConfig() {
        this.a = "";
        this.b = "";
        this.e = "";
        this.f = "";
        this.i = "";
        this.j = 0.7f;
    }

    @NotNull
    public final String a() {
        return this.f;
    }

    public final boolean b() {
        return this.h;
    }

    @NotNull
    public final String c() {
        return this.e;
    }

    public final int d() {
        return this.g;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    public final int f() {
        return this.c;
    }

    public final float g() {
        return this.j;
    }

    public final int h() {
        return this.d;
    }

    @NotNull
    public final String i() {
        return this.i;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void l(int r1) {
        this.g = r1;
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void n(int r1) {
        this.c = r1;
    }

    public final void o(float r1) {
        this.j = r1;
    }

    public final void p(int r1) {
        this.d = r1;
    }

    public final void q(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    @NotNull
    public String toString() {
        return "EffectConfig(effectPath='" + this.a + "', effectKey='" + this.b + "', effectType=" + this.c + ", filterType=" + this.d + ", comPath='" + this.e + "', comStartTime=" + this.g + ", comLoop=" + this.h + ')';
    }
}
