package com.yy.hiyo.camera.album.dialog;

import android.view.View;
import android.widget.Button;
import com.live.party.R;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.views.MyEditText;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class CreateNewFolderDialog$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ androidx.appcompat.app.b $this_apply;
    final /* synthetic */ CreateNewFolderDialog this$0;

    CreateNewFolderDialog$1$1(CreateNewFolderDialog r1, androidx.appcompat.app.b r2) {
        this.this$0 = r1;
        this.$this_apply = r2;
        super(0);
    }

    public static /* synthetic */ void a(CreateNewFolderDialog r0, androidx.appcompat.app.b r1, View r2) {
        invoke$lambda$0(r0, r1, r2);
    }

    private static final void invoke$lambda$0(CreateNewFolderDialog r5, androidx.appcompat.app.b r6, View r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$this_apply");
        MyEditText r8 = CreateNewFolderDialog.b(r5).b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.folderName");
        String r9 = com.yy.hiyo.camera.album.extensions.v.a(r8);
        if (r9.length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L11;
        BaseSimpleActivity r10 = r5.e();
        int r11 = R.string.empty_name;
    L9:
        ContextKt.i0(r10, r11, 0, 2, null);
        return;
    L11:
        if (com.yy.hiyo.camera.album.extensions.c0.u(r9) == true) goto L13;
        r10 = r5.e();
        r11 = R.string.invalid_name;
        goto L9
    L13:
        if (new File(r5.f(), r9).exists() == false) goto L16;
        ContextKt.i0(r5.e(), R.string.name_taken, 0, 2, null);
        return;
    L16:
        CreateNewFolderDialog.a(r5, r5.f() + '/' + r9, r6);
        return;
    L5:
        r0 = false;
        goto L7
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        BaseSimpleActivity r0 = this.this$0.e();
        MyEditText r1 = CreateNewFolderDialog.b(this.this$0).b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.folderName");
        ActivityKt.b0(r0, r1);
        Button r2 = this.$this_apply.a(-1);
        final CreateNewFolderDialog r3 = this.this$0;
        final androidx.appcompat.app.b r4 = this.$this_apply;
        r2.setOnClickListener(new c(r3, r4));
    }
}
