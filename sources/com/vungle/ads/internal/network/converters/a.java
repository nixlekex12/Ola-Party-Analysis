package com.vungle.ads.internal.network.converters;

import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface a<In, Out> {
    @Nullable
    Out convert(In r1) throws IOException;
}
