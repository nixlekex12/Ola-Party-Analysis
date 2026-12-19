package com.yy.appbase.screenshot;

import android.view.Window;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.edge.GetScreenCaptureLimitReq;
import net.ihago.channel.srv.edge.GetScreenCaptureLimitRes;
import net.ihago.channel.srv.edge.SetScreenCaptureLimitReq;
import net.ihago.channel.srv.edge.SetScreenCaptureLimitRes;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    @NotNull
    public static final d a = null;

    @Nullable
    private static Boolean b;
    private static boolean c;
    private static boolean d;

    public static final class a extends k<SetScreenCaptureLimitRes> {
        a() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetScreenCaptureLimitRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            m.d("SecureScreenUtils", "requestSecureScreen onError code[" + r3 + ']', new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetScreenCaptureLimitRes) r1, r2, r4);
        }

        public void x(@NotNull SetScreenCaptureLimitRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L5;
            m.l("SecureScreenUtils", "requestSecureScreen success", new Object[0]);
            return;
        L5:
            m.l("SecureScreenUtils", "requestSecureScreen fail code[" + r4 + ']', new Object[0]);
        }
    }

    public static final class b extends k<GetScreenCaptureLimitRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Map<Long, Boolean>> g;

        b(com.yy.appbase.callback.b<Map<Long, Boolean>> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetScreenCaptureLimitRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            this.g.W8(r6, r5, new Object[]{d.a.a()});
            m.d("SecureScreenUtils", "requestSecureScreenConfig onError code[" + r6 + ']', new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetScreenCaptureLimitRes) r1, r2, r4);
        }

        public void x(@NotNull GetScreenCaptureLimitRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.w(r5, r6, r8);
            if (r.u(r6) == false) goto L5;
            m.l("SecureScreenUtils", "requestSecureScreenConfig success " + r5.limit_infos + " isWhite: " + r5.is_screen_capture_whitelist, new Object[0]);
            d r7 = d.a;
            r7.f(r5.is_screen_capture_whitelist);
            this.g.O1(r5.limit_infos, new Object[]{r7.a()});
            return;
        L5:
            this.g.W8((int) r6, r8, new Object[0]);
            m.l("SecureScreenUtils", "requestSecureScreenConfig fail code[" + r6 + ']', new Object[0]);
        }
    }

    static {
        a = new d();
    }

    private d() {
    }

    private final void g(Window r4) {
        m.l("SecureScreenUtils", "setSecureScreen defaultSecret:" + c + " photoWindowSecret:" + d, new Object[0]);
        if (c == false) goto L5;
    L8:
        r4.setFlags(Segment.SIZE, Segment.SIZE);
        return;
    L5:
        if (d == true) goto L8;
        r4.clearFlags(Segment.SIZE);
    }

    @Nullable
    public final Boolean a() {
        return b;
    }

    public final void b(@NotNull Window r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "window");
        m.l("SecureScreenUtils", "photo window secureScreen " + r5, new Object[0]);
        d = r5;
        g(r4);
    }

    public final void c(boolean r3) {
        SetScreenCaptureLimitReq r4 = new SetScreenCaptureLimitReq.Builder().is_forbidden(Boolean.valueOf(r3)).build();
        r.o().M(r4, new a());
    }

    public final void d(@NotNull List<Long> r3, @NotNull com.yy.appbase.callback.b<Map<Long, Boolean>> r4) {
        Intrinsics.checkNotNullParameter(r3, "uids");
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetScreenCaptureLimitReq r5 = new GetScreenCaptureLimitReq.Builder().uids(r3).build();
        r.o().M(r5, new b(r4));
    }

    public final void e(@NotNull Window r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "window");
        m.l("SecureScreenUtils", "default secureScreen " + r5, new Object[0]);
        if (q9.b.c() == false) goto L6;
        c = r5;
        g(r4);
        return;
    }

    public final void f(@Nullable Boolean r1) {
        b = r1;
    }
}
