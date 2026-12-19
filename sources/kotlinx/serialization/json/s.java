package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable(with = t.class)
public abstract class s extends g {

    @NotNull
    public static final a Companion = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final kotlinx.serialization.c<s> serializer() {
            return t.a;
        }
    }

    static {
        Companion = new a(null);
    }

    private s() {
        super(null);
    }

    public /* synthetic */ s(DefaultConstructorMarker r1) {
        this();
    }

    @NotNull
    public abstract String a();

    @NotNull
    public String toString() {
        return a();
    }
}
