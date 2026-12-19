package com.yy.hiyo.relation.base.data;

import androidx.annotation.CallSuper;
import com.google.gson.annotations.Expose;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class KvoData extends e {

    @NotNull
    public static final a Companion = null;

    @Expose(deserialize = false, serialize = false)
    @KvoFieldAnnotation(name = "dataSource")
    @NotNull
    private DataSource dataSource;

    @Expose(deserialize = false, serialize = false)
    @Nullable
    private b failStateMsg;

    @Expose(deserialize = false, serialize = false)
    @KvoFieldAnnotation(name = "loadState")
    @NotNull
    private LoadState loadState;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public KvoData() {
        this.loadState = LoadState.NONE;
        this.dataSource = DataSource.NONE;
    }

    @NotNull
    public final DataSource getDataSource() {
        return this.dataSource;
    }

    @Nullable
    public final b getFailStateMsg() {
        return this.failStateMsg;
    }

    @NotNull
    public final LoadState getLoadState() {
        return this.loadState;
    }

    @CallSuper
    public void reset() {
        setLoadState(LoadState.NONE);
        this.failStateMsg = null;
        setDataSource(DataSource.NONE);
    }

    public final void setDataSource(@NotNull DataSource r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("dataSource", r2);
    }

    public final void setFailStateMsg(@Nullable b r1) {
        this.failStateMsg = r1;
    }

    public final void setLoadState(@NotNull LoadState r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("loadState", r2);
    }
}
