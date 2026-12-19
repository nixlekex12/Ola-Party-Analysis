package com.yy.hiyo.camera.album.dialog;

import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.Context_storageKt;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class CreateNewFolderDialog {

    @NotNull
    private final BaseSimpleActivity a;

    @NotNull
    private final String b;

    @NotNull
    private final Function1<String, Unit> c;

    @NotNull
    private final com.yy.hiyo.camera.databinding.e d;

    /* JADX WARN: Multi-variable type inference failed */
    public CreateNewFolderDialog(@NotNull BaseSimpleActivity r9, @NotNull String r10, @NotNull Function1<? super String, Unit> r11) {
        Intrinsics.checkNotNullParameter(r9, "activity");
        Intrinsics.checkNotNullParameter(r10, "path");
        Intrinsics.checkNotNullParameter(r11, "callback");
        this.a = r9;
        this.b = r10;
        this.c = r11;
        LayoutInflater r12 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.camera.databinding.e r13 = com.yy.hiyo.camera.databinding.e.c(r12);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(activity,…ewFolderBinding::inflate)");
        this.d = r13;
        YYLinearLayout r1 = r13.b();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.root");
        r13.c.setText(kotlin.text.h.h1(Context_storageKt.p(this.a, this.b), new char[]{'/'}) + '/');
        androidx.appcompat.app.b r2 = new androidx.appcompat.app.b.a(this.a).setPositiveButton(R.string.ok, null).setNegativeButton(R.string.cancel, null).create();
        BaseSimpleActivity r0 = this.a;
        Intrinsics.checkNotNullExpressionValue(r2, "this");
        ActivityKt.V(r0, r1, r2, R.string.create_new_folder, null, new CreateNewFolderDialog$1$1(this, r2), 8, null);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r14 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r13 = com.yy.hiyo.camera.databinding.e.c(r14);
        goto L7
    }

    public static final /* synthetic */ void a(CreateNewFolderDialog r0, String r1, androidx.appcompat.app.b r2) {
        r0.d(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.camera.databinding.e b(CreateNewFolderDialog r0) {
        return r0.d;
    }

    public static final /* synthetic */ void c(CreateNewFolderDialog r0, androidx.appcompat.app.b r1, String r2) {
        r0.g(r1, r2);
    }

    private final void d(final String r6, final androidx.appcompat.app.b r7) {
    L11:
        e = move-exception;
        ContextKt.e0(this.a, e, 0, 2, null);
        return;
    L4:
        if (Context_storageKt.s(this.a, r6) == false) goto L7;
        this.a.p(r6, new CreateNewFolderDialog$createFolder$1(this, r6, r7));     // Catch: Exception -> L11
    L14:
        return;
    L7:
        if (new File(r6).mkdirs() == false) goto L9;
        g(r7, r6);     // Catch: Exception -> L11
        goto L14
    L9:
        ContextKt.i0(this.a, R.string.unknown_error_occurred, 0, 2, null);     // Catch: Exception -> L11
        goto L14
    }

    private final void g(androidx.appcompat.app.b r5, String r6) {
        this.c.invoke(kotlin.text.h.h1(r6, new char[]{'/'}));
        r5.dismiss();
    }

    @NotNull
    public final BaseSimpleActivity e() {
        return this.a;
    }

    @NotNull
    public final String f() {
        return this.b;
    }
}
