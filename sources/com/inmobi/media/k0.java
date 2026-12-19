package com.inmobi.media;

import android.view.View;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface k0 {
    void a();

    void a(int r1);

    void a(int r1, int r2, float r3, @NotNull VastProperties r4);

    void a(@NotNull View r1);

    void a(@NotNull View r1, @NotNull FriendlyObstructionPurpose r2);

    void a(@NotNull View r1, @Nullable Map<View, ? extends FriendlyObstructionPurpose> r2, @Nullable View r3);

    void a(@Nullable AdSessionContext r1);
}
