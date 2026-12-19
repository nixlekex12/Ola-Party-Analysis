package tv.athena.service.api;

import android.os.Bundle;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tv.athena.service.api.IUnPack;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface IByteArrayCusRetryCallback<K extends IUnPack> extends IByteArrayCallback<K> {
    @NotNull
    Bundle getRetryStrategy();
}
