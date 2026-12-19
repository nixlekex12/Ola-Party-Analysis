package com.yy.hiyo.tools.revenue.point;

import androidx.lifecycle.LiveData;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface c {

    @NotNull
    public static final a a = null;

    public static final class a {
        static final /* synthetic */ a a = null;

        @NotNull
        private static final c b = null;

        /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.point.c$a$a, reason: collision with other inner class name */
        public static final class C2375a implements c {

            @NotNull
            private final PkLuckBag b;

            @NotNull
            private final com.yy.appbase.safelivedata.a<Map<String, List<GrabReward>>> c;

            C2375a() {
                this.b = PkLuckBagNone.INSTANCE;
                this.c = new com.yy.appbase.safelivedata.a();
            }

            @Override // com.yy.hiyo.tools.revenue.point.c
            @NotNull
            public PkLuckBag X0() {
                return this.b;
            }

            @Override // com.yy.hiyo.tools.revenue.point.c
            public /* bridge */ /* synthetic */ LiveData Y0() {
                return b();
            }

            @Override // com.yy.hiyo.tools.revenue.point.c
            public /* bridge */ /* synthetic */ LiveData Z0() {
                return a();
            }

            @NotNull
            public com.yy.appbase.safelivedata.a<Map<String, List<GrabReward>>> a() {
                return this.c;
            }

            @NotNull
            public com.yy.appbase.safelivedata.a<GrabResult> b() {
                return new com.yy.appbase.safelivedata.a();
            }
        }

        static {
            a = new a();
            b = new C2375a();
        }

        private a() {
        }

        @NotNull
        public final c a() {
            return b;
        }
    }

    static {
        a = a.a;
    }

    @NotNull
    PkLuckBag X0();

    @NotNull
    LiveData<GrabResult> Y0();

    @NotNull
    LiveData<Map<String, List<GrabReward>>> Z0();
}
