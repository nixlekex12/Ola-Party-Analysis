package com.yy.hiyo.camera.album.dialog;

import android.view.View;
import android.widget.Button;
import com.live.party.R;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.views.MyEditText;
import java.io.File;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes6.dex */
final class SaveAsDialog$2$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Ref$ObjectRef<String> $realPath;
    final /* synthetic */ androidx.appcompat.app.b $this_apply;
    final /* synthetic */ SaveAsDialog this$0;

    SaveAsDialog$2$1(SaveAsDialog r1, androidx.appcompat.app.b r2, Ref$ObjectRef<String> r3) {
        this.this$0 = r1;
        this.$this_apply = r2;
        this.$realPath = r3;
        super(0);
    }

    public static /* synthetic */ void a(SaveAsDialog r0, Ref$ObjectRef r1, androidx.appcompat.app.b r2, View r3) {
        invoke$lambda$0(r0, r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void invoke$lambda$0(final SaveAsDialog r10, Ref$ObjectRef r11, final androidx.appcompat.app.b r12, View r13) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$realPath");
        Intrinsics.checkNotNullParameter(r12, "$this_apply");
        MyEditText r14 = SaveAsDialog.b(r10).c;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.saveAsName");
        String r15 = com.yy.hiyo.camera.album.extensions.v.a(r14);
        MyEditText r0 = SaveAsDialog.b(r10).b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.saveAsExtension");
        String r1 = com.yy.hiyo.camera.album.extensions.v.a(r0);
        if (r15.length() != 0) goto L5;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L12;
        BaseSimpleActivity r16 = r10.c();
        int r17 = R.string.filename_cannot_be_empty;
    L9:
        ContextKt.i0(r16, r17, 0, 2, null);
        return;
    L12:
        if (r1.length() != 0) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L17;
        r16 = r10.c();
        r17 = R.string.extension_cannot_be_empty;
        goto L9
    L17:
        String r18 = r15 + '.' + r1;
        final String r19 = kotlin.text.h.h1((String) r11.element, new char[]{'/'}) + '/' + r18;
        if (com.yy.hiyo.camera.album.extensions.c0.u(r18) == true) goto L21;
        r16 = r10.c();
        r17 = R.string.filename_invalid_characters;
        goto L9
    L21:
        if (new File(r19).exists() == false) goto L23;
        kotlin.jvm.internal.d0 r4 = kotlin.jvm.internal.d0.a;
        String r5 = r10.c().getString(R.string.file_already_exists_overwrite);
        Intrinsics.checkNotNullExpressionValue(r5, "activity.getString(R.str…already_exists_overwrite)");
        String r6 = String.format(r5, Arrays.copyOf(new Object[]{r18}, 1));
        Intrinsics.checkNotNullExpressionValue(r6, "format(format, *args)");
        new b(r10.c(), r6, 0, 0, 0, new SaveAsDialog$2$1$1$1(r10, r19, r12), 28, null);
        return;
    L23:
        r10.d().invoke(r19);
        r12.dismiss();
        return;
    L14:
        r3 = false;
        goto L15
    L5:
        r2 = false;
        goto L7
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        BaseSimpleActivity r0 = this.this$0.c();
        MyEditText r1 = SaveAsDialog.b(this.this$0).c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.saveAsName");
        ActivityKt.b0(r0, r1);
        Button r2 = this.$this_apply.a(-1);
        final SaveAsDialog r3 = this.this$0;
        final Ref$ObjectRef<String> r4 = this.$realPath;
        final androidx.appcompat.app.b r5 = this.$this_apply;
        r2.setOnClickListener(new x(r3, r4, r5));
    }
}
