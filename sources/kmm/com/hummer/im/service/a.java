package kmm.com.hummer.im.service;

import java.util.Set;
import kmm.com.hummer.im._internals.shared.h;
import kmm.com.hummer.im.f;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface a extends h {

    /* JADX INFO: renamed from: kmm.com.hummer.im.service.a$a, reason: collision with other inner class name */
    @Metadata
    public interface InterfaceC2784a {
    }

    @Metadata
    public interface b {
        void a(@NotNull String r1, @NotNull String r2, @NotNull byte[] r3);
    }

    @Metadata
    public interface c {
        @Nullable
        byte[] a();

        void b(@NotNull f r1) throws Throwable;

        void c(@NotNull byte[] r1) throws Throwable;
    }

    @Metadata
    public interface d {
        @Deprecated
        void a();

        void b();

        void onChannelDisconnected();
    }

    @Metadata
    public interface e {
    }

    void c(@NotNull e r1);

    void e(@NotNull Set<String> r1, @Nullable kmm.com.hummer.im.a r2);

    void i(@NotNull b r1);

    void j(@NotNull d r1);

    void l(@NotNull e r1);

    void n(@NotNull b r1);

    void q(@NotNull d r1);

    void r(@NotNull c r1);

    void t(@NotNull Set<String> r1, @Nullable kmm.com.hummer.im.a r2);

    void u(@Nullable String r1, @Nullable kmm.com.hummer.im.model.completion.f r2);

    void w(@NotNull InterfaceC2784a r1);
}
