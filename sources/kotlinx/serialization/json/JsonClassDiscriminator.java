package kotlinx.serialization.json;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.InheritableSerialInfo;

/* JADX INFO: loaded from: classes10.dex */
@Target({ElementType.TYPE})
@Metadata
@ExperimentalSerializationApi
@InheritableSerialInfo
@kotlin.annotation.Target
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonClassDiscriminator {

    @Deprecated
    @Metadata
    public static final class Impl implements JsonClassDiscriminator {
        private final /* synthetic */ String e;

        private Impl() {
        }

        @Override // kotlinx.serialization.json.JsonClassDiscriminator
        @JvmName
        public final /* synthetic */ String discriminator() {
            return this.e;
        }
    }

    String discriminator();
}
