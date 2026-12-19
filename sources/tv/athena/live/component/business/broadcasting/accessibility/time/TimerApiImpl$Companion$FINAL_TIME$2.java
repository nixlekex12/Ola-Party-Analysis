package tv.athena.live.component.business.broadcasting.accessibility.time;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
final class TimerApiImpl$Companion$FINAL_TIME$2 extends Lambda implements Function0<StringBuilder> {
    public static final TimerApiImpl$Companion$FINAL_TIME$2 INSTANCE = null;

    static {
        INSTANCE = new TimerApiImpl$Companion$FINAL_TIME$2();
    }

    TimerApiImpl$Companion$FINAL_TIME$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ StringBuilder invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final StringBuilder invoke2() {
        return new StringBuilder("00:00:00");
    }
}
