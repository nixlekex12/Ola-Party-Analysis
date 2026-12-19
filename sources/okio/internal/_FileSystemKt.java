package okio.internal;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.i;
import kotlin.collections.r;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.e;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kotlin.sequences.Sequence;
import kotlin.sequences.j;
import kotlin.sequences.k;
import okio.BufferedSink;
import okio.FileMetadata;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class _FileSystemKt {

    /* JADX INFO: renamed from: okio.internal._FileSystemKt$collectRecursively$1, reason: invalid class name */
    @Metadata
    @DebugMetadata(c = "okio.internal._FileSystemKt", f = "-FileSystem.kt", l = {113, 132, 142}, m = "collectRecursively")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(c<? super AnonymousClass1> r1) {
            super(r1);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r8) {
            this.result = r8;
            this.label |= Integer.MIN_VALUE;
            return _FileSystemKt.collectRecursively(null, null, null, null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: okio.internal._FileSystemKt$commonListRecursively$1, reason: invalid class name and case insensitive filesystem */
    @Metadata
    @DebugMetadata(c = "okio.internal._FileSystemKt$commonListRecursively$1", f = "-FileSystem.kt", l = {93}, m = "invokeSuspend")
    static final class C40811 extends RestrictedSuspendLambda implements Function2<j<? super Path>, c<? super Unit>, Object> {
        final /* synthetic */ Path $dir;
        final /* synthetic */ boolean $followSymlinks;
        final /* synthetic */ FileSystem $this_commonListRecursively;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C40811(Path r1, FileSystem r2, boolean r3, c<? super C40811> r4) {
            this.$dir = r1;
            this.$this_commonListRecursively = r2;
            this.$followSymlinks = r3;
            super(2, r4);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final c<Unit> create(@Nullable Object r5, @NotNull c<?> r6) {
            C40811 r0 = new C40811(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, r6);
            r0.L$0 = r5;
            return r0;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(j<? super Path> r1, c<? super Unit> r2) {
            return invoke2(r1, r2);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull j<? super Path> r1, @Nullable c<? super Unit> r2) {
            return ((C40811) create(r1, r2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r13) {
            Object r0 = a.d();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            Iterator<Path> r2 = (Iterator) this.L$2;
            i r3 = (i) this.L$1;
            j r4 = (j) this.L$0;
            n.b(r13);
            i r14 = r3;
            j r10 = r4;
        L10:
            if (r2.hasNext() == false) goto L15;
            Path r6 = r2.next();
            FileSystem r5 = this.$this_commonListRecursively;
            boolean r7 = this.$followSymlinks;
            this.L$0 = r10;
            this.L$1 = r14;
            this.L$2 = r2;
            this.label = 1;
            if (_FileSystemKt.collectRecursively(r10, r5, r14, r6, r7, false, this) != r0) goto L10;
            return r0;
        L15:
            return Unit.a;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            n.b(r13);
            j r15 = (j) this.L$0;
            i r8 = new i();
            r8.addLast(this.$dir);
            r10 = r15;
            r14 = r8;
            r2 = this.$this_commonListRecursively.list(this.$dir).iterator();
            goto L10
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v4, types: [kotlin.sequences.j] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Object, kotlin.sequences.j, kotlin.sequences.j<? super okio.Path>] */
    /* JADX WARN: Type inference failed for: r17v1, types: [kotlin.sequences.j] */
    @Nullable
    public static final Object collectRecursively(@NotNull j<? super Path> r17, @NotNull FileSystem r18, @NotNull i<Path> r19, @NotNull Path r20, boolean r21, boolean r22, @NotNull c<? super Unit> r23) {
        Path r1 = r20;
        boolean r2 = r22;
        if ((r23 instanceof AnonymousClass1) == false) goto L7;
        AnonymousClass1 r4 = (AnonymousClass1) r23;
        int r5 = r4.label;
        if ((r5 & Integer.MIN_VALUE) == 0) goto L7;
        r4.label = r5 - Integer.MIN_VALUE;
    L8:
        Object r3 = r4.result;
        Object r6 = a.d();
        int r7 = r4.label;
        if (r7 == 0) goto L22;
        if (r7 == 1) goto L21;
        if (r7 == 2) goto L16;
        if (r7 != 3) goto L15;
        n.b(r3);
    L68:
        return Unit.a;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        boolean r0 = r4.Z$1;
        boolean r8 = r4.Z$0;
        Iterator<Path> r9 = (Iterator) r4.L$4;
        Path r10 = (Path) r4.L$3;
        i<Path> r11 = (i) r4.L$2;
        FileSystem r12 = (FileSystem) r4.L$1;
        j r13 = (j) r4.L$0;
        n.b(r3);     // Catch: Throwable -> L19
        ?? r14 = r13;
    L48:
        if (r9.hasNext() == false) goto L57;
        Path r15 = r9.next();     // Catch: Throwable -> L19
        if (r0 == false) goto L53;
        boolean r16 = true;
    L54:
        r4.L$0 = r14;     // Catch: Throwable -> L19
        r4.L$1 = r12;     // Catch: Throwable -> L19
        r4.L$2 = r11;     // Catch: Throwable -> L19
        r4.L$3 = r10;     // Catch: Throwable -> L19
        r4.L$4 = r9;     // Catch: Throwable -> L19
        r4.Z$0 = r8;     // Catch: Throwable -> L19
        r4.Z$1 = r0;     // Catch: Throwable -> L19
        r4.label = 2;     // Catch: Throwable -> L19
        if (collectRecursively(r14, r12, r11, r15, r8, r16, r4) != r6) goto L48;
        return r6;
    L53:
        r16 = false;
        goto L54
    L57:
        r11.removeLast();
        r2 = r0;
        r1 = r10;
        ?? r110 = r14;
    L63:
        if (r2 == false) goto L70;
        r4.L$0 = null;
        r4.L$1 = null;
        r4.L$2 = null;
        r4.L$3 = null;
        r4.L$4 = null;
        r4.label = 3;
        if (r110.b(r1, r4) != r6) goto L68;
        return r6;
    L70:
        return Unit.a;
    L19:
        th = th;
    L60:
        r11.removeLast();
        throw th;
    L21:
        boolean r24 = r4.Z$1;
        boolean r25 = r4.Z$0;
        Path r26 = (Path) r4.L$3;
        i<Path> r27 = (i) r4.L$2;
        FileSystem r111 = (FileSystem) r4.L$1;
        j r112 = (j) r4.L$0;
        n.b(r3);
        r2 = r24;
        boolean r28 = r25;
        r1 = r26;
        r110 = r112;
    L29:
        List<Path> r29 = r111.listOrNull(r1);
        if (r29 != null) goto L33;
        r29 = r.m();
    L33:
        if ((!r29.isEmpty()) == false) goto L63;
        Path r113 = r1;
        int r114 = 0;
    L35:
        if (r28 == true) goto L37;
    L41:
        Path r115 = symlinkTarget(r111, r113);
        if (r115 == null) goto L43;
        r114 = r114 + 1;
        r113 = r115;
        goto L35
    L43:
        if (r28 == true) goto L45;
        if (r114 != 0) goto L63;
    L45:
        r27.addLast(r113);
        r14 = r110;
        r12 = r111;
        r11 = r27;
        r10 = r1;
        r8 = r28;
        r0 = r2;
        r9 = r29.iterator();     // Catch: Throwable -> L58
    L58:
        th = th;
        r11 = r27;
        goto L60
    L37:
        if (r27.contains(r113) == false) goto L41;
        throw new IOException("symlink cycle at " + r1);
    L22:
        n.b(r3);
        if (r2 == true) goto L27;
        r4.L$0 = r17;
        FileSystem r30 = r18;
        r4.L$1 = r30;
        r27 = r19;
        r4.L$2 = r27;
        r4.L$3 = r1;
        boolean r116 = r21;
        r4.Z$0 = r116;
        r4.Z$1 = r2;
        r4.label = 1;
        if (r17.b(r1, r4) != r6) goto L28;
        return r6;
    L28:
        r110 = r17;
        r28 = r116;
        r111 = r30;
        goto L29
    L27:
        r30 = r18;
        r27 = r19;
        r116 = r21;
    L7:
        r4 = new AnonymousClass1(r23);
        goto L8
    }

    public static final void commonCopy(@NotNull FileSystem r4, @NotNull Path r5, @NotNull Path r6) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "source");
        Intrinsics.checkNotNullParameter(r6, "target");
        Source r7 = r4.source(r5);
        Throwable r0 = null;
        BufferedSink r8 = Okio.buffer(r4.sink(r6));     // Catch: Throwable -> L18
        Long r1 = Long.valueOf(r8.writeAll(r7));     // Catch: Throwable -> L6
        th = null;
    L8:
        if (r8 != null) goto L36;
    L15:
        if (th != null) goto L17;
        Intrinsics.e(r1);     // Catch: Throwable -> L18
        Long r9 = Long.valueOf(r1.longValue());     // Catch: Throwable -> L18
    L20:
        if (r7 != null) goto L31;
    L27:
        if (r0 != null) goto L30;
        Intrinsics.e(r9);
        return;
    L30:
        throw r0;
    L31:
        r7.close();     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        if (r0 != null) goto L26;
        r0 = th;
        goto L27
    L26:
        e.a(r0, th);
        goto L27
    L17:
        throw th;     // Catch: Throwable -> L18
    L36:
        r8.close();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        if (th != null) goto L14;
        th = th;
        goto L15
    L14:
        e.a(th, th);     // Catch: Throwable -> L18
    L6:
        th = th;
        r1 = null;
    L18:
        th = move-exception;
        r0 = th;
        r9 = null;
        goto L20
    }

    public static final void commonCreateDirectories(@NotNull FileSystem r3, @NotNull Path r4, boolean r5) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "dir");
        i r0 = new i();
        Path r1 = r4;
    L3:
        if (r1 == null) goto L7;
        if (r3.exists(r1) == true) goto L7;
        r0.addFirst(r1);
        r1 = r1.parent();
    L7:
        if (r5 == true) goto L9;
    L13:
        Iterator<E> r6 = r0.iterator();
    L15:
        if (r6.hasNext() == false) goto L17;
        r3.createDirectory((Path) r6.next());
        goto L15
    L17:
        return;
    L9:
        if (r0.isEmpty() == false) goto L13;
        throw new IOException(r4 + " already exist.");
    }

    public static final void commonDeleteRecursively(@NotNull FileSystem r2, @NotNull Path r3, boolean r4) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "fileOrDirectory");
        Iterator r5 = k.b(new _FileSystemKt$commonDeleteRecursively$sequence$1(r2, r3, null)).iterator();
    L4:
        if (r5.hasNext() == false) goto L12;
        Path r0 = (Path) r5.next();
        if (r4 == true) goto L8;
    L10:
        boolean r1 = false;
    L11:
        r2.delete(r0, r1);
        goto L4
    L8:
        if (r5.hasNext() == true) goto L10;
        r1 = true;
        goto L11
    }

    public static final boolean commonExists(@NotNull FileSystem r1, @NotNull Path r2) throws IOException {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        if (r1.metadataOrNull(r2) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public static final Sequence<Path> commonListRecursively(@NotNull FileSystem r2, @NotNull Path r3, boolean r4) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "dir");
        return k.b(new C40811(r3, r2, r4, null));
    }

    @NotNull
    public static final FileMetadata commonMetadata(@NotNull FileSystem r2, @NotNull Path r3) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "path");
        FileMetadata r4 = r2.metadataOrNull(r3);
        if (r4 == null) goto L6;
        return r4;
    L6:
        throw new FileNotFoundException("no such file: " + r3);
    }

    @Nullable
    public static final Path symlinkTarget(@NotNull FileSystem r1, @NotNull Path r2) throws IOException {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        Path r3 = r1.metadata(r2).getSymlinkTarget();
        if (r3 != null) goto L6;
        return null;
    L6:
        Path r4 = r2.parent();
        Intrinsics.e(r4);
        return r4.resolve(r3);
    }
}
