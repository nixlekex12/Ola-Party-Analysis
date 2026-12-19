package com.yy.hiyo.bbs.service.activity;

import androidx.lifecycle.t;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.PostActivityInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.Activity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final C1178a d = null;

    @NotNull
    private final Map<String, t<PostActivityInfo>> a;

    @NotNull
    private final Map<String, Activity> b;

    @NotNull
    private final Map<String, t<TagBean>> c;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.service.activity.a$a, reason: collision with other inner class name */
    public static final class C1178a {
        private C1178a() {
        }

        public /* synthetic */ C1178a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C1178a(null);
    }

    public a() {
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
    }
}
