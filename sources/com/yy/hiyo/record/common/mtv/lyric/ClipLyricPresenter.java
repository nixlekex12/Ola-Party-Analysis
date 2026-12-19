package com.yy.hiyo.record.common.mtv.lyric;

import com.yy.base.logger.m;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.record.data.g;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ClipLyricPresenter extends BasePresenter<h> {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public ClipLyricPresenter() {
    }

    @Nullable
    public final List<g> Xe(@Nullable String r2) {
        if (r2 != null) goto L9;
    L7:
        return null;
    L9:
        return g.e(new File(r2));
    L5:
        th = move-exception;
        m.e("FilterPresenter", th);
        goto L7
    }
}
