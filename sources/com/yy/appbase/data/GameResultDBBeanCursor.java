package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class GameResultDBBeanCursor extends Cursor<GameResultDBBean> {
    private static final GameResultDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;
    private static final int s = 0;
    private static final int t = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<GameResultDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<GameResultDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new GameResultDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = GameResultDBBean_.__ID_GETTER;
        l = GameResultDBBean_.gameid.id;
        m = GameResultDBBean_.users.id;
        n = GameResultDBBean_.winners.id;
        o = GameResultDBBean_.loses.id;
        p = GameResultDBBean_.playTime.id;
        q = GameResultDBBean_.extend.id;
        r = GameResultDBBean_.extendTwo.id;
        s = GameResultDBBean_.extendMap.id;
        t = GameResultDBBean_.isExitFromGame.id;
    }

    public GameResultDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, GameResultDBBean_.__INSTANCE, r10);
    }

    public long B(GameResultDBBean r50) {
        String r8 = r50.gameid;
        if (r8 == null) goto L5;
        int r7 = l;
    L6:
        String r10 = r50.users;
        if (r10 == null) goto L9;
        int r9 = m;
    L10:
        String r12 = r50.winners;
        if (r12 == null) goto L13;
        int r11 = n;
    L14:
        String r14 = r50.loses;
        if (r14 == null) goto L17;
        int r13 = o;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r2 = r50.extend;
        if (r2 == null) goto L21;
        int r21 = q;
    L22:
        String r3 = r50.extendTwo;
        if (r3 == null) goto L25;
        int r23 = r;
    L26:
        String r4 = r50.extendMap;
        if (r4 == null) goto L29;
        int r25 = s;
    L30:
        long r5 = this.b;
        long r15 = r50.id;
        int r29 = p;
        long r16 = r50.playTime;
        int r32 = t;
        if (r50.isExitFromGame == false) goto L33;
        long r17 = 1;
    L34:
        long r6 = Cursor.collect313311(r5, r15, 2, r21, r2, r23, r3, r25, r4, 0, null, r29, r16, r32, r17, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r50.id = r6;
        return r6;
    L33:
        r17 = 0;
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
    public /* bridge */ /* synthetic */ long h(GameResultDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(GameResultDBBean r3) {
        return B(r3);
    }

    public long w(GameResultDBBean r3) {
        return k.b(r3);
    }
}
