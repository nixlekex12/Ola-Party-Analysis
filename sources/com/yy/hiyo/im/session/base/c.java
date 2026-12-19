package com.yy.hiyo.im.session.base;

import com.yy.appbase.data.ImMessageDBBean;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface c extends com.hgrouter.service.b {
    @NotNull
    ArrayList<ImMessageDBBean> hq(@NotNull ArrayList<ImMessageDBBean> r1);

    void lp();
}
