package com.duowan.sword.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class k {

    @Metadata
    public static final class a extends k {

        @NotNull
        public static final a a = null;

        static {
            a = new a();
        }

        private a() {
            super(null);
        }

        public float a(long r1) {
            return (r1 / 1024.0f) / 1024.0f;
        }
    }

    @Metadata
    public static final class b extends k {

        @NotNull
        public static final b a = null;

        static {
            a = new b();
        }

        private b() {
            super(null);
        }

        public float a(int r2) {
            return r2 * 1024.0f;
        }

        public float b(int r2) {
            return r2 / 1024.0f;
        }

        public float c(long r1) {
            return r1 / 1024.0f;
        }
    }

    private k() {
    }

    public /* synthetic */ k(DefaultConstructorMarker r1) {
        this();
    }
}
