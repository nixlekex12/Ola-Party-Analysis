package com.yy.hiyo.camera.album.extensions;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.live.party.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ActivityKt$launchViewIntent$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Activity $this_launchViewIntent;
    final /* synthetic */ String $url;

    ActivityKt$launchViewIntent$1(String r1, Activity r2) {
        this.$url = r1;
        this.$this_launchViewIntent = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Intent r0 = new Intent("android.intent.action.VIEW", Uri.parse(this.$url));
        Activity r1 = this.$this_launchViewIntent;
        if (r0.resolveActivity(r1.getPackageManager()) == null) goto L5;
        r1.startActivity(r0);
        return;
    L5:
        ContextKt.i0(r1, R.string.no_app_found, 0, 2, null);
    }
}
