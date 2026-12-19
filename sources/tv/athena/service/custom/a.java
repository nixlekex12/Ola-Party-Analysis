package tv.athena.service.custom;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.service.api.IBindCallback;
import tv.athena.service.api.IUnbindCallback;
import tv.athena.service.api.hide.IService;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public abstract class a implements IService {
    public a() {
    }

    @Override // tv.athena.service.api.hide.IService
    public void bind(long r1, int r3, @NotNull Function1<? super Long, byte[]> r4, @NotNull IBindCallback r5) {
        Intrinsics.g(r4, "tokenProvider");
        Intrinsics.g(r5, "callback");
    }

    @Override // tv.athena.service.api.hide.IService
    public void setKickByService(@NotNull IBindCallback r2) {
        Intrinsics.g(r2, "callback");
    }

    @Override // tv.athena.service.api.hide.IService
    public void unbind(@NotNull IUnbindCallback r2) {
        Intrinsics.g(r2, "callback");
    }
}
