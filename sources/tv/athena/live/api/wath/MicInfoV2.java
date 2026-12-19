package tv.athena.live.api.wath;

import com.yy.liveplatform.proto.nano.LpfLiveroomtemplateV2;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class MicInfoV2 {

    @NotNull
    private LpfLiveroomtemplateV2.LiveInterconnectStreamInfo info;

    @NotNull
    private MicStatusV2 micStatusV2;

    public MicInfoV2(@NotNull LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r2, @NotNull MicStatusV2 r3) {
        Intrinsics.g(r2, "info");
        Intrinsics.g(r3, "micStatusV2");
        this.info = r2;
        this.micStatusV2 = r3;
    }

    public static /* synthetic */ MicInfoV2 copy$default(MicInfoV2 r0, LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r1, MicStatusV2 r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.info;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.micStatusV2;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final LpfLiveroomtemplateV2.LiveInterconnectStreamInfo component1() {
        return this.info;
    }

    @NotNull
    public final MicStatusV2 component2() {
        return this.micStatusV2;
    }

    @NotNull
    public final MicInfoV2 copy(@NotNull LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r2, @NotNull MicStatusV2 r3) {
        Intrinsics.g(r2, "info");
        Intrinsics.g(r3, "micStatusV2");
        return new MicInfoV2(r2, r3);
    }

    public boolean equals(@Nullable Object r6) {
        long r0 = this.info.user.uid;
        if (r6 == null) goto L11;
        if (r0 != ((MicInfoV2) r6).info.user.uid) goto L9;
        return true;
    L9:
        return super.equals(r6);
    L11:
        throw new TypeCastException("null cannot be cast to non-null type tv.athena.live.api.wath.MicInfoV2");
    }

    @NotNull
    public final LpfLiveroomtemplateV2.LiveInterconnectStreamInfo getInfo() {
        return this.info;
    }

    @NotNull
    public final MicStatusV2 getMicStatusV2() {
        return this.micStatusV2;
    }

    public int hashCode() {
        return Long.valueOf(this.info.user.uid).hashCode();
    }

    public final void setInfo(@NotNull LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r2) {
        Intrinsics.g(r2, "<set-?>");
        this.info = r2;
    }

    public final void setMicStatusV2(@NotNull MicStatusV2 r2) {
        Intrinsics.g(r2, "<set-?>");
        this.micStatusV2 = r2;
    }

    @NotNull
    public String toString() {
        return "MicInfoV2(info=" + this.info + ", micStatusV2=" + this.micStatusV2 + ")";
    }
}
