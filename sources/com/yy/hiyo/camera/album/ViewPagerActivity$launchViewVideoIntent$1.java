package com.yy.hiyo.camera.album;

import android.content.Intent;
import android.net.Uri;
import com.live.party.R;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ViewPagerActivity$launchViewVideoIntent$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $path;
    final /* synthetic */ ViewPagerActivity this$0;

    ViewPagerActivity$launchViewVideoIntent$1(ViewPagerActivity r1, String r2) {
        this.this$0 = r1;
        this.$path = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Uri r0 = ActivityKt.A(this.this$0, this.$path, "com.live.party");
        if (r0 != null) goto L5;
        return;
    L5:
        String r1 = ContextKt.R(this.this$0, this.$path, r0);
        Intent r2 = new Intent();
        String r3 = this.$path;
        ViewPagerActivity r4 = this.this$0;
        r2.setAction("android.intent.action.VIEW");
        r2.setDataAndType(r0, r1);
        boolean r5 = true;
        r2.addFlags(1);
        r2.putExtra("is_from_gallery", true);
        r2.putExtra("real_file_path_2", r3);
        com.yy.hiyo.camera.databinding.b r6 = ViewPagerActivity.h0(r4);
        if (r6 != null) goto L9;
        Intrinsics.x("binding");
        r6 = null;
    L9:
        if (r6.f.getCurrentItem() == 0) goto L11;
        boolean r7 = true;
    L12:
        r2.putExtra("show_prev_item", r7);
        com.yy.hiyo.camera.databinding.b r8 = ViewPagerActivity.h0(r4);
        if (r8 != null) goto L16;
        Intrinsics.x("binding");
        r8 = null;
    L16:
        if (r8.f.getCurrentItem() != (ViewPagerActivity.o0(r4).size() - 1)) goto L19;
        r5 = false;
    L19:
        r2.putExtra("show_next_item", r5);
        if (r2.resolveActivity(r4.getPackageManager()) == null) goto L26;
        r4.startActivityForResult(r2, ViewPagerActivity.r0(r4));     // Catch: NullPointerException -> L23
        return;
    L23:
        e = move-exception;
        ContextKt.e0(r4, e, 0, 2, null);
        return;
    L26:
        if (ActivityKt.j0(r4, r2, r1, r0) == true) goto L32;
        ContextKt.i0(r4, R.string.no_app_found, 0, 2, null);
        return;
    L32:
        return;
    L11:
        r7 = false;
        goto L12
    }
}
