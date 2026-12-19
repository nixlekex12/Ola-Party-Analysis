package com.yy.mediaservice.room;

import com.yy.mediaservice.g;
import com.yy.mediaservice.rtc.api.e;
import com.yy.mediaservice.rtc.api.f;
import com.yy.mediaservice.rtc.callback.d;
import java.nio.ByteBuffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface a extends com.yy.mediaservice.rtc.api.b, com.yy.mediaservice.rtc.api.c, f, e {

    @NotNull
    public static final C2651a a8 = null;

    /* JADX INFO: renamed from: com.yy.mediaservice.room.a$a, reason: collision with other inner class name */
    public static final class C2651a {
        static final /* synthetic */ C2651a a = null;
        private static final int b = 0;
        private static final int c = 0;
        private static final int d = 0;
        private static final int e = 0;
        private static final int f = 0;

        static {
            a = new C2651a();
            c = 1;
            d = 2;
            e = 3;
            f = 4;
        }

        private C2651a() {
        }

        public final int a() {
            return f;
        }

        public final int b() {
            return d;
        }

        public final int c() {
            return e;
        }

        public final int d() {
            return c;
        }

        public final int e() {
            return b;
        }
    }

    static {
        a8 = C2651a.a;
    }

    boolean B();

    void C(@NotNull b r1);

    void K(@Nullable String r1, boolean r2, @Nullable String r3);

    boolean Q(@NotNull String r1, int r2, int r3);

    void S(@NotNull d r1);

    void T(@NotNull com.yy.mediaservice.rtc.callback.b r1);

    boolean V();

    @Nullable
    Long W();

    @NotNull
    String a();

    void a0();

    void c0(@NotNull com.yy.mediaservice.rtc.callback.b r1);

    void e0(@NotNull b r1);

    void exit();

    boolean g0();

    @NotNull
    g h();

    void k0(@NotNull d r1);

    void sendMediaExtraInfo(@NotNull ByteBuffer r1, int r2);

    void sendUserAppMsgData(@NotNull byte[] r1);

    void setParameters(@NotNull String r1);

    void setRoomMode(int r1);

    void setSceneId(long r1);

    void updateToken(@NotNull byte[] r1);

    @NotNull
    com.yy.mediaservice.f v();

    boolean y();
}
