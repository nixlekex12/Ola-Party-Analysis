package com.vungle.ads;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface b0 extends a {
    @Override // com.vungle.ads.a
    @Nullable
    /* synthetic */ Boolean canPlayAd();

    @Override // com.vungle.ads.a
    /* synthetic */ void load(@Nullable String r1);

    void play(@Nullable Context r1);
}
