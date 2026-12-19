package kotlin.io.path;

import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5 extends Lambda implements Function1<m, Unit> {
    final /* synthetic */ kotlin.jvm.functions.n<a, Path, Path, CopyActionResult> $copyAction;
    final /* synthetic */ kotlin.jvm.functions.n<Path, Path, Exception, OnErrorResult> $onError;
    final /* synthetic */ Path $target;
    final /* synthetic */ Path $this_copyToRecursively;

    /* JADX INFO: renamed from: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<Path, BasicFileAttributes, FileVisitResult> {
        final /* synthetic */ kotlin.jvm.functions.n<a, Path, Path, CopyActionResult> $copyAction;
        final /* synthetic */ kotlin.jvm.functions.n<Path, Path, Exception, OnErrorResult> $onError;
        final /* synthetic */ Path $target;
        final /* synthetic */ Path $this_copyToRecursively;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(kotlin.jvm.functions.n<? super a, ? super Path, ? super Path, ? extends CopyActionResult> r7, Path r8, Path r9, kotlin.jvm.functions.n<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> r10) {
            this.$copyAction = r7;
            this.$this_copyToRecursively = r8;
            this.$target = r9;
            this.$onError = r10;
            super(2, Intrinsics.a.class, "copy", "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ FileVisitResult invoke(Path r1, BasicFileAttributes r2) {
            return invoke2(r1, r2);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final FileVisitResult invoke2(@NotNull Path r8, @NotNull BasicFileAttributes r9) {
            Intrinsics.checkNotNullParameter(r8, "p0");
            Intrinsics.checkNotNullParameter(r9, "p1");
            return o0.a(this.$copyAction, this.$this_copyToRecursively, this.$target, this.$onError, r8, r9);
        }
    }

    /* JADX INFO: renamed from: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<Path, BasicFileAttributes, FileVisitResult> {
        final /* synthetic */ kotlin.jvm.functions.n<a, Path, Path, CopyActionResult> $copyAction;
        final /* synthetic */ kotlin.jvm.functions.n<Path, Path, Exception, OnErrorResult> $onError;
        final /* synthetic */ Path $target;
        final /* synthetic */ Path $this_copyToRecursively;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(kotlin.jvm.functions.n<? super a, ? super Path, ? super Path, ? extends CopyActionResult> r7, Path r8, Path r9, kotlin.jvm.functions.n<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> r10) {
            this.$copyAction = r7;
            this.$this_copyToRecursively = r8;
            this.$target = r9;
            this.$onError = r10;
            super(2, Intrinsics.a.class, "copy", "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ FileVisitResult invoke(Path r1, BasicFileAttributes r2) {
            return invoke2(r1, r2);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final FileVisitResult invoke2(@NotNull Path r8, @NotNull BasicFileAttributes r9) {
            Intrinsics.checkNotNullParameter(r8, "p0");
            Intrinsics.checkNotNullParameter(r9, "p1");
            return o0.a(this.$copyAction, this.$this_copyToRecursively, this.$target, this.$onError, r8, r9);
        }
    }

    /* JADX INFO: renamed from: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$3, reason: invalid class name */
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2<Path, Exception, FileVisitResult> {
        final /* synthetic */ kotlin.jvm.functions.n<Path, Path, Exception, OnErrorResult> $onError;
        final /* synthetic */ Path $target;
        final /* synthetic */ Path $this_copyToRecursively;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(kotlin.jvm.functions.n<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> r7, Path r8, Path r9) {
            this.$onError = r7;
            this.$this_copyToRecursively = r8;
            this.$target = r9;
            super(2, Intrinsics.a.class, "error", "copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/nio/file/FileVisitResult;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ FileVisitResult invoke(Path r1, Exception r2) {
            return invoke2(r1, r2);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final FileVisitResult invoke2(@NotNull Path r4, @NotNull Exception r5) {
            Intrinsics.checkNotNullParameter(r4, "p0");
            Intrinsics.checkNotNullParameter(r5, "p1");
            return o0.b(this.$onError, this.$this_copyToRecursively, this.$target, r4, r5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5(kotlin.jvm.functions.n<? super a, ? super Path, ? super Path, ? extends CopyActionResult> r1, Path r2, Path r3, kotlin.jvm.functions.n<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> r4) {
        this.$copyAction = r1;
        this.$this_copyToRecursively = r2;
        this.$target = r3;
        this.$onError = r4;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(m r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull m r6) {
        Intrinsics.checkNotNullParameter(r6, "$this$visitFileTree");
        r6.c(new AnonymousClass1(this.$copyAction, this.$this_copyToRecursively, this.$target, this.$onError));
        r6.b(new AnonymousClass2(this.$copyAction, this.$this_copyToRecursively, this.$target, this.$onError));
        r6.d(new AnonymousClass3(this.$onError, this.$this_copyToRecursively, this.$target));
        final kotlin.jvm.functions.n<Path, Path, Exception, OnErrorResult> r1 = this.$onError;
        final Path r2 = this.$this_copyToRecursively;
        final Path r3 = this.$target;
        r6.a(new AnonymousClass4(r1, r2, r3));
    }
}
