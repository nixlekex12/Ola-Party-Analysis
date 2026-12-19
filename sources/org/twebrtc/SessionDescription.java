package org.twebrtc;

import java.util.Locale;

/* JADX INFO: loaded from: classes12.dex */
public class SessionDescription {
    public final String description;
    public final Type type;

    public static final enum Type extends Enum<Type> {
        public static final /* synthetic */ Type[] $VALUES = null;
        public static final Type ANSWER = null;
        public static final Type OFFER = null;
        public static final Type PRANSWER = null;
        public static final Type ROLLBACK = null;

        static {
            Type r0 = new Type("OFFER", 0);
            OFFER = r0;
            Type r1 = new Type("PRANSWER", 1);
            PRANSWER = r1;
            Type r3 = new Type("ANSWER", 2);
            ANSWER = r3;
            Type r5 = new Type("ROLLBACK", 3);
            ROLLBACK = r5;
            $VALUES = new Type[]{r0, r1, r3, r5};
        }

        public Type(String r1, int r2) {
            super(r1, r2);
        }

        @CalledByNative("Type")
        public static Type fromCanonicalForm(String r1) {
            return (Type) Enum.valueOf(Type.class, r1.toUpperCase(Locale.US));
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public String canonicalForm() {
            return name().toLowerCase(Locale.US);
        }
    }

    @CalledByNative
    public SessionDescription(Type r1, String r2) {
        this.type = r1;
        this.description = r2;
    }

    @CalledByNative
    public String getDescription() {
        return this.description;
    }

    @CalledByNative
    public String getTypeInCanonicalForm() {
        return this.type.canonicalForm();
    }
}
