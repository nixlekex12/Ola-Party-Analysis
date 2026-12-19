package com.joyy.hagorpc;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface INetworkClient {

    @Metadata
    public static final enum HttpMethod extends Enum<HttpMethod> {
        private static final /* synthetic */ HttpMethod[] $VALUES = null;
        public static final HttpMethod GET = null;
        public static final HttpMethod POST = null;

        private static final /* synthetic */ HttpMethod[] $values() {
            return new HttpMethod[]{GET, POST};
        }

        static {
            GET = new HttpMethod("GET", 0);
            POST = new HttpMethod("POST", 1);
            $VALUES = $values();
        }

        private HttpMethod(String r1, int r2) {
            super(r1, r2);
        }

        public static HttpMethod valueOf(String r1) {
            return (HttpMethod) Enum.valueOf(HttpMethod.class, r1);
        }

        public static HttpMethod[] values() {
            return (HttpMethod[]) $VALUES.clone();
        }
    }

    @Metadata
    public interface a {
        @Nullable
        String a();

        boolean b(@NotNull byte[] r1);

        @NotNull
        String c();

        void close(int r1, @NotNull String r2);
    }

    @Metadata
    public interface b {
        void a(@NotNull String r1, @Nullable Integer r2);

        void b(int r1, @NotNull String r2);

        void c();

        void d(@NotNull byte[] r1);
    }

    boolean a(@NotNull String r1, @NotNull HttpMethod r2, @NotNull Map<String, String> r3, @NotNull byte[] r4, long r5, @NotNull kotlin.jvm.functions.n<? super byte[], ? super Long, ? super Map<String, ? extends List<String>>, Unit> r7, @NotNull kotlin.jvm.functions.p<? super Boolean, ? super Boolean, ? super Integer, ? super String, ? super Map<String, ? extends List<String>>, Unit> r8);

    @NotNull
    a b(@NotNull String r1, @NotNull Map<String, String> r2, @NotNull b r3);
}
