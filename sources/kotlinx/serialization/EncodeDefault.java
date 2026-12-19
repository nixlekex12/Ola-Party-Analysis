package kotlinx.serialization;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;

/* JADX WARN: Method from annotation default annotation not found: mode */
/* JADX INFO: loaded from: classes10.dex */
@Target({})
@Metadata
@ExperimentalSerializationApi
@kotlin.annotation.Target
@Retention(RetentionPolicy.RUNTIME)
public @interface EncodeDefault {

    @Metadata
    @ExperimentalSerializationApi
    public static final enum Mode extends Enum<Mode> {
        private static final /* synthetic */ Mode[] $VALUES = null;
        public static final Mode ALWAYS = null;
        public static final Mode NEVER = null;

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{ALWAYS, NEVER};
        }

        static {
            ALWAYS = new Mode("ALWAYS", 0);
            NEVER = new Mode("NEVER", 1);
            $VALUES = $values();
        }

        private Mode(String r1, int r2) {
            super(r1, r2);
        }

        public static Mode valueOf(String r1) {
            return (Mode) Enum.valueOf(Mode.class, r1);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }
    }
}
