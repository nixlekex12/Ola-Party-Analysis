package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class MusicPlaylistDBBeanCursor extends Cursor<MusicPlaylistDBBean> {
    private static final MusicPlaylistDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;
    private static final int s = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<MusicPlaylistDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<MusicPlaylistDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new MusicPlaylistDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = MusicPlaylistDBBean_.__ID_GETTER;
        l = MusicPlaylistDBBean_.musicPath.id;
        m = MusicPlaylistDBBean_.musicName.id;
        n = MusicPlaylistDBBean_.musicSize.id;
        o = MusicPlaylistDBBean_.singer.id;
        p = MusicPlaylistDBBean_.contentUri.id;
        q = MusicPlaylistDBBean_.isFileExist.id;
        r = MusicPlaylistDBBean_.addTimestamp.id;
        s = MusicPlaylistDBBean_.duration.id;
    }

    public MusicPlaylistDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, MusicPlaylistDBBean_.__INSTANCE, r10);
    }

    public long B(MusicPlaylistDBBean r50) {
        String r8 = r50.getMusicPath();
        if (r8 == null) goto L5;
        int r7 = l;
    L6:
        String r10 = r50.getMusicName();
        if (r10 == null) goto L9;
        int r9 = m;
    L10:
        String r12 = r50.getMusicSize();
        if (r12 == null) goto L13;
        int r11 = n;
    L14:
        String r14 = r50.getSinger();
        if (r14 == null) goto L17;
        int r13 = o;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r22 = r50.getContentUri();
        if (r22 == null) goto L21;
        int r21 = p;
    L22:
        long r2 = this.b;
        long r4 = r50.id;
        int r29 = r;
        long r30 = r50.getAddTimestamp();
        int r32 = s;
        long r33 = r50.getDuration();
        int r35 = q;
        if (r50.isFileExist() == false) goto L25;
        long r6 = 1;
    L26:
        long r3 = Cursor.collect313311(r2, r4, 2, r21, r22, 0, null, 0, null, 0, null, r29, r30, r32, r33, r35, r6, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r50.id = r3;
        return r3;
    L25:
        r6 = 0;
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
    public /* bridge */ /* synthetic */ long h(MusicPlaylistDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(MusicPlaylistDBBean r3) {
        return B(r3);
    }

    public long w(MusicPlaylistDBBean r3) {
        return k.b(r3);
    }
}
