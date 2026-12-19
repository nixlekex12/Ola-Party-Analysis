package com.vungle.ads.internal.load;

import com.vungle.ads.VungleError;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface a {
    void onFailure(@NotNull VungleError r1);

    void onSuccess(@NotNull com.vungle.ads.internal.model.a r1);
}
