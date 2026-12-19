package org.twebrtc;

import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class VideoCodecInfo {
    public final String name;
    public final Map<String, String> params;

    @Deprecated
    public final int payload;

    @Deprecated
    public VideoCodecInfo(int r1, String r2, Map<String, String> r3) {
        this.payload = r1;
        this.name = r2;
        this.params = r3;
    }

    @CalledByNative
    public VideoCodecInfo(String r2, Map<String, String> r3) {
        this.payload = 0;
        this.name = r2;
        this.params = r3;
    }

    public boolean equals(@Nullable Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5 != this) goto L9;
        return true;
    L9:
        if ((r5 instanceof VideoCodecInfo) == true) goto L11;
        return false;
    L11:
        VideoCodecInfo r6 = (VideoCodecInfo) r5;
        if (this.name.equalsIgnoreCase(r6.name) == true) goto L14;
        return false;
    L14:
        if (this.params.equals(r6.params) == false) goto L18;
        return true;
    L18:
        return false;
    }

    @CalledByNative
    public String getName() {
        return this.name;
    }

    @CalledByNative
    public Map getParams() {
        return this.params;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name.toUpperCase(Locale.ROOT), this.params});
    }

    public String toString() {
        StringBuilder r0 = com.android.tools.r8.a.a("VideoCodec{");
        r0.append(this.name);
        r0.append(" ");
        r0.append(this.params);
        r0.append("}");
        return r0.toString();
    }
}
