package tv.athena.live.base.manager;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.base.LiveRoomBzMode;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class h {
    private static final String a = "ComponentManagerUtil";
    public static final h b = null;

    static {
        b = new h();
        a = "ComponentManagerUtil";
    }

    private h() {
    }

    @JvmStatic
    @Nullable
    public static final ActivityComponentManager a(@NotNull FragmentActivity r7, @NotNull Bundle r8, @Nullable Long r9, @Nullable Long r10, @NotNull List<String> r11) {
        Intrinsics.g(r7, "activity");
        Intrinsics.g(r8, "savedInstanceState");
        Intrinsics.g(r11, "componentConfigs");
        ActivityComponentManager r0 = new ActivityComponentManager();
        r0.e(r7, r8, r9, r10, r11);
        return r0;
    }

    @JvmStatic
    @Nullable
    public static final LiveRoomComponentManager c(@Nullable String r1, @Nullable Long r2, @NotNull List<String> r3, @NotNull LiveRoomBzMode r4) {
        Intrinsics.g(r3, "componentConfigs");
        Intrinsics.g(r4, "liveRoomBzMode");
        LiveRoomComponentManager r0 = new LiveRoomComponentManager();
        r0.o(r1, r2, r3, r4);
        return r0;
    }

    @Nullable
    public final LiveRoomComponentManager b(@Nullable Long r2, @NotNull b r3, @NotNull LiveRoomBzMode r4) {
        Intrinsics.g(r3, "componentConfig");
        Intrinsics.g(r4, "liveRoomBzMode");
        LiveRoomComponentManager r0 = new LiveRoomComponentManager();
        r0.n(r2, r3, r4);
        return r0;
    }
}
