package kotlinx.serialization.json.internal;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class JsonException extends SerializationException {
    public JsonException(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        super(r2);
    }
}
