package com.yy.hiyo.channel.component.bottombar.add;

/* JADX INFO: loaded from: classes6.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bottombar.add.a$a, reason: collision with other inner class name */
    public static final class C1262a {
        public static /* synthetic */ void a(a r1, int r2, int r3, int r4, int r5, int r6, Object r7) {
            if (r7 != null) goto L18;
            if ((r6 & 1) == 0) goto L7;
            r2 = -1;
        L7:
            if ((r6 & 2) == 0) goto L10;
            r3 = -1;
        L10:
            if ((r6 & 4) == 0) goto L13;
            r4 = -1;
        L13:
            if ((r6 & 8) == 0) goto L15;
            r5 = -1;
        L15:
            r1.b4(r2, r3, r4, r5);
            return;
        L18:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showPanel");
        }
    }

    void b4(int r1, int r2, int r3, int r4);
}
