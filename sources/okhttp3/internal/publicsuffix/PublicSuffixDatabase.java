package okhttp3.internal.publicsuffix;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.io.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.k;
import kotlin.text.h;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class PublicSuffixDatabase {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final List<String> PREVAILING_RULE = null;

    @NotNull
    private static final byte[] WILDCARD_LABEL = null;

    @NotNull
    private static final PublicSuffixDatabase instance = null;

    @NotNull
    private final AtomicBoolean listRead;
    private byte[] publicSuffixExceptionListBytes;
    private byte[] publicSuffixListBytes;

    @NotNull
    private final CountDownLatch readCompleteLatch;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ String access$binarySearch(Companion r0, byte[] r1, byte[][] r2, int r3) {
            return r0.binarySearch(r1, r2, r3);
        }

        private final String binarySearch(byte[] r19, byte[][] r20, int r21) {
            int r2 = r19.length;
            int r4 = 0;
        L3:
            if (r4 >= r2) goto L43;
            int r5 = (r4 + r2) / 2;
        L6:
            if (r5 <= (-1)) goto L10;
            if (r19[r5] == 10) goto L10;
            r5 = r5 - 1;
        L10:
            int r6 = r5 + 1;
            int r9 = 1;
        L11:
            int r10 = r6 + r9;
            if (r19[r10] == 10) goto L14;
            r9 = r9 + 1;
            goto L11
        L14:
            int r7 = r10 - r6;
            int r11 = r21;
            boolean r12 = false;
            int r13 = 0;
            int r14 = 0;
        L16:
            if (r12 == false) goto L18;
            int r15 = 46;
            boolean r16 = false;
        L19:
            int r17 = r15 - Util.and(r19[r6 + r14], 255);
            if (r17 != 0) goto L29;
            r14 = r14 + 1;
            r13 = r13 + 1;
            if (r14 == r7) goto L29;
            if (r20[r11].length == r13) goto L28;
            r12 = r16;
            goto L16
        L28:
            if (r11 == (r20.length - 1)) goto L29;
            r11 = r11 + 1;
            r12 = true;
            r13 = -1;
        L29:
            if (r17 < 0) goto L30;
            if (r17 > 0) goto L32;
            int r3 = r7 - r14;
            int r8 = r20[r11].length - r13;
            int r18 = r11 + 1;
            int r22 = r20.length;
        L34:
            if (r18 >= r22) goto L36;
            r8 = r8 + r20[r18].length;
            r18 = r18 + 1;
            goto L34
        L36:
            if (r8 < r3) goto L30;
            if (r8 > r3) goto L32;
            Charset r1 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(r1, "UTF_8");
            return new String(r19, r6, r7, r1);
        L32:
            r4 = r10 + 1;
        L30:
            r2 = r6 - 1;
            goto L3
        L18:
            r16 = r12;
            r15 = Util.and(r20[r11][r13], 255);
            goto L19
        L43:
            return null;
        }

        @NotNull
        public final PublicSuffixDatabase get() {
            return PublicSuffixDatabase.access$getInstance$cp();
        }
    }

    static {
        Companion = new Companion(null);
        WILDCARD_LABEL = new byte[]{42};
        PREVAILING_RULE = r.e("*");
        instance = new PublicSuffixDatabase();
    }

    public PublicSuffixDatabase() {
        this.listRead = new AtomicBoolean(false);
        this.readCompleteLatch = new CountDownLatch(1);
    }

    public static final /* synthetic */ PublicSuffixDatabase access$getInstance$cp() {
        return instance;
    }

    private final List<String> findMatchingRule(List<String> r19) {
        if (this.listRead.get() == false) goto L5;
    L76:
        this.readCompleteLatch.await();     // Catch: InterruptedException -> L9
    L11:
        if (this.publicSuffixListBytes == null) goto L13;
        boolean r1 = true;
    L14:
        if (r1 == false) goto L75;
        int r2 = r19.size();
        byte[][] r4 = new byte[r2][];
        int r5 = 0;
    L16:
        if (r5 >= r2) goto L18;
        String r7 = r19.get(r5);
        Charset r8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(r8, "UTF_8");
        byte[] r9 = r7.getBytes(r8);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).getBytes(charset)");
        r4[r5] = r9;
        r5 = r5 + 1;
        goto L16
    L18:
        int r6 = 0;
    L19:
        List<String> r10 = null;
        if (r6 >= r2) goto L28;
        int r11 = r6 + 1;
        Companion r12 = Companion;
        byte[] r13 = this.publicSuffixListBytes;
        if (r13 != null) goto L24;
        Intrinsics.x("publicSuffixListBytes");
        r13 = null;
    L24:
        String r14 = Companion.access$binarySearch(r12, r13, r4, r6);
        if (r14 != null) goto L26;
        r6 = r11;
        goto L19
    L26:
        String r15 = r14;
    L29:
        if (r2 <= 1) goto L39;
        byte[][] r16 = (byte[][]) r4.clone();
        int r17 = r16.length - 1;
        int r18 = 0;
    L31:
        if (r18 >= r17) goto L39;
        int r110 = r18 + 1;
        r16[r18] = WILDCARD_LABEL;
        Companion r111 = Companion;
        byte[] r112 = this.publicSuffixListBytes;
        if (r112 != null) goto L35;
        Intrinsics.x("publicSuffixListBytes");
        r112 = null;
    L35:
        String r113 = Companion.access$binarySearch(r111, r112, r16, r18);
        if (r113 != null) goto L37;
        r18 = r110;
        goto L31
    L37:
        String r20 = r113;
    L40:
        if (r20 == null) goto L50;
        int r3 = r2 - 1;
        int r21 = 0;
    L42:
        if (r21 >= r3) goto L50;
        int r22 = r21 + 1;
        Companion r114 = Companion;
        byte[] r115 = this.publicSuffixExceptionListBytes;
        if (r115 != null) goto L46;
        Intrinsics.x("publicSuffixExceptionListBytes");
        r115 = null;
    L46:
        String r23 = Companion.access$binarySearch(r114, r115, r4, r21);
        if (r23 != null) goto L52;
        r21 = r22;
    L52:
        if (r23 != null) goto L54;
        if (r15 != null) goto L59;
        if (r20 != null) goto L59;
        return PREVAILING_RULE;
    L59:
        if (r15 != null) goto L61;
        List<String> r24 = null;
    L62:
        if (r24 != null) goto L64;
        r24 = r.m();
    L64:
        if (r20 == null) goto L67;
        r10 = h.I0(r20, new char[]{'.'}, false, 0, 6, null);
    L67:
        if (r10 != null) goto L70;
        r10 = r.m();
    L70:
        if (r24.size() <= r10.size()) goto L73;
        return r24;
    L73:
        return r10;
    L61:
        r24 = h.I0(r15, new char[]{'.'}, false, 0, 6, null);
        goto L62
    L54:
        return h.I0(Intrinsics.o("!", r23), new char[]{'.'}, false, 0, 6, null);
    L50:
        r23 = null;
    L39:
        r20 = null;
        goto L40
    L28:
        r15 = null;
        goto L29
    L75:
        throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
    L13:
        r1 = false;
    L9:
        Thread.currentThread().interrupt();
        goto L11
    L5:
        if (this.listRead.compareAndSet(false, true) == false) goto L76;
        readTheListUninterruptibly();
        goto L11
    }

    private final void readTheList() throws IOException {
        InputStream r0 = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (r0 != null) goto L5;
        return;
    L5:
        BufferedSource r1 = Okio.buffer(new GzipSource(Okio.source(r0)));
        byte[] r2 = r1.readByteArray(r1.readInt());     // Catch: Throwable -> L16
        byte[] r3 = r1.readByteArray(r1.readInt());     // Catch: Throwable -> L16
        Unit r4 = Unit.a;     // Catch: Throwable -> L16
        b.a(r1, null);
        monitor-enter(this);
        Intrinsics.e(r2);     // Catch: Throwable -> L13
        this.publicSuffixListBytes = r2;     // Catch: Throwable -> L13
        Intrinsics.e(r3);     // Catch: Throwable -> L13
        this.publicSuffixExceptionListBytes = r3;     // Catch: Throwable -> L13
        monitor-exit(this);
        this.readCompleteLatch.countDown();
        return;
    L13:
        th = move-exception;
        throw th;
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        b.a(r1, th);
        throw th;
    }

    private final void readTheListUninterruptibly() {
        boolean r0 = false;
    L19:
        readTheList();     // Catch: Throwable -> L7 IOException -> L9 InterruptedIOException -> L14
    L4:
        if (r0 == false) goto L23;
        Thread.currentThread().interrupt();
        return;
    L23:
        return;
    L7:
        th = move-exception;
        if (r0 == false) goto L18;
        Thread.currentThread().interrupt();
    L18:
        throw th;
    L14:
        Thread.interrupted();     // Catch: Throwable -> L7
        r0 = true;
    L9:
        e = move-exception;
        Platform.Companion.get().log("Failed to read public suffix list", 5, e);     // Catch: Throwable -> L7
        if (r0 == false) goto L24;
        Thread.currentThread().interrupt();
        return;
    }

    private final List<String> splitDomain(String r8) {
        List<String> r9 = h.I0(r8, new char[]{'.'}, false, 0, 6, null);
        if (Intrinsics.c(r.t0(r9), "") == true) goto L5;
        return r9;
    L5:
        return r.b0(r9, 1);
    }

    @Nullable
    public final String getEffectiveTldPlusOne(@NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, "domain");
        String r0 = IDN.toUnicode(r11);
        Intrinsics.checkNotNullExpressionValue(r0, "unicodeDomain");
        List<String> r1 = splitDomain(r0);
        List<String> r2 = findMatchingRule(r1);
        if (r1.size() == r2.size()) goto L5;
    L8:
        char r3 = r2.get(0).charAt(0);
        int r4 = r1.size();
        int r5 = r2.size();
        if (r3 == '!') goto L12;
        r5 = r5 + 1;
    L12:
        Sequence r12 = r.W(splitDomain(r11));
        return k.v(k.n(r12, r4 - r5), ".", null, null, 0, null, null, 62, null);
    L5:
        if (r2.get(0).charAt(0) == '!') goto L8;
        return null;
    }

    public final void setListBytes(@NotNull byte[] r2, @NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r2, "publicSuffixListBytes");
        Intrinsics.checkNotNullParameter(r3, "publicSuffixExceptionListBytes");
        this.publicSuffixListBytes = r2;
        this.publicSuffixExceptionListBytes = r3;
        this.listRead.set(true);
        this.readCompleteLatch.countDown();
    }
}
