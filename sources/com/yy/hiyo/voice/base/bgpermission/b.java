package com.yy.hiyo.voice.base.bgpermission;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface b extends com.hgrouter.service.b {

    @NotNull
    public static final a Z7 = null;

    public static final class a {
        static final /* synthetic */ a a = null;
        private static final int b = 0;
        private static final int c = 0;

        static {
            a = new a();
            b = 1;
            c = 2;
        }

        private a() {
        }

        public final int a() {
            return c;
        }
    }

    static {
        Z7 = a.a;
    }

    boolean Nc(int r1);

    boolean pz(int r1, @NotNull String r2, @Nullable String r3);
}
