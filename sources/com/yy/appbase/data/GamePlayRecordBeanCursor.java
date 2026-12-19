package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class GamePlayRecordBeanCursor extends Cursor<GamePlayRecordBean> {
    private static final GamePlayRecordBean_.a l = null;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private final MapStringConverter k;

    @Internal
    static final class a implements io.objectbox.internal.b<GamePlayRecordBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<GamePlayRecordBean> a(Transaction r2, long r3, BoxStore r5) {
            return new GamePlayRecordBeanCursor(r2, r3, r5);
        }
    }

    static {
        l = GamePlayRecordBean_.__ID_GETTER;
        m = GamePlayRecordBean_.gameId.id;
        n = GamePlayRecordBean_.playtimes.id;
        o = GamePlayRecordBean_.fromPlayTimes.id;
        p = GamePlayRecordBean_.goldPlaytimes.id;
    }

    public GamePlayRecordBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, GamePlayRecordBean_.__INSTANCE, r10);
        this.k = new MapStringConverter();
    }

    public long B(GamePlayRecordBean r38) {
        String r8 = r38.gameId;
        if (r8 == null) goto L5;
        int r7 = m;
    L6:
        Map<String, String> r3 = r38.fromPlayTimes;
        if (r3 == null) goto L9;
        int r9 = o;
    L10:
        long r4 = this.b;
        long r14 = r38.id;
        if (r9 == 0) goto L13;
        String r2 = this.k.convertToDatabaseValue2(r3);
    L14:
        long r5 = Cursor.collect313311(r4, r14, 3, r7, r8, r9, r2, 0, null, 0, null, n, r38.playtimes, p, r38.goldPlaytimes, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r38.id = r5;
        return r5;
    L13:
        r2 = null;
        goto L14
    L9:
        r9 = 0;
        goto L10
    L5:
        r7 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(GamePlayRecordBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(GamePlayRecordBean r3) {
        return B(r3);
    }

    public long w(GamePlayRecordBean r3) {
        return l.b(r3);
    }
}
