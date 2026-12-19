package kotlinx.serialization.json;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.SerialInfo;

/* JADX INFO: loaded from: classes10.dex */
@Target({})
@Metadata
@ExperimentalSerializationApi
@SerialInfo
@kotlin.annotation.Target
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonNames {

    @Deprecated
    @Metadata
    public static final class Impl implements JsonNames {
        private final /* synthetic */ String[] e;

        private Impl() {
        }

        @Override // kotlinx.serialization.json.JsonNames
        @JvmName
        public final /* synthetic */ String[] names() {
            return this.e;
        }
    }

    String[] names();
}
