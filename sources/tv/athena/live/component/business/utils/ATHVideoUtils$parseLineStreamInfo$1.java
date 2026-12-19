package tv.athena.live.component.business.utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.api.wath.AudienceCDNStatus;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
final class ATHVideoUtils$parseLineStreamInfo$1 extends Lambda implements Function1<AudienceCDNStatus, Unit> {
    public static final ATHVideoUtils$parseLineStreamInfo$1 INSTANCE = null;

    static {
        INSTANCE = new ATHVideoUtils$parseLineStreamInfo$1();
    }

    ATHVideoUtils$parseLineStreamInfo$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AudienceCDNStatus r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull AudienceCDNStatus r3) {
        Intrinsics.g(r3, "it");
        tv.athena.live.utils.a.f("VideoUtils", "parseLineStreamInfo " + r3);
    }
}
