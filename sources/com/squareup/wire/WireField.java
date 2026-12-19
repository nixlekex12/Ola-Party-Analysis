package com.squareup.wire;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: loaded from: classes4.dex */
@Target({ElementType.FIELD})
@Metadata
@kotlin.annotation.Target
@Retention(RetentionPolicy.RUNTIME)
@kotlin.annotation.Retention
public @interface WireField {

    @Metadata
    public static final enum Label extends Enum<Label> {
        private static final /* synthetic */ Label[] $VALUES = null;
        public static final Label ONE_OF = null;
        public static final Label OPTIONAL = null;
        public static final Label PACKED = null;
        public static final Label REPEATED = null;
        public static final Label REQUIRED = null;

        static {
            Label r1 = new Label("REQUIRED", 0);
            REQUIRED = r1;
            Label r2 = new Label("OPTIONAL", 1);
            OPTIONAL = r2;
            Label r3 = new Label("REPEATED", 2);
            REPEATED = r3;
            Label r4 = new Label("ONE_OF", 3);
            ONE_OF = r4;
            Label r5 = new Label("PACKED", 4);
            PACKED = r5;
            $VALUES = new Label[]{r1, r2, r3, r4, r5};
        }

        private Label(String r1, int r2) {
            super(r1, r2);
        }

        public static Label valueOf(String r1) {
            return (Label) Enum.valueOf(Label.class, r1);
        }

        public static Label[] values() {
            return (Label[]) $VALUES.clone();
        }

        @JvmName
        public final boolean isOneOf() {
            if (this != ONE_OF) goto L5;
            return true;
        L5:
            return false;
        }

        @JvmName
        public final boolean isPacked() {
            if (this != PACKED) goto L5;
            return true;
        L5:
            return false;
        }

        @JvmName
        public final boolean isRepeated() {
            if (this != REPEATED) goto L5;
        L8:
            return true;
        L5:
            if (this == PACKED) goto L8;
            return false;
        }
    }

    String adapter();

    String keyAdapter() default "";

    Label label() default Label.OPTIONAL;

    boolean redacted() default false;

    boolean returnDefaultValue() default true;

    int tag();
}
