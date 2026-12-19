package com.inmobi.ads.exceptions;

import androidx.annotation.Keep;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public final class InvalidPlacementIdException extends IllegalArgumentException {
    public InvalidPlacementIdException() {
        super("AdPlacement id value is not supplied in XML layout. Banner creation failed.");
    }
}
