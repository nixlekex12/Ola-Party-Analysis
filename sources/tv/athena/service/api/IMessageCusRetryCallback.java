package tv.athena.service.api;

import android.os.Bundle;
import com.google.protobuf.nano.h;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface IMessageCusRetryCallback<T extends h> extends IMessageCallback<T> {
    @NotNull
    Bundle getRetryStrategy();
}
