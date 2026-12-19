package tv.athena.live.api.broadcast.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class StartLiveStatus {
    public static final Companion Companion = null;
    private final int code;

    @Metadata
    public static final class Companion {

        @Metadata
        @Retention(RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention
        public @interface Status {
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public StartLiveStatus(int r1) {
        this.code = r1;
    }

    public static /* synthetic */ StartLiveStatus copy$default(StartLiveStatus r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.code;
    L6:
        return r0.copy(r1);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final StartLiveStatus copy(int r2) {
        return new StartLiveStatus(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L5;
    L13:
        return true;
    L5:
        if ((r4 instanceof StartLiveStatus) == true) goto L7;
    L12:
        return false;
    L7:
        if (this.code != ((StartLiveStatus) r4).code) goto L9;
        boolean r5 = true;
    L10:
        if (r5 == false) goto L12;
    L9:
        r5 = false;
        goto L10
    }

    public final int getCode() {
        return this.code;
    }

    public int hashCode() {
        return this.code;
    }

    @NotNull
    public String toString() {
        return "StartLiveStatus(code=" + this.code + ")";
    }
}
