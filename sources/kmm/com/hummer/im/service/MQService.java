package kmm.com.hummer.im.service;

import java.util.List;
import kmm.com.hummer.im._internals.mq.w;
import kmm.com.hummer.im._internals.proto.ImProto;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface MQService {

    @Metadata
    public static final enum FetchStrategy extends Enum<FetchStrategy> {
        private static final /* synthetic */ FetchStrategy[] $VALUES = null;
        public static final FetchStrategy Continuously = null;
        public static final FetchStrategy IgnoreBefore = null;
        public static final FetchStrategy ReloadHistories = null;
        public static final FetchStrategy SkipFetched = null;

        private static final /* synthetic */ FetchStrategy[] $values() {
            return new FetchStrategy[]{Continuously, SkipFetched, ReloadHistories, IgnoreBefore};
        }

        static {
            Continuously = new FetchStrategy("Continuously", 0);
            SkipFetched = new FetchStrategy("SkipFetched", 1);
            ReloadHistories = new FetchStrategy("ReloadHistories", 2);
            IgnoreBefore = new FetchStrategy("IgnoreBefore", 3);
            $VALUES = $values();
        }

        private FetchStrategy(String r1, int r2) {
            super(r1, r2);
        }

        public static FetchStrategy valueOf(String r1) {
            return (FetchStrategy) Enum.valueOf(FetchStrategy.class, r1);
        }

        public static FetchStrategy[] values() {
            return (FetchStrategy[]) $VALUES.clone();
        }
    }

    @Metadata
    public interface a {
        void a(@NotNull List<ImProto.c> r1, @NotNull w r2, boolean r3, long r4);
    }

    @Metadata
    public interface b {
        void k(@NotNull ImProto.c r1, @NotNull w r2, boolean r3, long r4) throws Exception;
    }

    @Metadata
    public interface c {
        void a(@NotNull a r1);

        void b(@NotNull a r1);

        void c(@NotNull a r1);

        void stop();
    }

    @Nullable
    FetchStrategy b();

    void k(@NotNull c r1);

    void m(@NotNull b r1);

    void o(@NotNull c r1);

    void p(@NotNull FetchStrategy r1);
}
