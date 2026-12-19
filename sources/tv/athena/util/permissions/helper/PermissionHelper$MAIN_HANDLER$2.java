package tv.athena.util.permissions.helper;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
final class PermissionHelper$MAIN_HANDLER$2 extends Lambda implements Function0<Handler> {
    public static final PermissionHelper$MAIN_HANDLER$2 INSTANCE = null;

    static {
        INSTANCE = new PermissionHelper$MAIN_HANDLER$2();
    }

    PermissionHelper$MAIN_HANDLER$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Handler invoke() {
        return new Handler(Looper.getMainLooper());
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Handler invoke() {
        return invoke();
    }
}
