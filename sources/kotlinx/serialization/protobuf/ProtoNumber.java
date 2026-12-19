package kotlinx.serialization.protobuf;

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
public @interface ProtoNumber {

    @Deprecated
    @Metadata
    public static final class Impl implements ProtoNumber {
        private final /* synthetic */ int e;

        private Impl() {
        }

        public Impl(int r1) {
            this.e = r1;
        }

        @Override // kotlinx.serialization.protobuf.ProtoNumber
        @JvmName
        public final /* synthetic */ int number() {
            return this.e;
        }
    }

    int number();
}
