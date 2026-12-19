package com.yy.voice.bgpermission;

import com.yy.framework.core.t;
import com.yy.framework.core.y;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class BackgroundPermissionImp$notifyListener$2 extends Lambda implements Function0<t> {
    final /* synthetic */ BackgroundPermissionImp this$0;

    BackgroundPermissionImp$notifyListener$2(BackgroundPermissionImp r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(BackgroundPermissionImp r0, y r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(BackgroundPermissionImp r3, y r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L12;
        Object r5 = r4.b;
        if (r5 == null) goto L13;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Boolean");
        BackgroundPermissionImp.d(r3, ((Boolean) r5).booleanValue());
        return;
    L13:
        return;
    L12:
        return;
    L5:
        if (r4.a != com.yy.framework.core.e.e) goto L7;
        r0 = true;
        goto L7
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final t invoke() {
        final BackgroundPermissionImp r0 = this.this$0;
        return new c(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ t invoke() {
        return invoke();
    }
}
