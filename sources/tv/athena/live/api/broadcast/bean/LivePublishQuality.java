package tv.athena.live.api.broadcast.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class LivePublishQuality {

    @NotNull
    private final CatTonLeval catTonLeval;

    @NotNull
    private final String streamId;

    @NotNull
    private final String uid;

    @Metadata
    public static final enum CatTonLeval extends Enum<CatTonLeval> {
        private static final /* synthetic */ CatTonLeval[] $VALUES = null;
        public static final CatTonLeval DUMP = null;
        public static final CatTonLeval HIGH = null;
        public static final CatTonLeval MEDIUM = null;
        public static final CatTonLeval NONE = null;
        public static final CatTonLeval NORMAL = null;
        public static final CatTonLeval WEAK = null;

        static {
            CatTonLeval r1 = new CatTonLeval("NONE", 0);
            NONE = r1;
            CatTonLeval r2 = new CatTonLeval("NORMAL", 1);
            NORMAL = r2;
            CatTonLeval r3 = new CatTonLeval("WEAK", 2);
            WEAK = r3;
            CatTonLeval r4 = new CatTonLeval("MEDIUM", 3);
            MEDIUM = r4;
            CatTonLeval r5 = new CatTonLeval("HIGH", 4);
            HIGH = r5;
            CatTonLeval r6 = new CatTonLeval("DUMP", 5);
            DUMP = r6;
            $VALUES = new CatTonLeval[]{r1, r2, r3, r4, r5, r6};
        }

        private CatTonLeval(String r1, int r2) {
            super(r1, r2);
        }

        public static CatTonLeval valueOf(String r1) {
            return (CatTonLeval) Enum.valueOf(CatTonLeval.class, r1);
        }

        public static CatTonLeval[] values() {
            return (CatTonLeval[]) $VALUES.clone();
        }
    }

    public LivePublishQuality(@NotNull String r2, @NotNull String r3, @NotNull CatTonLeval r4) {
        Intrinsics.g(r2, "streamId");
        Intrinsics.g(r3, "uid");
        Intrinsics.g(r4, "catTonLeval");
        this.streamId = r2;
        this.uid = r3;
        this.catTonLeval = r4;
    }

    public static /* synthetic */ LivePublishQuality copy$default(LivePublishQuality r0, String r1, String r2, CatTonLeval r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.streamId;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.uid;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.catTonLeval;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @NotNull
    public final String component1() {
        return this.streamId;
    }

    @NotNull
    public final String component2() {
        return this.uid;
    }

    @NotNull
    public final CatTonLeval component3() {
        return this.catTonLeval;
    }

    @NotNull
    public final LivePublishQuality copy(@NotNull String r2, @NotNull String r3, @NotNull CatTonLeval r4) {
        Intrinsics.g(r2, "streamId");
        Intrinsics.g(r3, "uid");
        Intrinsics.g(r4, "catTonLeval");
        return new LivePublishQuality(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L4;
        return true;
    L4:
        if ((r3 instanceof LivePublishQuality) == false) goto L12;
        LivePublishQuality r4 = (LivePublishQuality) r3;
        if (Intrinsics.c(this.streamId, r4.streamId) == true) goto L8;
        return false;
    L8:
        if (Intrinsics.c(this.uid, r4.uid) == true) goto L10;
        return false;
    L10:
        if (Intrinsics.c(this.catTonLeval, r4.catTonLeval) == true) goto L19;
        return false;
    L19:
        return true;
    L12:
        return false;
    }

    @NotNull
    public final CatTonLeval getCatTonLeval() {
        return this.catTonLeval;
    }

    @NotNull
    public final String getStreamId() {
        return this.streamId;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        String r0 = this.streamId;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        String r4 = this.uid;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        CatTonLeval r7 = this.catTonLeval;
        if (r7 == null) goto L14;
        r1 = r7.hashCode();
    L14:
        return r6 + r1;
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    @NotNull
    public String toString() {
        return "LivePublishQuality(streamId=" + this.streamId + ", uid=" + this.uid + ", catTonLeval=" + this.catTonLeval + ")";
    }
}
