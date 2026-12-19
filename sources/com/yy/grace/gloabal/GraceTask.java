package com.yy.grace.gloabal;

import android.os.Message;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.j;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class GraceTask {
    private static final ConcurrentHashMap<Integer, List<a>> a = null;
    private static final j b = null;
    public static final GraceTask c = null;

    @Metadata
    public interface a {
        void a(@NotNull Message r1);
    }

    static {
        c = new GraceTask();
        a = new ConcurrentHashMap();
        b = k.b(GraceTask$executor$2.INSTANCE);
    }

    private GraceTask() {
    }

    public static final /* synthetic */ ConcurrentHashMap a(GraceTask r0) {
        return a;
    }
}
