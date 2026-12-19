package com.yy.hiyo.camera.album.dialog;

import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.Context_storageKt;
import com.yy.hiyo.camera.album.views.MyEditText;
import com.yy.hiyo.camera.album.views.MyTextView;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class RenameItemDialog {

    @NotNull
    private final BaseSimpleActivity a;

    @NotNull
    private final String b;

    @NotNull
    private final Function1<String, Unit> c;

    @NotNull
    private final com.yy.hiyo.camera.databinding.l d;

    /* JADX WARN: Multi-variable type inference failed */
    public RenameItemDialog(@NotNull BaseSimpleActivity r9, @NotNull String r10, @NotNull Function1<? super String, Unit> r11) {
        Intrinsics.checkNotNullParameter(r9, "activity");
        Intrinsics.checkNotNullParameter(r10, "path");
        Intrinsics.checkNotNullParameter(r11, "callback");
        this.a = r9;
        this.b = r10;
        this.c = r11;
        LayoutInflater r12 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.camera.databinding.l r13 = com.yy.hiyo.camera.databinding.l.c(r12);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(activity,…nameItemBinding::inflate)");
        this.d = r13;
        Ref$BooleanRef r14 = new Ref$BooleanRef();
        String r15 = com.yy.hiyo.camera.album.extensions.c0.o(this.b);
        int r0 = kotlin.text.h.n0(r15, ".", 0, false, 6, null);
        r13.b();
        if (r0 > 0) goto L10;
    L12:
        MyTextView r1 = r13.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.renameItemExtensionLabel");
        com.yy.hiyo.camera.album.extensions.e0.a(r1);
        MyEditText r2 = r13.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.renameItemExtension");
        com.yy.hiyo.camera.album.extensions.e0.a(r2);
    L13:
        r13.d.setText(r15);
        r13.f.setText(Context_storageKt.p(this.a, com.yy.hiyo.camera.album.extensions.c0.s(this.b)));
        androidx.appcompat.app.b r3 = new androidx.appcompat.app.b.a(this.a).setPositiveButton(R.string.ok, null).setNegativeButton(R.string.cancel, null).create();
        BaseSimpleActivity r4 = this.a;
        YYLinearLayout r5 = r13.b();
        Intrinsics.checkNotNullExpressionValue(r5, "binding.root");
        Intrinsics.checkNotNullExpressionValue(r3, "this");
        ActivityKt.V(r4, r5, r3, R.string.rename, null, new RenameItemDialog$2$1(this, r3, r14), 8, null);
        return;
    L10:
        if (new File(this.b).isDirectory() == true) goto L12;
        String r6 = r15.substring(0, r0);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String…ing(startIndex, endIndex)");
        String r16 = r15.substring(r0 + 1);
        Intrinsics.checkNotNullExpressionValue(r16, "this as java.lang.String).substring(startIndex)");
        r13.b.setText(r16);
        r15 = r6;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r17 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r17, "from(context)");
        r13 = com.yy.hiyo.camera.databinding.l.c(r17);
        goto L7
    }

    public static final /* synthetic */ com.yy.hiyo.camera.databinding.l a(RenameItemDialog r0) {
        return r0.d;
    }

    @NotNull
    public final BaseSimpleActivity b() {
        return this.a;
    }

    @NotNull
    public final Function1<String, Unit> c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.b;
    }
}
