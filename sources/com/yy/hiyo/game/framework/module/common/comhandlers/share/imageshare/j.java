package com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare;

import com.yy.framework.core.ui.g0;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface j extends g0 {
    boolean Sj();

    @NotNull
    com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager();

    void ja(@Nullable File r1);

    void onCancel();
}
