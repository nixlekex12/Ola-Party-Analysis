package kotlinx.coroutines.channels;

import kotlin.Deprecated;
import kotlinx.coroutines.ObsoleteCoroutinesApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
@ObsoleteCoroutinesApi
public interface b<E> extends o<E> {
    @NotNull
    ReceiveChannel<E> l();
}
