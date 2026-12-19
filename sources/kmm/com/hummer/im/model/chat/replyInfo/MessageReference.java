package kmm.com.hummer.im.model.chat.replyInfo;

import kmm.com.hummer.im._internals.shared.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class MessageReference {

    @NotNull
    public static final a d = null;

    @Nullable
    private String a;
    private long b;

    @NotNull
    private Type c;

    @Metadata
    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type Children = null;

        @NotNull
        public static final a Companion = null;
        public static final Type Default = null;
        public static final Type Root = null;
        private final int number;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @Nullable
            public final Type a(int r2) {
                if (r2 == 0) goto L11;
                if (r2 == 1) goto L14;
                if (r2 == 2) goto L13;
                return null;
            L13:
                return Type.Root;
            L14:
                return Type.Children;
            L11:
                return Type.Default;
            }
        }

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{Default, Children, Root};
        }

        static {
            Default = new Type("Default", 0, 0);
            Children = new Type("Children", 1, 1);
            Root = new Type("Root", 2, 2);
            $VALUES = $values();
            Companion = new a(null);
        }

        private Type(String r1, int r2, int r3) {
            super(r1, r2);
            this.number = r3;
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public final int getNumber() {
            return this.number;
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final MessageReference a() {
            return new MessageReference("", 0, Type.Default);
        }
    }

    static {
        d = new a(null);
    }

    public MessageReference(@Nullable String r2, long r3, @NotNull Type r5) {
        Intrinsics.checkNotNullParameter(r5, "type");
        this.a = r2;
        this.b = r3;
        this.c = r5;
    }

    public final long a() {
        return this.b;
    }

    @NotNull
    public final Type b() {
        return this.c;
    }

    @Nullable
    public final String c() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "MessageReference{" + new k().b("uuid", this.a).b("timestamp", Long.valueOf(this.b)).b("type", Integer.valueOf(this.c.getNumber())) + '}';
    }
}
