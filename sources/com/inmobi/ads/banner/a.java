package com.inmobi.ads.banner;

import android.util.SparseArray;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.inmobi.ads.AudioStatus;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final enum a extends Enum<a> {

    @NotNull
    public static final C0555a b = null;

    @NotNull
    public static final SparseArray<a> c = null;
    public static final a d = null;
    public static final a e = null;
    public static final a f = null;
    public static final a g = null;
    public static final /* synthetic */ a[] h = null;
    public final int a;

    /* JADX INFO: renamed from: com.inmobi.ads.banner.a$a, reason: collision with other inner class name */
    public static final class C0555a {
        public C0555a() {
        }

        @NotNull
        public final AudioStatus a(@NotNull a r2) {
            Intrinsics.checkNotNullParameter(r2, "item");
            int r3 = r2.ordinal();
            if (r3 == 1) goto L9;
            if (r3 == 2) goto L11;
            return AudioStatus.COMPLETED;
        L11:
            return AudioStatus.PAUSED;
        L9:
            return AudioStatus.PLAYING;
        }
    }

    static {
        int r2 = 0;
        a r0 = new a(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
        d = r0;
        a r1 = new a("PLAYING", 1, 1);
        e = r1;
        a r3 = new a("PAUSED", 2, 2);
        f = r3;
        a r5 = new a("COMPLETED", 3, 3);
        g = r5;
        h = new a[]{r0, r1, r3, r5};
        b = new C0555a();
        c = new SparseArray();
        a[] r4 = values();
        int r6 = r4.length;
    L3:
        if (r2 >= r6) goto L5;
        a r7 = r4[r2];
        c.put(r7.a, r7);
        r2 = r2 + 1;
        goto L3
    }

    public a(String r1, int r2, int r3) {
        super(r1, r2);
        this.a = r3;
    }

    public static a valueOf(String r1) {
        return (a) Enum.valueOf(a.class, r1);
    }

    public static a[] values() {
        return (a[]) h.clone();
    }
}
