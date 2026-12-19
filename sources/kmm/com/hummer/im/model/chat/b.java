package kmm.com.hummer.im.model.chat;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.bridge.h;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface b {

    @NotNull
    public static final C2782b a = null;

    @Metadata
    public interface a {
        @Nullable
        b a(@Nullable byte[] r1) throws Throwable;

        @Nullable
        byte[] b(@Nullable b r1) throws Throwable;

        int type();
    }

    /* JADX INFO: renamed from: kmm.com.hummer.im.model.chat.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C2782b {
        static final /* synthetic */ C2782b a = null;

        @NotNull
        private static final c b = null;

        /* JADX INFO: renamed from: kmm.com.hummer.im.model.chat.b$b$a */
        @Metadata
        public static final class a implements kmm.com.hummer.im._internals.shared.d.a {
            final /* synthetic */ a a;

            a(a r1) {
                this.a = r1;
            }

            @Override // kmm.com.hummer.im._internals.shared.d.a
            public int a() {
                return this.a.type();
            }

            @Override // kmm.com.hummer.im._internals.shared.d.a
            @Nullable
            public b b(@Nullable byte[] r2) throws Throwable {
                return this.a.a(r2);
            }

            @Override // kmm.com.hummer.im._internals.shared.d.a
            @Nullable
            public byte[] c(@Nullable b r2) throws Throwable {
                return this.a.b(r2);
            }
        }

        static {
            a = new C2782b();
            b = new c();
        }

        private C2782b() {
        }

        @JvmStatic
        @Nullable
        public final Integer a(@Nullable b r1) {
            if (r1 != null) goto L6;
            return null;
        L6:
            return Integer.valueOf(r1.a());
        }

        @JvmStatic
        @Nullable
        public final byte[] b(@NotNull b r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            if ((r2 instanceof kmm.com.hummer.im.model.chat.a) == false) goto L6;
            return ((kmm.com.hummer.im.model.chat.a) r2).b();
        L6:
            return b.b(r2);
        }

        @JvmStatic
        @Nullable
        public final b c(int r2, @NotNull byte[] r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            if (r2 < 10000) goto L8;
            if (b.c(r2) == false) goto L8;
            return new kmm.com.hummer.im.model.chat.a(r2, r3);
        L8:
            return b.a(r2, r3);
        }

        @JvmStatic
        public final void d(@NotNull a r5) {
            Intrinsics.checkNotNullParameter(r5, "codec");
            h.d("CONTN", kmm.com.hummer.im._internals.log.trace.a.f.a("registerCodec").e("registerCodec").c("type", Integer.valueOf(r5.type())).c("codec", r5));
            b.d(new a(r5));
        }
    }

    @Metadata
    private static final class c extends kmm.com.hummer.im._internals.shared.d {
        public c() {
        }
    }

    @Metadata
    public interface d {
        void a(@NotNull e r1);
    }

    @Metadata
    public interface e {
    }

    static {
        a = C2782b.a;
    }

    int a();
}
