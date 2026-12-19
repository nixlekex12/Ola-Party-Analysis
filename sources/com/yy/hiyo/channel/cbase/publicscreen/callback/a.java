package com.yy.hiyo.channel.cbase.publicscreen.callback;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface a extends com.yy.hiyo.channel.cbase.context.e {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.cbase.publicscreen.callback.a$a, reason: collision with other inner class name */
    public interface InterfaceC1235a {
        void onHide();

        void onShow();
    }

    void Dd(@NotNull InterfaceC1235a r1);

    void hide();

    void show();
}
