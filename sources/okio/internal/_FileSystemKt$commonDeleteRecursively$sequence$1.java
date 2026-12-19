package okio.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.i;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.n;
import kotlin.sequences.j;
import okio.FileSystem;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@DebugMetadata(c = "okio.internal._FileSystemKt$commonDeleteRecursively$sequence$1", f = "-FileSystem.kt", l = {72}, m = "invokeSuspend")
final class _FileSystemKt$commonDeleteRecursively$sequence$1 extends RestrictedSuspendLambda implements Function2<j<? super Path>, c<? super Unit>, Object> {
    final /* synthetic */ Path $fileOrDirectory;
    final /* synthetic */ FileSystem $this_commonDeleteRecursively;
    private /* synthetic */ Object L$0;
    int label;

    _FileSystemKt$commonDeleteRecursively$sequence$1(FileSystem r1, Path r2, c<? super _FileSystemKt$commonDeleteRecursively$sequence$1> r3) {
        this.$this_commonDeleteRecursively = r1;
        this.$fileOrDirectory = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final c<Unit> create(@Nullable Object r4, @NotNull c<?> r5) {
        _FileSystemKt$commonDeleteRecursively$sequence$1 r0 = new _FileSystemKt$commonDeleteRecursively$sequence$1(this.$this_commonDeleteRecursively, this.$fileOrDirectory, r5);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(j<? super Path> r1, c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull j<? super Path> r1, @Nullable c<? super Unit> r2) {
        return ((_FileSystemKt$commonDeleteRecursively$sequence$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r11) {
        Object r0 = a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        n.b(r11);
    L12:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        n.b(r11);
        j r3 = (j) this.L$0;
        FileSystem r4 = this.$this_commonDeleteRecursively;
        i r5 = new i();
        Path r6 = this.$fileOrDirectory;
        this.label = 1;
        if (_FileSystemKt.collectRecursively(r3, r4, r5, r6, false, true, this) != r0) goto L12;
        return r0;
    }
}
