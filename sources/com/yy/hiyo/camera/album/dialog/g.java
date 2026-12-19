package com.yy.hiyo.camera.album.dialog;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.views.MyAppCompatCheckbox;
import com.yy.hiyo.camera.album.views.MyCompatRadioButton;
import com.yy.hiyo.camera.album.views.MyTextView;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class g {

    @NotNull
    private final Activity a;

    @NotNull
    private final com.yy.hiyo.camera.album.models.b b;
    private final boolean c;

    @NotNull
    private final Function2<Integer, Boolean, Unit> d;

    @NotNull
    private final com.yy.hiyo.camera.databinding.g e;

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NotNull Activity r9, @NotNull com.yy.hiyo.camera.album.models.b r10, boolean r11, @NotNull Function2<? super Integer, ? super Boolean, Unit> r12) {
        Intrinsics.checkNotNullParameter(r9, "activity");
        Intrinsics.checkNotNullParameter(r10, "fileDirItem");
        Intrinsics.checkNotNullParameter(r12, "callback");
        this.a = r9;
        this.b = r10;
        this.c = r11;
        this.d = r12;
        LayoutInflater r13 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.camera.databinding.g r14 = com.yy.hiyo.camera.databinding.g.c(r13);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r14, "bindingInflate(activity,…ConflictBinding::inflate)");
        this.e = r14;
        if (this.b.w() == false) goto L10;
        int r15 = R.string.folder_already_exists;
    L11:
        MyTextView r16 = r14.i;
        kotlin.jvm.internal.d0 r17 = kotlin.jvm.internal.d0.a;
        String r18 = this.a.getString(r15);
        Intrinsics.checkNotNullExpressionValue(r18, "activity.getString(stringBase)");
        String r19 = String.format(r18, Arrays.copyOf(new Object[]{this.b.o()}, 1));
        Intrinsics.checkNotNullExpressionValue(r19, "format(format, *args)");
        r16.setText(r19);
        r14.b.setChecked(ContextKt.l(this.a).i());
        MyAppCompatCheckbox r110 = r14.b;
        Intrinsics.checkNotNullExpressionValue(r110, "binding.conflictDialogApplyToAll");
        com.yy.hiyo.camera.album.extensions.e0.d(r110, this.c);
        MyCompatRadioButton r111 = r14.f;
        Intrinsics.checkNotNullExpressionValue(r111, "binding.conflictDialogRadioMerge");
        com.yy.hiyo.camera.album.extensions.e0.d(r111, this.b.w());
        int r112 = ContextKt.l(this.a).j();
        if (r112 != 2) goto L14;
        MyCompatRadioButton r113 = r14.g;
    L18:
        Intrinsics.checkNotNullExpressionValue(r113, "when (activity.baseConfi…DialogRadioSkip\n        }");
        r113.setChecked(true);
        androidx.appcompat.app.b r2 = new androidx.appcompat.app.b.a(this.a).setPositiveButton(R.string.ok, new f(this)).setNegativeButton(R.string.cancel, null).create();
        Activity r0 = this.a;
        YYLinearLayout r1 = r14.b();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.root");
        Intrinsics.checkNotNullExpressionValue(r2, "this");
        ActivityKt.V(r0, r1, r2, 0, null, null, 28, null);
        return;
    L14:
        if (r112 == 3) goto L16;
        r113 = r14.h;
        goto L18
    L16:
        r113 = r14.f;
        goto L18
    L10:
        r15 = R.string.file_already_exists;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r20 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r20, "from(context)");
        r14 = com.yy.hiyo.camera.databinding.g.c(r20);
        goto L7
    }

    public static /* synthetic */ void a(g r0, DialogInterface r1, int r2) {
        b(r0, r1, r2);
    }

    private static final void b(g r0, DialogInterface r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c();
    }

    private final void c() {
        int r0 = this.e.c.getCheckedRadioButtonId();
        if (r0 != R.id.conflict_dialog_radio_skip) goto L6;
        int r1 = 1;
    L12:
        boolean r2 = this.e.b.isChecked();
        com.yy.hiyo.camera.album.helpers.c r3 = ContextKt.l(this.a);
        r3.C(r2);
        r3.D(r1);
        this.d.invoke(Integer.valueOf(r1), Boolean.valueOf(r2));
        return;
    L6:
        if (r0 != R.id.conflict_dialog_radio_merge) goto L9;
        r1 = 3;
        goto L12
    L9:
        if (r0 != R.id.conflict_dialog_radio_keep_both) goto L11;
        r1 = 4;
        goto L12
    L11:
        r1 = 2;
        goto L12
    }
}
