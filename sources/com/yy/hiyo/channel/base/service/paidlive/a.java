package com.yy.hiyo.channel.base.service.paidlive;

import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.b1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.base.service.paidlive.a$a, reason: collision with other inner class name */
    public interface InterfaceC1216a {
        void a(boolean r1);

        void b(int r1, int r2, boolean r3);
    }

    void setButtonText(@NotNull String r1);

    void setCallback(@NotNull InterfaceC1216a r1);

    void setData(@NotNull b1 r1);

    void t(@NotNull DefaultWindow r1);

    void x(@NotNull DefaultWindow r1);
}
