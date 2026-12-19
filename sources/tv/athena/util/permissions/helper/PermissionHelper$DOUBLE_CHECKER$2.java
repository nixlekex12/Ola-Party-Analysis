package tv.athena.util.permissions.helper;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import tv.athena.util.permissions.checker.a;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
final class PermissionHelper$DOUBLE_CHECKER$2 extends Lambda implements Function0<a> {
    public static final PermissionHelper$DOUBLE_CHECKER$2 INSTANCE = null;

    static {
        INSTANCE = new PermissionHelper$DOUBLE_CHECKER$2();
    }

    PermissionHelper$DOUBLE_CHECKER$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ a invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final a invoke2() {
        return new a();
    }
}
