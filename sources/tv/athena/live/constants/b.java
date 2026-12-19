package tv.athena.live.constants;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b {
    private static int a;
    private static int b;
    public static final a c = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return b.a();
        }

        public final int b() {
            return b.b();
        }

        public final void c(int r1) {
            b.c(r1);
        }

        public final void d(int r1) {
            b.d(r1);
        }
    }

    static {
        c = new a(null);
    }

    public static final /* synthetic */ int a() {
        return a;
    }

    public static final /* synthetic */ int b() {
        return b;
    }

    public static final /* synthetic */ void c(int r0) {
        a = r0;
    }

    public static final /* synthetic */ void d(int r0) {
        b = r0;
    }
}
