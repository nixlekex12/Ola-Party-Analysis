package kotlin.io.path;

import java.nio.file.FileSystemLoopException;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlin.io.path.PathTreeWalk$dfsIterator$1", f = "PathTreeWalk.kt", l = {184, 190, 199, 205}, m = "invokeSuspend")
@SourceDebugExtension
final class PathTreeWalk$dfsIterator$1 extends RestrictedSuspendLambda implements Function2<kotlin.sequences.j<? super Path>, kotlin.coroutines.c<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ PathTreeWalk this$0;

    PathTreeWalk$dfsIterator$1(PathTreeWalk r1, kotlin.coroutines.c<? super PathTreeWalk$dfsIterator$1> r2) {
        this.this$0 = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        PathTreeWalk$dfsIterator$1 r0 = new PathTreeWalk$dfsIterator$1(this.this$0, r4);
        r0.L$0 = r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlin.sequences.j<? super Path> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlin.sequences.j<? super Path> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((PathTreeWalk$dfsIterator$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x01cd -> B:36:0x0140). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x01cf -> B:36:0x0140). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r19) {
        Object r1 = kotlin.coroutines.intrinsics.a.d();
        int r2 = this.label;
        if (r2 == 0) goto L13;
        if (r2 == 1) goto L12;
        if (r2 == 2) goto L8;
        if (r2 == 3) goto L11;
        if (r2 == 4) goto L8;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        Path r3 = (Path) this.L$5;
        PathTreeWalk r6 = (PathTreeWalk) this.L$4;
        o r9 = (o) this.L$3;
        g r10 = (g) this.L$2;
        kotlin.collections.i r11 = (kotlin.collections.i) this.L$1;
        kotlin.sequences.j r12 = (kotlin.sequences.j) this.L$0;
        kotlin.n.b(r19);
        kotlin.sequences.j r13 = r12;
        kotlin.collections.i r14 = r11;
        g r15 = r10;
        PathTreeWalk$dfsIterator$1 r16 = this;
    L50:
        kotlin.sequences.j r17 = r13;
        Path r18 = r3;
        g r4 = r15;
        o r110 = r9;
        kotlin.sequences.j r20 = r17;
        kotlin.collections.i r111 = r14;
        PathTreeWalk r112 = r6;
        kotlin.collections.i r7 = r111;
    L51:
        LinkOption[] r113 = PathTreeWalk.d(r112);
        LinkOption[] r114 = (LinkOption[]) Arrays.copyOf(r113, r113.length);
        if (b.a(r18, (LinkOption[]) Arrays.copyOf(r114, r114.length)) == false) goto L37;
        r110.e(r4.b(r110).iterator());
        r7.addLast(r110);
    L37:
        if ((!r7.isEmpty()) == false) goto L63;
        Iterator<o> r115 = ((o) r7.last()).a();
        Intrinsics.e(r115);
        if (r115.hasNext() == true) goto L40;
        r7.removeLast();
        goto L37
    L40:
        r110 = r115.next();
        r112 = r16.this$0;
        r18 = r110.d();
        LinkOption[] r116 = PathTreeWalk.d(r112);
        LinkOption[] r117 = (LinkOption[]) Arrays.copyOf(r116, r116.length);
        if (b.a(r18, (LinkOption[]) Arrays.copyOf(r117, r117.length)) == true) goto L43;
        if (y.a(r18, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1)) == false) goto L37;
        r16.L$0 = r20;
        r16.L$1 = r7;
        r16.L$2 = r4;
        r16.L$3 = null;
        r16.L$4 = null;
        r16.L$5 = null;
        r16.label = 4;
        if (r20.b(r18, r16) != r1) goto L37;
        return r1;
    L43:
        if (b0.a(r110) == true) goto L55;
        if (PathTreeWalk.c(r112) == false) goto L51;
        r16.L$0 = r20;
        r16.L$1 = r7;
        r16.L$2 = r4;
        r16.L$3 = r110;
        r16.L$4 = r112;
        r16.L$5 = r18;
        r16.label = 3;
        if (r20.b(r18, r16) != r1) goto L49;
        return r1;
    L49:
        r15 = r4;
        r3 = r18;
        r13 = r20;
        r9 = r110;
        r14 = r7;
        r6 = r112;
        goto L50
    L55:
        throw new FileSystemLoopException(r18.toString());
    L63:
        return Unit.a;
    L8:
        r4 = (g) this.L$2;
        r7 = (kotlin.collections.i) this.L$1;
        r20 = (kotlin.sequences.j) this.L$0;
        kotlin.n.b(r19);
    L35:
        r16 = this;
        goto L37
    L12:
        Path r5 = (Path) this.L$5;
        PathTreeWalk r8 = (PathTreeWalk) this.L$4;
        o r21 = (o) this.L$3;
        g r118 = (g) this.L$2;
        kotlin.collections.i r119 = (kotlin.collections.i) this.L$1;
        kotlin.sequences.j r120 = (kotlin.sequences.j) this.L$0;
        kotlin.n.b(r19);
    L23:
        Path r121 = r5;
        kotlin.collections.i r22 = r119;
        o r122 = r21;
        r20 = r120;
        PathTreeWalk r123 = r8;
    L24:
        LinkOption[] r23 = PathTreeWalk.d(r123);
        LinkOption[] r24 = (LinkOption[]) Arrays.copyOf(r23, r23.length);
        if (b.a(r121, (LinkOption[]) Arrays.copyOf(r24, r24.length)) == false) goto L34;
        r122.e(r118.b(r122).iterator());
        r22.addLast(r122);
    L34:
        r7 = r22;
        r4 = r118;
        goto L35
    L13:
        kotlin.n.b(r19);
        r20 = (kotlin.sequences.j) this.L$0;
        r22 = new kotlin.collections.i();
        r118 = new g(PathTreeWalk.b(this.this$0));
        r122 = new o(PathTreeWalk.e(this.this$0), b0.b(PathTreeWalk.e(this.this$0), PathTreeWalk.d(this.this$0)), null);
        r123 = this.this$0;
        r121 = r122.d();
        LinkOption[] r124 = PathTreeWalk.d(r123);
        LinkOption[] r125 = (LinkOption[]) Arrays.copyOf(r124, r124.length);
        if (b.a(r121, (LinkOption[]) Arrays.copyOf(r125, r125.length)) == false) goto L30;
        if (b0.a(r122) == true) goto L28;
        if (PathTreeWalk.c(r123) == false) goto L24;
        this.L$0 = r20;
        this.L$1 = r22;
        this.L$2 = r118;
        this.L$3 = r122;
        this.L$4 = r123;
        this.L$5 = r121;
        this.label = 1;
        if (r20.b(r121, this) != r1) goto L22;
        return r1;
    L22:
        r8 = r123;
        r120 = r20;
        r21 = r122;
        r119 = r22;
        r5 = r121;
        goto L23
    L28:
        throw new FileSystemLoopException(r121.toString());
    L30:
        if (y.a(r121, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1)) == false) goto L34;
        this.L$0 = r20;
        this.L$1 = r22;
        this.L$2 = r118;
        this.label = 2;
        if (r20.b(r121, this) != r1) goto L34;
        return r1;
    }
}
