package kotlin.io.path;

import java.nio.file.FileSystemLoopException;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlin.io.path.PathTreeWalk$bfsIterator$1", f = "PathTreeWalk.kt", l = {184, 190}, m = "invokeSuspend")
@SourceDebugExtension
final class PathTreeWalk$bfsIterator$1 extends RestrictedSuspendLambda implements Function2<kotlin.sequences.j<? super Path>, kotlin.coroutines.c<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ PathTreeWalk this$0;

    PathTreeWalk$bfsIterator$1(PathTreeWalk r1, kotlin.coroutines.c<? super PathTreeWalk$bfsIterator$1> r2) {
        this.this$0 = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        PathTreeWalk$bfsIterator$1 r0 = new PathTreeWalk$bfsIterator$1(this.this$0, r4);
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
        return ((PathTreeWalk$bfsIterator$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00f2 -> B:11:0x0080). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f4 -> B:11:0x0080). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r15) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        g r2 = (g) this.L$2;
        kotlin.collections.i r5 = (kotlin.collections.i) this.L$1;
        kotlin.sequences.j r6 = (kotlin.sequences.j) this.L$0;
        kotlin.n.b(r15);
        PathTreeWalk$bfsIterator$1 r16 = this;
    L12:
        if ((!r5.isEmpty()) == false) goto L35;
        o r7 = (o) r5.removeFirst();
        PathTreeWalk r8 = r16.this$0;
        Path r9 = r7.d();
        LinkOption[] r10 = PathTreeWalk.d(r8);
        LinkOption[] r11 = (LinkOption[]) Arrays.copyOf(r10, r10.length);
        if (b.a(r9, (LinkOption[]) Arrays.copyOf(r11, r11.length)) == true) goto L16;
        if (y.a(r9, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1)) == false) goto L12;
        r16.L$0 = r6;
        r16.L$1 = r5;
        r16.L$2 = r2;
        r16.L$3 = null;
        r16.L$4 = null;
        r16.L$5 = null;
        r16.label = 2;
        if (r6.b(r9, r16) != r0) goto L12;
        return r0;
    L16:
        if (b0.a(r7) == true) goto L28;
        if (PathTreeWalk.c(r8) == false) goto L24;
        r16.L$0 = r6;
        r16.L$1 = r5;
        r16.L$2 = r2;
        r16.L$3 = r7;
        r16.L$4 = r8;
        r16.L$5 = r9;
        r16.label = 1;
        if (r6.b(r9, r16) != r0) goto L22;
        return r0;
    L22:
        g r12 = r2;
        Path r3 = r9;
        kotlin.sequences.j r13 = r6;
        o r14 = r7;
        kotlin.collections.i r17 = r5;
        PathTreeWalk r18 = r8;
    L23:
        kotlin.sequences.j r19 = r13;
        r9 = r3;
        r2 = r12;
        r7 = r14;
        r6 = r19;
        kotlin.collections.i r110 = r17;
        r8 = r18;
        r5 = r110;
    L24:
        LinkOption[] r20 = PathTreeWalk.d(r8);
        LinkOption[] r21 = (LinkOption[]) Arrays.copyOf(r20, r20.length);
        if (b.a(r9, (LinkOption[]) Arrays.copyOf(r21, r21.length)) == false) goto L12;
        r5.addAll(r2.b(r7));
        goto L12
    L28:
        throw new FileSystemLoopException(r9.toString());
    L35:
        return Unit.a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        r3 = (Path) this.L$5;
        r18 = (PathTreeWalk) this.L$4;
        r14 = (o) this.L$3;
        r12 = (g) this.L$2;
        r17 = (kotlin.collections.i) this.L$1;
        r13 = (kotlin.sequences.j) this.L$0;
        kotlin.n.b(r15);
        r16 = this;
        goto L23
    L10:
        kotlin.n.b(r15);
        kotlin.sequences.j r111 = (kotlin.sequences.j) this.L$0;
        kotlin.collections.i r4 = new kotlin.collections.i();
        g r22 = new g(PathTreeWalk.b(this.this$0));
        r4.addLast(new o(PathTreeWalk.e(this.this$0), b0.b(PathTreeWalk.e(this.this$0), PathTreeWalk.d(this.this$0)), null));
        r6 = r111;
        r16 = this;
        r5 = r4;
        r2 = r22;
        goto L12
    }
}
