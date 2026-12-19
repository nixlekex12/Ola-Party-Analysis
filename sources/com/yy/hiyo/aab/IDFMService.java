package com.yy.hiyo.aab;

import android.app.Application;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface IDFMService extends com.hgrouter.service.b {

    @Target({ElementType.TYPE, ElementType.TYPE_USE})
    @kotlin.annotation.Target
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface InstallType {
    }

    void Lt(@NotNull DFM r1, @NotNull Function1<? super Boolean, Unit> r2);

    boolean NK();

    @NotNull
    DFMInfo SN(@NotNull DFM r1, int r2);

    @NotNull
    DFMInfo Yl(@NotNull DFM r1);

    void iM(@NotNull DFM r1);

    boolean kN(@NotNull DFM r1);

    void vv(@NotNull Application r1);

    void zo(@NotNull DFM r1);
}
