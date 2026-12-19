package kotlinx.coroutines.selects;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.PublishedApi;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@PublishedApi
@SourceDebugExtension
public class o<R> extends SelectImplementation<R> {

    @NotNull
    private final List<SelectImplementation<R>.a> h;

    @PublishedApi
    static /* synthetic */ <R> Object B(o<R> r0, kotlin.coroutines.c<? super R> r1) {
        r0.C();
        return super.p(r1);
    }

    private final void C() {
        Collections.shuffle(this.h);     // Catch: Throwable -> L9
        Iterator<T> r0 = this.h.iterator();     // Catch: Throwable -> L9
    L4:
        if (r0.hasNext() == false) goto L7;
        SelectImplementation.w(this, (SelectImplementation.a) r0.next(), false, 1, null);     // Catch: Throwable -> L9
        goto L4
    L7:
        this.h.clear();
        return;
    L9:
        th = move-exception;
        this.h.clear();
        throw th;
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation, kotlinx.coroutines.selects.b
    public void a(@NotNull d r11, @NotNull Function1<? super kotlin.coroutines.c<? super R>, ? extends Object> r12) {
        this.h.add(new SelectImplementation.a(this, r11.d(), r11.c(), r11.b(), SelectKt.i(), r12, r11.a()));
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation, kotlinx.coroutines.selects.b
    public <Q> void f(@NotNull f<? extends Q> r11, @NotNull Function2<? super Q, ? super kotlin.coroutines.c<? super R>, ? extends Object> r12) {
        this.h.add(new SelectImplementation.a(this, r11.d(), r11.c(), r11.b(), null, r12, r11.a()));
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation
    @PublishedApi
    @Nullable
    public Object p(@NotNull kotlin.coroutines.c<? super R> r1) {
        return B(this, r1);
    }
}
