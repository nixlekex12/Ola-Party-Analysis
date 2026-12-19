package tv.athena.live.component.business.broadcasting.screencap.entity;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class ProjectionBundle implements Serializable {
    private int publishMode;

    @Nullable
    private String sid;

    @Nullable
    private byte[] token;
    private int type;

    @Nullable
    private String uid;

    public ProjectionBundle() {
        this(0, 0, null, null, null, 31, null);
    }

    public ProjectionBundle(int r1, int r2, @Nullable String r3, @Nullable String r4, @Nullable byte[] r5) {
        this.type = r1;
        this.publishMode = r2;
        this.sid = r3;
        this.uid = r4;
        this.token = r5;
    }

    public /* synthetic */ ProjectionBundle(int r4, int r5, String r6, String r7, byte[] r8, int r9, DefaultConstructorMarker r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = 0;
    L6:
        if ((r9 & 2) == 0) goto L8;
        int r11 = -1;
    L9:
        String r0 = "";
        if ((r9 & 4) == 0) goto L12;
        String r1 = "";
    L14:
        if ((r9 & 8) != 0) goto L18;
        r0 = r7;
    L18:
        if ((r9 & 16) == 0) goto L20;
        r8 = null;
    L20:
        byte[] r2 = r8;
        this(r4, r11, r1, r0, r2);
        return;
    L12:
        r1 = r6;
        goto L14
    L8:
        r11 = r5;
        goto L9
    }

    public final int getPublishMode() {
        return this.publishMode;
    }

    @Nullable
    public final String getSid() {
        return this.sid;
    }

    @Nullable
    public final byte[] getToken() {
        return this.token;
    }

    public final int getType() {
        return this.type;
    }

    @Nullable
    public final String getUid() {
        return this.uid;
    }

    public final void setPublishMode(int r1) {
        this.publishMode = r1;
    }

    public final void setSid(@Nullable String r1) {
        this.sid = r1;
    }

    public final void setToken(@Nullable byte[] r1) {
        this.token = r1;
    }

    public final void setType(int r1) {
        this.type = r1;
    }

    public final void setUid(@Nullable String r1) {
        this.uid = r1;
    }
}
