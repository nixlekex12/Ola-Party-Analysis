package kotlinx.serialization.protobuf;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.g;
import kotlinx.serialization.modules.d;
import kotlinx.serialization.modules.f;
import kotlinx.serialization.protobuf.internal.ProtobufDecoder;
import kotlinx.serialization.protobuf.internal.b;
import kotlinx.serialization.protobuf.internal.l;
import kotlinx.serialization.protobuf.internal.m;
import kotlinx.serialization.protobuf.internal.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@ExperimentalSerializationApi
public abstract class a implements kotlinx.serialization.a {

    @NotNull
    public static final C2804a c = null;
    private final boolean a;

    @NotNull
    private final d b;

    /* JADX INFO: renamed from: kotlinx.serialization.protobuf.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2804a extends a {
        private C2804a() {
            boolean r1 = false;
            super(r1, f.a(), null);
        }

        public /* synthetic */ C2804a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new C2804a(null);
    }

    private a(boolean r1, d r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ a(boolean r1, d r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    @Override // kotlinx.serialization.f
    @NotNull
    public d a() {
        return this.b;
    }

    @Override // kotlinx.serialization.a
    @NotNull
    public <T> byte[] b(@NotNull g<? super T> r5, T r6) {
        Intrinsics.checkNotNullParameter(r5, "serializer");
        b r0 = new b();
        new l(this, new p(r0), r5.getDescriptor()).e(r5, r6);
        return r0.f();
    }

    @Override // kotlinx.serialization.a
    public <T> T e(@NotNull kotlinx.serialization.b<T> r5, @NotNull byte[] r6) {
        Intrinsics.checkNotNullParameter(r5, "deserializer");
        Intrinsics.checkNotNullParameter(r6, "bytes");
        return (T) new ProtobufDecoder(this, new m(new kotlinx.serialization.protobuf.internal.a(r6, 0, 2, null)), r5.getDescriptor()).j0(r5);
    }

    public final boolean f() {
        return this.a;
    }
}
