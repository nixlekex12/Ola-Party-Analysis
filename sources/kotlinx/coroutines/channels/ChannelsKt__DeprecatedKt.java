package kotlinx.coroutines.channels;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final /* synthetic */ class ChannelsKt__DeprecatedKt {
    @Deprecated
    public static final /* synthetic */ Object a(ReceiveChannel r4, kotlin.coroutines.c r5) {
        if ((r5 instanceof ChannelsKt__DeprecatedKt$any$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$any$1 r0 = (ChannelsKt__DeprecatedKt$any$1) r5;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r6 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L16;
        if (r3 != 1) goto L15;
        r4 = (ReceiveChannel) r0.L$0;
        kotlin.n.b(r6);     // Catch: Throwable -> L22
    L20:
        j.b(r4, null);
        return r6;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        kotlin.n.b(r6);
        ChannelIterator r7 = r4.iterator();     // Catch: Throwable -> L22
        r0.L$0 = r4;     // Catch: Throwable -> L22
        r0.label = 1;     // Catch: Throwable -> L22
        r6 = r7.a(r0);     // Catch: Throwable -> L22
        if (r6 != r2) goto L20;
        return r2;
    L22:
        th = move-exception;
        throw th;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        j.b(r4, th);
        throw th;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$any$1(r5);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005d -> B:25:0x0060). Please report as a decompilation issue!!! */
    @Deprecated
    public static final /* synthetic */ Object b(ReceiveChannel r7, kotlin.coroutines.c r8) {
        if ((r8 instanceof ChannelsKt__DeprecatedKt$count$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$count$1 r0 = (ChannelsKt__DeprecatedKt$count$1) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        ChannelIterator r10 = (ChannelIterator) r0.L$2;
        ReceiveChannel r4 = (ReceiveChannel) r0.L$1;
        Ref$IntRef r5 = (Ref$IntRef) r0.L$0;
        kotlin.n.b(r9);     // Catch: Throwable -> L14
    L27:
        if (((Boolean) r9).booleanValue() == false) goto L29;
        r10.next();     // Catch: Throwable -> L14
        r5.element++;     // Catch: Throwable -> L14
        ReceiveChannel r11 = r4;
    L46:
        r0.L$0 = r5;     // Catch: Throwable -> L32
        r0.L$1 = r11;     // Catch: Throwable -> L32
        r0.L$2 = r10;     // Catch: Throwable -> L32
        r0.label = 1;     // Catch: Throwable -> L32
        Object r6 = r10.a(r0);     // Catch: Throwable -> L32
        if (r6 != r2) goto L24;
        return r2;
    L24:
        r4 = r11;
        r9 = r6;
    L32:
        Throwable th = th;
        r4 = r11;
    L44:
        throw th;     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        j.b(r4, th);
        throw th;
    L29:
        Unit r12 = Unit.a;     // Catch: Throwable -> L14
        j.b(r4, null);
        return kotlin.coroutines.jvm.internal.a.b(r5.element);
    L14:
        th = th;
        goto L44
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r9);
        r5 = new Ref$IntRef();
        r11 = r7;
        r10 = r7.iterator();     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        r4 = r7;
        th = th;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$count$1(r8);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005f -> B:26:0x0063). Please report as a decompilation issue!!! */
    @Deprecated
    public static final /* synthetic */ Object c(ReceiveChannel r10, int r11, kotlin.coroutines.c r12) {
        if ((r12 instanceof ChannelsKt__DeprecatedKt$elementAt$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$elementAt$1 r0 = (ChannelsKt__DeprecatedKt$elementAt$1) r12;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r13 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        int r14 = r0.I$1;
        r11 = r0.I$0;
        ChannelIterator r4 = (ChannelIterator) r0.L$1;
        ReceiveChannel r6 = (ReceiveChannel) r0.L$0;
        kotlin.n.b(r13);     // Catch: Throwable -> L14
    L28:
        if (((Boolean) r13).booleanValue() == false) goto L36;
        Object r15 = r4.next();     // Catch: Throwable -> L14
        int r8 = r14 + 1;
        if (r11 != r14) goto L34;
        j.b(r6, null);
        return r15;
    L34:
        r10 = r6;
        int r16 = r8;
    L22:
        r0.L$0 = r10;     // Catch: Throwable -> L37
        r0.L$1 = r4;     // Catch: Throwable -> L37
        r0.I$0 = r11;     // Catch: Throwable -> L37
        r0.I$1 = r16;     // Catch: Throwable -> L37
        r0.label = 1;     // Catch: Throwable -> L37
        Object r7 = r4.a(r0);     // Catch: Throwable -> L37
        if (r7 != r2) goto L25;
        return r2;
    L25:
        r6 = r10;
        r14 = r16;
        r13 = r7;
        goto L28
    L36:
        throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + r11 + '.');     // Catch: Throwable -> L14
    L14:
        Throwable th = th;
    L45:
        throw th;     // Catch: Throwable -> L42
    L42:
        th = move-exception;
        j.b(r6, th);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r13);
        if (r11 < 0) goto L40;
        r16 = 0;
        r4 = r10.iterator();     // Catch: Throwable -> L37
        goto L22
    L40:
        throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + r11 + '.');     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        r6 = r10;
        th = th;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$elementAt$1(r12);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0060 -> B:27:0x0063). Please report as a decompilation issue!!! */
    @Deprecated
    public static final /* synthetic */ Object d(ReceiveChannel r8, int r9, kotlin.coroutines.c r10) {
        if ((r10 instanceof ChannelsKt__DeprecatedKt$elementAtOrNull$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$elementAtOrNull$1 r0 = (ChannelsKt__DeprecatedKt$elementAtOrNull$1) r10;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r11 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        int r12 = r0.I$1;
        r9 = r0.I$0;
        ChannelIterator r4 = (ChannelIterator) r0.L$1;
        ReceiveChannel r5 = (ReceiveChannel) r0.L$0;
        kotlin.n.b(r11);     // Catch: Throwable -> L14
        int r13 = r12;
        r8 = r5;
        Object r6 = r11;
    L27:
        if (((Boolean) r6).booleanValue() == false) goto L35;
        Object r7 = r4.next();     // Catch: Throwable -> L37
        int r14 = r13 + 1;
        if (r9 != r13) goto L34;
        j.b(r8, null);
        return r7;
    L34:
        r13 = r14;
    L24:
        r0.L$0 = r8;     // Catch: Throwable -> L37
        r0.L$1 = r4;     // Catch: Throwable -> L37
        r0.I$0 = r9;     // Catch: Throwable -> L37
        r0.I$1 = r13;     // Catch: Throwable -> L37
        r0.label = 1;     // Catch: Throwable -> L37
        r6 = r4.a(r0);     // Catch: Throwable -> L37
        if (r6 != r2) goto L27;
        return r2;
    L35:
        j.b(r8, null);
        return null;
    L37:
        th = move-exception;
        r5 = r8;
        Throwable th = th;
    L43:
        throw th;     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        j.b(r5, th);
        throw th;
    L14:
        th = th;
        goto L43
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r11);
        if (r9 >= 0) goto L22;
        j.b(r8, null);
        return null;
    L22:
        r13 = 0;
        r4 = r8.iterator();     // Catch: Throwable -> L37
    L7:
        r0 = new ChannelsKt__DeprecatedKt$elementAtOrNull$1(r10);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    @Deprecated
    public static final /* synthetic */ Object e(ReceiveChannel r6, Collection r7, kotlin.coroutines.c r8) {
        if ((r8 instanceof ChannelsKt__DeprecatedKt$filterNotNullTo$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$filterNotNullTo$1 r0 = (ChannelsKt__DeprecatedKt$filterNotNullTo$1) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        ChannelIterator r10 = (ChannelIterator) r0.L$2;
        ReceiveChannel r11 = (ReceiveChannel) r0.L$1;
        Collection r4 = (Collection) r0.L$0;
        kotlin.n.b(r9);     // Catch: Throwable -> L14
    L26:
        if (((Boolean) r9).booleanValue() == false) goto L31;
        Object r12 = r10.next();     // Catch: Throwable -> L14
        if (r12 == null) goto L30;
        r4.add(r12);     // Catch: Throwable -> L14
    L30:
        Collection r13 = r4;
    L21:
        r0.L$0 = r13;     // Catch: Throwable -> L14
        r0.L$1 = r11;     // Catch: Throwable -> L14
        r0.L$2 = r10;     // Catch: Throwable -> L14
        r0.label = 1;     // Catch: Throwable -> L14
        Object r5 = r10.a(r0);     // Catch: Throwable -> L14
        if (r5 != r2) goto L24;
        return r2;
    L24:
        r4 = r13;
        r9 = r5;
        goto L26
    L31:
        Unit r14 = Unit.a;     // Catch: Throwable -> L14
        j.b(r11, null);
        return r4;
    L14:
        Throwable th = th;
    L44:
        throw th;     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        j.b(r11, th);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r9);
        r11 = r6;
        r10 = r6.iterator();     // Catch: Throwable -> L34
        r13 = r7;
    L34:
        th = move-exception;
        r11 = r6;
        th = th;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$filterNotNullTo$1(r8);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlinx.coroutines.channels.o] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlinx.coroutines.channels.o] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object, kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x007a -> B:36:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0088 -> B:36:0x008b). Please report as a decompilation issue!!! */
    @Deprecated
    public static final /* synthetic */ Object f(ReceiveChannel r7, o r8, kotlin.coroutines.c r9) {
        if ((r9 instanceof ChannelsKt__DeprecatedKt$filterNotNullTo$3) == false) goto L7;
        ChannelsKt__DeprecatedKt$filterNotNullTo$3 r0 = (ChannelsKt__DeprecatedKt$filterNotNullTo$3) r9;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r10 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L22;
        if (r3 == 1) goto L17;
        if (r3 != 2) goto L16;
        ChannelIterator r11 = (ChannelIterator) r0.L$2;
        ReceiveChannel r12 = (ReceiveChannel) r0.L$1;
        o r4 = (o) r0.L$0;
        kotlin.n.b(r10);     // Catch: Throwable -> L20
        ?? r5 = r4;
        ?? r13 = r12;
    L36:
        ChannelIterator r14 = r11;
        r7 = r13;
        ?? r15 = r5;
    L24:
        r0.L$0 = r15;     // Catch: Throwable -> L40
        r0.L$1 = r7;     // Catch: Throwable -> L40
        r0.L$2 = r14;     // Catch: Throwable -> L40
        r0.label = 1;     // Catch: Throwable -> L40
        Object r6 = r14.a(r0);     // Catch: Throwable -> L40
        if (r6 != r2) goto L27;
        return r2;
    L27:
        ?? r16 = r15;
        r8 = r7;
        r11 = r14;
        r10 = r6;
        ?? r17 = r16;
    L30:
        if (((Boolean) r10).booleanValue() == false) goto L37;
        Object r18 = r11.next();     // Catch: Throwable -> L20
        r5 = r17;
        r13 = r8;
        if (r18 == null) goto L36;
        r0.L$0 = r17;     // Catch: Throwable -> L20
        r0.L$1 = r8;     // Catch: Throwable -> L20
        r0.L$2 = r11;     // Catch: Throwable -> L20
        r0.label = 2;     // Catch: Throwable -> L20
        Object r19 = r17.G(r18, r0);     // Catch: Throwable -> L20
        r5 = r17;
        r13 = r8;
        if (r19 != r2) goto L36;
        return r2;
    L37:
        Unit r20 = Unit.a;     // Catch: Throwable -> L20
        j.b(r8, null);
        return r17;
    L40:
        th = move-exception;
        r8 = r7;
        th = th;
    L50:
        throw th;     // Catch: Throwable -> L43
    L43:
        th = move-exception;
        j.b(r8, th);
        throw th;
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        r11 = (ChannelIterator) r0.L$2;
        ReceiveChannel r21 = (ReceiveChannel) r0.L$1;
        o r22 = (o) r0.L$0;
        kotlin.n.b(r10);     // Catch: Throwable -> L20
        r17 = r22;
        r8 = r21;
        goto L30
    L22:
        kotlin.n.b(r10);
        r14 = r7.iterator();     // Catch: Throwable -> L40
        r7 = r7;
        r15 = r8;
    L20:
        th = th;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$filterNotNullTo$3(r9);
        goto L8
    }

    @Deprecated
    public static final /* synthetic */ Object g(ReceiveChannel r5, kotlin.coroutines.c r6) {
        if ((r6 instanceof ChannelsKt__DeprecatedKt$first$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$first$1 r0 = (ChannelsKt__DeprecatedKt$first$1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        ChannelIterator r8 = (ChannelIterator) r0.L$1;
        ReceiveChannel r4 = (ReceiveChannel) r0.L$0;
        kotlin.n.b(r7);     // Catch: Throwable -> L14
    L25:
        if (((Boolean) r7).booleanValue() == false) goto L30;
        Object r9 = r8.next();     // Catch: Throwable -> L14
        j.b(r4, null);
        return r9;
    L30:
        throw new NoSuchElementException("ReceiveChannel is empty.");     // Catch: Throwable -> L14
    L14:
        Throwable th = th;
    L37:
        throw th;     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        j.b(r4, th);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r7);
        ChannelIterator r10 = r5.iterator();     // Catch: Throwable -> L31
        r0.L$0 = r5;     // Catch: Throwable -> L31
        r0.L$1 = r10;     // Catch: Throwable -> L31
        r0.label = 1;     // Catch: Throwable -> L31
        Object r11 = r10.a(r0);     // Catch: Throwable -> L31
        if (r11 != r2) goto L22;
        return r2;
    L22:
        r4 = r5;
        r8 = r10;
        r7 = r11;
    L31:
        th = move-exception;
        r4 = r5;
        th = th;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$first$1(r6);
        goto L8
    }

    @Deprecated
    public static final /* synthetic */ Object h(ReceiveChannel r5, kotlin.coroutines.c r6) {
        if ((r6 instanceof ChannelsKt__DeprecatedKt$firstOrNull$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$firstOrNull$1 r0 = (ChannelsKt__DeprecatedKt$firstOrNull$1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        ChannelIterator r8 = (ChannelIterator) r0.L$1;
        ReceiveChannel r4 = (ReceiveChannel) r0.L$0;
        kotlin.n.b(r7);     // Catch: Throwable -> L14
    L25:
        if (((Boolean) r7).booleanValue() == true) goto L28;
        j.b(r4, null);
        return null;
    L28:
        Object r9 = r8.next();     // Catch: Throwable -> L14
        j.b(r4, null);
        return r9;
    L14:
        Throwable th = th;
    L41:
        throw th;     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        j.b(r4, th);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r7);
        ChannelIterator r10 = r5.iterator();     // Catch: Throwable -> L31
        r0.L$0 = r5;     // Catch: Throwable -> L31
        r0.L$1 = r10;     // Catch: Throwable -> L31
        r0.label = 1;     // Catch: Throwable -> L31
        Object r11 = r10.a(r0);     // Catch: Throwable -> L31
        if (r11 != r2) goto L22;
        return r2;
    L22:
        r4 = r5;
        r8 = r10;
        r7 = r11;
    L31:
        th = move-exception;
        r4 = r5;
        th = th;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$firstOrNull$1(r6);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0064 -> B:25:0x0067). Please report as a decompilation issue!!! */
    @Deprecated
    public static final /* synthetic */ Object i(ReceiveChannel r7, Object r8, kotlin.coroutines.c r9) {
        if ((r9 instanceof ChannelsKt__DeprecatedKt$indexOf$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$indexOf$1 r0 = (ChannelsKt__DeprecatedKt$indexOf$1) r9;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r10 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        ChannelIterator r11 = (ChannelIterator) r0.L$3;
        ReceiveChannel r12 = (ReceiveChannel) r0.L$2;
        Ref$IntRef r4 = (Ref$IntRef) r0.L$1;
        Object r5 = r0.L$0;
        kotlin.n.b(r10);     // Catch: Throwable -> L14
    L26:
        if (((Boolean) r10).booleanValue() == true) goto L28;
        Unit r13 = Unit.a;     // Catch: Throwable -> L14
        j.b(r12, null);
        return kotlin.coroutines.jvm.internal.a.b(-1);
    L28:
        if (Intrinsics.c(r5, r11.next()) == false) goto L32;
        Integer r14 = kotlin.coroutines.jvm.internal.a.b(r4.element);     // Catch: Throwable -> L14
        j.b(r12, null);
        return r14;
    L32:
        r4.element++;     // Catch: Throwable -> L14
        Object r15 = r5;
    L21:
        r0.L$0 = r15;     // Catch: Throwable -> L14
        r0.L$1 = r4;     // Catch: Throwable -> L14
        r0.L$2 = r12;     // Catch: Throwable -> L14
        r0.L$3 = r11;     // Catch: Throwable -> L14
        r0.label = 1;     // Catch: Throwable -> L14
        Object r6 = r11.a(r0);     // Catch: Throwable -> L14
        if (r6 != r2) goto L24;
        return r2;
    L24:
        r5 = r15;
        r10 = r6;
    L14:
        Throwable th = th;
    L45:
        throw th;     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        j.b(r12, th);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r10);
        Ref$IntRef r16 = new Ref$IntRef();
        r12 = r7;
        r11 = r7.iterator();     // Catch: Throwable -> L36
        r4 = r16;
        r15 = r8;
    L36:
        th = move-exception;
        r12 = r7;
        th = th;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$indexOf$1(r9);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0086 -> B:37:0x008a). Please report as a decompilation issue!!! */
    @Deprecated
    public static final /* synthetic */ Object j(ReceiveChannel r7, kotlin.coroutines.c r8) {
        if ((r8 instanceof ChannelsKt__DeprecatedKt$last$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$last$1 r0 = (ChannelsKt__DeprecatedKt$last$1) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L24;
        if (r3 == 1) goto L19;
        if (r3 != 2) goto L18;
        Object r10 = r0.L$2;
        ChannelIterator r4 = (ChannelIterator) r0.L$1;
        ReceiveChannel r5 = (ReceiveChannel) r0.L$0;
        kotlin.n.b(r9);     // Catch: Throwable -> L15
    L38:
        if (((Boolean) r9).booleanValue() == false) goto L42;
        Object r11 = r4.next();     // Catch: Throwable -> L15
        r7 = r5;
    L33:
        r0.L$0 = r7;     // Catch: Throwable -> L46
        r0.L$1 = r4;     // Catch: Throwable -> L46
        r0.L$2 = r11;     // Catch: Throwable -> L46
        r0.label = 2;     // Catch: Throwable -> L46
        Object r6 = r4.a(r0);     // Catch: Throwable -> L46
        if (r6 != r2) goto L36;
        return r2;
    L36:
        r5 = r7;
        r10 = r11;
        r9 = r6;
    L46:
        th = move-exception;
        ReceiveChannel r12 = r7;
        th = th;
    L56:
        throw th;     // Catch: Throwable -> L49
    L49:
        th = move-exception;
        j.b(r12, th);
        throw th;
    L42:
        j.b(r5, null);
        return r10;
    L15:
        th = th;
        r12 = r5;
        goto L56
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        ChannelIterator r13 = (ChannelIterator) r0.L$1;
        r12 = (ReceiveChannel) r0.L$0;
        kotlin.n.b(r9);     // Catch: Throwable -> L22
    L30:
        if (((Boolean) r9).booleanValue() == false) goto L45;
        r11 = r13.next();     // Catch: Throwable -> L22
        ReceiveChannel r14 = r12;
        r4 = r13;
        r7 = r14;
        goto L33
    L45:
        throw new NoSuchElementException("ReceiveChannel is empty.");     // Catch: Throwable -> L22
    L22:
        th = th;
        goto L56
    L24:
        kotlin.n.b(r9);
        ChannelIterator r15 = r7.iterator();     // Catch: Throwable -> L46
        r0.L$0 = r7;     // Catch: Throwable -> L46
        r0.L$1 = r15;     // Catch: Throwable -> L46
        r0.label = 1;     // Catch: Throwable -> L46
        Object r16 = r15.a(r0);     // Catch: Throwable -> L46
        if (r16 != r2) goto L28;
        return r2;
    L28:
        r12 = r7;
        r13 = r15;
        r9 = r16;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$last$1(r8);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0072 -> B:25:0x0075). Please report as a decompilation issue!!! */
    @Deprecated
    public static final /* synthetic */ Object k(ReceiveChannel r8, Object r9, kotlin.coroutines.c r10) {
        if ((r10 instanceof ChannelsKt__DeprecatedKt$lastIndexOf$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$lastIndexOf$1 r0 = (ChannelsKt__DeprecatedKt$lastIndexOf$1) r10;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r11 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        ChannelIterator r12 = (ChannelIterator) r0.L$4;
        ReceiveChannel r13 = (ReceiveChannel) r0.L$3;
        Ref$IntRef r4 = (Ref$IntRef) r0.L$2;
        Ref$IntRef r5 = (Ref$IntRef) r0.L$1;
        Object r6 = r0.L$0;
        kotlin.n.b(r11);     // Catch: Throwable -> L14
    L26:
        if (((Boolean) r11).booleanValue() == true) goto L28;
        Unit r14 = Unit.a;     // Catch: Throwable -> L14
        j.b(r13, null);
        return kotlin.coroutines.jvm.internal.a.b(r5.element);
    L28:
        if (Intrinsics.c(r6, r12.next()) == false) goto L30;
        r5.element = r4.element;     // Catch: Throwable -> L14
    L30:
        r4.element++;     // Catch: Throwable -> L14
        Object r15 = r6;
    L21:
        r0.L$0 = r15;     // Catch: Throwable -> L14
        r0.L$1 = r5;     // Catch: Throwable -> L14
        r0.L$2 = r4;     // Catch: Throwable -> L14
        r0.L$3 = r13;     // Catch: Throwable -> L14
        r0.L$4 = r12;     // Catch: Throwable -> L14
        r0.label = 1;     // Catch: Throwable -> L14
        Object r7 = r12.a(r0);     // Catch: Throwable -> L14
        if (r7 != r2) goto L24;
        return r2;
    L24:
        r6 = r15;
        r11 = r7;
    L14:
        Throwable th = th;
    L40:
        throw th;     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        j.b(r13, th);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r11);
        Ref$IntRef r16 = new Ref$IntRef();
        r16.element = -1;
        r4 = new Ref$IntRef();
        r13 = r8;
        r12 = r8.iterator();     // Catch: Throwable -> L34
        r5 = r16;
        r15 = r9;
    L34:
        th = move-exception;
        r13 = r8;
        th = th;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$lastIndexOf$1(r10);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x008b -> B:39:0x008f). Please report as a decompilation issue!!! */
    @Deprecated
    public static final /* synthetic */ Object l(ReceiveChannel r7, kotlin.coroutines.c r8) {
        if ((r8 instanceof ChannelsKt__DeprecatedKt$lastOrNull$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$lastOrNull$1 r0 = (ChannelsKt__DeprecatedKt$lastOrNull$1) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L24;
        if (r3 == 1) goto L19;
        if (r3 != 2) goto L18;
        Object r10 = r0.L$2;
        ChannelIterator r4 = (ChannelIterator) r0.L$1;
        ReceiveChannel r5 = (ReceiveChannel) r0.L$0;
        kotlin.n.b(r9);     // Catch: Throwable -> L15
    L39:
        if (((Boolean) r9).booleanValue() == false) goto L43;
        Object r11 = r4.next();     // Catch: Throwable -> L15
        r7 = r5;
    L35:
        r0.L$0 = r7;     // Catch: Throwable -> L45
        r0.L$1 = r4;     // Catch: Throwable -> L45
        r0.L$2 = r11;     // Catch: Throwable -> L45
        r0.label = 2;     // Catch: Throwable -> L45
        Object r6 = r4.a(r0);     // Catch: Throwable -> L45
        if (r6 != r2) goto L38;
        return r2;
    L38:
        r5 = r7;
        r10 = r11;
        r9 = r6;
    L45:
        th = move-exception;
        ReceiveChannel r12 = r7;
        th = th;
    L53:
        throw th;     // Catch: Throwable -> L48
    L48:
        th = move-exception;
        j.b(r12, th);
        throw th;
    L43:
        j.b(r5, null);
        return r10;
    L15:
        th = th;
        r12 = r5;
        goto L53
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        ChannelIterator r13 = (ChannelIterator) r0.L$1;
        r12 = (ReceiveChannel) r0.L$0;
        kotlin.n.b(r9);     // Catch: Throwable -> L22
    L30:
        if (((Boolean) r9).booleanValue() == true) goto L33;
        j.b(r12, null);
        return null;
    L33:
        r11 = r13.next();     // Catch: Throwable -> L22
        ReceiveChannel r14 = r12;
        r4 = r13;
        r7 = r14;
    L22:
        th = th;
        goto L53
    L24:
        kotlin.n.b(r9);
        ChannelIterator r15 = r7.iterator();     // Catch: Throwable -> L45
        r0.L$0 = r7;     // Catch: Throwable -> L45
        r0.L$1 = r15;     // Catch: Throwable -> L45
        r0.label = 1;     // Catch: Throwable -> L45
        Object r16 = r15.a(r0);     // Catch: Throwable -> L45
        if (r16 != r2) goto L28;
        return r2;
    L28:
        r12 = r7;
        r13 = r15;
        r9 = r16;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$lastOrNull$1(r8);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a0 -> B:15:0x003d). Please report as a decompilation issue!!! */
    @Deprecated
    public static final /* synthetic */ Object m(ReceiveChannel r8, Comparator r9, kotlin.coroutines.c r10) {
        if ((r10 instanceof ChannelsKt__DeprecatedKt$maxWith$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$maxWith$1 r0 = (ChannelsKt__DeprecatedKt$maxWith$1) r10;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r11 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L25;
        if (r3 == 1) goto L20;
        if (r3 != 2) goto L19;
        Object r12 = r0.L$3;
        ChannelIterator r13 = (ChannelIterator) r0.L$2;
        ReceiveChannel r4 = (ReceiveChannel) r0.L$1;
        Comparator r5 = (Comparator) r0.L$0;
        kotlin.n.b(r11);     // Catch: Throwable -> L16
        ChannelsKt__DeprecatedKt$maxWith$1 r7 = r0;
        Object r6 = r12;
        r8 = r4;
    L15:
        Object r14 = r2;
        ChannelsKt__DeprecatedKt$maxWith$1 r15 = r7;
        if (((Boolean) r11).booleanValue() == false) goto L47;
        Object r16 = r13.next();     // Catch: Throwable -> L49
        if (r5.compare(r6, r16) < 0) goto L46;
        r16 = r6;
    L46:
        r0 = r15;
        r2 = r14;
    L36:
        r0.L$0 = r5;     // Catch: Throwable -> L49
        r0.L$1 = r8;     // Catch: Throwable -> L49
        r0.L$2 = r13;     // Catch: Throwable -> L49
        r0.L$3 = r16;     // Catch: Throwable -> L49
        r0.label = 2;     // Catch: Throwable -> L49
        Object r17 = r13.a(r0);     // Catch: Throwable -> L49
        if (r17 != r2) goto L39;
        return r2;
    L39:
        r7 = r0;
        r6 = r16;
        r11 = r17;
        goto L15
    L47:
        j.b(r8, null);
        return r6;
    L49:
        th = move-exception;
        ReceiveChannel r18 = r8;
        th = th;
    L57:
        throw th;     // Catch: Throwable -> L52
    L52:
        th = move-exception;
        j.b(r18, th);
        throw th;
    L16:
        th = th;
        r18 = r4;
        goto L57
    L19:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L20:
        ChannelIterator r19 = (ChannelIterator) r0.L$2;
        r18 = (ReceiveChannel) r0.L$1;
        Comparator r20 = (Comparator) r0.L$0;
        kotlin.n.b(r11);     // Catch: Throwable -> L23
    L31:
        if (((Boolean) r11).booleanValue() == true) goto L34;
        j.b(r18, null);
        return null;
    L34:
        r16 = r19.next();     // Catch: Throwable -> L23
        r5 = r20;
        ReceiveChannel r21 = r18;
        r13 = r19;
        r8 = r21;
    L23:
        th = th;
        goto L57
    L25:
        kotlin.n.b(r11);
        ChannelIterator r110 = r8.iterator();     // Catch: Throwable -> L49
        r0.L$0 = r9;     // Catch: Throwable -> L49
        r0.L$1 = r8;     // Catch: Throwable -> L49
        r0.L$2 = r110;     // Catch: Throwable -> L49
        r0.label = 1;     // Catch: Throwable -> L49
        Object r22 = r110.a(r0);     // Catch: Throwable -> L49
        if (r22 != r2) goto L29;
        return r2;
    L29:
        r18 = r8;
        r19 = r110;
        r11 = r22;
        r20 = r9;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$maxWith$1(r10);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a0 -> B:15:0x003d). Please report as a decompilation issue!!! */
    @Deprecated
    public static final /* synthetic */ Object n(ReceiveChannel r8, Comparator r9, kotlin.coroutines.c r10) {
        if ((r10 instanceof ChannelsKt__DeprecatedKt$minWith$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$minWith$1 r0 = (ChannelsKt__DeprecatedKt$minWith$1) r10;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r11 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L25;
        if (r3 == 1) goto L20;
        if (r3 != 2) goto L19;
        Object r12 = r0.L$3;
        ChannelIterator r13 = (ChannelIterator) r0.L$2;
        ReceiveChannel r4 = (ReceiveChannel) r0.L$1;
        Comparator r5 = (Comparator) r0.L$0;
        kotlin.n.b(r11);     // Catch: Throwable -> L16
        ChannelsKt__DeprecatedKt$minWith$1 r7 = r0;
        Object r6 = r12;
        r8 = r4;
    L15:
        Object r14 = r2;
        ChannelsKt__DeprecatedKt$minWith$1 r15 = r7;
        if (((Boolean) r11).booleanValue() == false) goto L47;
        Object r16 = r13.next();     // Catch: Throwable -> L49
        if (r5.compare(r6, r16) > 0) goto L46;
        r16 = r6;
    L46:
        r0 = r15;
        r2 = r14;
    L36:
        r0.L$0 = r5;     // Catch: Throwable -> L49
        r0.L$1 = r8;     // Catch: Throwable -> L49
        r0.L$2 = r13;     // Catch: Throwable -> L49
        r0.L$3 = r16;     // Catch: Throwable -> L49
        r0.label = 2;     // Catch: Throwable -> L49
        Object r17 = r13.a(r0);     // Catch: Throwable -> L49
        if (r17 != r2) goto L39;
        return r2;
    L39:
        r7 = r0;
        r6 = r16;
        r11 = r17;
        goto L15
    L47:
        j.b(r8, null);
        return r6;
    L49:
        th = move-exception;
        ReceiveChannel r18 = r8;
        th = th;
    L57:
        throw th;     // Catch: Throwable -> L52
    L52:
        th = move-exception;
        j.b(r18, th);
        throw th;
    L16:
        th = th;
        r18 = r4;
        goto L57
    L19:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L20:
        ChannelIterator r19 = (ChannelIterator) r0.L$2;
        r18 = (ReceiveChannel) r0.L$1;
        Comparator r20 = (Comparator) r0.L$0;
        kotlin.n.b(r11);     // Catch: Throwable -> L23
    L31:
        if (((Boolean) r11).booleanValue() == true) goto L34;
        j.b(r18, null);
        return null;
    L34:
        r16 = r19.next();     // Catch: Throwable -> L23
        r5 = r20;
        ReceiveChannel r21 = r18;
        r13 = r19;
        r8 = r21;
    L23:
        th = th;
        goto L57
    L25:
        kotlin.n.b(r11);
        ChannelIterator r110 = r8.iterator();     // Catch: Throwable -> L49
        r0.L$0 = r9;     // Catch: Throwable -> L49
        r0.L$1 = r8;     // Catch: Throwable -> L49
        r0.L$2 = r110;     // Catch: Throwable -> L49
        r0.label = 1;     // Catch: Throwable -> L49
        Object r22 = r110.a(r0);     // Catch: Throwable -> L49
        if (r22 != r2) goto L29;
        return r2;
    L29:
        r18 = r8;
        r19 = r110;
        r11 = r22;
        r20 = r9;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$minWith$1(r10);
        goto L8
    }

    @Deprecated
    public static final /* synthetic */ Object o(ReceiveChannel r4, kotlin.coroutines.c r5) {
        if ((r5 instanceof ChannelsKt__DeprecatedKt$none$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$none$1 r0 = (ChannelsKt__DeprecatedKt$none$1) r5;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r6 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        boolean r7 = true;
        if (r3 == 0) goto L16;
        if (r3 != 1) goto L15;
        r4 = (ReceiveChannel) r0.L$0;
        kotlin.n.b(r6);     // Catch: Throwable -> L27
    L21:
        if (((Boolean) r6).booleanValue() == false) goto L24;
        r7 = false;
    L24:
        Boolean r8 = kotlin.coroutines.jvm.internal.a.a(r7);     // Catch: Throwable -> L27
        j.b(r4, null);
        return r8;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        kotlin.n.b(r6);
        ChannelIterator r9 = r4.iterator();     // Catch: Throwable -> L27
        r0.L$0 = r4;     // Catch: Throwable -> L27
        r0.label = 1;     // Catch: Throwable -> L27
        r6 = r9.a(r0);     // Catch: Throwable -> L27
        if (r6 != r2) goto L21;
        return r2;
    L27:
        th = move-exception;
        throw th;     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        j.b(r4, th);
        throw th;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$none$1(r5);
        goto L8
    }

    @Deprecated
    public static final /* synthetic */ Object p(ReceiveChannel r6, kotlin.coroutines.c r7) {
        if ((r7 instanceof ChannelsKt__DeprecatedKt$single$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$single$1 r0 = (ChannelsKt__DeprecatedKt$single$1) r7;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L24;
        if (r3 == 1) goto L19;
        if (r3 != 2) goto L18;
        Object r9 = r0.L$1;
        ReceiveChannel r4 = (ReceiveChannel) r0.L$0;
        kotlin.n.b(r8);     // Catch: Throwable -> L15
    L37:
        if (((Boolean) r8).booleanValue() == true) goto L41;
        j.b(r4, null);
        return r9;
    L41:
        throw new IllegalArgumentException("ReceiveChannel has more than one element.");     // Catch: Throwable -> L15
    L15:
        Throwable th = th;
        ReceiveChannel r5 = r4;
    L50:
        throw th;     // Catch: Throwable -> L47
    L47:
        th = move-exception;
        j.b(r5, th);
        throw th;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        ChannelIterator r10 = (ChannelIterator) r0.L$1;
        r5 = (ReceiveChannel) r0.L$0;
        kotlin.n.b(r8);     // Catch: Throwable -> L22
    L30:
        if (((Boolean) r8).booleanValue() == false) goto L43;
        Object r11 = r10.next();     // Catch: Throwable -> L22
        r0.L$0 = r5;     // Catch: Throwable -> L22
        r0.L$1 = r11;     // Catch: Throwable -> L22
        r0.label = 2;     // Catch: Throwable -> L22
        Object r12 = r10.a(r0);     // Catch: Throwable -> L22
        if (r12 != r2) goto L34;
        return r2;
    L34:
        r4 = r5;
        r8 = r12;
        r9 = r11;
        goto L37
    L43:
        throw new NoSuchElementException("ReceiveChannel is empty.");     // Catch: Throwable -> L22
    L22:
        th = th;
        goto L50
    L24:
        kotlin.n.b(r8);
        ChannelIterator r13 = r6.iterator();     // Catch: Throwable -> L44
        r0.L$0 = r6;     // Catch: Throwable -> L44
        r0.L$1 = r13;     // Catch: Throwable -> L44
        r0.label = 1;     // Catch: Throwable -> L44
        Object r14 = r13.a(r0);     // Catch: Throwable -> L44
        if (r14 != r2) goto L28;
        return r2;
    L28:
        r5 = r6;
        r10 = r13;
        r8 = r14;
    L44:
        th = move-exception;
        r5 = r6;
        th = th;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$single$1(r7);
        goto L8
    }

    @Deprecated
    public static final /* synthetic */ Object q(ReceiveChannel r7, kotlin.coroutines.c r8) {
        if ((r8 instanceof ChannelsKt__DeprecatedKt$singleOrNull$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$singleOrNull$1 r0 = (ChannelsKt__DeprecatedKt$singleOrNull$1) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L24;
        if (r3 == 1) goto L19;
        if (r3 != 2) goto L18;
        Object r10 = r0.L$1;
        ReceiveChannel r4 = (ReceiveChannel) r0.L$0;
        kotlin.n.b(r9);     // Catch: Throwable -> L15
    L37:
        boolean r11 = ((Boolean) r9).booleanValue();     // Catch: Throwable -> L15
        j.b(r4, null);
        if (r11 == false) goto L41;
        return null;
    L41:
        return r10;
    L15:
        Throwable th = th;
        ReceiveChannel r5 = r4;
    L52:
        throw th;     // Catch: Throwable -> L45
    L45:
        th = move-exception;
        j.b(r5, th);
        throw th;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        ChannelIterator r12 = (ChannelIterator) r0.L$1;
        r5 = (ReceiveChannel) r0.L$0;
        kotlin.n.b(r9);     // Catch: Throwable -> L22
    L30:
        if (((Boolean) r9).booleanValue() == true) goto L33;
        j.b(r5, null);
        return null;
    L33:
        Object r13 = r12.next();     // Catch: Throwable -> L22
        r0.L$0 = r5;     // Catch: Throwable -> L22
        r0.L$1 = r13;     // Catch: Throwable -> L22
        r0.label = 2;     // Catch: Throwable -> L22
        Object r14 = r12.a(r0);     // Catch: Throwable -> L22
        if (r14 != r2) goto L36;
        return r2;
    L36:
        r4 = r5;
        r9 = r14;
        r10 = r13;
    L22:
        th = th;
        goto L52
    L24:
        kotlin.n.b(r9);
        ChannelIterator r15 = r7.iterator();     // Catch: Throwable -> L42
        r0.L$0 = r7;     // Catch: Throwable -> L42
        r0.L$1 = r15;     // Catch: Throwable -> L42
        r0.label = 1;     // Catch: Throwable -> L42
        Object r6 = r15.a(r0);     // Catch: Throwable -> L42
        if (r6 != r2) goto L28;
        return r2;
    L28:
        r5 = r7;
        r12 = r15;
        r9 = r6;
    L42:
        th = move-exception;
        r5 = r7;
        th = th;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$singleOrNull$1(r8);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlinx.coroutines.channels.o] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r8v0, types: [C extends kotlinx.coroutines.channels.o<? super E>] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object, kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0089 -> B:14:0x0037). Please report as a decompilation issue!!! */
    @PublishedApi
    @Nullable
    public static final <E, C extends o<? super E>> Object r(@NotNull ReceiveChannel<? extends E> r7, @NotNull C r8, @NotNull kotlin.coroutines.c<? super C> r9) {
        if ((r9 instanceof ChannelsKt__DeprecatedKt$toChannel$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$toChannel$1 r0 = (ChannelsKt__DeprecatedKt$toChannel$1) r9;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r10 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L22;
        if (r3 == 1) goto L17;
        if (r3 != 2) goto L16;
        ChannelIterator<? extends E> r11 = (ChannelIterator) r0.L$2;
        boolean r12 = (C) ((ReceiveChannel) r0.L$1);
        o r4 = (o) r0.L$0;
        kotlin.n.b(r10);     // Catch: Throwable -> L20
        ?? r5 = r4;
        ?? r13 = r12;
    L14:
        ChannelIterator<? extends E> r14 = r11;
        r7 = (ReceiveChannel<? extends E>) r13;
        ?? r15 = (C) r5;
    L24:
        r0.L$0 = r15;     // Catch: Throwable -> L37
        r0.L$1 = r7;     // Catch: Throwable -> L37
        r0.L$2 = r14;     // Catch: Throwable -> L37
        r0.label = 1;     // Catch: Throwable -> L37
        Object r6 = r14.a(r0);     // Catch: Throwable -> L37
        if (r6 != r2) goto L27;
        return r2;
    L27:
        ?? r16 = r15;
        boolean r17 = (C) r7;
        r11 = r14;
        r10 = r6;
        ?? r18 = r16;
        r8 = r17;
    L30:
        if (((Boolean) r10).booleanValue() == false) goto L34;
        E r19 = r11.next();     // Catch: Throwable -> L20
        r0.L$0 = r18;     // Catch: Throwable -> L20
        r0.L$1 = (Object) r8;     // Catch: Throwable -> L20
        r0.L$2 = r11;     // Catch: Throwable -> L20
        r0.label = 2;     // Catch: Throwable -> L20
        Object r20 = r18.G(r19, r0);     // Catch: Throwable -> L20
        r5 = r18;
        r13 = r8;
        if (r20 != r2) goto L14;
        return r2;
    L34:
        Unit r21 = Unit.a;     // Catch: Throwable -> L20
        j.b((ReceiveChannel) r8, null);
        return r18;
    L37:
        th = move-exception;
        r8 = r7;
        th = th;
    L47:
        throw th;     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        j.b(r8, th);
        throw th;
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        r11 = (ChannelIterator) r0.L$2;
        boolean r22 = (C) ((ReceiveChannel) r0.L$1);
        o r23 = (o) r0.L$0;
        kotlin.n.b(r10);     // Catch: Throwable -> L20
        r18 = r23;
        r8 = r22;
        goto L30
    L22:
        kotlin.n.b(r10);
        r14 = r7.iterator();     // Catch: Throwable -> L37
        r15 = r8;
    L20:
        th = th;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$toChannel$1(r9);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    @PublishedApi
    @Nullable
    public static final <E, C extends Collection<? super E>> Object s(@NotNull ReceiveChannel<? extends E> r6, @NotNull C r7, @NotNull kotlin.coroutines.c<? super C> r8) {
        if ((r8 instanceof ChannelsKt__DeprecatedKt$toCollection$1) == false) goto L7;
        ChannelsKt__DeprecatedKt$toCollection$1 r0 = (ChannelsKt__DeprecatedKt$toCollection$1) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        ChannelIterator r10 = (ChannelIterator) r0.L$2;
        ReceiveChannel<? extends E> r11 = (ReceiveChannel) r0.L$1;
        Collection r4 = (Collection) r0.L$0;
        kotlin.n.b(r9);     // Catch: Throwable -> L14
        ?? r5 = r4;
    L26:
        if (((Boolean) r9).booleanValue() == false) goto L28;
        r5.add(r10.next());     // Catch: Throwable -> L14
        ?? r12 = r5;
    L21:
        r0.L$0 = r12;     // Catch: Throwable -> L14
        r0.L$1 = r11;     // Catch: Throwable -> L14
        r0.L$2 = r10;     // Catch: Throwable -> L14
        r0.label = 1;     // Catch: Throwable -> L14
        Object r13 = r10.a(r0);     // Catch: Throwable -> L14
        if (r13 != r2) goto L24;
        return r2;
    L24:
        r5 = r12;
        r9 = r13;
        goto L26
    L28:
        Unit r14 = Unit.a;     // Catch: Throwable -> L14
        j.b(r11, null);
        return r5;
    L14:
        Throwable th = th;
    L41:
        throw th;     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        j.b(r11, th);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r9);
        r11 = r6;
        r10 = r6.iterator();     // Catch: Throwable -> L31
        r12 = r7;
    L31:
        th = move-exception;
        r11 = r6;
        th = th;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$toCollection$1(r8);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    @PublishedApi
    @Nullable
    public static final <K, V, M extends Map<? super K, ? super V>> Object t(@NotNull ReceiveChannel<? extends Pair<? extends K, ? extends V>> r6, @NotNull M r7, @NotNull kotlin.coroutines.c<? super M> r8) {
        if ((r8 instanceof ChannelsKt__DeprecatedKt$toMap$2) == false) goto L7;
        ChannelsKt__DeprecatedKt$toMap$2 r0 = (ChannelsKt__DeprecatedKt$toMap$2) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        ChannelIterator r10 = (ChannelIterator) r0.L$2;
        ReceiveChannel<? extends Pair<? extends K, ? extends V>> r11 = (ReceiveChannel) r0.L$1;
        Map r4 = (Map) r0.L$0;
        kotlin.n.b(r9);     // Catch: Throwable -> L14
        ?? r5 = r4;
    L26:
        if (((Boolean) r9).booleanValue() == false) goto L28;
        Pair r12 = (Pair) r10.next();     // Catch: Throwable -> L14
        r5.put(r12.getFirst(), r12.getSecond());     // Catch: Throwable -> L14
        ?? r13 = r5;
    L21:
        r0.L$0 = r13;     // Catch: Throwable -> L14
        r0.L$1 = r11;     // Catch: Throwable -> L14
        r0.L$2 = r10;     // Catch: Throwable -> L14
        r0.label = 1;     // Catch: Throwable -> L14
        Object r14 = r10.a(r0);     // Catch: Throwable -> L14
        if (r14 != r2) goto L24;
        return r2;
    L24:
        r5 = r13;
        r9 = r14;
        goto L26
    L28:
        Unit r15 = Unit.a;     // Catch: Throwable -> L14
        j.b(r11, null);
        return r5;
    L14:
        Throwable th = th;
    L37:
        throw th;     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        j.b(r11, th);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r9);
        r11 = r6;
        r10 = r6.iterator();     // Catch: Throwable -> L31
        r13 = r7;
    L31:
        th = move-exception;
        r11 = r6;
        th = th;
    L7:
        r0 = new ChannelsKt__DeprecatedKt$toMap$2(r8);
        goto L8
    }
}
