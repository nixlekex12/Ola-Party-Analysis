package com.yy.hiyo.record.common.music;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface a {

    @NotNull
    public static final C2266a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.record.common.music.a$a, reason: collision with other inner class name */
    public static final class C2266a {
        static final /* synthetic */ C2266a a = null;
        private static final int b = 0;
        private static final int c = 0;
        private static final int d = 0;

        static {
            a = new C2266a();
            c = 1;
            d = 2;
        }

        private C2266a() {
        }

        public final int a() {
            return c;
        }

        public final int b() {
            return b;
        }

        public final int c() {
            return d;
        }
    }

    static {
        a = C2266a.a;
    }

    void onStateChanged(int r1);
}
