package kmm.com.hummer.im.service;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface d {

    @Metadata
    public interface a {
        void a(@Nullable List<? extends kmm.com.hummer.im.model.id.d> r1);
    }

    void a(@NotNull List<kmm.com.hummer.im.model.chat.roaming.b> r1, @Nullable kmm.com.hummer.im.b<List<kmm.com.hummer.im.model.chat.roaming.c>> r2);

    void b(@Nullable kmm.com.hummer.im.model.id.d r1, @Nullable kmm.com.hummer.im.model.chat.roaming.d r2, boolean r3, @Nullable kmm.com.hummer.im.b<kmm.com.hummer.im.model.chat.roaming.e> r4);

    void m(@NotNull kmm.com.hummer.im.model.chat.c r1, @Nullable kmm.com.hummer.im.a r2);

    void o(@NotNull a r1);

    void p(@NotNull a r1);
}
