package com.yy.base.monitor;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements b {

    @NotNull
    public static final a a = null;

    @NotNull
    private static b b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final b a() {
            return c.b();
        }

        @NotNull
        public final String b(int r2) {
            if (r2 != 20) goto L5;
            return "http_utils_test";
        L5:
            if (r2 != 100) goto L7;
            return "proto_resend";
        L7:
            if (r2 == 500) goto L37;
            switch(r2) {
                case 1: goto L35;
                case 2: goto L33;
                case 3: goto L31;
                case 4: goto L29;
                case 5: goto L27;
                case 6: goto L25;
                case 7: goto L23;
                case 8: goto L21;
                case 9: goto L19;
                case 10: goto L17;
                case 11: goto L15;
                case 12: goto L13;
                case 13: goto L11;
                default: goto L9;
            };
        L9:
            return "";
        L11:
            return "notify";
        L13:
            return "sendmsg";
        L15:
            return "Box";
        L17:
            return "SVGA";
        L19:
            return "Thread";
        L21:
            return "SharedPreference";
        L23:
            return "Json";
        L25:
            return "Task";
        L27:
            return "Download";
        L29:
            return "Image";
        L31:
            return "IPC";
        L33:
            return "File";
        L35:
            return "Net";
        L37:
            return "other";
        }

        @NotNull
        public final com.yy.base.monitor.a c(int r3, int r4, @Nullable String r5, @Nullable String r6) {
            d r0 = new d(a());
            r0.i(r3);
            r0.g(r4);
            r0.j(r5);
            r0.h(r6);
            return r0;
        }

        public final void d(@NotNull b r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            c.c(r2);
        }
    }

    static {
        a = new a(null);
        b = new c();
    }

    public c() {
    }

    public static final /* synthetic */ b b() {
        return b;
    }

    public static final /* synthetic */ void c(b r0) {
        b = r0;
    }

    @Override // com.yy.base.monitor.b
    public void a(@NotNull com.yy.base.monitor.a r1, @NotNull String r2, int r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r1, "event");
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
    }
}
