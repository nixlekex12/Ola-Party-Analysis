package tv.athena.service.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import tv.athena.annotation.ServiceRegister;
import tv.athena.core.axis.c;
import tv.athena.klog.api.KLog;
import tv.athena.service.api.ISvcConfig;
import tv.athena.service.api.ISvcService;

/* JADX INFO: loaded from: classes12.dex */
@ServiceRegister(serviceInterface = ISvcService.class)
@Metadata
public final class b implements ISvcService, c {
    public static final a a = null;

    @Metadata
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

    public b() {
    }

    @Override // tv.athena.service.api.ISvcService
    @NotNull
    public ISvcConfig config() {
        return tv.athena.service.impl.a.i;
    }

    @Override // tv.athena.core.axis.c
    public void init() {
        KLog.i("SvcService", "init");
    }
}
