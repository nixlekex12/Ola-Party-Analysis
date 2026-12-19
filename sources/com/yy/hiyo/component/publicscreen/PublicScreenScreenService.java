package com.yy.hiyo.component.publicscreen;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class PublicScreenScreenService implements com.yy.hiyo.channel.cbase.publicscreen.c {

    @NotNull
    private final kotlin.j a;

    public PublicScreenScreenService() {
        this.a = kotlin.k.b(PublicScreenScreenService$itemFactory$2.INSTANCE);
    }

    private final k b() {
        return (k) this.a.getValue();
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.c
    @NotNull
    public com.yy.hiyo.channel.cbase.publicscreen.callback.g i8() {
        return b();
    }
}
