package com.yy.appbase.media;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class MediaExtInfo {

    @NotNull
    public static final a Companion = null;
    private final int bgm;
    private final int randomNum;
    private final int speaking;
    private final long uid;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final MediaExtInfo a(long r8, @NotNull GameMediaExtInfo r10) {
            Intrinsics.checkNotNullParameter(r10, "gameMediaExtInfo");
            return new MediaExtInfo(r8, r10.getRand(), r10.speaking(), r10.bgm());
        }
    }

    static {
        Companion = new a(null);
    }

    public MediaExtInfo(long r1, int r3, int r4, int r5) {
        this.uid = r1;
        this.randomNum = r3;
        this.speaking = r4;
        this.bgm = r5;
    }

    public static /* synthetic */ MediaExtInfo copy$default(MediaExtInfo r6, long r7, int r9, int r10, int r11, int r12, Object r13) {
        if ((r12 & 1) == 0) goto L5;
        r7 = r6.uid;
    L5:
        long r1 = r7;
        if ((r12 & 2) == 0) goto L8;
        r9 = r6.randomNum;
    L8:
        int r3 = r9;
        if ((r12 & 4) == 0) goto L11;
        r10 = r6.speaking;
    L11:
        int r4 = r10;
        if ((r12 & 8) == 0) goto L15;
        r11 = r6.bgm;
    L15:
        return r6.copy(r1, r3, r4, r11);
    }

    public final long component1() {
        return this.uid;
    }

    public final int component2() {
        return this.randomNum;
    }

    public final int component3() {
        return this.speaking;
    }

    public final int component4() {
        return this.bgm;
    }

    @NotNull
    public final MediaExtInfo copy(long r8, int r10, int r11, int r12) {
        return new MediaExtInfo(r8, r10, r11, r12);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof MediaExtInfo) == true) goto L8;
        return false;
    L8:
        MediaExtInfo r9 = (MediaExtInfo) r8;
        if (this.uid == r9.uid) goto L12;
        return false;
    L12:
        if (this.randomNum == r9.randomNum) goto L15;
        return false;
    L15:
        if (this.speaking == r9.speaking) goto L18;
        return false;
    L18:
        if (this.bgm == r9.bgm) goto L20;
        return false;
    L20:
        return true;
    }

    public final int getBgm() {
        return this.bgm;
    }

    public final int getRandomNum() {
        return this.randomNum;
    }

    public final int getSpeaking() {
        return this.speaking;
    }

    public final long getUid() {
        return this.uid;
    }

    public int hashCode() {
        return (((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.uid) * 31) + this.randomNum) * 31) + this.speaking) * 31) + this.bgm;
    }

    @NotNull
    public String toString() {
        return "MediaExtInfo(uid=" + this.uid + ", randomNum=" + this.randomNum + ", speaking=" + this.speaking + ", bgm=" + this.bgm + ')';
    }
}
