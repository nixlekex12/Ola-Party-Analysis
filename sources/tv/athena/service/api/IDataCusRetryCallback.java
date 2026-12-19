package tv.athena.service.api;

import android.os.Bundle;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface IDataCusRetryCallback extends IDataCallback {
    @NotNull
    Bundle getRetryStrategy();
}
