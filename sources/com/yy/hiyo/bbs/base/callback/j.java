package com.yy.hiyo.bbs.base.callback;

import com.yy.hiyo.bbs.base.bean.a1;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface j {
    void onError();

    void onSuccess(@NotNull List<a1> r1);
}
