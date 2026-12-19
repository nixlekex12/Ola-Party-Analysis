package tv.athena.live.api;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface IDataCallback<T> {
    void onDataLoaded(T r1);

    void onDataNotAvailable(int r1, @NotNull String r2);
}
