package com.yy.hiyo.camera.album.extensions;

import android.provider.DocumentsContract;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import java.io.File;
import java.io.FileNotFoundException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ActivityKt$renameFile$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $callback;
    final /* synthetic */ String $newPath;
    final /* synthetic */ String $oldPath;
    final /* synthetic */ BaseSimpleActivity $this_renameFile;

    /* JADX INFO: renamed from: com.yy.hiyo.camera.album.extensions.ActivityKt$renameFile$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $callback;
        final /* synthetic */ String $newPath;
        final /* synthetic */ String $oldPath;
        final /* synthetic */ BaseSimpleActivity $this_renameFile;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(BaseSimpleActivity r1, String r2, String r3, Function1<? super Boolean, Unit> r4) {
            this.$this_renameFile = r1;
            this.$newPath = r2;
            this.$oldPath = r3;
            this.$callback = r4;
            super(0);
        }

        public static /* synthetic */ void a(Function1 r0) {
            invoke$lambda$0(r0);
        }

        private static final void invoke$lambda$0(Function1 r1) {
            if (r1 == null) goto L5;
            r1.invoke(Boolean.TRUE);
            return;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (ContextKt.l(this.$this_renameFile).h() == true) goto L5;
            Context_storageKt.E(this.$this_renameFile, this.$newPath, System.currentTimeMillis());
        L5:
            Context_storageKt.b(this.$this_renameFile, this.$oldPath);
            BaseSimpleActivity r0 = this.$this_renameFile;
            final Function1<Boolean, Unit> r1 = this.$callback;
            r0.runOnUiThread(new l(r1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    ActivityKt$renameFile$1(BaseSimpleActivity r1, String r2, String r3, Function1<? super Boolean, Unit> r4) {
        this.$this_renameFile = r1;
        this.$oldPath = r2;
        this.$newPath = r3;
        this.$callback = r4;
        super(1);
    }

    public static /* synthetic */ void a(Function1 r0) {
        invoke$lambda$0(r0);
    }

    public static /* synthetic */ void b(Function1 r0) {
        invoke$lambda$1(r0);
    }

    private static final void invoke$lambda$0(Function1 r1) {
        if (r1 == null) goto L5;
        r1.invoke(Boolean.FALSE);
        return;
    }

    private static final void invoke$lambda$1(Function1 r1) {
        if (r1 == null) goto L5;
        r1.invoke(Boolean.FALSE);
        return;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r9) {
        androidx.documentfile.provider.a r10 = Context_storageKt.k(this.$this_renameFile, this.$oldPath);
        if (r10 != null) goto L5;
    L14:
        BaseSimpleActivity r11 = this.$this_renameFile;
        final Function1<Boolean, Unit> r0 = this.$callback;
        r11.runOnUiThread(new j(r0));
        return;
    L5:
        if (new File(this.$oldPath).isDirectory() != r10.i()) goto L14;
        DocumentsContract.renameDocument(this.$this_renameFile.getApplicationContext().getContentResolver(), r10.h(), c0.o(this.$newPath));     // Catch: FileNotFoundException -> L16 Exception -> L11
    L11:
        e = move-exception;
        ContextKt.e0(this.$this_renameFile, e, 0, 2, null);
        BaseSimpleActivity r12 = this.$this_renameFile;
        final Function1<Boolean, Unit> r1 = this.$callback;
        r12.runOnUiThread(new k(r1));
        return;
    L9:
        Context_storageKt.D(this.$this_renameFile, this.$oldPath, this.$newPath);     // Catch: Exception -> L11
        Context_storageKt.t(this.$this_renameFile, kotlin.collections.r.g(new String[]{this.$oldPath, this.$newPath}), new AnonymousClass2(this.$this_renameFile, this.$newPath, this.$oldPath, this.$callback));     // Catch: Exception -> L11
    }
}
