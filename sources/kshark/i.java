package kshark;

import java.util.List;
import kotlin.Metadata;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface i {
    boolean a(long r1);

    @Nullable
    HeapObject.HeapClass b(@NotNull String r1);

    int c();

    @NotNull
    Sequence<HeapObject.HeapInstance> d();

    int e();

    @NotNull
    Sequence<HeapObject.HeapObjectArray> g();

    @NotNull
    f getContext();

    @Nullable
    HeapObject h(long r1);

    @NotNull
    Sequence<HeapObject.b> i();

    @NotNull
    HeapObject j(long r1) throws IllegalArgumentException;

    @NotNull
    List<e> k();
}
