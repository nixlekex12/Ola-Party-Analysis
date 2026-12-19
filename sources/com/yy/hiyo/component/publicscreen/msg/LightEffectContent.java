package com.yy.hiyo.component.publicscreen.msg;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class LightEffectContent {

    @NotNull
    private final String channel_light_effect;

    /* JADX WARN: Multi-variable type inference failed */
    public LightEffectContent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public LightEffectContent(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "channel_light_effect");
        this.channel_light_effect = r2;
    }

    public /* synthetic */ LightEffectContent(String r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = "";
    L5:
        this(r1);
    }

    @NotNull
    public final String getChannel_light_effect() {
        return this.channel_light_effect;
    }
}
