package com.hiyo.sepservice.service;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class e {

    @Metadata
    public static final class a extends e {

        @NotNull
        public static final a a = null;

        static {
            a = new a();
        }

        private a() {
            super(null);
        }

        @NotNull
        public String toString() {
            return "Failure";
        }
    }

    @Metadata
    public static final class b extends e {

        @NotNull
        public static final b a = null;

        static {
            a = new b();
        }

        private b() {
            super(null);
        }

        @NotNull
        public String toString() {
            return "Pending";
        }
    }

    @Metadata
    public static final class c extends e {

        @NotNull
        public static final c a = null;

        static {
            a = new c();
        }

        private c() {
            super(null);
        }

        @NotNull
        public String toString() {
            return "Running";
        }
    }

    private e() {
    }

    public /* synthetic */ e(DefaultConstructorMarker r1) {
        this();
    }
}
