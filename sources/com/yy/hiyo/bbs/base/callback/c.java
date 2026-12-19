package com.yy.hiyo.bbs.base.callback;

import com.yy.hiyo.bbs.base.bean.TagBean;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface c {
    void onError();

    void onSuccess(@NotNull List<TagBean> r1);
}
