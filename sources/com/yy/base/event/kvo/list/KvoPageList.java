package com.yy.base.event.kvo.list;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.logger.m;
import common.Page;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class KvoPageList<T> extends e {

    @NonNull
    @KvoFieldAnnotation(name = "datas")
    public final a<T> datas;

    @KvoFieldAnnotation(name = "hasMore")
    public boolean hasMore;

    @KvoFieldAnnotation(name = "limit")
    public long limit;

    @KvoFieldAnnotation(name = "offset")
    public long offset;

    @KvoFieldAnnotation(name = "snapshot")
    public long snapshot;

    @KvoFieldAnnotation(name = "total")
    public long total;

    public KvoPageList() {
        this.datas = new a(this, "datas");
        this.hasMore = false;
        this.offset = 0;
        this.limit = 0;
        this.snapshot = 0;
        this.total = 0;
    }

    @MainThread
    public void combineList(List<T> r15, long r16, long r18, long r20, long r22, long r24) {
        boolean r3 = true;
        if (r22 != 0) goto L11;
        this.datas.d(r15);
        setValue("limit", Long.valueOf(r18));
        setValue("snapshot", Long.valueOf(r16));
        setValue("total", Long.valueOf(r20));
        setValue("offset", Long.valueOf(r24));
        if (r20 > r24) goto L8;
    L7:
        r3 = false;
    L8:
        setValue("hasMore", Boolean.valueOf(r3));
        return;
    L11:
        if (this.snapshot != r16) goto L27;
        long r9 = this.offset;
        if (r9 <= r24) goto L15;
        m.d("KvoPageList", "local offset is bigger than remote", new Object[0]);
        return;
    L15:
        if ((r9 + r18) < r24) goto L17;
    L20:
        this.datas.addAll(r15);
        setValue("limit", Long.valueOf(r18));
        setValue("total", Long.valueOf(r20));
        setValue("offset", Long.valueOf(r24));
        if (r20 > r24) goto L24;
        r3 = false;
    L24:
        setValue("hasMore", Boolean.valueOf(r3));
        return;
    L17:
        if ((r9 + r18) >= r20) goto L20;
        m.d("KvoPageList", "no continue datas in page list", new Object[0]);
        return;
    L27:
        m.d("KvoPageList", "old snapshot is expired", new Object[0]);
        this.datas.d(r15);
        setValue("snapshot", Long.valueOf(r16));
        setValue("limit", Long.valueOf(r18));
        setValue("total", Long.valueOf(r20));
        setValue("offset", Long.valueOf(r24));
        if (r20 <= r24) goto L7;
        goto L7
    }

    @MainThread
    public void combineList(List<T> r17, @Nullable Page r18, @NonNull Page r19) {
        if (r18 == null) goto L5;
        long r2 = r18.offset.longValue();
    L6:
        long r6 = r19.snap.longValue();
        long r8 = r19.limit.longValue();
        long r10 = r19.total.longValue();
        combineList(r17, r6, r8, r10, r2, r19.offset.longValue());
        return;
    L5:
        r2 = 0;
        goto L6
    }

    @MainThread
    public void reset() {
        this.datas.clear();
        setValue("hasMore", Boolean.FALSE);
        setValue("limit", 0L);
        setValue("offset", 0L);
        setValue("total", 0L);
        setValue("snapshot", 0L);
    }
}
