package com.yy.hiyo.camera.album.dialog;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.views.MyTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    private final Function0<Unit> a;

    @NotNull
    private androidx.appcompat.app.b b;

    @NotNull
    private final com.yy.hiyo.camera.databinding.i c;

    public b(@NotNull Activity r9, @NotNull String r10, int r11, int r12, int r13, @NotNull Function0<Unit> r14) {
        Intrinsics.checkNotNullParameter(r9, "activity");
        Intrinsics.checkNotNullParameter(r10, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r14, "callback");
        this.a = r14;
        LayoutInflater r15 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.camera.databinding.i r16 = com.yy.hiyo.camera.databinding.i.c(r15);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r16, "bindingInflate(\n        …inding::inflate\n        )");
        this.c = r16;
        MyTextView r0 = r16.b;
        if (r10.length() != 0) goto L10;
        boolean r1 = true;
    L11:
        if (r1 == false) goto L13;
        r10 = r9.getResources().getString(r11);
    L13:
        r0.setText(r10);
        androidx.appcompat.app.b.a r17 = new androidx.appcompat.app.b.a(r9).setPositiveButton(r12, new a(this));
        if (r13 == 0) goto L16;
        r17.setNegativeButton(r13, null);
    L16:
        androidx.appcompat.app.b r18 = r17.create();
        Intrinsics.checkNotNullExpressionValue(r18, "builder.create()");
        MyTextView r2 = r16.b();
        Intrinsics.checkNotNullExpressionValue(r2, "binding.root");
        ActivityKt.V(r9, r2, r18, 0, null, null, 28, null);
        this.b = r18;
        return;
    L10:
        r1 = false;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r19 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r19, "from(context)");
        r16 = com.yy.hiyo.camera.databinding.i.c(r19);
        goto L7
    }

    public /* synthetic */ b(Activity r8, String r9, int r10, int r11, int r12, Function0 r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 2) == 0) goto L5;
        r9 = "";
    L5:
        String r2 = r9;
        if ((r14 & 4) == 0) goto L8;
        int r3 = R.string.proceed_with_deletion;
    L10:
        if ((r14 & 8) == 0) goto L12;
        int r4 = R.string.yes;
    L14:
        if ((r14 & 16) == 0) goto L16;
        int r5 = R.string.no;
    L17:
        this(r8, r2, r3, r4, r5, r13);
        return;
    L16:
        r5 = r12;
        goto L17
    L12:
        r4 = r11;
        goto L14
    L8:
        r3 = r10;
        goto L10
    }

    public static /* synthetic */ void a(b r0, DialogInterface r1, int r2) {
        b(r0, r1, r2);
    }

    private static final void b(b r0, DialogInterface r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c();
    }

    private final void c() {
        this.b.dismiss();
        this.a.invoke();
    }
}
