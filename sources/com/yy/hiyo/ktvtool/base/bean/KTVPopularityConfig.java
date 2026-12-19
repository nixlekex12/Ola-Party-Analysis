package com.yy.hiyo.ktvtool.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ktv.srv.popularity.PopLevelAwardConfig;
import net.ihago.ktv.srv.popularity.PopStageConf;
import net.ihago.ktv.srv.popularity.ToneQualityConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class KTVPopularityConfig extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_popLevelAwardConfig")
    @NotNull
    private com.yy.base.event.kvo.list.a<PopLevelAwardConfig> popLevelAwardConfig;

    @KvoFieldAnnotation(name = "kvo_popStageConf")
    @NotNull
    private com.yy.base.event.kvo.list.a<PopStageConf> popStageConf;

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

    public KTVPopularityConfig() {
        this.popStageConf = new com.yy.base.event.kvo.list.a(this, "kvo_popStageConf");
        this.popLevelAwardConfig = new com.yy.base.event.kvo.list.a(this, "kvo_popLevelAwardConfig");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<PopLevelAwardConfig> getPopLevelAwardConfig() {
        return this.popLevelAwardConfig;
    }

    @Nullable
    public final PopLevelAwardConfig getPopLevelAwardConfigByLevel(int r4) {
        Iterator<PopLevelAwardConfig> r0 = this.popLevelAwardConfig.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        PopLevelAwardConfig r1 = r0.next();
        Integer r2 = r1.level;
        if (r2 == null) goto L4;
        if (r2.intValue() != r4) goto L4;
        return r1;
    L11:
        return null;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<PopStageConf> getPopStageConf() {
        return this.popStageConf;
    }

    @Nullable
    public final PopStageConf getPopStageConfByLevel(int r4) {
        Iterator<PopStageConf> r0 = this.popStageConf.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        PopStageConf r1 = r0.next();
        Integer r2 = r1.stage_level;
        if (r2 == null) goto L4;
        if (r2.intValue() != r4) goto L4;
        return r1;
    L11:
        return null;
    }

    @Nullable
    public final ToneQualityConf getTopToneQualityConf(@NotNull PopLevelAwardConfig r5) {
        Intrinsics.checkNotNullParameter(r5, "conf");
        if (r5.tone_quality_list.isEmpty() == false) goto L6;
        return null;
    L6:
        List<ToneQualityConf> r0 = r5.tone_quality_list;
        Intrinsics.checkNotNullExpressionValue(r0, "conf.tone_quality_list");
        Object r1 = r.t0(r0);
        List<ToneQualityConf> r6 = r5.tone_quality_list;
        Intrinsics.checkNotNullExpressionValue(r6, "conf.tone_quality_list");
        Iterator<T> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L13;
        ToneQualityConf r2 = (ToneQualityConf) r7.next();
        if (r2.level.compareTo(((ToneQualityConf) r1).level) <= 0) goto L8;
        r1 = r2;
        goto L8
    L13:
        return (ToneQualityConf) r1;
    }

    public final boolean isNotEmpty() {
        if ((!this.popStageConf.isEmpty()) == true) goto L5;
    L7:
        return false;
    L5:
        if ((!this.popLevelAwardConfig.isEmpty()) == false) goto L7;
        return true;
    }

    public final void setPopLevelAwardConfig(@NotNull com.yy.base.event.kvo.list.a<PopLevelAwardConfig> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.popLevelAwardConfig = r2;
    }

    public final void setPopStageConf(@NotNull com.yy.base.event.kvo.list.a<PopStageConf> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.popStageConf = r2;
    }
}
