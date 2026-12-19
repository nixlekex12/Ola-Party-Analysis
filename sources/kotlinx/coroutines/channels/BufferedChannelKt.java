package kotlinx.coroutines.channels;

import com.huawei.hms.android.HwBuildEx;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.d0;
import kotlinx.coroutines.internal.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class BufferedChannelKt {

    @NotNull
    private static final i<Object> a = null;

    @JvmField
    public static final int b = 0;
    private static final int c = 0;

    @JvmField
    @NotNull
    public static final d0 d = null;

    @NotNull
    private static final d0 e = null;

    @NotNull
    private static final d0 f = null;

    @NotNull
    private static final d0 g = null;

    @NotNull
    private static final d0 h = null;

    @NotNull
    private static final d0 i = null;

    @NotNull
    private static final d0 j = null;

    @NotNull
    private static final d0 k = null;

    @NotNull
    private static final d0 l = null;

    @NotNull
    private static final d0 m = null;

    @NotNull
    private static final d0 n = null;

    @NotNull
    private static final d0 o = null;

    @NotNull
    private static final d0 p = null;

    @NotNull
    private static final d0 q = null;

    @NotNull
    private static final d0 r = null;

    @NotNull
    private static final d0 s = null;

    static {
        a = new i(-1, null, null, 0);
        b = e0.g("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);
        c = e0.g("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 0, 0, 12, null);
        d = new d0("BUFFERED");
        e = new d0("SHOULD_BUFFER");
        f = new d0("S_RESUMING_BY_RCV");
        g = new d0("RESUMING_BY_EB");
        h = new d0("POISONED");
        i = new d0("DONE_RCV");
        j = new d0("INTERRUPTED_SEND");
        k = new d0("INTERRUPTED_RCV");
        l = new d0("CHANNEL_CLOSED");
        m = new d0("SUSPEND");
        n = new d0("SUSPEND_NO_WAITER");
        o = new d0("FAILED");
        p = new d0("NO_RECEIVE_RESULT");
        q = new d0("CLOSE_HANDLER_CLOSED");
        r = new d0("CLOSE_HANDLER_INVOKED");
        s = new d0("NO_CLOSE_CAUSE");
    }

    private static final long A(int r2) {
        if (r2 != 0) goto L4;
        return 0;
    L4:
        if (r2 != Integer.MAX_VALUE) goto L9;
        return Long.MAX_VALUE;
    L9:
        return r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> boolean B(kotlinx.coroutines.l<? super T> r1, T r2, Function1<? super Throwable, Unit> r3) {
        Object r4 = r1.A(r2, null, r3);
        if (r4 == null) goto L5;
        r1.x(r4);
        return true;
    L5:
        return false;
    }

    static /* synthetic */ boolean C(kotlinx.coroutines.l r0, Object r1, Function1 r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        return B(r0, r1, r2);
    }

    public static final /* synthetic */ long a(long r0, boolean r2) {
        return v(r0, r2);
    }

    public static final /* synthetic */ long b(long r0, int r2) {
        return w(r0, r2);
    }

    public static final /* synthetic */ i c(long r0, i r2) {
        return x(r0, r2);
    }

    public static final /* synthetic */ d0 d() {
        return q;
    }

    public static final /* synthetic */ d0 e() {
        return r;
    }

    public static final /* synthetic */ d0 f() {
        return i;
    }

    public static final /* synthetic */ int g() {
        return c;
    }

    public static final /* synthetic */ d0 h() {
        return o;
    }

    public static final /* synthetic */ d0 i() {
        return k;
    }

    public static final /* synthetic */ d0 j() {
        return j;
    }

    public static final /* synthetic */ d0 k() {
        return e;
    }

    public static final /* synthetic */ d0 l() {
        return s;
    }

    public static final /* synthetic */ d0 m() {
        return p;
    }

    public static final /* synthetic */ i n() {
        return a;
    }

    public static final /* synthetic */ d0 o() {
        return h;
    }

    public static final /* synthetic */ d0 p() {
        return g;
    }

    public static final /* synthetic */ d0 q() {
        return f;
    }

    public static final /* synthetic */ d0 r() {
        return m;
    }

    public static final /* synthetic */ d0 s() {
        return n;
    }

    public static final /* synthetic */ long t(int r2) {
        return A(r2);
    }

    public static final /* synthetic */ boolean u(kotlinx.coroutines.l r0, Object r1, Function1 r2) {
        return B(r0, r1, r2);
    }

    private static final long v(long r2, boolean r4) {
        if (r4 == false) goto L4;
        long r0 = 4611686018427387904L;
    L6:
        return r0 + r2;
    L4:
        r0 = 0;
        goto L6
    }

    private static final long w(long r2, int r4) {
        return (((long) r4) << 60) + r2;
    }

    private static final <E> i<E> x(long r7, i<E> r9) {
        return new i(r7, r9, r9.u(), 0);
    }

    @NotNull
    public static final <E> kotlin.reflect.g<i<E>> y() {
        return BufferedChannelKt$createSegmentFunction$1.INSTANCE;
    }

    @NotNull
    public static final d0 z() {
        return l;
    }
}
