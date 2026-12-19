package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class BBSDraftDBBeanCursor extends Cursor<BBSDraftDBBean> {
    private static final int A = 0;
    private static final int B = 0;
    private static final int C = 0;
    private static final BBSDraftDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;
    private static final int s = 0;
    private static final int t = 0;
    private static final int u = 0;
    private static final int v = 0;
    private static final int w = 0;
    private static final int x = 0;
    private static final int y = 0;
    private static final int z = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<BBSDraftDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<BBSDraftDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new BBSDraftDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = BBSDraftDBBean_.__ID_GETTER;
        l = BBSDraftDBBean_.type.id;
        m = BBSDraftDBBean_.photoPathList.id;
        n = BBSDraftDBBean_.audioPath.id;
        o = BBSDraftDBBean_.videoPath.id;
        p = BBSDraftDBBean_.title.id;
        q = BBSDraftDBBean_.content.id;
        r = BBSDraftDBBean_.tagID.id;
        s = BBSDraftDBBean_.tagContent.id;
        t = BBSDraftDBBean_.coverUrl.id;
        u = BBSDraftDBBean_.videoDuration.id;
        v = BBSDraftDBBean_.atNickList.id;
        w = BBSDraftDBBean_.atIndexList.id;
        x = BBSDraftDBBean_.atUidList.id;
        y = BBSDraftDBBean_.atType.id;
        z = BBSDraftDBBean_.mtvSongId.id;
        A = BBSDraftDBBean_.songName.id;
        B = BBSDraftDBBean_.videoFrom.id;
        C = BBSDraftDBBean_.index.id;
    }

    public BBSDraftDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, BBSDraftDBBean_.__INSTANCE, r10);
    }

    public long B(BBSDraftDBBean r74) {
        String r8 = r74.photoPathList;
        if (r8 == null) goto L5;
        int r7 = m;
    L6:
        String r10 = r74.audioPath;
        if (r10 == null) goto L9;
        int r9 = n;
    L10:
        String r12 = r74.videoPath;
        if (r12 == null) goto L13;
        int r11 = o;
    L14:
        String r14 = r74.title;
        if (r14 == null) goto L17;
        int r13 = p;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r2 = r74.content;
        if (r2 == null) goto L21;
        int r21 = q;
    L22:
        String r3 = r74.tagID;
        if (r3 == null) goto L25;
        int r23 = r;
    L26:
        String r4 = r74.tagContent;
        if (r4 == null) goto L29;
        int r25 = s;
    L30:
        String r5 = r74.coverUrl;
        if (r5 == null) goto L33;
        int r27 = t;
    L34:
        Cursor.collect400000(this.b, 0, 0, r21, r2, r23, r3, r25, r4, r27, r5);
        String r6 = r74.atNickList;
        if (r6 == null) goto L37;
        int r33 = v;
    L38:
        String r15 = r74.atIndexList;
        if (r15 == null) goto L41;
        int r35 = w;
    L42:
        String r16 = r74.atUidList;
        if (r16 == null) goto L45;
        int r37 = x;
    L46:
        String r17 = r74.mtvSongId;
        if (r17 == null) goto L49;
        int r39 = z;
    L50:
        Cursor.collect400000(this.b, 0, 0, r33, r6, r35, r15, r37, r16, r39, r17);
        String r18 = r74.songName;
        if (r18 == null) goto L53;
        int r45 = A;
    L54:
        long r19 = Cursor.collect313311(this.b, r74.id, 2, r45, r18, 0, null, 0, null, 0, null, B, r74.videoFrom, C, r74.index, l, r74.type, u, r74.videoDuration, y, r74.atType, 0, 0, 0, 0.0f, 0, 0.0d);
        r74.id = r19;
        return r19;
    L53:
        r45 = 0;
        goto L54
    L49:
        r39 = 0;
        goto L50
    L45:
        r37 = 0;
        goto L46
    L41:
        r35 = 0;
        goto L42
    L37:
        r33 = 0;
        goto L38
    L33:
        r27 = 0;
        goto L34
    L29:
        r25 = 0;
        goto L30
    L25:
        r23 = 0;
        goto L26
    L21:
        r21 = 0;
        goto L22
    L17:
        r13 = 0;
        goto L18
    L13:
        r11 = 0;
        goto L14
    L9:
        r9 = 0;
        goto L10
    L5:
        r7 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(BBSDraftDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(BBSDraftDBBean r3) {
        return B(r3);
    }

    public long w(BBSDraftDBBean r3) {
        return k.b(r3);
    }
}
