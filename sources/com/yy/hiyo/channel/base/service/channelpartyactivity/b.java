package com.yy.hiyo.channel.base.service.channelpartyactivity;

import androidx.lifecycle.t;
import java.util.List;
import net.ihago.channel.srv.callact.ActInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface b extends com.hgrouter.service.b {

    public static final class a {
        private long a;
        private long b;

        @NotNull
        private String c;
        private long d;

        @NotNull
        private String e;
        private long f;

        @NotNull
        private String g;

        public a() {
            this.b = 15;
            this.c = "15";
            this.d = 7200;
            this.e = "120";
            this.f = 7200;
            this.g = "120";
        }

        public final long a() {
            return (this.a * ((long) 60)) * ((long) 1000);
        }

        public final void b(long r4) {
            if (r4 != 0) goto L5;
            return;
        L5:
            this.c = String.valueOf(r4);
            this.b = r4;
        }

        public final void c(long r4) {
            if (r4 != 0) goto L5;
            return;
        L5:
            this.e = String.valueOf(r4 / ((long) 60));
            this.d = r4;
        }

        public final void d(long r4) {
            if (r4 != 0) goto L5;
            return;
        L5:
            this.g = String.valueOf(r4 / ((long) 60));
            this.f = r4;
        }

        public final void e(long r4) {
            if (r4 != 0) goto L5;
            return;
        L5:
            this.a = r4;
        }
    }

    void EC(@NotNull String r1);

    @NotNull
    ChannelActivityModuleData Li();

    boolean Tc(@NotNull ActInfo r1);

    void clear();

    void ff();

    void getConfig();

    @Nullable
    ActInfo gk(@NotNull String r1);

    @NotNull
    t<List<ActInfo>> yt();
}
