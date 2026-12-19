package kotlinx.coroutines;

import kotlin.PublishedApi;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@PublishedApi
public final class n2 extends kotlin.coroutines.a {

    @NotNull
    public static final a c = null;

    @JvmField
    public boolean b;

    public static final class a implements CoroutineContext.a<n2> {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public n2() {
        super(c);
    }
}
