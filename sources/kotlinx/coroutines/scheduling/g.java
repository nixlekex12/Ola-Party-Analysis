package kotlinx.coroutines.scheduling;

import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class g implements Runnable {

    @JvmField
    public long a;

    @JvmField
    @NotNull
    public h b;

    public g() {
        this(0, k.g);
    }

    public g(long r1, @NotNull h r3) {
        this.a = r1;
        this.b = r3;
    }
}
