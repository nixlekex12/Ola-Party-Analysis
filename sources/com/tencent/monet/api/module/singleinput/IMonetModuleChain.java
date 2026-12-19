package com.tencent.monet.api.module.singleinput;

import androidx.annotation.NonNull;
import com.tencent.monet.api.module.IMonetSingleInputModule;

/* JADX INFO: loaded from: classes4.dex */
public interface IMonetModuleChain extends IMonetSingleInputModule {
    void addSingleModule(@NonNull IMonetSingleInputModule r1);

    void removeSingleModule(@NonNull IMonetSingleInputModule r1);
}
