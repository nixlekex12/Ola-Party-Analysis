package com.joyy.hagorpc;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface q {

    @Metadata
    public static final class a {
        public static boolean a(@NotNull q r0) {
            return false;
        }
    }

    long a();

    void b(@NotNull r r1);

    boolean c(@NotNull RPCCallException r1);

    boolean d();

    void e(@NotNull s r1);

    boolean f();

    boolean needToken();
}
