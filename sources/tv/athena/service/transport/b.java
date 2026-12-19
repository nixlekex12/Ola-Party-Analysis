package tv.athena.service.transport;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public class b {

    @Nullable
    private String a;

    @Nullable
    private String b;

    @Nullable
    private byte[] c;

    public b() {
    }

    @Nullable
    public final byte[] a() {
        return this.c;
    }

    @Nullable
    public final String b() {
        return this.b;
    }

    @Nullable
    public final String c() {
        return this.a;
    }

    public final void d(@Nullable byte[] r1) {
        this.c = r1;
    }

    public final void e(@Nullable String r1) {
        this.b = r1;
    }

    public final void f(@Nullable String r1) {
        this.a = r1;
    }
}
