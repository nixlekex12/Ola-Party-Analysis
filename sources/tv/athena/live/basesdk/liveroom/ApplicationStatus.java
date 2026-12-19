package tv.athena.live.basesdk.liveroom;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.core.sly.c;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class ApplicationStatus implements c {

    @NotNull
    private final Status a;

    @Metadata
    public static final enum Status extends Enum<Status> {
        private static final /* synthetic */ Status[] $VALUES = null;
        public static final Status ONBACKGROUND = null;
        public static final Status ONFOREGROUND = null;

        static {
            Status r1 = new Status("ONFOREGROUND", 0);
            ONFOREGROUND = r1;
            Status r2 = new Status("ONBACKGROUND", 1);
            ONBACKGROUND = r2;
            $VALUES = new Status[]{r1, r2};
        }

        private Status(String r1, int r2) {
            super(r1, r2);
        }

        public static Status valueOf(String r1) {
            return (Status) Enum.valueOf(Status.class, r1);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    public ApplicationStatus(@NotNull Status r2) {
        Intrinsics.g(r2, "status");
        this.a = r2;
    }

    @NotNull
    public final Status a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r2) {
        if (this != r2) goto L4;
        return true;
    L4:
        if ((r2 instanceof ApplicationStatus) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(this.a, ((ApplicationStatus) r2).a) == true) goto L13;
        return false;
    L13:
        return true;
    }

    public int hashCode() {
        Status r0 = this.a;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.hashCode();
    }

    @NotNull
    public String toString() {
        return "ApplicationStatus(status=" + this.a + ")";
    }
}
