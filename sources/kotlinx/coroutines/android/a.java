package kotlinx.coroutines.android;

import android.os.Looper;
import java.util.List;
import kotlinx.coroutines.internal.s;
import kotlinx.coroutines.v1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements s {
    public a() {
    }

    @Override // kotlinx.coroutines.internal.s
    public int a() {
        return 1073741823;
    }

    @Override // kotlinx.coroutines.internal.s
    @NotNull
    public String b() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // kotlinx.coroutines.internal.s
    @NotNull
    public v1 c(@NotNull List<? extends s> r4) {
        Looper r5 = Looper.getMainLooper();
        if (r5 == null) goto L7;
        return new HandlerContext(e.a(r5, true), null, 2, null);
    L7:
        throw new IllegalStateException("The main looper is not available");
    }
}
