package com.yy.hiyo.camera.album.dialog;

import android.view.View;
import android.widget.Button;
import com.live.party.R;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.views.MyEditText;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
final class RenameItemDialog$2$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Ref$BooleanRef $ignoreClicks;
    final /* synthetic */ androidx.appcompat.app.b $this_apply;
    final /* synthetic */ RenameItemDialog this$0;

    RenameItemDialog$2$1(RenameItemDialog r1, androidx.appcompat.app.b r2, Ref$BooleanRef r3) {
        this.this$0 = r1;
        this.$this_apply = r2;
        this.$ignoreClicks = r3;
        super(0);
    }

    public static /* synthetic */ void a(Ref$BooleanRef r0, RenameItemDialog r1, androidx.appcompat.app.b r2, View r3) {
        invoke$lambda$0(r0, r1, r2, r3);
    }

    private static final void invoke$lambda$0(final Ref$BooleanRef r7, final RenameItemDialog r8, final androidx.appcompat.app.b r9, View r10) {
        Intrinsics.checkNotNullParameter(r7, "$ignoreClicks");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$this_apply");
        if (r7.element == false) goto L5;
        return;
    L5:
        MyEditText r11 = RenameItemDialog.a(r8).d;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.renameItemName");
        String r12 = com.yy.hiyo.camera.album.extensions.v.a(r11);
        MyEditText r0 = RenameItemDialog.a(r8).b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.renameItemExtension");
        String r1 = com.yy.hiyo.camera.album.extensions.v.a(r0);
        if (r12.length() != 0) goto L8;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L14;
        ContextKt.i0(r8.b(), R.string.empty_name, 0, 2, null);
        return;
    L14:
        if (com.yy.hiyo.camera.album.extensions.c0.u(r12) == true) goto L17;
        ContextKt.i0(r8.b(), R.string.invalid_name, 0, 2, null);
        return;
    L17:
        ArrayList r3 = new ArrayList();
        r3.add(r8.d());
        if (r1.length() != 0) goto L20;
        boolean r6 = true;
    L21:
        if (r6 == true) goto L24;
        r12 = r12 + '.' + r1;
    L24:
        if (new File(r8.d()).exists() == true) goto L27;
        BaseSimpleActivity r13 = r8.b();
        kotlin.jvm.internal.d0 r14 = kotlin.jvm.internal.d0.a;
        String r15 = r8.b().getString(R.string.source_file_doesnt_exist);
        Intrinsics.checkNotNullExpressionValue(r15, "activity.getString(R.str…source_file_doesnt_exist)");
        String r16 = String.format(r15, Arrays.copyOf(new Object[]{r8.d()}, 1));
        Intrinsics.checkNotNullExpressionValue(r16, "format(format, *args)");
        ContextKt.j0(r13, r16, 0, 2, null);
        return;
    L27:
        final String r17 = com.yy.hiyo.camera.album.extensions.c0.s(r8.d()) + '/' + r12;
        if (new File(r17).exists() == false) goto L31;
        ContextKt.i0(r8.b(), R.string.name_taken, 0, 2, null);
        return;
    L31:
        r3.add(r17);
        r7.element = true;
        ActivityKt.O(r8.b(), r8.d(), r17, new RenameItemDialog$2$1$1$1(r7, r8, r17, r9));
        return;
    L20:
        r6 = false;
        goto L21
    L8:
        r2 = false;
        goto L10
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        BaseSimpleActivity r0 = this.this$0.b();
        MyEditText r1 = RenameItemDialog.a(this.this$0).d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.renameItemName");
        ActivityKt.b0(r0, r1);
        Button r2 = this.$this_apply.a(-1);
        final Ref$BooleanRef r3 = this.$ignoreClicks;
        final RenameItemDialog r4 = this.this$0;
        final androidx.appcompat.app.b r5 = this.$this_apply;
        r2.setOnClickListener(new v(r3, r4, r5));
    }
}
