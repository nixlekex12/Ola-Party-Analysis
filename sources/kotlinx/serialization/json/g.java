package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable(with = JsonElementSerializer.class)
public abstract class g {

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
        public final kotlinx.serialization.c<g> serializer() {
            return JsonElementSerializer.a;
        }
    }

    static {
        Companion = new a(null);
    }

    private g() {
    }

    public /* synthetic */ g(DefaultConstructorMarker r1) {
        this();
    }
}
