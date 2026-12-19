package kotlinx.serialization.protobuf;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.SerialInfo;

/* JADX INFO: loaded from: classes10.dex */
@Target({})
@Metadata
@ExperimentalSerializationApi
@SerialInfo
@kotlin.annotation.Target
@Retention(RetentionPolicy.RUNTIME)
public @interface ProtoPacked {

    @Deprecated
    @Metadata
    public static final class Impl implements ProtoPacked {
        public Impl() {
        }
    }
}
