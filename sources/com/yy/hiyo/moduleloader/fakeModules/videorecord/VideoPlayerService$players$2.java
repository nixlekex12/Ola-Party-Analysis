package com.yy.hiyo.moduleloader.fakeModules.videorecord;

import com.yy.hiyo.video.base.player.b;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class VideoPlayerService$players$2 extends Lambda implements Function0<CopyOnWriteArrayList<b>> {
    public static final VideoPlayerService$players$2 INSTANCE = null;

    static {
        INSTANCE = new VideoPlayerService$players$2();
    }

    VideoPlayerService$players$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ CopyOnWriteArrayList<b> invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final CopyOnWriteArrayList<b> invoke2() {
        return new CopyOnWriteArrayList();
    }
}
