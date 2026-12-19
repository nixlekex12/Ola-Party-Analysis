package com.yy.hiyo.camera.album.extensions;

import android.content.Context;
import com.live.party.R;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ActivityKt$addNoMedia$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ File $file;
    final /* synthetic */ String $path;
    final /* synthetic */ BaseSimpleActivity $this_addNoMedia;

    ActivityKt$addNoMedia$1(BaseSimpleActivity r1, String r2, File r3, Function0<Unit> r4) {
        this.$this_addNoMedia = r1;
        this.$path = r2;
        this.$file = r3;
        this.$callback = r4;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r5) {
        androidx.documentfile.provider.a r6 = Context_storageKt.c(this.$this_addNoMedia, this.$path);
        boolean r0 = true;
        if (r6 != null) goto L5;
    L7:
        r0 = false;
    L8:
        if (r0 == true) goto L10;
    L12:
        ContextKt.i0(this.$this_addNoMedia, R.string.unknown_error_occurred, 0, 2, null);
        this.$callback.invoke();
        return;
    L10:
        if (r6.i() == false) goto L12;
        r6.b("", ".nomedia");
        Context r7 = this.$this_addNoMedia.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r7, "applicationContext");
        File r1 = this.$file;
        final Function0<Unit> r2 = this.$callback;
        Context_storageKt.w(r7, r1, new AnonymousClass1(r2));
        return;
    L5:
        if (r6.c() != true) goto L7;
        goto L7
    }
}
