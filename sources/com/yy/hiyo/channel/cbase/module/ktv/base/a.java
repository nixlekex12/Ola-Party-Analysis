package com.yy.hiyo.channel.cbase.module.ktv.base;

import android.view.KeyEvent;
import com.yy.appbase.data.o;
import com.yy.framework.core.ui.l;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface a {
    boolean B1();

    void V3(@Nullable List<? extends o> r1, @NotNull String r2);

    void cb();

    void checkHideNavBar(boolean r1);

    boolean onKeyEvent(int r1, @Nullable KeyEvent r2);

    void setInterceptorBackKeyEventCallback(@NotNull l.d r1);
}
