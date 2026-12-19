package kotlinx.coroutines.internal;

import kotlinx.coroutines.InternalCoroutinesApi;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@InternalCoroutinesApi
public interface j0 {
    void a(@Nullable i0<?> r1);

    @Nullable
    i0<?> c();

    int getIndex();

    void setIndex(int r1);
}
