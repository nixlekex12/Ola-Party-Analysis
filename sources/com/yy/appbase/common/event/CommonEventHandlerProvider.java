package com.yy.appbase.common.event;

import kotlin.j;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class CommonEventHandlerProvider implements c {

    @Nullable
    private final c a;

    @Nullable
    private final d b;

    @NotNull
    private final j c;

    public CommonEventHandlerProvider(@Nullable c r1, @Nullable d r2) {
        this.a = r1;
        this.b = r2;
        this.c = k.b(new CommonEventHandlerProvider$localEventHandler$2(this));
    }

    public static final /* synthetic */ d a(CommonEventHandlerProvider r0) {
        return r0.b;
    }

    public static final /* synthetic */ c b(CommonEventHandlerProvider r0) {
        return r0.a;
    }

    private final CommonEventHandlerProvider$localEventHandler$2.a c() {
        return (CommonEventHandlerProvider$localEventHandler$2.a) this.c.getValue();
    }

    @Override // com.yy.appbase.common.event.c
    @Nullable
    public b getEventHandler() {
        return c();
    }
}
