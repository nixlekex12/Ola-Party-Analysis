package com.yy.hiyo.bbs.bussiness.notice;

import com.yy.appbase.data.BbsNoticeDBBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements com.yy.appbase.data.d {

    @NotNull
    private final List<BbsNoticeDBBean> a;
    private final int b;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull List<? extends BbsNoticeDBBean> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "noticeList");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final List<BbsNoticeDBBean> a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // com.yy.appbase.data.d
    public long getTime() {
        return this.a.get(0).H();
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    @NotNull
    public String toString() {
        return "AtAllNoticeListBean(noticeList=" + this.a + ", unreadCount=" + this.b + ')';
    }
}
