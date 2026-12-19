package com.yy.hiyo.camera.album.dialog;

import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.Context_storageKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SaveAsDialog {

    @NotNull
    private final BaseSimpleActivity a;

    @NotNull
    private final String b;
    private final boolean c;

    @NotNull
    private final Function1<String, Unit> d;

    @NotNull
    private final com.yy.hiyo.camera.databinding.m e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [T, java.lang.String] */
    public SaveAsDialog(@NotNull BaseSimpleActivity r11, @NotNull String r12, boolean r13, @NotNull Function1<? super String, Unit> r14) {
        Intrinsics.checkNotNullParameter(r11, "activity");
        Intrinsics.checkNotNullParameter(r12, "path");
        Intrinsics.checkNotNullParameter(r14, "callback");
        this.a = r11;
        this.b = r12;
        this.c = r13;
        this.d = r14;
        LayoutInflater r15 = LayoutInflater.from(r11);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");     // Catch: Exception -> L5
        final com.yy.hiyo.camera.databinding.m r16 = com.yy.hiyo.camera.databinding.m.c(r15);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r16, "bindingInflate(activity,…ogSaveAsBinding::inflate)");
        this.e = r16;
        final Ref$ObjectRef r17 = new Ref$ObjectRef();
        r17.element = com.yy.hiyo.camera.album.extensions.c0.s(this.b);
        r16.d.setText(kotlin.text.h.h1(Context_storageKt.p(this.a, (String) r17.element), new char[]{'/'}) + '/');
        String r18 = com.yy.hiyo.camera.album.extensions.c0.o(this.b);
        int r19 = kotlin.text.h.n0(r18, ".", 0, false, 6, null);
        if (r19 <= 0) goto L11;
        String r0 = r18.substring(0, r19);
        Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String…ing(startIndex, endIndex)");
        String r110 = r18.substring(r19 + 1);
        Intrinsics.checkNotNullExpressionValue(r110, "this as java.lang.String).substring(startIndex)");
        r16.b.setText(r110);
        r18 = r0;
    L11:
        if (this.c == false) goto L13;
        r18 = r18 + "_1";
    L13:
        r16.c.setText(r18);
        r16.d.setOnClickListener(new w(this, r17, r16));
        androidx.appcompat.app.b r2 = new androidx.appcompat.app.b.a(this.a).setPositiveButton(R.string.ok, null).setNegativeButton(R.string.cancel, null).create();
        BaseSimpleActivity r1 = this.a;
        YYLinearLayout r3 = r16.b();
        Intrinsics.checkNotNullExpressionValue(r3, "binding.root");
        Intrinsics.checkNotNullExpressionValue(r2, "this");
        ActivityKt.V(r1, r3, r2, R.string.save_as, null, new SaveAsDialog$2$1(this, r2, r17), 8, null);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r111 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r111, "from(context)");
        r16 = com.yy.hiyo.camera.databinding.m.c(r111);
        goto L7
    }

    public static /* synthetic */ void a(SaveAsDialog r0, Ref$ObjectRef r1, com.yy.hiyo.camera.databinding.m r2, View r3) {
        e(r0, r1, r2, r3);
    }

    public static final /* synthetic */ com.yy.hiyo.camera.databinding.m b(SaveAsDialog r0) {
        return r0.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void e(final SaveAsDialog r8, final Ref$ObjectRef r9, final com.yy.hiyo.camera.databinding.m r10, View r11) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$realPath");
        Intrinsics.checkNotNullParameter(r10, "$this_apply");
        new FilePickerDialog(r8.a, (String) r9.element, false, false, true, true, new SaveAsDialog$1$1$1(r10, r8, r9));
    }

    @NotNull
    public final BaseSimpleActivity c() {
        return this.a;
    }

    @NotNull
    public final Function1<String, Unit> d() {
        return this.d;
    }
}
