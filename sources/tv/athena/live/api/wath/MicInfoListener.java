package tv.athena.live.api.wath;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.o;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.api.wath.bean.LineStreamInfo;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface MicInfoListener {
    void onMicInfoChange(@NotNull Function2<? super Integer, ? super MicInfoV2, Unit> r1);

    void onStreamChange(@NotNull o<? super Integer, ? super LiveStatus, ? super MediaType, ? super LineStreamInfo, Unit> r1);
}
