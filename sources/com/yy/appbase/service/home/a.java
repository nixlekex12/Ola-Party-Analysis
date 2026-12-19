package com.yy.appbase.service.home;

import androidx.lifecycle.LiveData;
import kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public interface a extends com.hgrouter.service.b {
    @NotNull
    LiveData<b> Kh();

    @Nullable
    PlayTabData SG();

    @NotNull
    PageType Ta();
}
