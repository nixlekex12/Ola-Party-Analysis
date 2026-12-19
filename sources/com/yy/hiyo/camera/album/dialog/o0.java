package com.yy.hiyo.camera.album.dialog;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 {
    private final boolean a;

    @NotNull
    private final Function0<Unit> b;

    @NotNull
    private final YYImageView c;

    @NotNull
    private final YYImageView d;

    @NotNull
    private final YYImageView e;

    @NotNull
    private androidx.appcompat.app.b f;

    public o0(@NotNull Activity r11, boolean r12, @NotNull Function0<Unit> r13) {
        Intrinsics.checkNotNullParameter(r11, "activity");
        Intrinsics.checkNotNullParameter(r13, "callback");
        this.a = r12;
        this.b = r13;
        if (r12 == false) goto L5;
        int r14 = R.layout.dialog_write_permission_otg;
    L6:
        View r3 = r11.getLayoutInflater().inflate(r14, null);
        View r15 = r3.findViewById(R.id.write_permissions_dialog_otg_image);
        Intrinsics.checkNotNullExpressionValue(r15, "view.findViewById(R.id.w…issions_dialog_otg_image)");
        YYImageView r16 = (YYImageView) r15;
        this.c = r16;
        View r0 = r3.findViewById(R.id.write_permissions_dialog_image);
        Intrinsics.checkNotNullExpressionValue(r0, "view.findViewById(R.id.w…permissions_dialog_image)");
        YYImageView r1 = (YYImageView) r0;
        this.d = r1;
        View r2 = r3.findViewById(R.id.write_permissions_dialog_image_sd);
        Intrinsics.checkNotNullExpressionValue(r2, "view.findViewById(R.id.w…missions_dialog_image_sd)");
        YYImageView r4 = (YYImageView) r2;
        this.e = r4;
        com.bumptech.glide.i r5 = com.bumptech.glide.c.w(r11);
        Intrinsics.checkNotNullExpressionValue(r5, "with(activity)");
        com.bumptech.glide.load.resource.drawable.c r6 = com.bumptech.glide.load.resource.drawable.c.j();
        Intrinsics.checkNotNullExpressionValue(r6, "withCrossFade()");
        if (r12 == false) goto L9;
        r5.u(Integer.valueOf(R.drawable.img_write_storage_otg)).S0(r6).D0(r16);
    L10:
        androidx.appcompat.app.b r17 = new androidx.appcompat.app.b.a(r11).setPositiveButton(R.string.ok, new m0(this)).setOnCancelListener(new n0()).create();
        Intrinsics.checkNotNullExpressionValue(r17, "Builder(activity)\n      …l }\n            .create()");
        Intrinsics.checkNotNullExpressionValue(r3, "view");
        ActivityKt.V(r11, r3, r17, R.string.confirm_storage_access_title, null, null, 24, null);
        this.f = r17;
        return;
    L9:
        r5.u(Integer.valueOf(R.drawable.img_write_storage)).S0(r6).D0(r1);
        r5.u(Integer.valueOf(R.drawable.img_write_storage_sd)).S0(r6).D0(r4);
        goto L10
    L5:
        r14 = R.layout.dialog_write_permission;
        goto L6
    }

    public static /* synthetic */ void a(o0 r0, DialogInterface r1, int r2) {
        c(r0, r1, r2);
    }

    public static /* synthetic */ void b(DialogInterface r0) {
        d(r0);
    }

    private static final void c(o0 r0, DialogInterface r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.e();
    }

    private static final void d(DialogInterface r1) {
        BaseSimpleActivity.p.a(null);
    }

    private final void e() {
        this.f.dismiss();
        this.b.invoke();
    }
}
