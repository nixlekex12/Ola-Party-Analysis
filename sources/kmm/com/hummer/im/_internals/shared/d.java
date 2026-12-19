package kmm.com.hummer.im._internals.shared;

import co.touchlab.stately.collections.IsoMutableMap;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class d {

    @NotNull
    public static final b b = null;

    @NotNull
    private final IsoMutableMap<Integer, a> a;

    @Metadata
    public interface a {
        int a();

        @Nullable
        kmm.com.hummer.im.model.chat.b b(@Nullable byte[] r1) throws Throwable;

        @Nullable
        byte[] c(@Nullable kmm.com.hummer.im.model.chat.b r1) throws Throwable;
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new b(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d() {
        Object[] r1 = 0 == true ? 1 : 0;
        this.a = new IsoMutableMap(null, r1, 3, 0 == true ? 1 : 0);
    }

    @Nullable
    public final kmm.com.hummer.im.model.chat.b a(int r8, @NotNull byte[] r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        a r1 = this.a.get(Integer.valueOf(r8));
        if (r1 != null) goto L11;
        kmm.com.hummer.im._internals.bridge.h.b("CodecManager", kmm.com.hummer.im._internals.log.trace.a.f.a("decode").e("codec is null").c("type", Integer.valueOf(r8)).c(RemoteMessageConst.DATA, r9).c("type2codec", this.a.toString()));
        return null;
    L11:
        return r1.b(r9);
    L8:
        th = move-exception;
        kmm.com.hummer.im._internals.bridge.h.b("CodecManager", kmm.com.hummer.im._internals.log.trace.a.f.a("decode").e("Exception").c("type", Integer.valueOf(r8)).c(RemoteMessageConst.DATA, r9).c("error", th.getMessage()));
        return null;
    }

    @Nullable
    public final byte[] b(@NotNull kmm.com.hummer.im.model.chat.b r9) {
        Intrinsics.checkNotNullParameter(r9, "model");
        kotlin.reflect.c r1 = z.b(r9.getClass());
        a r2 = this.a.get(Integer.valueOf(r9.a()));
        if (r2 != null) goto L11;
        kmm.com.hummer.im._internals.bridge.h.b("CodecManager", kmm.com.hummer.im._internals.log.trace.a.f.a("encode").e("codec is null").c("model", r9).c("clazz", r1).c("dataType", Integer.valueOf(r9.a())));
        return null;
    L11:
        return r2.c(r9);
    L8:
        th = move-exception;
        kmm.com.hummer.im._internals.bridge.h.b("CodecManager", kmm.com.hummer.im._internals.log.trace.a.f.a("encode").e("Exception").c("model", r9).c("clazz", r1).c("error", th.getMessage()));
        return null;
    }

    public final boolean c(int r2) {
        if (this.a.get(Integer.valueOf(r2)) != null) goto L5;
        return true;
    L5:
        return false;
    }

    public final void d(@NotNull a r3) {
        Intrinsics.checkNotNullParameter(r3, "codec");
        Integer r0 = Integer.valueOf(r3.a());
        this.a.put(r0, r3);
    }
}
