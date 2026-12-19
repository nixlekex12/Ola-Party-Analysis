package kshark;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class ReferencePattern implements Serializable {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = -5113635523713591133L;

    @Metadata
    public static final class InstanceFieldPattern extends ReferencePattern {

        @NotNull
        public static final a Companion = null;
        private static final long serialVersionUID = 6649791455204159802L;

        @NotNull
        private final String className;

        @NotNull
        private final String fieldName;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new a(null);
        }

        public InstanceFieldPattern(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "className");
            Intrinsics.checkNotNullParameter(r3, "fieldName");
            super(null);
            this.className = r2;
            this.fieldName = r3;
        }

        public static /* synthetic */ InstanceFieldPattern copy$default(InstanceFieldPattern r0, String r1, String r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.className;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.fieldName;
        L9:
            return r0.copy(r1, r2);
        }

        @NotNull
        public final String component1() {
            return this.className;
        }

        @NotNull
        public final String component2() {
            return this.fieldName;
        }

        @NotNull
        public final InstanceFieldPattern copy(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "className");
            Intrinsics.checkNotNullParameter(r3, "fieldName");
            return new InstanceFieldPattern(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof InstanceFieldPattern) == true) goto L8;
            return false;
        L8:
            InstanceFieldPattern r6 = (InstanceFieldPattern) r5;
            if (Intrinsics.c(this.className, r6.className) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.fieldName, r6.fieldName) == true) goto L14;
            return false;
        L14:
            return true;
        }

        @NotNull
        public final String getClassName() {
            return this.className;
        }

        @NotNull
        public final String getFieldName() {
            return this.fieldName;
        }

        public int hashCode() {
            return (this.className.hashCode() * 31) + this.fieldName.hashCode();
        }

        @NotNull
        public String toString() {
            return "instance field " + this.className + '#' + this.fieldName;
        }
    }

    @Metadata
    public static final class JavaLocalPattern extends ReferencePattern {

        @NotNull
        public static final a Companion = null;
        private static final long serialVersionUID = -8985446122829543654L;

        @NotNull
        private final String threadName;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new a(null);
        }

        public JavaLocalPattern(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "threadName");
            super(null);
            this.threadName = r2;
        }

        public static /* synthetic */ JavaLocalPattern copy$default(JavaLocalPattern r0, String r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.threadName;
        L6:
            return r0.copy(r1);
        }

        @NotNull
        public final String component1() {
            return this.threadName;
        }

        @NotNull
        public final JavaLocalPattern copy(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "threadName");
            return new JavaLocalPattern(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof JavaLocalPattern) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.threadName, ((JavaLocalPattern) r4).threadName) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @NotNull
        public final String getThreadName() {
            return this.threadName;
        }

        public int hashCode() {
            return this.threadName.hashCode();
        }

        @NotNull
        public String toString() {
            return "local variable on thread " + this.threadName;
        }
    }

    @Metadata
    public static final class NativeGlobalVariablePattern extends ReferencePattern {

        @NotNull
        public static final a Companion = null;
        private static final long serialVersionUID = -2651328076202244933L;

        @NotNull
        private final String className;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new a(null);
        }

        public NativeGlobalVariablePattern(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "className");
            super(null);
            this.className = r2;
        }

        public static /* synthetic */ NativeGlobalVariablePattern copy$default(NativeGlobalVariablePattern r0, String r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.className;
        L6:
            return r0.copy(r1);
        }

        @NotNull
        public final String component1() {
            return this.className;
        }

        @NotNull
        public final NativeGlobalVariablePattern copy(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "className");
            return new NativeGlobalVariablePattern(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof NativeGlobalVariablePattern) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.className, ((NativeGlobalVariablePattern) r4).className) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @NotNull
        public final String getClassName() {
            return this.className;
        }

        public int hashCode() {
            return this.className.hashCode();
        }

        @NotNull
        public String toString() {
            return "native global variable referencing " + this.className;
        }
    }

    @Metadata
    public static final class StaticFieldPattern extends ReferencePattern {

        @NotNull
        public static final a Companion = null;
        private static final long serialVersionUID = 7656908128775899611L;

        @NotNull
        private final String className;

        @NotNull
        private final String fieldName;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new a(null);
        }

        public StaticFieldPattern(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "className");
            Intrinsics.checkNotNullParameter(r3, "fieldName");
            super(null);
            this.className = r2;
            this.fieldName = r3;
        }

        public static /* synthetic */ StaticFieldPattern copy$default(StaticFieldPattern r0, String r1, String r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.className;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.fieldName;
        L9:
            return r0.copy(r1, r2);
        }

        @NotNull
        public final String component1() {
            return this.className;
        }

        @NotNull
        public final String component2() {
            return this.fieldName;
        }

        @NotNull
        public final StaticFieldPattern copy(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "className");
            Intrinsics.checkNotNullParameter(r3, "fieldName");
            return new StaticFieldPattern(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof StaticFieldPattern) == true) goto L8;
            return false;
        L8:
            StaticFieldPattern r6 = (StaticFieldPattern) r5;
            if (Intrinsics.c(this.className, r6.className) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.fieldName, r6.fieldName) == true) goto L14;
            return false;
        L14:
            return true;
        }

        @NotNull
        public final String getClassName() {
            return this.className;
        }

        @NotNull
        public final String getFieldName() {
            return this.fieldName;
        }

        public int hashCode() {
            return (this.className.hashCode() * 31) + this.fieldName.hashCode();
        }

        @NotNull
        public String toString() {
            return "static field " + this.className + '#' + this.fieldName;
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    private ReferencePattern() {
    }

    public /* synthetic */ ReferencePattern(DefaultConstructorMarker r1) {
        this();
    }
}
