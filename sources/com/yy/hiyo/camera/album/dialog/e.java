package com.yy.hiyo.camera.album.dialog;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class e {

    @NotNull
    private final Activity a;

    @NotNull
    private final String b;

    @NotNull
    private final Function1<Boolean, Unit> c;

    @NotNull
    private final com.yy.hiyo.camera.databinding.f d;

    @NotNull
    private androidx.appcompat.app.b e;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull Activity r9, @NotNull String r10, @NotNull Function1<? super Boolean, Unit> r11) {
        Intrinsics.checkNotNullParameter(r9, "activity");
        Intrinsics.checkNotNullParameter(r10, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r11, "callback");
        this.a = r9;
        this.b = r10;
        this.c = r11;
        LayoutInflater r12 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.camera.databinding.f r13 = com.yy.hiyo.camera.databinding.f.c(r12);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r13;
        r13.c.setText(this.b);
        androidx.appcompat.app.b r14 = new androidx.appcompat.app.b.a(this.a).setPositiveButton(R.string.yes, new d(this)).setNegativeButton(R.string.no, null).create();
        Intrinsics.checkNotNullExpressionValue(r14, "builder.create()");
        Activity r0 = this.a;
        YYRelativeLayout r1 = r13.b();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.root");
        ActivityKt.V(r0, r1, r14, 0, null, null, 28, null);
        this.e = r14;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r15 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        r13 = com.yy.hiyo.camera.databinding.f.c(r15);
        goto L7
    }

    public static /* synthetic */ void a(e r0, DialogInterface r1, int r2) {
        b(r0, r1, r2);
    }

    private static final void b(e r0, DialogInterface r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c();
    }

    private final void c() {
        this.e.dismiss();
        this.c.invoke(Boolean.valueOf(this.d.b.isChecked()));
    }
}
