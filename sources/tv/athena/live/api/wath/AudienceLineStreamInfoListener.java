package tv.athena.live.api.wath;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.api.wath.bean.LineStreamInfo;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface AudienceLineStreamInfoListener {
    void onAudienceCDNStatus(@NotNull Function1<? super AudienceCDNStatus, Unit> r1);

    void onAudienceLineStreamInfoArrive(@NotNull Function1<? super List<LineStreamInfo>, Unit> r1);

    void onAudienceLineStreamLeave(@NotNull Function1<? super List<LineStreamInfo>, Unit> r1);

    void onRecommendLineStream(@NotNull Function1<? super List<LineStreamInfo>, Unit> r1);
}
